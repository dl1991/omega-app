package com.openminis.app.ui.components;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ContentCopyKt;
import androidx.compose.material.icons.outlined.DownloadKt;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FullscreenImageViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FullscreenImageViewerKt$FullscreenImageViewer$2$2$4 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Object $model;
    final /* synthetic */ CoroutineScope $scope;

    FullscreenImageViewerKt$FullscreenImageViewer$2$2$4(Context context, CoroutineScope coroutineScope, Object obj) {
        this.$context = context;
        this.$scope = coroutineScope;
        this.$model = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C273@12380L3068:FullscreenImageViewer.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-35197890, $changed, -1, "com.openminis.app.ui.components.FullscreenImageViewer.<anonymous>.<anonymous>.<anonymous> (FullscreenImageViewer.kt:272)");
        }
        RoundedCornerShape pillShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9281getSheetD9Ej5fM());
        Modifier modifierM259backgroundbw27NRU = BackgroundKt.m259backgroundbw27NRU(PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.INSTANCE), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null), ColorKt.Color(4282006076L), pillShape);
        float fM7946constructorimpl = Dp.m7946constructorimpl(1);
        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
        Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(modifierM259backgroundbw27NRU, fM7946constructorimpl, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), pillShape), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(12));
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(32));
        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
        final Context context = this.$context;
        final CoroutineScope coroutineScope = this.$scope;
        final Object obj = this.$model;
        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
        int $changed$iv$iv = (432 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        int i2 = ((432 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 1671510386, "C290@13213L42,291@13291L338,288@13103L549,300@13844L34,303@14003L43,304@14090L430,301@13899L644,317@14614L51,318@14706L48,321@14882L42,322@14960L447,319@14775L655:FullscreenImageViewer.kt#dpus3e");
        ImageVector contentCopy = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
        String strStringResource = StringResources_androidKt.stringResource(R.string.image_action_copy, $composer, 0);
        $composer.startReplaceGroup(-777360276);
        ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(obj);
        Object value$iv = $composer.rememberedValue();
        if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FullscreenImageViewerKt$FullscreenImageViewer$2$2$4.invoke$lambda$9$lambda$1$lambda$0(context, coroutineScope, obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
        }
        $composer.endReplaceGroup();
        FullscreenImageViewerKt.ImageActionButton(contentCopy, strStringResource, (Function0) value$iv, $composer, 0);
        $composer.startReplaceGroup(-777342884);
        ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv = value$iv2;
        }
        final MutableState sharing$delegate = (MutableState) it$iv;
        $composer.endReplaceGroup();
        ImageVector share = ShareKt.getShare(Icons.Outlined.INSTANCE);
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.image_action_share, $composer, 0);
        $composer.startReplaceGroup(-777334616);
        ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(obj);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FullscreenImageViewerKt$FullscreenImageViewer$2$2$4.invoke$lambda$9$lambda$6$lambda$5(coroutineScope, sharing$delegate, context, obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv2 = value$iv3;
        }
        $composer.endReplaceGroup();
        FullscreenImageViewerKt.ImageActionButton(share, strStringResource2, (Function0) it$iv2, $composer, 0);
        final String savedToAlbumMsg = StringResources_androidKt.stringResource(R.string.image_saved_to_album_toast, $composer, 0);
        final String saveFailedMsg = StringResources_androidKt.stringResource(R.string.image_save_failed_toast, $composer, 0);
        ImageVector download = DownloadKt.getDownload(Icons.Outlined.INSTANCE);
        String strStringResource3 = StringResources_androidKt.stringResource(R.string.image_action_save, $composer, 0);
        $composer.startReplaceGroup(-777306759);
        ComposerKt.sourceInformation($composer, "CC(remember):FullscreenImageViewer.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(obj) | $composer.changed(savedToAlbumMsg) | $composer.changed(saveFailedMsg);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FullscreenImageViewerKt$FullscreenImageViewer$2$2$4.invoke$lambda$9$lambda$8$lambda$7(coroutineScope, context, obj, savedToAlbumMsg, saveFailedMsg);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv3 = value$iv4;
        }
        $composer.endReplaceGroup();
        FullscreenImageViewerKt.ImageActionButton(download, strStringResource3, (Function0) it$iv3, $composer, 0);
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
    public static final Unit invoke$lambda$9$lambda$1$lambda$0(Context $context, CoroutineScope $scope, Object $model) {
        FullscreenImageViewerKt.copyBitmapToClipboard($context, $scope, $model);
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$9$lambda$3(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$9$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$6$lambda$5(CoroutineScope $scope, MutableState $sharing$delegate, Context $context, Object $model) {
        if (invoke$lambda$9$lambda$3($sharing$delegate)) {
            return Unit.INSTANCE;
        }
        invoke$lambda$9$lambda$4($sharing$delegate, true);
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$2$1$1($context, $model, $sharing$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$7(CoroutineScope $scope, Context $context, Object $model, String $savedToAlbumMsg, String $saveFailedMsg) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$3$1$1($context, $model, $savedToAlbumMsg, $saveFailedMsg, null), 3, null);
        return Unit.INSTANCE;
    }
}
