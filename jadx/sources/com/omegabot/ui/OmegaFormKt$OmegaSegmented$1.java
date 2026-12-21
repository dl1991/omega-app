package com.omegabot.ui;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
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
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OmegaForm.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaFormKt$OmegaSegmented$1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ List<Integer> $badges;
    final /* synthetic */ List<OmegaGlyphDef> $glyphs;
    final /* synthetic */ Function1<Integer, Unit> $onSelect;
    final /* synthetic */ List<String> $options;
    final /* synthetic */ long $pill;
    final /* synthetic */ boolean $reduce;
    final /* synthetic */ OmegaSkin $s;
    final /* synthetic */ int $selected;

    /* JADX WARN: Multi-variable type inference failed */
    OmegaFormKt$OmegaSegmented$1(List<String> list, int i, boolean z, long j, OmegaSkin omegaSkin, Function1<? super Integer, Unit> function1, List<OmegaGlyphDef> list2, List<Integer> list3) {
        this.$options = list;
        this.$selected = i;
        this.$reduce = z;
        this.$pill = j;
        this.$s = omegaSkin;
        this.$onSelect = function1;
        this.$glyphs = list2;
        this.$badges = list3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Integer num;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation($composer, "C151@7147L161,152@7317L122,153@7448L1180:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(541485210, $dirty2, -1, "com.omegabot.ui.OmegaSegmented.<anonymous> (OmegaForm.kt:149)");
        }
        int n = RangesKt.coerceAtLeast(this.$options.size(), 1);
        float arg0$iv = Dp.constructor-impl($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() / n);
        int other$iv = RangesKt.coerceIn(this.$selected, 0, n - 1);
        State x$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(other$iv * arg0$iv), (FiniteAnimationSpec) (this.$reduce ? AnimationSpecKt.tween$default(0, 0, (Easing) null, 6, (Object) null) : AnimationSpecKt.spring$default(0.8f, 400.0f, (Object) null, 4, (Object) null)), "segX", (Function1) null, $composer, 384, 8);
        Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(OffsetKt.offset-VpY3zN4$default(Modifier.Companion, invoke$lambda$0(x$delegate), 0.0f, 2, (Object) null), arg0$iv), 0.0f, 1, (Object) null);
        float arg0$iv2 = OmegaRadius.INSTANCE.m268getSmallD9Ej5fM();
        float other$iv2 = Dp.constructor-impl(4);
        BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifierFillMaxHeight$default, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(arg0$iv2 - other$iv2))), this.$pill, (Shape) null, 2, (Object) null), $composer, 0);
        Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
        Iterable iterable = this.$options;
        int i = this.$selected;
        OmegaSkin omegaSkin = this.$s;
        final Function1<Integer, Unit> function1 = this.$onSelect;
        List<OmegaGlyphDef> list = this.$glyphs;
        List<Integer> list2 = this.$badges;
        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
        int $changed$iv$iv = (6 << 3) & 112;
        String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            factory$iv$iv$iv = factory$iv$iv$iv3;
            $composer.createNode(factory$iv$iv$iv);
        } else {
            factory$iv$iv$iv = factory$iv$iv$iv3;
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
        }
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
        int i2 = ($changed$iv$iv$iv >> 6) & 14;
        String str3 = "C101@5233L9:Row.kt#2w3rfo";
        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        int i3 = ((6 >> 6) & 112) | 6;
        RowScope $this$invoke_u24lambda_u247 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer, 1028355533, "C:OmegaForm.kt#ekthvz");
        $composer.startReplaceGroup(-1075205650);
        ComposerKt.sourceInformation($composer, "*156@7594L77,158@7810L15,157@7688L916");
        Iterable $this$forEachIndexed$iv = iterable;
        int $i$f$forEachIndexed = 0;
        final int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String label = (String) item$iv;
            boolean sel = index$iv == i;
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
            int i4 = i;
            int $changed$iv$iv$iv2 = $changed$iv$iv$iv;
            State col$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(sel ? omegaSkin.m389getInk0d7_KjU() : omegaSkin.m390getInk20d7_KjU(), AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), "segC" + index$iv, (Function1) null, $composer, 48, 8);
            Modifier materialized$iv$iv2 = materialized$iv$iv;
            Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$invoke_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            float arg0$iv3 = OmegaRadius.INSTANCE.m268getSmallD9Ej5fM();
            float other$iv3 = Dp.constructor-impl(4);
            Modifier modifierClip = ClipKt.clip(modifierFillMaxHeight$default2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(arg0$iv3 - other$iv3)));
            $composer.startReplaceGroup(480577948);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaForm.kt#9igjgp");
            boolean invalid$iv = $composer.changed(function1) | $composer.changed(index$iv);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaFormKt$OmegaSegmented$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return OmegaFormKt$OmegaSegmented$1.invoke$lambda$7$lambda$6$lambda$3$lambda$2(function1, index$iv);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv2 = OmegaMotionKt.pressable$default(modifierClip, false, false, (Function0) it$iv, 3, null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Function1<Integer, Unit> function2 = function1;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv2 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            String str4 = str;
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            String str5 = str2;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str3);
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i6 = ((432 >> 6) & 112) | 6;
            String str6 = str3;
            ComposerKt.sourceInformationMarkerStart($composer, -632219176, "C162@8106L133:OmegaForm.kt#ekthvz");
            OmegaGlyphDef it = list != null ? (OmegaGlyphDef) CollectionsKt.getOrNull(list, index$iv) : null;
            $composer.startReplaceGroup(-2098603968);
            ComposerKt.sourceInformation($composer, "*161@8007L46,161@8055L28");
            if (it != null) {
                OmegaIconsKt.m173OmegaGlyphvibLBgY(it, null, null, Dp.constructor-impl(16), invoke$lambda$7$lambda$6$lambda$1(col$delegate), false, 0L, null, false, $composer, 3120, 484);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            TextStyle body = OmegaType.INSTANCE.getBody();
            FontWeight.Companion companion = FontWeight.Companion;
            TextKt.Text--4IGK_g(label, (Modifier) null, invoke$lambda$7$lambda$6$lambda$1(col$delegate), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(body, 0L, 0L, sel ? companion.getSemiBold() : companion.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 0, 3072, 57338);
            int b = (list2 == null || (num = (Integer) CollectionsKt.getOrNull(list2, index$iv)) == null) ? 0 : num.intValue();
            $composer.startReplaceGroup(-2098593764);
            ComposerKt.sourceInformation($composer, "165@8351L28,166@8404L160");
            if (b > 0) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                TextKt.Text--4IGK_g(String.valueOf(b), PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), omegaSkin.m387getGlass0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(6), 0.0f, 2, (Object) null), omegaSkin.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65528);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            list2 = list2;
            materialized$iv$iv = materialized$iv$iv2;
            function1 = function2;
            index$iv = index$iv2;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            $i$f$forEachIndexed = $i$f$forEachIndexed2;
            i = i4;
            $changed$iv$iv$iv = $changed$iv$iv$iv2;
            str = str4;
            str2 = str5;
            str3 = str6;
        }
        $composer.endReplaceGroup();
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

    private static final float invoke$lambda$0(State<Dp> state) {
        Object thisObj$iv = state.getValue();
        return ((Dp) thisObj$iv).unbox-impl();
    }

    private static final long invoke$lambda$7$lambda$6$lambda$1(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(Function1 $onSelect, int $i) {
        $onSelect.invoke(Integer.valueOf($i));
        return Unit.INSTANCE;
    }
}
