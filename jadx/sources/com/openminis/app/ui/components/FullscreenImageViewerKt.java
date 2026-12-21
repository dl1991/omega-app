package com.openminis.app.ui.components;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.profileinstaller.ProfileVerifier;
import androidx.webkit.ProxyConfig;
import coil.ImageLoader;
import coil.ImageLoaders;
import coil.compose.SingletonAsyncImageKt;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.SuccessResult;
import coil.size.Size;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.verify.Verifier;
import com.openminis.app.R;
import com.openminis.app.network.NetworkUrlRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.lang3.StringUtils;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: FullscreenImageViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a+\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\r\u001a \u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0080@¢\u0006\u0002\u0010\u0012\u001a \u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001e\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0080@¢\u0006\u0002\u0010\u0012\u001a \u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0080@¢\u0006\u0002\u0010\u0012\u001a\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\u001a(\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010!\u001a\u001e\u0010\"\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0080@¢\u0006\u0002\u0010\u0012\u001a\u001e\u0010$\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010&\u001a\u001e\u0010'\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u000fH\u0080@¢\u0006\u0002\u0010)\u001a\u0012\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-H\u0002\u001a\u0012\u0010.\u001a\u0004\u0018\u00010+2\u0006\u0010/\u001a\u000200H\u0002\"\u000e\u0010\u0017\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u00061²\u0006\n\u00102\u001a\u000203X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u000203X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u000203X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020#X\u008a\u008e\u0002"}, d2 = {"FullscreenImageViewer", "", "model", "", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ImageActionButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "loadBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyBitmapToClipboard", "scope", "Lkotlinx/coroutines/CoroutineScope;", "shareImage", "EXPORT_TAG", "loadOriginalImage", "Lcom/openminis/app/ui/components/OriginalImage;", "readUri", "", "uri", "Landroid/net/Uri;", "writeShareFile", "Ljava/io/File;", "prefix", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveImageToGallery", "", "saveBytesToGallery", "original", "(Landroid/content/Context;Lcom/openminis/app/ui/components/OriginalImage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToGallery", "bitmap", "(Landroid/content/Context;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findWindowViaDialog", "Landroid/view/Window;", "view", "Landroid/view/View;", "findDialogWindow", "root", "Landroid/view/ViewGroup;", "app_githubDebug", "scale", "", "offsetX", "offsetY", "showChrome", "sharing"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FullscreenImageViewerKt {
    private static final String EXPORT_TAG = "ImageExport";

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$saveImageToGallery$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt", f = "FullscreenImageViewer.kt", i = {0, 0, 2}, l = {563, 564, 565, 567}, m = "saveImageToGallery", n = {"context", "model", "context"}, s = {"L$0", "L$1", "L$0"})
    static final class C18791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C18791(Continuation<? super C18791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullscreenImageViewerKt.saveImageToGallery(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$shareImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt", f = "FullscreenImageViewer.kt", i = {0, 1, 2}, l = {457, 458, 463, 484}, m = "shareImage", n = {"context", "context", "context"}, s = {"L$0", "L$0", "L$0"})
    static final class C18811 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18811(Continuation<? super C18811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullscreenImageViewerKt.shareImage(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$writeShareFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt", f = "FullscreenImageViewer.kt", i = {0, 0, 0, 0, 0, 2, 2, 2}, l = {545, 546, 550, 551}, m = "writeShareFile", n = {"context", "model", "prefix", "shareDir", "stamp", "prefix", "shareDir", "stamp"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "J$0"})
    static final class C18831 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C18831(Continuation<? super C18831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullscreenImageViewerKt.writeShareFile(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullscreenImageViewer$lambda$8(Object obj, Function0 function0, int i, Composer composer, int i2) {
        FullscreenImageViewer(obj, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageActionButton$lambda$11(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        ImageActionButton(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FullscreenImageViewer(final Object model, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(48422954);
        ComposerKt.sourceInformation($composer2, "C(FullscreenImageViewer)95@3899L7,96@3932L7,97@3956L24,116@5079L1493,116@5056L1516,156@6851L8627,148@6578L8900:FullscreenImageViewer.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(model) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(48422954, $dirty2, -1, "com.openminis.app.ui.components.FullscreenImageViewer (FullscreenImageViewer.kt:94)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(128860531);
            ComposerKt.sourceInformation($composer2, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(view);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FullscreenImageViewerKt.FullscreenImageViewer$lambda$7$lambda$6(view, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer2, 6);
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(true, false, null, false, false, null, 36, null), ComposableLambdaKt.rememberComposableLambda(-955396493, true, new AnonymousClass2(model, onDismiss, context, scope), $composer2, 54), $composer2, (($dirty2 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FullscreenImageViewerKt.FullscreenImageViewer$lambda$8(model, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult FullscreenImageViewer$lambda$7$lambda$6(View $view, DisposableEffectScope DisposableEffect) {
        Window window;
        WindowInsetsControllerCompat windowInsetsControllerCompat;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Context context = $view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            window = findWindowViaDialog($view);
        }
        if (window != null) {
            Window it = window;
            windowInsetsControllerCompat = new WindowInsetsControllerCompat(it, $view);
        } else {
            windowInsetsControllerCompat = null;
        }
        final WindowInsetsControllerCompat controller = windowInsetsControllerCompat;
        final Boolean prevLightStatus = controller != null ? Boolean.valueOf(controller.isAppearanceLightStatusBars()) : null;
        final Boolean prevLightNav = controller != null ? Boolean.valueOf(controller.isAppearanceLightNavigationBars()) : null;
        final Integer prevStatusBarColor = window != null ? Integer.valueOf(window.getStatusBarColor()) : null;
        final Integer prevNavBarColor = window != null ? Integer.valueOf(window.getNavigationBarColor()) : null;
        if (controller != null) {
            controller.setAppearanceLightStatusBars(false);
        }
        if (controller != null) {
            controller.setAppearanceLightNavigationBars(false);
        }
        if (window != null) {
            window.setStatusBarColor(0);
        }
        if (window != null) {
            window.setNavigationBarColor(0);
        }
        if (controller != null) {
            controller.hide(WindowInsetsCompat.Type.systemBars());
        }
        if (controller != null) {
            controller.setSystemBarsBehavior(2);
        }
        final Window window2 = window;
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$lambda$7$lambda$6$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                if (controller != null) {
                    controller.show(WindowInsetsCompat.Type.systemBars());
                }
                if (prevLightStatus != null) {
                    boolean it2 = prevLightStatus.booleanValue();
                    controller.setAppearanceLightStatusBars(it2);
                }
                if (prevLightNav != null) {
                    boolean it3 = prevLightNav.booleanValue();
                    controller.setAppearanceLightNavigationBars(it3);
                }
                if (prevStatusBarColor != null) {
                    int it4 = prevStatusBarColor.intValue();
                    window2.setStatusBarColor(it4);
                }
                if (prevNavBarColor != null) {
                    int it5 = prevNavBarColor.intValue();
                    window2.setNavigationBarColor(it5);
                }
            }
        };
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Object $model;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass2(Object obj, Function0<Unit> function0, Context context, CoroutineScope coroutineScope) {
            this.$model = obj;
            this.$onDismiss = function0;
            this.$context = context;
            this.$scope = coroutineScope;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C166@7572L7,167@7656L953,167@7622L987,186@8632L36,187@8692L36,188@8752L36,189@8815L33,191@8858L6614:FullscreenImageViewer.kt#dpus3e");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-955396493, $changed, -1, "com.openminis.app.ui.components.FullscreenImageViewer.<anonymous> (FullscreenImageViewer.kt:166)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ViewParent parent = ((View) objConsume).getParent();
            final ViewGroup dialogContainer = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            $composer.startReplaceGroup(-1892182410);
            ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(dialogContainer);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FullscreenImageViewerKt.AnonymousClass2.invoke$lambda$4$lambda$3(dialogContainer, (DisposableEffectScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            EffectsKt.DisposableEffect(dialogContainer, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer, 0);
            $composer.startReplaceGroup(-1892152095);
            ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableFloatState scale$delegate = (MutableFloatState) it$iv2;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-1892150175);
            ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableFloatState offsetX$delegate = (MutableFloatState) it$iv3;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-1892148255);
            ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableFloatState offsetY$delegate = (MutableFloatState) it$iv4;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-1892146242);
            ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            Object it$iv5 = $composer.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState showChrome$delegate = (MutableState) it$iv5;
            $composer.endReplaceGroup();
            Modifier modifier$iv$iv = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5229getBlack0d7_KjU(), null, 2, null);
            Object obj = this.$model;
            final Function0<Unit> function1 = this.$onDismiss;
            Context context = this.$context;
            CoroutineScope coroutineScope = this.$scope;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i2 = ((6 >> 6) & 112) | 6;
            BoxScope $this$invoke_u24lambda_u2419 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1661499820, "C209@9555L487,221@10083L482,197@9075L1505,241@10878L492,236@10677L693,263@11674L3788,258@11467L3995:FullscreenImageViewer.kt#dpus3e");
            ContentScale fit = ContentScale.INSTANCE.getFit();
            Modifier modifierM5369graphicsLayer_6ThJ44$default = GraphicsLayerModifierKt.m5369graphicsLayer_6ThJ44$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), invoke$lambda$6(scale$delegate), invoke$lambda$6(scale$delegate), 0.0f, invoke$lambda$9(offsetX$delegate), invoke$lambda$12(offsetY$delegate), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524260, null);
            Unit unit = Unit.INSTANCE;
            $composer.startReplaceGroup(-607776637);
            ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            FullscreenImageViewerKt$FullscreenImageViewer$2$2$1$1 value$iv6 = $composer.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new FullscreenImageViewerKt$FullscreenImageViewer$2$2$1$1(scale$delegate, offsetX$delegate, offsetY$delegate);
                $composer.updateRememberedValue(value$iv6);
            }
            $composer.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM5369graphicsLayer_6ThJ44$default, unit, (PointerInputEventHandler) value$iv6);
            Unit unit2 = Unit.INSTANCE;
            $composer.startReplaceGroup(-607759746);
            ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            Object it$iv6 = $composer.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = (PointerInputEventHandler) new FullscreenImageViewerKt$FullscreenImageViewer$2$2$2$1(scale$delegate, offsetX$delegate, offsetY$delegate, showChrome$delegate);
                $composer.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            $composer.endReplaceGroup();
            SingletonAsyncImageKt.m8454AsyncImagegl8XCv8(obj, null, SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, unit2, (PointerInputEventHandler) it$iv6), null, null, null, fit, 0.0f, null, 0, false, null, $composer, 1572912, 0, 4024);
            AnimatedVisibilityKt.AnimatedVisibility(invoke$lambda$15(showChrome$delegate), $this$invoke_u24lambda_u2419.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1978377387, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$2$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                    invoke(animatedVisibilityScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    ComposerKt.sourceInformation($composer2, "C242@10896L460:FullscreenImageViewer.kt#dpus3e");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1978377387, $changed2, -1, "com.openminis.app.ui.components.FullscreenImageViewer.<anonymous>.<anonymous>.<anonymous> (FullscreenImageViewer.kt:242)");
                    }
                    IconButtonKt.IconButton(function1, PaddingKt.m835padding3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.INSTANCE), Dp.m7946constructorimpl(8)), false, null, null, ComposableSingletons$FullscreenImageViewerKt.INSTANCE.m11072getLambda1$app_githubDebug(), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, 200064, 16);
            AnimatedVisibilityKt.AnimatedVisibility(invoke$lambda$15(showChrome$delegate), $this$invoke_u24lambda_u2419.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-35197890, true, new FullscreenImageViewerKt$FullscreenImageViewer$2$2$4(context, coroutineScope, obj), $composer, 54), $composer, 200064, 16);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DisposableEffectResult invoke$lambda$4$lambda$3(ViewGroup $dialogContainer, DisposableEffectScope DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            Window win = $dialogContainer != null ? FullscreenImageViewerKt.findDialogWindow($dialogContainer) : null;
            if (win != null) {
                Window w = win;
                w.addFlags(512);
                WindowCompat.setDecorFitsSystemWindows(w, false);
                w.setStatusBarColor(0);
                w.setNavigationBarColor(0);
                WindowInsetsControllerCompat ctrl = new WindowInsetsControllerCompat(w, w.getDecorView());
                ctrl.setAppearanceLightStatusBars(false);
                ctrl.setAppearanceLightNavigationBars(false);
                ctrl.hide(WindowInsetsCompat.Type.systemBars());
                ctrl.setSystemBarsBehavior(2);
            }
            return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$invoke$lambda$4$lambda$3$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$6(MutableFloatState $scale$delegate) {
            MutableFloatState $this$getValue$iv = $scale$delegate;
            return $this$getValue$iv.getFloatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$9(MutableFloatState $offsetX$delegate) {
            MutableFloatState $this$getValue$iv = $offsetX$delegate;
            return $this$getValue$iv.getFloatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$12(MutableFloatState $offsetY$delegate) {
            MutableFloatState $this$getValue$iv = $offsetY$delegate;
            return $this$getValue$iv.getFloatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$15(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$16(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }
    }

    public static final void ImageActionButton(final ImageVector icon, String label, final Function0<Unit> onClick, Composer $composer, final int $changed) {
        Composer $composer2;
        final String str;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer3 = $composer.startRestartGroup(2084399232);
        ComposerKt.sourceInformation($composer3, "C(ImageActionButton)349@15877L39,345@15721L672:FullscreenImageViewer.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onClick) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2084399232, $dirty2, -1, "com.openminis.app.ui.components.ImageActionButton (FullscreenImageViewer.kt:344)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier.Companion companion = Modifier.INSTANCE;
            $composer3.startReplaceGroup(-2143204170);
            ComposerKt.sourceInformation($composer3, "CC(remember):FullscreenImageViewer.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv = ClickableKt.m296clickableO2vRcR0(companion, (MutableInteractionSource) it$iv, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, onClick);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, centerHorizontally, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 119616645, "C354@16019L164,360@16192L38,361@16239L148:FullscreenImageViewer.kt#dpus3e");
            $composer2 = $composer3;
            IconKt.m2682Iconww6aTOc(icon, label, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, ($dirty2 & 14) | 3456 | ($dirty2 & 112), 0);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
            str = label;
            TextKt.m3225Text4IGK_g(label, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 200064, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            str = label;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FullscreenImageViewerKt.ImageActionButton$lambda$11(icon, str, onClick, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$loadBitmap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$loadBitmap$2", f = "FullscreenImageViewer.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
    static final class C18762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Object $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18762(Context context, Object obj, Continuation<? super C18762> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$model = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18762(this.$context, this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C18762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Drawable drawable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ImageLoader loader = ImageLoaders.create(this.$context);
                        ImageRequest req = new ImageRequest.Builder(this.$context).data(this.$model).size(Size.ORIGINAL).allowHardware(false).build();
                        this.label = 1;
                        Object objExecute = loader.execute(req, this);
                        if (objExecute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objExecute;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = (ImageResult) $result;
                    SuccessResult successResult = $result instanceof SuccessResult ? (SuccessResult) $result : null;
                    if (successResult == null || (drawable = successResult.getDrawable()) == null) {
                        return null;
                    }
                    return DrawableKt.toBitmap$default(drawable, 0, 0, null, 7, null);
                } catch (Exception e) {
                    $result = $result;
                    return null;
                }
            } catch (Exception e2) {
            }
        }
    }

    public static final Object loadBitmap(Context context, Object model, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C18762(context, model, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$copyBitmapToClipboard$1, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$copyBitmapToClipboard$1", f = "FullscreenImageViewer.kt", i = {}, l = {StatusLine.HTTP_MISDIRECTED_REQUEST, 434, 440}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Object $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Object obj, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$model = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0042 A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:17:0x003e, B:19:0x0042, B:24:0x0096, B:25:0x00a1), top: B:34:0x003e }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0093 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x0094  */
        /* JADX WARN: Code duplicated, block: B:24:0x0096 A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:17:0x003e, B:19:0x0042, B:24:0x0096, B:25:0x00a1), top: B:34:0x003e }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            File file;
            ClipData clip;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objWriteShareFile = FullscreenImageViewerKt.writeShareFile(this.$context, this.$model, "clipboard_img", this);
                        if (objWriteShareFile == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objWriteShareFile;
                        try {
                            file = (File) $result;
                            if (file != null) {
                                throw new IllegalStateException("decode failed".toString());
                            }
                            Uri uri = FileProvider.getUriForFile(this.$context, this.$context.getPackageName() + ".fileprovider", file);
                            this.$context.grantUriPermission(ProxyConfig.MATCH_ALL_SCHEMES, uri, 1);
                            clip = ClipData.newUri(this.$context.getContentResolver(), Verifier.IMAGE, uri);
                            this.label = 2;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new C02491(this.$context, clip, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        } catch (Exception e) {
                            e = e;
                            this.label = 3;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(this.$context, e, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        file = (File) $result;
                        if (file != null) {
                            throw new IllegalStateException("decode failed".toString());
                        }
                        Uri uri2 = FileProvider.getUriForFile(this.$context, this.$context.getPackageName() + ".fileprovider", file);
                        this.$context.grantUriPermission(ProxyConfig.MATCH_ALL_SCHEMES, uri2, 1);
                        clip = ClipData.newUri(this.$context.getContentResolver(), Verifier.IMAGE, uri2);
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new C02491(this.$context, clip, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 3:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e2) {
                e = e2;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$copyBitmapToClipboard$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FullscreenImageViewer.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$copyBitmapToClipboard$1$1", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ClipData $clip;
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02491(Context context, ClipData clipData, Continuation<? super C02491> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$clip = clipData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02491(this.$context, this.$clip, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object systemService = this.$context.getSystemService("clipboard");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                        ClipboardManager cm = (ClipboardManager) systemService;
                        cm.setPrimaryClip(this.$clip);
                        Toast.makeText(this.$context, this.$context.getString(R.string.image_copied_toast), 0).show();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$copyBitmapToClipboard$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: FullscreenImageViewer.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$copyBitmapToClipboard$1$2", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ Exception $e;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Context context, Exception exc, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$context, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Context context = this.$context;
                        Context context2 = this.$context;
                        int i = R.string.image_copy_failed_toast;
                        String message = this.$e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        Toast.makeText(context, context2.getString(i, message), 0).show();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public static final void copyBitmapToClipboard(Context context, CoroutineScope scope, Object model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(model, "model");
        BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getIO(), null, new AnonymousClass1(context, model, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006b A[Catch: Exception -> 0x00a3, TryCatch #1 {Exception -> 0x00a3, blocks: (B:14:0x0036, B:33:0x0085, B:22:0x0050, B:28:0x0067, B:30:0x006b, B:35:0x0088, B:25:0x0059), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: Exception -> 0x00a3, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a3, blocks: (B:14:0x0036, B:33:0x0085, B:22:0x0050, B:28:0x0067, B:30:0x006b, B:35:0x0088, B:25:0x0059), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object shareImage(Context context, Object model, Continuation<? super Unit> continuation) {
        C18811 c18811;
        Object objWriteShareFile;
        File file;
        CoroutineDispatcher io2;
        C18822 c18822;
        MainCoroutineDispatcher main;
        FullscreenImageViewerKt$shareImage$file$1$1 fullscreenImageViewerKt$shareImage$file$1$1;
        if (continuation instanceof C18811) {
            c18811 = (C18811) continuation;
            if ((c18811.label & Integer.MIN_VALUE) != 0) {
                c18811.label -= Integer.MIN_VALUE;
            } else {
                c18811 = new C18811(continuation);
            }
        } else {
            c18811 = new C18811(continuation);
        }
        Object $result = c18811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c18811.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c18811.L$0 = context;
                    c18811.label = 1;
                    objWriteShareFile = writeShareFile(context, model, "share_img", c18811);
                    if (objWriteShareFile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = (File) objWriteShareFile;
                    if (file == null) {
                        main = Dispatchers.getMain();
                        fullscreenImageViewerKt$shareImage$file$1$1 = new FullscreenImageViewerKt$shareImage$file$1$1(context, null);
                        c18811.L$0 = context;
                        c18811.label = 2;
                        if (BuildersKt.withContext(main, fullscreenImageViewerKt$shareImage$file$1$1, c18811) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    io2 = Dispatchers.getIO();
                    c18822 = new C18822(context, file, null);
                    c18811.L$0 = context;
                    c18811.label = 3;
                    if (BuildersKt.withContext(io2, c18822, c18811) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    context = (Context) c18811.L$0;
                    ResultKt.throwOnFailure($result);
                    objWriteShareFile = $result;
                    file = (File) objWriteShareFile;
                    if (file == null) {
                        main = Dispatchers.getMain();
                        fullscreenImageViewerKt$shareImage$file$1$1 = new FullscreenImageViewerKt$shareImage$file$1$1(context, null);
                        c18811.L$0 = context;
                        c18811.label = 2;
                        if (BuildersKt.withContext(main, fullscreenImageViewerKt$shareImage$file$1$1, c18811) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    io2 = Dispatchers.getIO();
                    c18822 = new C18822(context, file, null);
                    c18811.L$0 = context;
                    c18811.label = 3;
                    if (BuildersKt.withContext(io2, c18822, c18811) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    Context context2 = (Context) c18811.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        e = e;
                        context = context2;
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(context, e, null);
                        c18811.L$0 = null;
                        c18811.label = 4;
                        if (BuildersKt.withContext(main2, anonymousClass3, c18811) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                case 3:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$shareImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$shareImage$2", f = "FullscreenImageViewer.kt", i = {}, l = {479}, m = "invokeSuspend", n = {}, s = {})
    static final class C18822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ File $file;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18822(Context context, File file, Continuation<? super C18822> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18822(this.$context, this.$file, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18822) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws XmlPullParserException, IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Uri uri = FileProvider.getUriForFile(this.$context, this.$context.getPackageName() + ".fileprovider", this.$file);
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    String lowerCase = FilesKt.getExtension(this.$file).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String mime = singleton.getMimeTypeFromExtension(lowerCase);
                    if (mime == null) {
                        mime = "image/png";
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(mime);
                    intent.putExtra("android.intent.extra.STREAM", uri);
                    intent.addFlags(1);
                    intent.addFlags(268435456);
                    Intent $this$invokeSuspend_u24lambda_u241 = Intent.createChooser(intent, this.$context.getString(R.string.image_share_chooser_title));
                    $this$invokeSuspend_u24lambda_u241.addFlags(268435456);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$context, $this$invokeSuspend_u24lambda_u241, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$shareImage$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: FullscreenImageViewer.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$shareImage$2$1", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Intent $chooser;
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, Intent intent, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$chooser = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$context, this.$chooser, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$context.startActivity(this.$chooser);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$shareImage$3, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$shareImage$3", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Exception $e;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Context context, Exception exc, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$context, this.$e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Context context = this.$context;
                    Context context2 = this.$context;
                    int i = R.string.image_share_failed_toast;
                    String message = this.$e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    Toast.makeText(context, context2.getString(i, message), 0).show();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$loadOriginalImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/components/OriginalImage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$loadOriginalImage$2", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C18772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OriginalImage>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Object $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18772(Object obj, Context context, Continuation<? super C18772> continuation) {
            super(2, continuation);
            this.$model = obj;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18772(this.$model, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OriginalImage> continuation) {
            return ((C18772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte[] bytes;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        Object obj2 = this.$model;
                        if (obj2 instanceof File) {
                            Object obj3 = this.$model;
                            if (!((File) obj3).isFile()) {
                                obj3 = null;
                            }
                            File file = (File) obj3;
                            bytes = file != null ? FilesKt.readBytes(file) : null;
                        } else if (obj2 instanceof Uri) {
                            bytes = FullscreenImageViewerKt.readUri(this.$context, (Uri) this.$model);
                        } else if (!(obj2 instanceof String)) {
                            bytes = null;
                        } else if (StringsKt.startsWith$default((String) this.$model, "http://", false, 2, (Object) null) || StringsKt.startsWith$default((String) this.$model, "https://", false, 2, (Object) null)) {
                            NetworkUrlRequest.Response responseOpen = NetworkUrlRequest.INSTANCE.open("default", (String) this.$model, (24 & 4) != 0 ? ShareTarget.METHOD_GET : null, (24 & 8) != 0 ? MapsKt.emptyMap() : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : null, (24 & 64) != 0 ? null : null);
                            try {
                                NetworkUrlRequest.Response r = responseOpen;
                                InputStream it = r.body();
                                try {
                                    byte[] bytes2 = ByteStreamsKt.readBytes(it);
                                    CloseableKt.closeFinally(it, null);
                                    CloseableKt.closeFinally(responseOpen, null);
                                    bytes = bytes2;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(it, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(responseOpen, th3);
                                    throw th4;
                                }
                            }
                        } else if (StringsKt.startsWith$default((String) this.$model, "content://", false, 2, (Object) null) || StringsKt.startsWith$default((String) this.$model, "file://", false, 2, (Object) null)) {
                            Context context = this.$context;
                            Uri uri = Uri.parse((String) this.$model);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            bytes = FullscreenImageViewerKt.readUri(context, uri);
                        } else if (StringsKt.startsWith$default((String) this.$model, "/", false, 2, (Object) null)) {
                            File it2 = new File((String) this.$model);
                            if (!it2.isFile()) {
                                it2 = null;
                            }
                            bytes = it2 != null ? FilesKt.readBytes(it2) : null;
                        } else {
                            bytes = null;
                        }
                        if (bytes == null) {
                            return null;
                        }
                        BitmapFactory.Options opts = new BitmapFactory.Options();
                        opts.inJustDecodeBounds = true;
                        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, opts);
                        String mime = opts.outMimeType;
                        if (mime == null) {
                            return null;
                        }
                        String ext = MimeTypeMap.getSingleton().getExtensionFromMimeType(mime);
                        if (ext == null) {
                            ext = "png";
                        }
                        Log.i(FullscreenImageViewerKt.EXPORT_TAG, "original " + opts.outWidth + "x" + opts.outHeight + StringUtils.SPACE + mime + StringUtils.SPACE + bytes.length + " bytes");
                        return new OriginalImage(bytes, mime, ext);
                    } catch (Exception e) {
                        Log.w(FullscreenImageViewerKt.EXPORT_TAG, "original unreadable: " + e.getMessage());
                        return null;
                    } catch (OutOfMemoryError e2) {
                        Log.w(FullscreenImageViewerKt.EXPORT_TAG, "original too large to read into memory");
                        return null;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static final Object loadOriginalImage(Context context, Object model, Continuation<? super OriginalImage> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C18772(model, context, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] readUri(Context context, Uri uri) throws FileNotFoundException {
        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
            String it = uri.getPath();
            if (it == null) {
                return null;
            }
            File it2 = new File(it);
            if (!it2.isFile()) {
                it2 = null;
            }
            if (it2 != null) {
                return FilesKt.readBytes(it2);
            }
            return null;
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        InputStream it3 = inputStreamOpenInputStream;
        try {
            byte[] bytes = ByteStreamsKt.readBytes(it3);
            CloseableKt.closeFinally(it3, null);
            return bytes;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(it3, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x009e  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object writeShareFile(Context context, Object obj, String prefix, Continuation<? super File> continuation) {
        C18831 c18831;
        Context context2;
        Object model;
        Object objLoadOriginalImage;
        String prefix2;
        File shareDir;
        long stamp;
        OriginalImage original;
        Object model2;
        Object objWithContext;
        Bitmap bmp;
        Object objWithContext2;
        if (continuation instanceof C18831) {
            c18831 = (C18831) continuation;
            if ((c18831.label & Integer.MIN_VALUE) != 0) {
                c18831.label -= Integer.MIN_VALUE;
            } else {
                c18831 = new C18831(continuation);
            }
        } else {
            c18831 = new C18831(continuation);
        }
        Object $result = c18831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c18831.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                context2 = context;
                model = obj;
                File shareDir2 = new File(context2.getCacheDir(), "share");
                shareDir2.mkdirs();
                long stamp2 = System.currentTimeMillis();
                c18831.L$0 = context2;
                c18831.L$1 = model;
                c18831.L$2 = prefix;
                c18831.L$3 = shareDir2;
                c18831.J$0 = stamp2;
                c18831.label = 1;
                objLoadOriginalImage = loadOriginalImage(context2, model, c18831);
                if (objLoadOriginalImage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                prefix2 = prefix;
                shareDir = shareDir2;
                stamp = stamp2;
                original = (OriginalImage) objLoadOriginalImage;
                if (original != null) {
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    FullscreenImageViewerKt$writeShareFile$2$1 fullscreenImageViewerKt$writeShareFile$2$1 = new FullscreenImageViewerKt$writeShareFile$2$1(shareDir, prefix2, stamp, original, null);
                    c18831.L$0 = null;
                    c18831.L$1 = null;
                    c18831.L$2 = null;
                    c18831.L$3 = null;
                    c18831.label = 2;
                    objWithContext = BuildersKt.withContext(io2, fullscreenImageViewerKt$writeShareFile$2$1, c18831);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithContext;
                }
                c18831.L$0 = prefix2;
                c18831.L$1 = shareDir;
                c18831.L$2 = null;
                c18831.L$3 = null;
                c18831.J$0 = stamp;
                c18831.label = 3;
                model2 = loadBitmap(context2, model, c18831);
                if (model2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bmp = (Bitmap) model2;
                if (bmp == null) {
                    return null;
                }
                CoroutineDispatcher io3 = Dispatchers.getIO();
                C18843 c18843 = new C18843(shareDir, prefix2, stamp, bmp, null);
                c18831.L$0 = null;
                c18831.L$1 = null;
                c18831.label = 4;
                objWithContext2 = BuildersKt.withContext(io3, c18843, c18831);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 1:
                stamp = c18831.J$0;
                shareDir = (File) c18831.L$3;
                prefix2 = (String) c18831.L$2;
                model = c18831.L$1;
                context2 = (Context) c18831.L$0;
                ResultKt.throwOnFailure($result);
                objLoadOriginalImage = $result;
                original = (OriginalImage) objLoadOriginalImage;
                if (original != null) {
                    CoroutineDispatcher io4 = Dispatchers.getIO();
                    FullscreenImageViewerKt$writeShareFile$2$1 fullscreenImageViewerKt$writeShareFile$2$2 = new FullscreenImageViewerKt$writeShareFile$2$1(shareDir, prefix2, stamp, original, null);
                    c18831.L$0 = null;
                    c18831.L$1 = null;
                    c18831.L$2 = null;
                    c18831.L$3 = null;
                    c18831.label = 2;
                    objWithContext = BuildersKt.withContext(io4, fullscreenImageViewerKt$writeShareFile$2$2, c18831);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithContext;
                }
                c18831.L$0 = prefix2;
                c18831.L$1 = shareDir;
                c18831.L$2 = null;
                c18831.L$3 = null;
                c18831.J$0 = stamp;
                c18831.label = 3;
                model2 = loadBitmap(context2, model, c18831);
                if (model2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bmp = (Bitmap) model2;
                if (bmp == null) {
                    return null;
                }
                CoroutineDispatcher io5 = Dispatchers.getIO();
                C18843 c18844 = new C18843(shareDir, prefix2, stamp, bmp, null);
                c18831.L$0 = null;
                c18831.L$1 = null;
                c18831.label = 4;
                objWithContext2 = BuildersKt.withContext(io5, c18844, c18831);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                stamp = c18831.J$0;
                shareDir = (File) c18831.L$1;
                prefix2 = (String) c18831.L$0;
                ResultKt.throwOnFailure($result);
                model2 = $result;
                bmp = (Bitmap) model2;
                if (bmp == null) {
                    return null;
                }
                CoroutineDispatcher io6 = Dispatchers.getIO();
                C18843 c18845 = new C18843(shareDir, prefix2, stamp, bmp, null);
                c18831.L$0 = null;
                c18831.L$1 = null;
                c18831.label = 4;
                objWithContext2 = BuildersKt.withContext(io6, c18845, c18831);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext2;
            case 4:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$writeShareFile$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$writeShareFile$3", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C18843 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ Bitmap $bmp;
        final /* synthetic */ String $prefix;
        final /* synthetic */ File $shareDir;
        final /* synthetic */ long $stamp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18843(File file, String str, long j, Bitmap bitmap, Continuation<? super C18843> continuation) {
            super(2, continuation);
            this.$shareDir = file;
            this.$prefix = str;
            this.$stamp = j;
            this.$bmp = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18843(this.$shareDir, this.$prefix, this.$stamp, this.$bmp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((C18843) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    File f = new File(this.$shareDir, this.$prefix + "_" + this.$stamp + ".png");
                    Bitmap bitmap = this.$bmp;
                    FileOutputStream fileOutputStream = new FileOutputStream(f);
                    try {
                        FileOutputStream it = fileOutputStream;
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, it);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        return f;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object saveImageToGallery(Context context, Object model, Continuation<? super Boolean> continuation) {
        C18791 c18791;
        Object objLoadOriginalImage;
        OriginalImage original;
        Object model2;
        Object objSaveBytesToGallery;
        Bitmap bmp;
        Object objSaveToGallery;
        if (continuation instanceof C18791) {
            c18791 = (C18791) continuation;
            if ((c18791.label & Integer.MIN_VALUE) != 0) {
                c18791.label -= Integer.MIN_VALUE;
            } else {
                c18791 = new C18791(continuation);
            }
        } else {
            c18791 = new C18791(continuation);
        }
        Object $result = c18791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c18791.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c18791.L$0 = context;
                c18791.L$1 = model;
                c18791.label = 1;
                objLoadOriginalImage = loadOriginalImage(context, model, c18791);
                if (objLoadOriginalImage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                original = (OriginalImage) objLoadOriginalImage;
                if (original != null) {
                    c18791.L$0 = null;
                    c18791.L$1 = null;
                    c18791.label = 2;
                    objSaveBytesToGallery = saveBytesToGallery(context, original, c18791);
                    if (objSaveBytesToGallery == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objSaveBytesToGallery;
                }
                c18791.L$0 = context;
                c18791.L$1 = null;
                c18791.label = 3;
                model2 = loadBitmap(context, model, c18791);
                if (model2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bmp = (Bitmap) model2;
                if (bmp == null) {
                    return Boxing.boxBoolean(false);
                }
                Log.w(EXPORT_TAG, "original unavailable — saving full-size decode " + bmp.getWidth() + "x" + bmp.getHeight() + " as PNG");
                c18791.L$0 = null;
                c18791.label = 4;
                objSaveToGallery = saveToGallery(context, bmp, c18791);
                if (objSaveToGallery == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSaveToGallery;
            case 1:
                Object model3 = c18791.L$1;
                Context context2 = (Context) c18791.L$0;
                ResultKt.throwOnFailure($result);
                objLoadOriginalImage = $result;
                model = model3;
                context = context2;
                original = (OriginalImage) objLoadOriginalImage;
                if (original != null) {
                    c18791.L$0 = null;
                    c18791.L$1 = null;
                    c18791.label = 2;
                    objSaveBytesToGallery = saveBytesToGallery(context, original, c18791);
                    if (objSaveBytesToGallery == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objSaveBytesToGallery;
                }
                c18791.L$0 = context;
                c18791.L$1 = null;
                c18791.label = 3;
                model2 = loadBitmap(context, model, c18791);
                if (model2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bmp = (Bitmap) model2;
                if (bmp == null) {
                    return Boxing.boxBoolean(false);
                }
                Log.w(EXPORT_TAG, "original unavailable — saving full-size decode " + bmp.getWidth() + "x" + bmp.getHeight() + " as PNG");
                c18791.L$0 = null;
                c18791.label = 4;
                objSaveToGallery = saveToGallery(context, bmp, c18791);
                if (objSaveToGallery == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSaveToGallery;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                context = (Context) c18791.L$0;
                ResultKt.throwOnFailure($result);
                model2 = $result;
                bmp = (Bitmap) model2;
                if (bmp == null) {
                    return Boxing.boxBoolean(false);
                }
                Log.w(EXPORT_TAG, "original unavailable — saving full-size decode " + bmp.getWidth() + "x" + bmp.getHeight() + " as PNG");
                c18791.L$0 = null;
                c18791.label = 4;
                objSaveToGallery = saveToGallery(context, bmp, c18791);
                if (objSaveToGallery == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSaveToGallery;
            case 4:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$saveBytesToGallery$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$saveBytesToGallery$2", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C18782 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ OriginalImage $original;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18782(OriginalImage originalImage, Context context, Continuation<? super C18782> continuation) {
            super(2, continuation);
            this.$original = originalImage;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18782(this.$original, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C18782) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    boolean z = false;
                    try {
                        String filename = "minis_" + System.currentTimeMillis() + "." + this.$original.getExtension();
                        if (Build.VERSION.SDK_INT >= 29) {
                            ContentValues values = new ContentValues();
                            OriginalImage originalImage = this.$original;
                            values.put("_display_name", filename);
                            values.put("mime_type", originalImage.getMime());
                            values.put("relative_path", Environment.DIRECTORY_PICTURES + "/Omega");
                            values.put("is_pending", Boxing.boxInt(1));
                            Uri uri = this.$context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                            if (uri == null) {
                                return Boxing.boxBoolean(false);
                            }
                            OutputStream outputStreamOpenOutputStream = this.$context.getContentResolver().openOutputStream(uri);
                            if (outputStreamOpenOutputStream != null) {
                                OutputStream it = outputStreamOpenOutputStream;
                                try {
                                    it.write(this.$original.getBytes());
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(it, null);
                                    values.clear();
                                    values.put("is_pending", Boxing.boxInt(0));
                                    Boxing.boxInt(this.$context.getContentResolver().update(uri, values, null, null));
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(it, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                return Boxing.boxBoolean(false);
                            }
                        } else {
                            File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                            File it2 = new File(dir, OpenRouterAuth.KEY_LABEL);
                            it2.mkdirs();
                            FilesKt.writeBytes(new File(it2, filename), this.$original.getBytes());
                        }
                        Log.i(FullscreenImageViewerKt.EXPORT_TAG, "saved ORIGINAL " + this.$original.getMime() + StringUtils.SPACE + this.$original.getBytes().length + " bytes as " + filename);
                        z = true;
                    } catch (Exception e) {
                        Log.w(FullscreenImageViewerKt.EXPORT_TAG, "save original failed: " + e.getMessage());
                    }
                    return Boxing.boxBoolean(z);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object saveBytesToGallery(Context context, OriginalImage original, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C18782(original, context, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.FullscreenImageViewerKt$saveToGallery$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FullscreenImageViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$saveToGallery$2", f = "FullscreenImageViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C18802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18802(Context context, Bitmap bitmap, Continuation<? super C18802> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18802(this.$context, this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C18802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    boolean z = false;
                    try {
                        String filename = "minis_" + System.currentTimeMillis() + ".png";
                        if (Build.VERSION.SDK_INT >= 29) {
                            ContentValues $this$invokeSuspend_u24lambda_u240 = new ContentValues();
                            $this$invokeSuspend_u24lambda_u240.put("_display_name", filename);
                            $this$invokeSuspend_u24lambda_u240.put("mime_type", "image/png");
                            $this$invokeSuspend_u24lambda_u240.put("relative_path", Environment.DIRECTORY_PICTURES + "/Omega");
                            $this$invokeSuspend_u24lambda_u240.put("is_pending", Boxing.boxInt(1));
                            Uri uri = this.$context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, $this$invokeSuspend_u24lambda_u240);
                            if (uri == null) {
                                return Boxing.boxBoolean(false);
                            }
                            OutputStream stream = this.$context.getContentResolver().openOutputStream(uri);
                            if (stream != null) {
                                OutputStream it = stream;
                                try {
                                    Boxing.boxBoolean(this.$bitmap.compress(Bitmap.CompressFormat.PNG, 100, it));
                                    CloseableKt.closeFinally(it, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(it, th);
                                        throw th2;
                                    }
                                }
                            }
                            $this$invokeSuspend_u24lambda_u240.clear();
                            $this$invokeSuspend_u24lambda_u240.put("is_pending", Boxing.boxInt(0));
                            Boxing.boxInt(this.$context.getContentResolver().update(uri, $this$invokeSuspend_u24lambda_u240, null, null));
                        } else {
                            File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                            File it2 = new File(dir, OpenRouterAuth.KEY_LABEL);
                            it2.mkdirs();
                            File file = new File(it2, filename);
                            OutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                Boxing.boxBoolean(this.$bitmap.compress(Bitmap.CompressFormat.PNG, 100, (FileOutputStream) fileOutputStream));
                                CloseableKt.closeFinally(fileOutputStream, null);
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(fileOutputStream, th3);
                                    throw th4;
                                }
                            }
                        }
                        z = true;
                    } catch (Exception e) {
                    }
                    return Boxing.boxBoolean(z);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static final Object saveToGallery(Context context, Bitmap bitmap, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C18802(context, bitmap, null), continuation);
    }

    private static final Window findWindowViaDialog(View view) {
        View v = view;
        while (true) {
            View view2 = null;
            if (v == null) {
                return null;
            }
            Context ctx = v.getContext();
            if (ctx instanceof Activity) {
                return ((Activity) ctx).getWindow();
            }
            Object parent = v.getParent();
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            v = view2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window findDialogWindow(ViewGroup root) {
        ViewParent p = root.getParent();
        while (true) {
            ViewParent parent = null;
            if (p == null) {
                return null;
            }
            if (p instanceof View) {
                Context ctx = ((View) p).getContext();
                if (ctx instanceof Activity) {
                    return ((Activity) ctx).getWindow();
                }
            }
            View view = p instanceof View ? (View) p : null;
            if (view != null) {
                parent = view.getParent();
            }
            p = parent;
        }
    }
}
