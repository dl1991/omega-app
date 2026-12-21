package com.openminis.app.ui.markdown;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.webview.WebViewRenderProcess;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: KaTeXView.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002"}, d2 = {"TAG", "", "MAX_BITMAP_EDGE_PX", "", "MAX_BITMAP_PIXELS", "KATEX_WEBVIEW_RELEASED_TAG", "MathBlockView", "", "latex", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KaTeXRenderView", "displayMode", "", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "renderedBitmap", "Landroid/graphics/Bitmap;", "renderedCssWidth", "renderedCssHeight", "renderError"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KaTeXViewKt {
    private static final String KATEX_WEBVIEW_RELEASED_TAG = "katex-webview-released";
    private static final int MAX_BITMAP_EDGE_PX = 2048;
    private static final int MAX_BITMAP_PIXELS = 4000000;
    private static final String TAG = "KaTeXView";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KaTeXRenderView$lambda$24(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        KaTeXRenderView(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KaTeXRenderView$lambda$4(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        KaTeXRenderView(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MathBlockView$lambda$1(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MathBlockView(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MathBlockView(final String latex, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(latex, "latex");
        Composer $composer2 = $composer.startRestartGroup(-2110440979);
        ComposerKt.sourceInformation($composer2, "C(MathBlockView)134@5671L217:KaTeXView.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(latex) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2110440979, $dirty2, -1, "com.openminis.app.ui.markdown.MathBlockView (KaTeXView.kt:133)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1275871651, "C140@5832L50:KaTeXView.kt#vlnu6r");
            KaTeXRenderView(latex, true, null, $composer2, ($dirty2 & 14) | 48, 4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KaTeXViewKt.MathBlockView$lambda$1(latex, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void KaTeXRenderView(final String latex, final boolean displayMode, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Composer $composer2;
        boolean z;
        Modifier modifierM873height3ABfNKs;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(latex, "latex");
        Composer $composer3 = $composer.startRestartGroup(-737460057);
        ComposerKt.sourceInformation($composer3, "C(KaTeXRenderView)P(1)155@6272L7,156@6311L7,157@6336L10,162@6644L108,167@6796L61,183@7456L52,186@7671L40,187@7741L40,188@7805L52:KaTeXView.kt#vlnu6r");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(latex) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(displayMode) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-737460057, $dirty2, -1, "com.openminis.app.ui.markdown.KaTeXRenderView (KaTeXView.kt:154)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final boolean isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
            final float fontSize = 16.0f;
            $composer3.startReplaceGroup(-180868291);
            ComposerKt.sourceInformation($composer3, "CC(remember):KaTeXView.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32) | $composer3.changed(isDark);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = KaTeXRendererCache.INSTANCE.cacheKey(latex, displayMode, isDark);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final String cacheKey = (String) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-180863474);
            ComposerKt.sourceInformation($composer3, "CC(remember):KaTeXView.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(cacheKey);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (KaTeXRendererCache.CacheEntry) KaTeXRendererCache.INSTANCE.getCache().get(cacheKey);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            KaTeXRendererCache.CacheEntry cached = (KaTeXRendererCache.CacheEntry) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-180860863);
            ComposerKt.sourceInformation($composer3, "174@7174L196");
            if (cached != null) {
                int $this$dp$iv = cached.getCssWidth();
                float fM7946constructorimpl = Dp.m7946constructorimpl($this$dp$iv);
                int $this$dp$iv2 = cached.getCssHeight();
                final Modifier modifier5 = modifier4;
                ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(cached.getBitmap()), "Math: " + latex, SizeKt.m889sizeVpY3zN4(modifier4, fM7946constructorimpl, Dp.m7946constructorimpl($this$dp$iv2)), null, null, 0.0f, null, 0, $composer3, 0, 248);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return KaTeXViewKt.KaTeXRenderView$lambda$4(latex, displayMode, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier6 = modifier4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-180842363);
            ComposerKt.sourceInformation($composer3, "CC(remember):KaTeXView.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(cacheKey);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState renderedBitmap$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-180835495);
            ComposerKt.sourceInformation($composer3, "CC(remember):KaTeXView.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(cacheKey);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState renderedCssWidth$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-180833255);
            ComposerKt.sourceInformation($composer3, "CC(remember):KaTeXView.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changed(cacheKey);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableState renderedCssHeight$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-180831195);
            ComposerKt.sourceInformation($composer3, "CC(remember):KaTeXView.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changed(cacheKey);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv6 = mutableStateMutableStateOf$default;
            }
            final MutableState renderError$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            if (KaTeXRenderView$lambda$6(renderedBitmap$delegate) != null) {
                $composer3.startReplaceGroup(-1310709320);
                ComposerKt.sourceInformation($composer3, "191@7901L201");
                Bitmap bitmapKaTeXRenderView$lambda$6 = KaTeXRenderView$lambda$6(renderedBitmap$delegate);
                Intrinsics.checkNotNull(bitmapKaTeXRenderView$lambda$6);
                int $this$dp$iv3 = KaTeXRenderView$lambda$9(renderedCssWidth$delegate);
                float fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv3);
                int $this$dp$iv4 = KaTeXRenderView$lambda$12(renderedCssHeight$delegate);
                ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmapKaTeXRenderView$lambda$6), "Math: " + latex, SizeKt.m889sizeVpY3zN4(modifier6, fM7946constructorimpl2, Dp.m7946constructorimpl($this$dp$iv4)), null, null, 0.0f, null, 0, $composer3, 0, 248);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                modifier3 = modifier6;
            } else if (KaTeXRenderView$lambda$15(renderError$delegate) != null) {
                $composer3.startReplaceGroup(-1310461351);
                ComposerKt.sourceInformation($composer3, "201@8348L11,198@8198L215");
                TextKt.m3225Text4IGK_g(latex, modifier6, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (DefaultConstructorMarker) null), $composer3, ($dirty2 & 14) | (($dirty2 >> 3) & 112), 0, 65528);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                modifier3 = modifier6;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(-1309884999);
                ComposerKt.sourceInformation($composer2, "206@8474L332,220@8892L8524,364@17905L167,219@8857L9282");
                if (displayMode) {
                    z = true;
                    modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(44));
                } else {
                    z = true;
                    modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(SizeKt.m894widthInVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(20), 0.0f, 2, null), Dp.m7946constructorimpl(20));
                }
                modifier3 = modifier6;
                BoxKt.Box(modifier3.then(modifierM873height3ABfNKs), $composer2, 0);
                Modifier modifierM873height3ABfNKs2 = SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(0));
                $composer2.startReplaceGroup(-180787939);
                ComposerKt.sourceInformation($composer2, "CC(remember):KaTeXView.kt#9igjgp");
                boolean zChanged = (($dirty2 & 14) == 4 ? z : false) | $composer2.changed(renderError$delegate) | $composer2.changed(cacheKey) | $composer2.changed(renderedCssWidth$delegate) | $composer2.changed(renderedCssHeight$delegate) | $composer2.changed(renderedBitmap$delegate);
                if (($dirty2 & 112) != 32) {
                    z = false;
                }
                boolean invalid$iv7 = zChanged | z | $composer2.changed(isDark);
                Object value$iv6 = $composer2.rememberedValue();
                if (invalid$iv7 || value$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new Function1() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KaTeXViewKt.KaTeXRenderView$lambda$19$lambda$18(latex, renderError$delegate, cacheKey, renderedCssWidth$delegate, renderedCssHeight$delegate, renderedBitmap$delegate, displayMode, fontSize, isDark, (Context) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                }
                Function1 function1 = (Function1) value$iv6;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-180507880);
                ComposerKt.sourceInformation($composer2, "CC(remember):KaTeXView.kt#9igjgp");
                Object it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KaTeXViewKt.KaTeXRenderView$lambda$23$lambda$22((WebView) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv7 = value$iv7;
                }
                $composer2.endReplaceGroup();
                AndroidView_androidKt.AndroidView(function1, modifierM873height3ABfNKs2, null, (Function1) it$iv7, null, $composer2, 3120, 20);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KaTeXViewKt.KaTeXRenderView$lambda$24(latex, displayMode, modifier7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Bitmap KaTeXRenderView$lambda$6(MutableState<Bitmap> mutableState) {
        MutableState<Bitmap> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void KaTeXRenderView$lambda$10(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final int KaTeXRenderView$lambda$9(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    private static final int KaTeXRenderView$lambda$12(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void KaTeXRenderView$lambda$13(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final String KaTeXRenderView$lambda$15(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView KaTeXRenderView$lambda$19$lambda$18(final String $latex, MutableState $renderError$delegate, String $cacheKey, MutableState $renderedCssWidth$delegate, MutableState $renderedCssHeight$delegate, MutableState $renderedBitmap$delegate, final boolean $displayMode, final float $fontSize, final boolean $isDark, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final WebView $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417 = new WebView(ctx);
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.getSettings().setJavaScriptEnabled(true);
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.getSettings().setAllowFileAccess(true);
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.getSettings().setTextZoom(100);
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.setBackgroundColor(0);
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.addJavascriptInterface(new KaTeXViewKt$KaTeXRenderView$2$1$1$1($latex, ctx, $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417, $renderError$delegate, $cacheKey, $renderedCssWidth$delegate, $renderedCssHeight$delegate, $renderedBitmap$delegate), "AndroidBridge");
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.setWebViewClient(new WebViewClient() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$KaTeXRenderView$2$1$1$2
            @Override // android.webkit.WebViewClient
            public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
                if (handler != null) {
                    if (WebViewNetworkProxy.INSTANCE.answerAuth(handler, host, realm, view != null ? view.getUrl() : null)) {
                        return;
                    }
                }
                super.onReceivedHttpAuthRequest(view, handler, host, realm);
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    KaTeXViewKt$KaTeXRenderView$2$1$1$2 kaTeXViewKt$KaTeXRenderView$2$1$1$2 = this;
                    if (view != null) {
                        view.setTag("katex-webview-released");
                    }
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return WebViewRenderProcess.INSTANCE.handle("KaTeXView", detail);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                String escapedLatex = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default($latex, "\\", "\\\\", false, 4, (Object) null), "'", "\\'", false, 4, (Object) null), StringUtils.LF, "\\n", false, 4, (Object) null), StringUtils.CR, "", false, 4, (Object) null);
                $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.evaluateJavascript("renderMath('" + escapedLatex + "', " + $displayMode + ReadableCore.listSeparatorKey + $fontSize + ReadableCore.listSeparatorKey + $isDark + ")", null);
            }
        });
        $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417.loadUrl("file:///android_asset/katex/katex-render.html");
        return $this$KaTeXRenderView_u24lambda_u2419_u24lambda_u2418_u24lambda_u2417;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KaTeXRenderView$lambda$23$lambda$22(WebView wv) {
        Intrinsics.checkNotNullParameter(wv, "wv");
        wv.setTag(KATEX_WEBVIEW_RELEASED_TAG);
        try {
            Result.Companion companion = Result.INSTANCE;
            wv.stopLoading();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            wv.destroy();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }
}
