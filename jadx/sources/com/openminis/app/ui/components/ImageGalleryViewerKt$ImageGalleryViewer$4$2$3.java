package com.openminis.app.ui.components;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ImageGalleryViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ImageGalleryViewerKt$ImageGalleryViewer$4$2$3 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ImageGalleryItem $currentItem;
    final /* synthetic */ CoroutineScope $scope;

    ImageGalleryViewerKt$ImageGalleryViewer$4$2$3(ImageGalleryItem imageGalleryItem, Context context, CoroutineScope coroutineScope) {
        this.$currentItem = imageGalleryItem;
        this.$context = context;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:26:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:27:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0283  */
    /* JADX WARN: Code duplicated, block: B:44:0x0286  */
    /* JADX WARN: Code duplicated, block: B:46:0x0347  */
    /* JADX WARN: Code duplicated, block: B:49:0x0353  */
    /* JADX WARN: Code duplicated, block: B:50:0x0359  */
    /* JADX WARN: Code duplicated, block: B:60:0x044c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0523  */
    /* JADX WARN: Code duplicated, block: B:66:0x052f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0535  */
    /* JADX WARN: Code duplicated, block: B:86:0x0645  */
    /* JADX WARN: Code duplicated, block: B:87:0x065e  */
    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String caption;
        boolean z;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean invalid$iv;
        Object value$iv;
        Object it$iv;
        boolean invalid$iv2;
        Object it$iv2;
        boolean invalid$iv3;
        int i;
        Object value$iv2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C237@10178L4733:ImageGalleryViewer.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-351620545, $changed, -1, "com.openminis.app.ui.components.ImageGalleryViewer.<anonymous>.<anonymous>.<anonymous> (ImageGalleryViewer.kt:237)");
        }
        Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.INSTANCE), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
        final ImageGalleryItem imageGalleryItem = this.$currentItem;
        final Context context = this.$context;
        final CoroutineScope coroutineScope = this.$scope;
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
        int $changed$iv$iv = (0 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor4;
            $composer.createNode(function0);
        } else {
            function0 = constructor4;
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            localMap$iv$iv = localMap$iv$iv2;
            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -611890537, "C242@10397L4496:ImageGalleryViewer.kt#dpus3e");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            int $changed$iv = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $changed$iv);
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor;
                $composer.createNode(function1);
            } else {
                function1 = constructor;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -709410231, "C271@11991L2880:ImageGalleryViewer.kt#dpus3e");
            $composer.startReplaceGroup(-992718526);
            ComposerKt.sourceInformation($composer, "250@10877L968");
            caption = imageGalleryItem.getCaption();
            if (caption != null || StringsKt.isBlank(caption)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(12), 7, null);
                long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(modifierM839paddingqDBjuR0$default, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor3;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i7 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 774712442, "C259@11413L402:ImageGalleryViewer.kt#dpus3e");
                TextKt.m3225Text4IGK_g(imageGalleryItem.getCaption(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 3120, 120786);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            }
            $composer.endReplaceGroup();
            RoundedCornerShape pillShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9281getSheetD9Ej5fM());
            Modifier modifierM259backgroundbw27NRU = BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(4282006076L), pillShape);
            float fM7946constructorimpl = Dp.m7946constructorimpl(1);
            long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            Modifier modifier$iv4 = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(modifierM259backgroundbw27NRU, fM7946constructorimpl, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), pillShape), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(12));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(32));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv4 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor2;
                $composer.createNode(function2);
            } else {
                function2 = constructor2;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i9 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 776027803, "C285@12810L42,286@12896L60,283@12684L303,288@13031L34,291@13214L43,292@13309L522,289@13094L768,304@13913L51,305@14013L48,308@14213L42,309@14299L515,306@14090L755:ImageGalleryViewer.kt#dpus3e");
            ImageVector contentCopy = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
            String strStringResource = StringResources_androidKt.stringResource(R.string.image_action_copy, $composer, 0);
            $composer.startReplaceGroup(1271963827);
            ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(imageGalleryItem);
            value$iv = $composer.rememberedValue();
            if (!invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1(context, coroutineScope, imageGalleryItem);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            FullscreenImageViewerKt.ImageActionButton(contentCopy, strStringResource, (Function0) value$iv, $composer, 0);
            $composer.startReplaceGroup(1271968121);
            ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            final MutableState sharing$delegate = (MutableState) it$iv;
            $composer.endReplaceGroup();
            ImageVector share = ShareKt.getShare(Icons.Outlined.INSTANCE);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.image_action_share, $composer, 0);
            $composer.startReplaceGroup(1271977505);
            ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(imageGalleryItem);
            it$iv2 = $composer.rememberedValue();
            if (!invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(coroutineScope, sharing$delegate, context, imageGalleryItem);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            $composer.endReplaceGroup();
            FullscreenImageViewerKt.ImageActionButton(share, strStringResource2, (Function0) it$iv2, $composer, 0);
            final String savedToAlbumMsg = StringResources_androidKt.stringResource(R.string.image_saved_to_album_toast, $composer, 0);
            final String saveFailedMsg = StringResources_androidKt.stringResource(R.string.image_save_failed_toast, $composer, 0);
            ImageVector download = DownloadKt.getDownload(Icons.Outlined.INSTANCE);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.image_action_save, $composer, 0);
            $composer.startReplaceGroup(1272009178);
            ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            invalid$iv3 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(imageGalleryItem) | $composer.changed(savedToAlbumMsg) | $composer.changed(saveFailedMsg);
            Object it$iv3 = $composer.rememberedValue();
            if (!invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                i = 0;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(coroutineScope, context, imageGalleryItem, savedToAlbumMsg, saveFailedMsg);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv3;
                i = 0;
            }
            r11.endReplaceGroup();
            FullscreenImageViewerKt.ImageActionButton(download, strStringResource3, (Function0) value$iv2, $composer, i);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            r76.endNode();
            ComposerKt.sourceInformationMarkerEnd(r76);
            ComposerKt.sourceInformationMarkerEnd(r76);
            ComposerKt.sourceInformationMarkerEnd(r76);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            r2.endNode();
            ComposerKt.sourceInformationMarkerEnd(r2);
            ComposerKt.sourceInformationMarkerEnd(r2);
            ComposerKt.sourceInformationMarkerEnd(r2);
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
        localMap$iv$iv = localMap$iv$iv2;
        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i10 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
        int i11 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -611890537, "C242@10397L4496:ImageGalleryViewer.kt#dpus3e");
        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Modifier modifier$iv5 = Modifier.INSTANCE;
        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
        int $changed$iv2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, $changed$iv2);
        int $changed$iv$iv5 = (384 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
        constructor = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function1 = constructor;
            $composer.createNode(function1);
        } else {
            function1 = constructor;
            $composer.useNode();
        }
        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
        }
        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
        int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
        int i13 = ((384 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -709410231, "C271@11991L2880:ImageGalleryViewer.kt#dpus3e");
        $composer.startReplaceGroup(-992718526);
        ComposerKt.sourceInformation($composer, "250@10877L968");
        caption = imageGalleryItem.getCaption();
        if (caption != null) {
            z = true;
        } else {
            z = true;
        }
        if (!z) {
            Modifier modifierM839paddingqDBjuR0$default2 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(12), 7, null);
            long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifier$iv6 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(modifierM839paddingqDBjuR0$default2, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv6 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor3;
                $composer.createNode(function3);
            } else {
                function3 = constructor3;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 774712442, "C259@11413L402:ImageGalleryViewer.kt#dpus3e");
            TextKt.m3225Text4IGK_g(imageGalleryItem.getCaption(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 3120, 120786);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
        }
        $composer.endReplaceGroup();
        RoundedCornerShape pillShape2 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9281getSheetD9Ej5fM());
        Modifier modifierM259backgroundbw27NRU2 = BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(4282006076L), pillShape2);
        float fM7946constructorimpl2 = Dp.m7946constructorimpl(1);
        long jM5240getWhite0d7_KjU2 = Color.INSTANCE.m5240getWhite0d7_KjU();
        Modifier modifier$iv7 = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(modifierM259backgroundbw27NRU2, fM7946constructorimpl2, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU2) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU2) : 0.0f), pillShape2), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(12));
        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(32));
        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
        int $changed$iv$iv7 = (432 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function2 = constructor2;
            $composer.createNode(function2);
        } else {
            function2 = constructor2;
            $composer.useNode();
        }
        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
        }
        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
        int i16 = ($changed$iv$iv$iv7 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
        int i17 = ((432 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 776027803, "C285@12810L42,286@12896L60,283@12684L303,288@13031L34,291@13214L43,292@13309L522,289@13094L768,304@13913L51,305@14013L48,308@14213L42,309@14299L515,306@14090L755:ImageGalleryViewer.kt#dpus3e");
        ImageVector contentCopy2 = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
        String strStringResource4 = StringResources_androidKt.stringResource(R.string.image_action_copy, $composer, 0);
        $composer.startReplaceGroup(1271963827);
        ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
        invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(imageGalleryItem);
        value$iv = $composer.rememberedValue();
        if (!invalid$iv) {
        }
        value$iv = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1(context, coroutineScope, imageGalleryItem);
            }
        };
        $composer.updateRememberedValue(value$iv);
        $composer.endReplaceGroup();
        FullscreenImageViewerKt.ImageActionButton(contentCopy2, strStringResource4, (Function0) value$iv, $composer, 0);
        $composer.startReplaceGroup(1271968121);
        ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
        it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            $composer.updateRememberedValue(value$iv5);
            it$iv = value$iv5;
        }
        final MutableState sharing$delegate2 = (MutableState) it$iv;
        $composer.endReplaceGroup();
        ImageVector share2 = ShareKt.getShare(Icons.Outlined.INSTANCE);
        String strStringResource5 = StringResources_androidKt.stringResource(R.string.image_action_share, $composer, 0);
        $composer.startReplaceGroup(1271977505);
        ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
        invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(imageGalleryItem);
        it$iv2 = $composer.rememberedValue();
        if (!invalid$iv2) {
        }
        Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(coroutineScope, sharing$delegate2, context, imageGalleryItem);
            }
        };
        $composer.updateRememberedValue(value$iv6);
        it$iv2 = value$iv6;
        $composer.endReplaceGroup();
        FullscreenImageViewerKt.ImageActionButton(share2, strStringResource5, (Function0) it$iv2, $composer, 0);
        final String savedToAlbumMsg2 = StringResources_androidKt.stringResource(R.string.image_saved_to_album_toast, $composer, 0);
        final String saveFailedMsg2 = StringResources_androidKt.stringResource(R.string.image_save_failed_toast, $composer, 0);
        ImageVector download2 = DownloadKt.getDownload(Icons.Outlined.INSTANCE);
        String strStringResource6 = StringResources_androidKt.stringResource(R.string.image_action_save, $composer, 0);
        $composer.startReplaceGroup(1272009178);
        ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
        invalid$iv3 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(imageGalleryItem) | $composer.changed(savedToAlbumMsg2) | $composer.changed(saveFailedMsg2);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv3) {
        }
        i = 0;
        value$iv2 = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(coroutineScope, context, imageGalleryItem, savedToAlbumMsg2, saveFailedMsg2);
            }
        };
        $composer.updateRememberedValue(value$iv2);
        r11.endReplaceGroup();
        FullscreenImageViewerKt.ImageActionButton(download2, strStringResource6, (Function0) value$iv2, $composer, i);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        r76.endNode();
        ComposerKt.sourceInformationMarkerEnd(r76);
        ComposerKt.sourceInformationMarkerEnd(r76);
        ComposerKt.sourceInformationMarkerEnd(r76);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        r2.endNode();
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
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
    public static final Unit invoke$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1(Context $context, CoroutineScope $scope, ImageGalleryItem $currentItem) {
        FullscreenImageViewerKt.copyBitmapToClipboard($context, $scope, $currentItem.getModel());
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$12$lambda$11$lambda$10$lambda$4(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$12$lambda$11$lambda$10$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(CoroutineScope $scope, MutableState $sharing$delegate, Context $context, ImageGalleryItem $currentItem) {
        if (invoke$lambda$12$lambda$11$lambda$10$lambda$4($sharing$delegate)) {
            return Unit.INSTANCE;
        }
        invoke$lambda$12$lambda$11$lambda$10$lambda$5($sharing$delegate, true);
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$2$1$1($context, $currentItem, $sharing$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(CoroutineScope $scope, Context $context, ImageGalleryItem $currentItem, String $savedToAlbumMsg, String $saveFailedMsg) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$3$1$1($context, $currentItem, $savedToAlbumMsg, $saveFailedMsg, null), 3, null);
        return Unit.INSTANCE;
    }
}
