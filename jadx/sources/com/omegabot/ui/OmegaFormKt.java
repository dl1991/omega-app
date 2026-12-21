package com.omegabot.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaForm.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u001a5\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a¥\u0001\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2 \b\u0002\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\b\b2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010%H\u0007¢\u0006\u0004\b&\u0010'\u001a=\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u001a2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010%H\u0007¢\u0006\u0002\u0010,\u001as\u0010-\u001a\u00020\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0/2\u0006\u00100\u001a\u0002012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u00103\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010/2\b\b\u0002\u00104\u001a\u00020\f2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010/H\u0007¢\u0006\u0004\b6\u00107\u001a=\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020 2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020 H\u0007¢\u0006\u0002\u0010<\u001ay\u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001a2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010B\u001a\u00020 2\b\b\u0002\u0010C\u001a\u0002012\b\b\u0002\u0010D\u001a\u0002012\b\b\u0002\u0010E\u001a\u00020F2\b\b\u0002\u0010G\u001a\u00020HH\u0007¢\u0006\u0002\u0010I\u001aW\u0010J\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u001a2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010K\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010;\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010%H\u0007¢\u0006\u0002\u0010L\u001aw\u0010M\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u001a2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010%2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010%H\u0007¢\u0006\u0002\u0010S\u001aa\u0010T\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00010%2\u001e\b\u0002\u0010V\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\b\b2\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010W¨\u0006X²\u0006\n\u0010Y\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010Z\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"OmegaCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "OmegaDivider", "start", "Landroidx/compose/ui/unit/Dp;", "OmegaDivider-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)V", "OmegaIconTile", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "tint", "Landroidx/compose/ui/graphics/Color;", "size", "iconSize", "OmegaIconTile-zpKGrMw", "(Lcom/omegabot/ui/OmegaGlyphDef;JLandroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/Composer;II)V", "OmegaListRow", "title", "", "sub", "glyphTint", "trailing", "trailingColor", "chevron", "", "danger", "end", "Landroidx/compose/foundation/layout/RowScope;", "onClick", "Lkotlin/Function0;", "OmegaListRow-SW7xjeo", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;Landroidx/compose/ui/graphics/Color;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;ZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "OmegaSectionTitle", "text", "action", "onAction", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaSegmented", "options", "", "selected", "", "onSelect", "glyphs", "height", "badges", "OmegaSegmented-PfoAEA0", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/util/List;FLjava/util/List;Landroidx/compose/runtime/Composer;II)V", "OmegaSwitch", "checked", "onCheckedChange", "enabled", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "OmegaFilledField", "label", "value", "onValueChange", "placeholder", "singleLine", "minLines", "maxLines", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZIILandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/runtime/Composer;II)V", "OmegaPillButton", "primary", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/omegabot/ui/OmegaGlyphDef;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaRichEmpty", "body", "onPrimary", "secondary", "secondaryGlyph", "onSecondary", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaPageScaffold", "onBack", "actions", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "x", "col"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaFormKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaCard$lambda$0(Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        OmegaCard(modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDivider_kHDZbjc$lambda$1(float f, int i, int i2, Composer composer, int i3) {
        m160OmegaDividerkHDZbjc(f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaFilledField$lambda$16(String str, String str2, Function1 function1, Modifier modifier, String str3, boolean z, int i, int i2, TextStyle textStyle, KeyboardOptions keyboardOptions, int i3, int i4, Composer composer, int i5) {
        OmegaFilledField(str, str2, function1, modifier, str3, z, i, i2, textStyle, keyboardOptions, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaIconTile_zpKGrMw$lambda$3(OmegaGlyphDef omegaGlyphDef, long j, Modifier modifier, float f, float f2, int i, int i2, Composer composer, int i3) {
        m161OmegaIconTilezpKGrMw(omegaGlyphDef, j, modifier, f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaIconTile_zpKGrMw$lambda$5(OmegaGlyphDef omegaGlyphDef, long j, Modifier modifier, float f, float f2, int i, int i2, Composer composer, int i3) {
        m161OmegaIconTilezpKGrMw(omegaGlyphDef, j, modifier, f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaListRow_SW7xjeo$lambda$8(String str, Modifier modifier, String str2, OmegaGlyphDef omegaGlyphDef, Color color, String str3, Color color2, boolean z, boolean z2, Function3 function3, Function0 function0, int i, int i2, int i3, Composer composer, int i4) {
        m162OmegaListRowSW7xjeo(str, modifier, str2, omegaGlyphDef, color, str3, color2, z, z2, function3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPageScaffold$lambda$24(String str, Function0 function0, Function3 function3, Function3 function4, int i, int i2, Composer composer, int i3) {
        OmegaPageScaffold(str, function0, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPillButton$lambda$20(String str, Modifier modifier, OmegaGlyphDef omegaGlyphDef, boolean z, boolean z2, boolean z3, Function0 function0, int i, int i2, Composer composer, int i3) {
        OmegaPillButton(str, modifier, omegaGlyphDef, z, z2, z3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaRichEmpty$lambda$21(OmegaGlyphDef omegaGlyphDef, String str, String str2, Modifier modifier, String str3, Function0 function0, String str4, OmegaGlyphDef omegaGlyphDef2, Function0 function1, int i, int i2, Composer composer, int i3) {
        OmegaRichEmpty(omegaGlyphDef, str, str2, modifier, str3, function0, str4, omegaGlyphDef2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSectionTitle$lambda$10(String str, Modifier modifier, String str2, Function0 function0, int i, int i2, Composer composer, int i3) {
        OmegaSectionTitle(str, modifier, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSegmented_PfoAEA0$lambda$11(List list, int i, Function1 function1, Modifier modifier, List list2, float f, List list3, int i2, int i3, Composer composer, int i4) {
        m163OmegaSegmentedPfoAEA0(list, i, function1, modifier, list2, f, list3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSwitch$lambda$14(boolean z, Function1 function1, Modifier modifier, boolean z2, int i, int i2, Composer composer, int i3) {
        OmegaSwitch(z, function1, modifier, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void OmegaCard(Modifier modifier, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(-262077468);
        ComposerKt.sourceInformation($composer2, "C(OmegaCard)P(1)57@2619L7,59@2684L192:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-262077468, $dirty, -1, "com.omegabot.ui.OmegaCard (OmegaForm.kt:56)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.m264getCardD9Ej5fM());
            Modifier modifier$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier3, shape), s.getDark() ? s.m394getSurface0d7_KjU() : Color.Companion.getWhite-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.8d), Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), s.getDark() ? 0.9f : 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape);
            int $changed$iv = ($dirty << 6) & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier modifier4 = modifier3;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaCard$lambda$0(modifier2, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: OmegaDivider-kHDZbjc, reason: not valid java name */
    public static final void m160OmegaDividerkHDZbjc(float start, Composer $composer, final int $changed, final int i) {
        float f;
        final float start2;
        Composer $composer2 = $composer.startRestartGroup(-2083507182);
        ComposerKt.sourceInformation($composer2, "C(OmegaDivider)P(0:c#ui.unit.Dp)68@3008L7,69@3020L104:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            f = start;
        } else if (($changed & 6) == 0) {
            f = start;
            $dirty |= $composer2.changed(f) ? 4 : 2;
        } else {
            f = start;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            start2 = f;
        } else {
            start2 = i2 != 0 ? Dp.constructor-impl(0) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2083507182, $dirty, -1, "com.omegabot.ui.OmegaDivider (OmegaForm.kt:67)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, start2, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl((float) 0.6d)), Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaDivider_kHDZbjc$lambda$1(start2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x045c  */
    /* JADX INFO: renamed from: OmegaIconTile-zpKGrMw, reason: not valid java name */
    public static final void m161OmegaIconTilezpKGrMw(final OmegaGlyphDef glyph, final long tint, Modifier modifier, float size, float iconSize, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        float f2;
        float iconSize2;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        float size2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Composer $composer3 = $composer.startRestartGroup(-606298592);
        ComposerKt.sourceInformation($composer3, "C(OmegaIconTile)P(!1,4:c#ui.graphics.Color,2,3:c#ui.unit.Dp,1:c#ui.unit.Dp)82@3733L206:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(glyph) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(tint) ? 32 : 16;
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
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            f = size;
        } else if (($changed & 3072) == 0) {
            f = size;
            $dirty |= $composer3.changed(f) ? 2048 : 1024;
        } else {
            f = size;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
            f2 = iconSize;
        } else if (($changed & 24576) == 0) {
            f2 = iconSize;
            $dirty |= $composer3.changed(f2) ? 16384 : 8192;
        } else {
            f2 = iconSize;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            size2 = f;
            iconSize2 = f2;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            float size3 = i3 != 0 ? Dp.constructor-impl(44) : f;
            iconSize2 = i4 != 0 ? Dp.constructor-impl(22) : f2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606298592, $dirty2, -1, "com.omegabot.ui.OmegaIconTile (OmegaForm.kt:74)");
            }
            $composer3.startReplaceGroup(-1159234954);
            ComposerKt.sourceInformation($composer3, "77@3521L186");
            if (OmegaIconState.INSTANCE.getStyle() == OmegaIconStyle.CLASSIC) {
                Modifier modifier5 = SizeKt.size-3ABfNKs(modifier4, size3);
                float other$iv = Dp.constructor-impl(size3 * 0.28f);
                final float size4 = size3;
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier5, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(other$iv)), tint, (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1288387631, "C78@3653L44:OmegaForm.kt#ekthvz");
                OmegaIconsKt.m174OmegaTileGlyphJKjFIXU(glyph, iconSize2, Color.Companion.getWhite-0d7_KjU(), $composer3, ($dirty2 & 14) | 384 | (($dirty2 >> 9) & 112));
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier6 = modifier4;
                    final float f3 = iconSize2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return OmegaFormKt.OmegaIconTile_zpKGrMw$lambda$3(glyph, tint, modifier6, size4, f3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            float size5 = size3;
            $composer3.endReplaceGroup();
            Modifier modifier7 = SizeKt.size-3ABfNKs(modifier4, size5);
            float other$iv2 = Dp.constructor-impl(size5 * 0.3f);
            modifier3 = modifier4;
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier7, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(other$iv2)), Color.copy-wmQWz5c$default(tint, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i8 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1288613094, "C83@3880L53:OmegaForm.kt#ekthvz");
                size2 = size5;
                $composer2 = $composer3;
                OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph, null, null, iconSize2, tint, false, 0L, null, false, $composer3, ($dirty2 & 14) | 48 | (($dirty2 >> 3) & 7168) | (($dirty2 << 9) & 57344), 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1288613094, "C83@3880L53:OmegaForm.kt#ekthvz");
            size2 = size5;
            $composer2 = $composer3;
            OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph, null, null, iconSize2, tint, false, 0L, null, false, $composer3, ($dirty2 & 14) | 48 | (($dirty2 >> 3) & 7168) | (($dirty2 << 9) & 57344), 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier8 = modifier3;
            final float f4 = size2;
            final float f5 = iconSize2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaIconTile_zpKGrMw$lambda$5(glyph, tint, modifier8, f4, f5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0365 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0367  */
    /* JADX WARN: Code duplicated, block: B:185:0x036c  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:190:0x043f  */
    /* JADX WARN: Code duplicated, block: B:193:0x044b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0451  */
    /* JADX WARN: Code duplicated, block: B:197:0x0482  */
    /* JADX WARN: Code duplicated, block: B:200:0x0495  */
    /* JADX WARN: Code duplicated, block: B:201:0x0498  */
    /* JADX WARN: Code duplicated, block: B:205:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:206:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:209:0x0565  */
    /* JADX WARN: Code duplicated, block: B:212:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:214:0x061c  */
    /* JADX WARN: Code duplicated, block: B:215:0x0621  */
    /* JADX WARN: Code duplicated, block: B:217:0x0654  */
    /* JADX WARN: Code duplicated, block: B:220:0x0667  */
    /* JADX WARN: Code duplicated, block: B:221:0x068b  */
    /* JADX WARN: Code duplicated, block: B:224:0x069d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x06fa  */
    /* JADX INFO: renamed from: OmegaListRow-SW7xjeo, reason: not valid java name */
    public static final void m162OmegaListRowSW7xjeo(final String title, Modifier modifier, String sub, OmegaGlyphDef glyph, Color glyphTint, String trailing, Color trailingColor, boolean chevron, boolean danger, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Function0<Unit> function0, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        String str;
        OmegaGlyphDef omegaGlyphDef;
        String sub2;
        OmegaGlyphDef glyph2;
        Color glyphTint2;
        String trailing2;
        Color trailingColor2;
        boolean chevron2;
        boolean danger2;
        Function0<Unit> function1;
        Modifier modifier3;
        int $changed2;
        RowScope $this$OmegaListRow_SW7xjeo_u24lambda_u247;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Alignment.Vertical verticalAlignment$iv;
        long jM389getInk0d7_KjU;
        int $dirty;
        Composer $composer2;
        Modifier modifier4;
        int i2;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5;
        long jM390getInk20d7_KjU;
        long jM382getAccent0d7_KjU;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer3 = $composer.startRestartGroup(-2053959753);
        ComposerKt.sourceInformation($composer3, "C(OmegaListRow)P(8,5,7,3,4:c#ui.graphics.Color,9,10:c#ui.graphics.Color)102@4430L7,103@4442L1074:OmegaForm.kt#ekthvz");
        int $dirty2 = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(title) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty2 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty2 |= 384;
            str = sub;
        } else if (($changed & 384) == 0) {
            str = sub;
            $dirty2 |= $composer3.changed(str) ? 256 : 128;
        } else {
            str = sub;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty2 |= 3072;
            omegaGlyphDef = glyph;
        } else if (($changed & 3072) == 0) {
            omegaGlyphDef = glyph;
            $dirty2 |= $composer3.changed(omegaGlyphDef) ? 2048 : 1024;
        } else {
            omegaGlyphDef = glyph;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changed(glyphTint) ? 16384 : 8192;
        }
        int i7 = i & 32;
        if (i7 != 0) {
            $dirty2 |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty2 |= $composer3.changed(trailing) ? 131072 : 65536;
        }
        int i8 = i & 64;
        if (i8 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changed(trailingColor) ? 1048576 : 524288;
        }
        int i9 = i & 128;
        if (i9 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(chevron) ? 8388608 : 4194304;
        }
        int i10 = i & 256;
        if (i10 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(danger) ? 67108864 : 33554432;
        }
        int i11 = i & 512;
        if (i11 != 0) {
            $dirty2 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty2 |= $composer3.changedInstance(function3) ? 536870912 : 268435456;
        }
        int i12 = i & 1024;
        if (i12 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        if (($dirty2 & 306783379) == 306783378 && ($dirty1 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            glyphTint2 = glyphTint;
            trailing2 = trailing;
            trailingColor2 = trailingColor;
            chevron2 = chevron;
            danger2 = danger;
            function5 = function3;
            function1 = function0;
            modifier4 = modifier2;
            sub2 = str;
            $composer2 = $composer3;
            glyph2 = omegaGlyphDef;
        } else {
            Modifier modifier5 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            sub2 = i4 != 0 ? null : str;
            glyph2 = i5 != 0 ? null : omegaGlyphDef;
            glyphTint2 = i6 != 0 ? null : glyphTint;
            trailing2 = i7 != 0 ? null : trailing;
            trailingColor2 = i8 != 0 ? null : trailingColor;
            chevron2 = i9 != 0 ? true : chevron;
            danger2 = i10 != 0 ? false : danger;
            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function6 = i11 != 0 ? null : function3;
            function1 = i12 != 0 ? null : function0;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2053959753, $dirty2, $dirty1, "com.omegabot.ui.OmegaListRow (OmegaForm.kt:101)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, (Object) null);
            Modifier modifierPressable$default = Modifier.Companion;
            if (function1 != null) {
                modifierPressable$default = OmegaMotionKt.pressable$default(modifierPressable$default, false, false, function1, 3, null);
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifierFillMaxWidth$default.then(modifierPressable$default), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                modifier3 = modifier5;
            } else {
                modifier3 = modifier5;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i13 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                $changed2 = ((384 >> 6) & 112) | 6;
                $this$OmegaListRow_SW7xjeo_u24lambda_u247 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 232358934, "C109@4796L302:OmegaForm.kt#ekthvz");
                $composer3.startReplaceGroup(-408147270);
                ComposerKt.sourceInformation($composer3, "108@4711L43,108@4756L29");
                if (glyph2 == null) {
                    if (glyphTint2 != null) {
                        jM382getAccent0d7_KjU = glyphTint2.unbox-impl();
                    } else {
                        jM382getAccent0d7_KjU = s.m382getAccent0d7_KjU();
                    }
                    m161OmegaIconTilezpKGrMw(glyph2, jM382getAccent0d7_KjU, null, 0.0f, 0.0f, $composer3, ($dirty2 >> 9) & 14, 28);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv2 = RowScope.weight$default($this$OmegaListRow_SW7xjeo_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                function4 = function6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    verticalAlignment$iv = verticalAlignment$iv2;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    verticalAlignment$iv = verticalAlignment$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i14 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 160638961, "C110@4838L120:OmegaForm.kt#ekthvz");
                    TextStyle row = OmegaType.INSTANCE.getRow();
                    if (danger2) {
                        jM389getInk0d7_KjU = s.m384getBad0d7_KjU();
                    } else {
                        jM389getInk0d7_KjU = s.m389getInk0d7_KjU();
                    }
                    $dirty = $dirty2;
                    $composer2 = $composer3;
                    modifier4 = modifier3;
                    TextKt.Text--4IGK_g(title, (Modifier) null, jM389getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, row, $composer3, $dirty2 & 14, 3120, 55290);
                    $composer3.startReplaceGroup(143733357);
                    ComposerKt.sourceInformation($composer3, "111@4988L100");
                    if (sub2 != null) {
                        TextKt.Text--4IGK_g(sub2, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty >> 6) & 14, 3120, 55290);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-408133842);
                    ComposerKt.sourceInformation($composer3, "113@5131L28,113@5161L125");
                    if (trailing2 != null) {
                        i2 = 6;
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        TextStyle textStyle = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
                        if (trailingColor2 != null) {
                            jM390getInk20d7_KjU = trailingColor2.unbox-impl();
                        } else {
                            jM390getInk20d7_KjU = s.m390getInk20d7_KjU();
                        }
                        TextKt.Text--4IGK_g(trailing2, (Modifier) null, jM390getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, textStyle, $composer3, ($dirty >> 15) & 14, 3072, 57338);
                    } else {
                        i2 = 6;
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-408127887);
                    ComposerKt.sourceInformation($composer3, "114@5316L28,114@5346L5");
                    if (function4 != null) {
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, i2);
                        function4.invoke($this$OmegaListRow_SW7xjeo_u24lambda_u247, $composer3, Integer.valueOf(($changed2 & 14) | (($dirty >> 24) & 112)));
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-408125715);
                    ComposerKt.sourceInformation($composer3, "115@5411L28,115@5441L67");
                    if (chevron2 && function1 != null && function4 == null) {
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, i2);
                        OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function4;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i16 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i17 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 160638961, "C110@4838L120:OmegaForm.kt#ekthvz");
                TextStyle row2 = OmegaType.INSTANCE.getRow();
                if (danger2) {
                    jM389getInk0d7_KjU = s.m384getBad0d7_KjU();
                } else {
                    jM389getInk0d7_KjU = s.m389getInk0d7_KjU();
                }
                $dirty = $dirty2;
                $composer2 = $composer3;
                modifier4 = modifier3;
                TextKt.Text--4IGK_g(title, (Modifier) null, jM389getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, row2, $composer3, $dirty2 & 14, 3120, 55290);
                $composer3.startReplaceGroup(143733357);
                ComposerKt.sourceInformation($composer3, "111@4988L100");
                if (sub2 != null) {
                    TextKt.Text--4IGK_g(sub2, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty >> 6) & 14, 3120, 55290);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-408133842);
                ComposerKt.sourceInformation($composer3, "113@5131L28,113@5161L125");
                if (trailing2 != null) {
                    i2 = 6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
                    if (trailingColor2 != null) {
                        jM390getInk20d7_KjU = trailingColor2.unbox-impl();
                    } else {
                        jM390getInk20d7_KjU = s.m390getInk20d7_KjU();
                    }
                    TextKt.Text--4IGK_g(trailing2, (Modifier) null, jM390getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, textStyle2, $composer3, ($dirty >> 15) & 14, 3072, 57338);
                } else {
                    i2 = 6;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-408127887);
                ComposerKt.sourceInformation($composer3, "114@5316L28,114@5346L5");
                if (function4 != null) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, i2);
                    function4.invoke($this$OmegaListRow_SW7xjeo_u24lambda_u247, $composer3, Integer.valueOf(($changed2 & 14) | (($dirty >> 24) & 112)));
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-408125715);
                ComposerKt.sourceInformation($composer3, "115@5411L28,115@5441L67");
                if (chevron2) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, i2);
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i18 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            $changed2 = ((384 >> 6) & 112) | 6;
            $this$OmegaListRow_SW7xjeo_u24lambda_u247 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 232358934, "C109@4796L302:OmegaForm.kt#ekthvz");
            $composer3.startReplaceGroup(-408147270);
            ComposerKt.sourceInformation($composer3, "108@4711L43,108@4756L29");
            if (glyph2 == null) {
                if (glyphTint2 != null) {
                    jM382getAccent0d7_KjU = glyphTint2.unbox-impl();
                } else {
                    jM382getAccent0d7_KjU = s.m382getAccent0d7_KjU();
                }
                m161OmegaIconTilezpKGrMw(glyph2, jM382getAccent0d7_KjU, null, 0.0f, 0.0f, $composer3, ($dirty2 >> 9) & 14, 28);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv3 = RowScope.weight$default($this$OmegaListRow_SW7xjeo_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            function4 = function6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                verticalAlignment$iv = verticalAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i19 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 160638961, "C110@4838L120:OmegaForm.kt#ekthvz");
                TextStyle row3 = OmegaType.INSTANCE.getRow();
                if (danger2) {
                    jM389getInk0d7_KjU = s.m384getBad0d7_KjU();
                } else {
                    jM389getInk0d7_KjU = s.m389getInk0d7_KjU();
                }
                $dirty = $dirty2;
                $composer2 = $composer3;
                modifier4 = modifier3;
                TextKt.Text--4IGK_g(title, (Modifier) null, jM389getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, row3, $composer3, $dirty2 & 14, 3120, 55290);
                $composer3.startReplaceGroup(143733357);
                ComposerKt.sourceInformation($composer3, "111@4988L100");
                if (sub2 != null) {
                    TextKt.Text--4IGK_g(sub2, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty >> 6) & 14, 3120, 55290);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-408133842);
                ComposerKt.sourceInformation($composer3, "113@5131L28,113@5161L125");
                if (trailing2 != null) {
                    i2 = 6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    TextStyle textStyle3 = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
                    if (trailingColor2 != null) {
                        jM390getInk20d7_KjU = trailingColor2.unbox-impl();
                    } else {
                        jM390getInk20d7_KjU = s.m390getInk20d7_KjU();
                    }
                    TextKt.Text--4IGK_g(trailing2, (Modifier) null, jM390getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, textStyle3, $composer3, ($dirty >> 15) & 14, 3072, 57338);
                } else {
                    i2 = 6;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-408127887);
                ComposerKt.sourceInformation($composer3, "114@5316L28,114@5346L5");
                if (function4 != null) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, i2);
                    function4.invoke($this$OmegaListRow_SW7xjeo_u24lambda_u247, $composer3, Integer.valueOf(($changed2 & 14) | (($dirty >> 24) & 112)));
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-408125715);
                ComposerKt.sourceInformation($composer3, "115@5411L28,115@5441L67");
                if (chevron2) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, i2);
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function4;
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                verticalAlignment$iv = verticalAlignment$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i111 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 160638961, "C110@4838L120:OmegaForm.kt#ekthvz");
            TextStyle row4 = OmegaType.INSTANCE.getRow();
            if (danger2) {
                jM389getInk0d7_KjU = s.m384getBad0d7_KjU();
            } else {
                jM389getInk0d7_KjU = s.m389getInk0d7_KjU();
            }
            $dirty = $dirty2;
            $composer2 = $composer3;
            modifier4 = modifier3;
            TextKt.Text--4IGK_g(title, (Modifier) null, jM389getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, row4, $composer3, $dirty2 & 14, 3120, 55290);
            $composer3.startReplaceGroup(143733357);
            ComposerKt.sourceInformation($composer3, "111@4988L100");
            if (sub2 != null) {
                TextKt.Text--4IGK_g(sub2, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty >> 6) & 14, 3120, 55290);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-408133842);
            ComposerKt.sourceInformation($composer3, "113@5131L28,113@5161L125");
            if (trailing2 != null) {
                i2 = 6;
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                TextStyle textStyle4 = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
                if (trailingColor2 != null) {
                    jM390getInk20d7_KjU = trailingColor2.unbox-impl();
                } else {
                    jM390getInk20d7_KjU = s.m390getInk20d7_KjU();
                }
                TextKt.Text--4IGK_g(trailing2, (Modifier) null, jM390getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, textStyle4, $composer3, ($dirty >> 15) & 14, 3072, 57338);
            } else {
                i2 = 6;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-408127887);
            ComposerKt.sourceInformation($composer3, "114@5316L28,114@5346L5");
            if (function4 != null) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, i2);
                function4.invoke($this$OmegaListRow_SW7xjeo_u24lambda_u247, $composer3, Integer.valueOf(($changed2 & 14) | (($dirty >> 24) & 112)));
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-408125715);
            ComposerKt.sourceInformation($composer3, "115@5411L28,115@5441L67");
            if (chevron2) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, i2);
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier4;
            final String str2 = sub2;
            final OmegaGlyphDef omegaGlyphDef2 = glyph2;
            final Color color = glyphTint2;
            final String str3 = trailing2;
            final Color color2 = trailingColor2;
            final boolean z = chevron2;
            final boolean z2 = danger2;
            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function7 = function5;
            final Function0<Unit> function2 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaListRow_SW7xjeo$lambda$8(title, modifier6, str2, omegaGlyphDef2, color, str3, color2, z, z2, function7, function2, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaSectionTitle(final String text, Modifier modifier, String action, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        String str;
        Function0<Unit> function1;
        String action2;
        Function0<Unit> function2;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(-1651492633);
        ComposerKt.sourceInformation($composer3, "C(OmegaSectionTitle)P(3,1)122@5732L7,123@5744L477:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            str = action;
        } else if (($changed & 384) == 0) {
            str = action;
            $dirty |= $composer3.changed(str) ? 256 : 128;
        } else {
            str = action;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            action2 = str;
            function2 = function1;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            action2 = i3 != 0 ? null : str;
            function2 = i4 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1651492633, $dirty2, -1, "com.omegabot.ui.OmegaSectionTitle (OmegaForm.kt:121)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(18), Dp.constructor-impl(20), Dp.constructor-impl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaSectionTitle_u24lambda_u249 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -176483025, "C124@5895L124:OmegaForm.kt#ekthvz");
            modifier3 = modifier4;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, RowScope.weight$default($this$OmegaSectionTitle_u24lambda_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer3, $dirty2 & 14, 0, 65528);
            $composer3.startReplaceGroup(964142447);
            ComposerKt.sourceInformation($composer3, "125@6068L147");
            if (action2 != null && function2 != null) {
                TextKt.Text--4IGK_g(action2, OmegaMotionKt.pressable$default(Modifier.Companion, false, false, function2, 3, null), s.m382getAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer3, ($dirty2 >> 6) & 14, 0, 65528);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            final Modifier modifier5 = modifier3;
            final String str2 = action2;
            final Function0<Unit> function3 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaSectionTitle$lambda$10(text, modifier5, str2, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: OmegaSegmented-PfoAEA0, reason: not valid java name */
    public static final void m163OmegaSegmentedPfoAEA0(final List<String> list, final int selected, final Function1<? super Integer, Unit> function1, Modifier modifier, List<OmegaGlyphDef> list2, float height, List<Integer> list3, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        List<OmegaGlyphDef> list4;
        float height2;
        List<Integer> list5;
        List<OmegaGlyphDef> list6;
        List<Integer> list7;
        Modifier modifier3;
        float height3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Composer $composer3 = $composer.startRestartGroup(967220272);
        ComposerKt.sourceInformation($composer3, "C(OmegaSegmented)P(5,6,4,3,1,2:c#ui.unit.Dp)143@6643L7,144@6686L7,148@7051L1583,148@6899L1735:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(selected) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            list4 = list2;
        } else if (($changed & 24576) == 0) {
            list4 = list2;
            $dirty |= $composer3.changedInstance(list4) ? 16384 : 8192;
        } else {
            list4 = list2;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= 196608;
            height2 = height;
        } else if ((196608 & $changed) == 0) {
            height2 = height;
            $dirty |= $composer3.changed(height2) ? 131072 : 65536;
        } else {
            height2 = height;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
            list5 = list3;
        } else if ((1572864 & $changed) == 0) {
            list5 = list3;
            $dirty |= $composer3.changedInstance(list5) ? 1048576 : 524288;
        } else {
            list5 = list3;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) != 599186 || !$composer3.getSkipping()) {
            if (i2 != 0) {
                modifier2 = (Modifier) Modifier.Companion;
            }
            if (i3 == 0) {
                list6 = list4;
            } else {
                list6 = null;
            }
            if (i4 != 0) {
                height2 = Dp.constructor-impl(44);
            }
            if (i5 != 0) {
                list7 = null;
            } else {
                list7 = list5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(967220272, $dirty2, -1, "com.omegabot.ui.OmegaSegmented (OmegaForm.kt:142)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean reduce = ((Boolean) objConsume2).booleanValue();
            long track = s.getDark() ? s.m395getSurface20d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long pill = s.getDark() ? Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.Companion.getWhite-0d7_KjU();
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.m268getSmallD9Ej5fM());
            modifier3 = modifier2;
            height3 = height2;
            $composer2 = $composer3;
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), height2), shape), track, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.6d), Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape), Dp.constructor-impl(4)), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(541485210, true, new OmegaFormKt$OmegaSegmented$1(list, selected, reduce, pill, s, function1, list6, list7), $composer3, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            list6 = list4;
            height3 = height2;
            list7 = list5;
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final List<OmegaGlyphDef> list8 = list6;
            final float f = height3;
            final List<Integer> list9 = list7;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaSegmented_PfoAEA0$lambda$11(list, selected, function1, modifier4, list8, f, list9, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaSwitch(final boolean checked, final Function1<? super Boolean, Unit> function1, Modifier modifier, boolean enabled, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean enabled2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        Composer $composer2 = $composer.startRestartGroup(-1959610347);
        ComposerKt.sourceInformation($composer2, "C(OmegaSwitch)P(!1,3,2)177@8879L7,179@9032L7,186@9402L299,182@9145L223,180@9044L664:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(checked) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            enabled2 = enabled;
        } else if (($changed & 3072) == 0) {
            enabled2 = enabled;
            $dirty |= $composer2.changed(enabled2) ? 2048 : 1024;
        } else {
            enabled2 = enabled;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            boolean enabled3 = i3 != 0 ? true : enabled2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1959610347, $dirty, -1, "com.omegabot.ui.OmegaSwitch (OmegaForm.kt:176)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final HapticFeedback h = (HapticFeedback) objConsume2;
            SwitchDefaults switchDefaults = SwitchDefaults.INSTANCE;
            long jM382getAccent0d7_KjU = s.m382getAccent0d7_KjU();
            SwitchColors switchColors = switchDefaults.colors-V1nXRL4(s.m393getOnAccent0d7_KjU(), jM382getAccent0d7_KjU, Color.Companion.getTransparent-0d7_KjU(), 0L, s.m390getInk20d7_KjU(), s.getDark() ? s.m395getSurface20d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), s.m386getEdge0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 384, SwitchDefaults.$stable << 18, 65416);
            $composer2.startReplaceGroup(-242120011);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaForm.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(h) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj) {
                        return OmegaFormKt.OmegaSwitch$lambda$13$lambda$12(h, function1, ((Boolean) obj).booleanValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            SwitchKt.Switch(checked, (Function1) it$iv, modifier4, (Function2) null, enabled3, switchColors, (MutableInteractionSource) null, $composer2, ($dirty & 14) | ($dirty & 896) | (($dirty << 3) & 57344), 72);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            enabled2 = enabled3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaSwitch$lambda$14(checked, function1, modifier5, z, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSwitch$lambda$13$lambda$12(HapticFeedback $h, Function1 $onCheckedChange, boolean v) {
        HapticFeedbackType.Companion companion = HapticFeedbackType.Companion;
        $h.performHapticFeedback-CdsT49E(v ? companion.getToggleOn-5zf0vsI() : companion.getToggleOff-5zf0vsI());
        $onCheckedChange.invoke(Boolean.valueOf(v));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:177:0x0523  */
    public static final void OmegaFilledField(final String label, final String value, final Function1<? super String, Unit> function1, Modifier modifier, String placeholder, boolean singleLine, int minLines, int maxLines, TextStyle textStyle, KeyboardOptions keyboardOptions, Composer $composer, final int $changed, final int i) {
        String str;
        boolean z;
        int i2;
        int maxLines2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        Modifier modifier2;
        int $dirty;
        String placeholder2;
        TextStyle textStyle3;
        boolean singleLine2;
        int minLines2;
        int maxLines3;
        MeasurePolicy measurePolicy$iv;
        Arrangement.Vertical verticalArrangement$iv;
        Composer $composer2;
        Modifier modifier3;
        String placeholder3;
        TextStyle textStyle4;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Composer $composer3 = $composer.startRestartGroup(-1712387637);
        ComposerKt.sourceInformation($composer3, "C(OmegaFilledField)P(1,9,5,4,6,7,3,2,8)208@10196L7,210@10262L938:OmegaForm.kt#ekthvz");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(value) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 2048 : 1024;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty2 |= 24576;
            str = placeholder;
        } else if (($changed & 24576) == 0) {
            str = placeholder;
            $dirty2 |= $composer3.changed(str) ? 16384 : 8192;
        } else {
            str = placeholder;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty2 |= 196608;
            z = singleLine;
        } else if (($changed & 196608) == 0) {
            z = singleLine;
            $dirty2 |= $composer3.changed(z) ? 131072 : 65536;
        } else {
            z = singleLine;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty2 |= 1572864;
            i2 = minLines;
        } else if ((1572864 & $changed) == 0) {
            i2 = minLines;
            $dirty2 |= $composer3.changed(i2) ? 1048576 : 524288;
        } else {
            i2 = minLines;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= ((i & 128) == 0 && $composer3.changed(maxLines)) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty2 |= ((i & 256) == 0 && $composer3.changed(textStyle)) ? 67108864 : 33554432;
        }
        int i7 = i & 512;
        if (i7 != 0) {
            $dirty2 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty2 |= $composer3.changed(keyboardOptions) ? 536870912 : 268435456;
        }
        if (($dirty2 & 306783379) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            maxLines3 = maxLines;
            keyboardOptions2 = keyboardOptions;
            placeholder3 = str;
            singleLine2 = z;
            minLines2 = i2;
            $composer2 = $composer3;
            textStyle4 = textStyle;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier modifier4 = i3 != 0 ? (Modifier) Modifier.Companion : modifier;
                String placeholder4 = i4 != 0 ? null : str;
                boolean singleLine3 = i5 != 0 ? true : z;
                int minLines3 = i6 != 0 ? 1 : i2;
                if ((i & 128) != 0) {
                    maxLines2 = singleLine3 ? 1 : 8;
                    $dirty2 &= -29360129;
                } else {
                    maxLines2 = maxLines;
                }
                if ((i & 256) != 0) {
                    textStyle2 = OmegaType.INSTANCE.getBody();
                    $dirty2 &= -234881025;
                } else {
                    textStyle2 = textStyle;
                }
                if (i7 != 0) {
                    keyboardOptions2 = KeyboardOptions.Companion.getDefault();
                    modifier2 = modifier4;
                    $dirty = $dirty2;
                    placeholder2 = placeholder4;
                    textStyle3 = textStyle2;
                    singleLine2 = singleLine3;
                    minLines2 = minLines3;
                    maxLines3 = maxLines2;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    modifier2 = modifier4;
                    $dirty = $dirty2;
                    placeholder2 = placeholder4;
                    textStyle3 = textStyle2;
                    singleLine2 = singleLine3;
                    minLines2 = minLines3;
                    maxLines3 = maxLines2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 128) != 0) {
                    $dirty2 &= -29360129;
                }
                if ((i & 256) != 0) {
                    maxLines3 = maxLines;
                    keyboardOptions2 = keyboardOptions;
                    placeholder2 = str;
                    singleLine2 = z;
                    minLines2 = i2;
                    textStyle3 = textStyle;
                    $dirty = (-234881025) & $dirty2;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    maxLines3 = maxLines;
                    keyboardOptions2 = keyboardOptions;
                    placeholder2 = str;
                    singleLine2 = z;
                    minLines2 = i2;
                    textStyle3 = textStyle;
                    $dirty = $dirty2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1712387637, $dirty, -1, "com.omegabot.ui.OmegaFilledField (OmegaForm.kt:207)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.m268getSmallD9Ej5fM());
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), shape), s.getDark() ? s.m395getSurface20d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.6d), Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape), Dp.constructor-impl(14), Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Modifier modifier5 = modifier2;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                verticalArrangement$iv = verticalArrangement$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                verticalArrangement$iv = verticalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1611411709, "C214@10511L54,215@10574L29,220@10955L228,216@10612L582:OmegaForm.kt#ekthvz");
                int $dirty3 = $dirty;
                final String placeholder5 = placeholder2;
                final TextStyle textStyle5 = textStyle3;
                $composer2 = $composer3;
                modifier3 = modifier5;
                TextKt.Text--4IGK_g(label, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer3, $dirty & 14, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, TextStyle.copy-p1EtxEg$default(textStyle5, s.m389getInk0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null), keyboardOptions2, (KeyboardActions) null, singleLine2, maxLines3, minLines2, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(s.m382getAccent0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1317520578, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaFormKt$OmegaFilledField$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:35:0x015a  */
                    /* JADX WARN: Code duplicated, block: B:36:0x015e  */
                    /* JADX WARN: Code duplicated, block: B:40:0x01ba  */
                    /* JADX WARN: Code duplicated, block: B:43:0x01f2  */
                    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer4, int $changed2) {
                        Function0 factory$iv$iv$iv2;
                        boolean z2;
                        Composer $composer5;
                        Intrinsics.checkNotNullParameter(function2, "inner");
                        ComposerKt.sourceInformation($composer4, "C221@10982L187:OmegaForm.kt#ekthvz");
                        int $dirty4 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty4 |= $composer4.changedInstance(function2) ? 4 : 2;
                        }
                        if (($dirty4 & 19) != 18 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1317520578, $dirty4, -1, "com.omegabot.ui.OmegaFilledField.<anonymous>.<anonymous> (OmegaForm.kt:221)");
                            }
                            String str2 = value;
                            String str3 = placeholder5;
                            OmegaSkin omegaSkin = s;
                            TextStyle textStyle6 = textStyle5;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier modifier$iv2 = Modifier.Companion;
                            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                $composer4.createNode(factory$iv$iv$iv3);
                            } else {
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                factory$iv$iv$iv2 = factory$iv$iv$iv3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                                int i11 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1973761217, "C223@11144L7:OmegaForm.kt#ekthvz");
                                $composer4.startReplaceGroup(1587690342);
                                ComposerKt.sourceInformation($composer4, "222@11052L71");
                                if (str2.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2 || str3 == null) {
                                    $composer5 = $composer4;
                                } else {
                                    $composer5 = $composer4;
                                    TextKt.Text--4IGK_g(str3, (Modifier) null, Color.copy-wmQWz5c$default(omegaSkin.m390getInk20d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle6, $composer5, 0, 0, 65530);
                                }
                                $composer5.endReplaceGroup();
                                function2.invoke($composer5, Integer.valueOf($dirty4 & 14));
                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                            int i12 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                            int i13 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1973761217, "C223@11144L7:OmegaForm.kt#ekthvz");
                            $composer4.startReplaceGroup(1587690342);
                            ComposerKt.sourceInformation($composer4, "222@11052L71");
                            if (str2.length() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                $composer5 = $composer4;
                            } else {
                                $composer5 = $composer4;
                            }
                            $composer5.endReplaceGroup();
                            function2.invoke($composer5, Integer.valueOf($dirty4 & 14));
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, (($dirty3 >> 3) & 14) | 384 | (($dirty3 >> 3) & 112) | (($dirty3 >> 9) & 3670016) | (($dirty3 << 9) & 234881024) | (($dirty3 << 6) & 1879048192), (($dirty3 >> 18) & 14) | 196608, 14488);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                placeholder3 = placeholder5;
                textStyle4 = textStyle5;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i10 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i11 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1611411709, "C214@10511L54,215@10574L29,220@10955L228,216@10612L582:OmegaForm.kt#ekthvz");
            int $dirty4 = $dirty;
            final String placeholder6 = placeholder2;
            final TextStyle textStyle6 = textStyle3;
            $composer2 = $composer3;
            modifier3 = modifier5;
            TextKt.Text--4IGK_g(label, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer3, $dirty & 14, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
            BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, TextStyle.copy-p1EtxEg$default(textStyle6, s.m389getInk0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null), keyboardOptions2, (KeyboardActions) null, singleLine2, maxLines3, minLines2, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(s.m382getAccent0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1317520578, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaFormKt$OmegaFilledField$1$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:35:0x015a  */
                /* JADX WARN: Code duplicated, block: B:36:0x015e  */
                /* JADX WARN: Code duplicated, block: B:40:0x01ba  */
                /* JADX WARN: Code duplicated, block: B:43:0x01f2  */
                /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
                public final void invoke(Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer4, int $changed2) {
                    Function0 factory$iv$iv$iv2;
                    boolean z2;
                    Composer $composer5;
                    Intrinsics.checkNotNullParameter(function2, "inner");
                    ComposerKt.sourceInformation($composer4, "C221@10982L187:OmegaForm.kt#ekthvz");
                    int $dirty5 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty5 |= $composer4.changedInstance(function2) ? 4 : 2;
                    }
                    if (($dirty5 & 19) != 18 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1317520578, $dirty5, -1, "com.omegabot.ui.OmegaFilledField.<anonymous>.<anonymous> (OmegaForm.kt:221)");
                        }
                        String str2 = value;
                        String str3 = placeholder6;
                        OmegaSkin omegaSkin = s;
                        TextStyle textStyle7 = textStyle6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.Companion;
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            $composer4.createNode(factory$iv$iv$iv3);
                        } else {
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                            int i12 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                            int i13 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1973761217, "C223@11144L7:OmegaForm.kt#ekthvz");
                            $composer4.startReplaceGroup(1587690342);
                            ComposerKt.sourceInformation($composer4, "222@11052L71");
                            if (str2.length() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2 || str3 == null) {
                                $composer5 = $composer4;
                            } else {
                                $composer5 = $composer4;
                                TextKt.Text--4IGK_g(str3, (Modifier) null, Color.copy-wmQWz5c$default(omegaSkin.m390getInk20d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle7, $composer5, 0, 0, 65530);
                            }
                            $composer5.endReplaceGroup();
                            function2.invoke($composer5, Integer.valueOf($dirty5 & 14));
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i14 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        int i15 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1973761217, "C223@11144L7:OmegaForm.kt#ekthvz");
                        $composer4.startReplaceGroup(1587690342);
                        ComposerKt.sourceInformation($composer4, "222@11052L71");
                        if (str2.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer5 = $composer4;
                        } else {
                            $composer5 = $composer4;
                        }
                        $composer5.endReplaceGroup();
                        function2.invoke($composer5, Integer.valueOf($dirty5 & 14));
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, (($dirty4 >> 3) & 14) | 384 | (($dirty4 >> 3) & 112) | (($dirty4 >> 9) & 3670016) | (($dirty4 << 9) & 234881024) | (($dirty4 << 6) & 1879048192), (($dirty4 >> 18) & 14) | 196608, 14488);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            placeholder3 = placeholder6;
            textStyle4 = textStyle6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            final String str2 = placeholder3;
            final boolean z2 = singleLine2;
            final int i12 = minLines2;
            final int i13 = maxLines3;
            final TextStyle textStyle7 = textStyle4;
            final KeyboardOptions keyboardOptions3 = keyboardOptions2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaFilledField$lambda$16(label, value, function1, modifier6, str2, z2, i12, i13, textStyle7, keyboardOptions3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x034b  */
    /* JADX WARN: Code duplicated, block: B:148:0x042b  */
    public static final void OmegaPillButton(final String text, Modifier modifier, OmegaGlyphDef glyph, boolean primary, boolean danger, boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        OmegaGlyphDef omegaGlyphDef;
        boolean z;
        boolean z2;
        final boolean enabled2;
        OmegaGlyphDef glyph2;
        boolean primary2;
        boolean danger2;
        long jM384getBad0d7_KjU;
        Modifier modifierBackground$default;
        Modifier modifier3;
        Composer $composer2;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer3 = $composer.startRestartGroup(-1476026518);
        ComposerKt.sourceInformation($composer3, "C(OmegaPillButton)P(6,3,2,5)233@11521L7,239@11925L38,236@11648L754:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            omegaGlyphDef = glyph;
        } else if (($changed & 384) == 0) {
            omegaGlyphDef = glyph;
            $dirty |= $composer3.changed(omegaGlyphDef) ? 256 : 128;
        } else {
            omegaGlyphDef = glyph;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            z = primary;
        } else if (($changed & 3072) == 0) {
            z = primary;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = primary;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            z2 = danger;
        } else if (($changed & 24576) == 0) {
            z2 = danger;
            $dirty |= $composer3.changed(z2) ? 16384 : 8192;
        } else {
            z2 = danger;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= 196608;
            enabled2 = enabled;
        } else if (($changed & 196608) == 0) {
            enabled2 = enabled;
            $dirty |= $composer3.changed(enabled2) ? 131072 : 65536;
        } else {
            enabled2 = enabled;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($dirty & 599187) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier4 = modifier2;
            glyph2 = omegaGlyphDef;
            primary2 = z;
            danger2 = z2;
            $composer2 = $composer3;
        } else {
            Modifier modifier5 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            glyph2 = i3 != 0 ? null : omegaGlyphDef;
            primary2 = i4 != 0 ? false : z;
            danger2 = i5 != 0 ? false : z2;
            if (i6 != 0) {
                enabled2 = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1476026518, $dirty, -1, "com.omegabot.ui.OmegaPillButton (OmegaForm.kt:232)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            if (primary2) {
                jM384getBad0d7_KjU = s.m393getOnAccent0d7_KjU();
            } else {
                jM384getBad0d7_KjU = danger2 ? s.m384getBad0d7_KjU() : s.m389getInk0d7_KjU();
            }
            long fg = jM384getBad0d7_KjU;
            Modifier modifierClip = ClipKt.clip(modifier5, shapeRoundedCornerShape);
            Modifier modifier6 = Modifier.Companion;
            if (primary2) {
                modifierBackground$default = BackgroundKt.background$default(modifier6, s.getAccentBrush(), (Shape) null, 0.0f, 6, (Object) null);
            } else {
                modifierBackground$default = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(modifier6, danger2 ? Color.copy-wmQWz5c$default(s.m384getBad0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : s.m387getGlass0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.8d), danger2 ? Color.copy-wmQWz5c$default(s.m384getBad0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : s.m386getEdge0d7_KjU(), shapeRoundedCornerShape);
            }
            Modifier modifierThen = modifierClip.then(modifierBackground$default);
            $composer3.startReplaceGroup(-2112628397);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaForm.kt#9igjgp");
            boolean invalid$iv = (458752 & $dirty) == 131072;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return OmegaFormKt.OmegaPillButton$lambda$18$lambda$17(enabled2, (GraphicsLayerScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            int $dirty2 = $dirty;
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(GraphicsLayerModifierKt.graphicsLayer(modifierThen, (Function1) it$iv), enabled2, false, function0, 2, null), Dp.constructor-impl(16), Dp.constructor-impl(9));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(center, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                modifier3 = modifier5;
            } else {
                modifier3 = modifier5;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i8 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1232382362, "C244@12297L99:OmegaForm.kt#ekthvz");
                $composer3.startReplaceGroup(-1286680367);
                ComposerKt.sourceInformation($composer3, "243@12208L48,243@12258L28");
                if (glyph2 != null) {
                    int $this$dp$iv = $dirty2 >> 6;
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph2, null, null, Dp.constructor-impl(17), fg, false, 0L, null, false, $composer3, ($this$dp$iv & 14) | 3120, 484);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                boolean enabled3 = enabled2;
                modifier4 = modifier3;
                TextKt.Text--4IGK_g(text, (Modifier) null, fg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer3, $dirty2 & 14, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                enabled2 = enabled3;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i10 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1232382362, "C244@12297L99:OmegaForm.kt#ekthvz");
            $composer3.startReplaceGroup(-1286680367);
            ComposerKt.sourceInformation($composer3, "243@12208L48,243@12258L28");
            if (glyph2 != null) {
                int $this$dp$iv2 = $dirty2 >> 6;
                OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph2, null, null, Dp.constructor-impl(17), fg, false, 0L, null, false, $composer3, ($this$dp$iv2 & 14) | 3120, 484);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            boolean enabled4 = enabled2;
            modifier4 = modifier3;
            TextKt.Text--4IGK_g(text, (Modifier) null, fg, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer3, $dirty2 & 14, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled2 = enabled4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier4;
            final OmegaGlyphDef omegaGlyphDef2 = glyph2;
            final boolean z3 = primary2;
            final boolean z4 = danger2;
            final boolean z5 = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaPillButton$lambda$20(text, modifier7, omegaGlyphDef2, z3, z4, z5, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPillButton$lambda$18$lambda$17(boolean $enabled, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha($enabled ? 1.0f : 0.45f);
        return Unit.INSTANCE;
    }

    public static final void OmegaRichEmpty(final OmegaGlyphDef glyph, final String title, final String body, Modifier modifier, String primary, Function0<Unit> function0, String secondary, OmegaGlyphDef secondaryGlyph, Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        String str;
        String primary2;
        Function0<Unit> function2;
        String secondary2;
        OmegaGlyphDef secondaryGlyph2;
        Function0<Unit> function3;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Composer $composer2 = $composer.startRestartGroup(-76248225);
        ComposerKt.sourceInformation($composer2, "C(OmegaRichEmpty)P(1,8!2,5!1,6,7)261@12845L7,262@12892L1433,262@12857L1468:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(glyph) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(body) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(primary) ? 16384 : 8192;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= 196608;
        } else if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
            str = secondary;
        } else if ((1572864 & $changed) == 0) {
            str = secondary;
            $dirty |= $composer2.changed(str) ? 1048576 : 524288;
        } else {
            str = secondary;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changed(secondaryGlyph) ? 8388608 : 4194304;
        }
        int i7 = i & 256;
        if (i7 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 67108864 : 33554432;
        }
        if (($dirty & 38347923) == 38347922 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier2 = modifier;
            primary2 = primary;
            function2 = function0;
            secondaryGlyph2 = secondaryGlyph;
            function3 = function1;
            secondary2 = str;
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
            primary2 = i3 != 0 ? null : primary;
            function2 = i4 != 0 ? null : function0;
            secondary2 = i5 != 0 ? null : str;
            secondaryGlyph2 = i6 != 0 ? null : secondaryGlyph;
            function3 = i7 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-76248225, $dirty, -1, "com.omegabot.ui.OmegaRichEmpty (OmegaForm.kt:260)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null);
            final String str2 = primary2;
            final Function0<Unit> function4 = function2;
            final String str3 = secondary2;
            modifier2 = modifier3;
            final Function0<Unit> function5 = function3;
            final OmegaGlyphDef omegaGlyphDef = secondaryGlyph2;
            OmegaCard(modifierFillMaxWidth$default, ComposableLambdaKt.rememberComposableLambda(-1968340726, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaFormKt.OmegaRichEmpty.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:73:0x0641  */
                /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
                public final void invoke(ColumnScope $this$OmegaCard, Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    String str4;
                    Function0 factory$iv$iv$iv3;
                    Intrinsics.checkNotNullParameter($this$OmegaCard, "$this$OmegaCard");
                    ComposerKt.sourceInformation($composer3, "C263@12902L1417:OmegaForm.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1968340726, $changed2, -1, "com.omegabot.ui.OmegaRichEmpty.<anonymous> (OmegaForm.kt:263)");
                    }
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(24));
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                    OmegaSkin omegaSkin = s;
                    String str5 = title;
                    String str6 = body;
                    String str7 = str2;
                    Function0<Unit> function6 = function4;
                    String str8 = str3;
                    Function0<Unit> function7 = function5;
                    OmegaGlyphDef omegaGlyphDef2 = glyph;
                    OmegaGlyphDef omegaGlyphDef3 = omegaGlyphDef;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i9 = ((390 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 171849095, "C264@13046L411,270@13470L30,271@13513L114,272@13640L29,273@13682L80:OmegaForm.kt#ekthvz");
                    Modifier modifier$iv$iv = BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20))), Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(omegaSkin.m382getAccent0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(omegaSkin.m383getAccent20d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 0L, 0L, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(1), Color.copy-wmQWz5c$default(omegaSkin.m382getAccent0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20)));
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                    Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv2 = factory$iv$iv$iv5;
                        $composer3.createNode(factory$iv$iv$iv2);
                    } else {
                        factory$iv$iv$iv2 = factory$iv$iv$iv5;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i11 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 736143204, "C269@13404L51:OmegaForm.kt#ekthvz");
                        OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef2, null, null, Dp.constructor-impl(28), omegaSkin.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3120, 484);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
                        String str9 = str4;
                        TextKt.Text--4IGK_g(str5, (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer3, 0, 0, 65018);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                        TextKt.Text--4IGK_g(str6, (Modifier) null, omegaSkin.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer3, 0, 0, 65018);
                        $composer3.startReplaceGroup(975397443);
                        ComposerKt.sourceInformation($composer3, "275@13883L30,276@13930L365");
                        if ((str7 == null && function6 != null) || (str8 != null && function7 != null)) {
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv2 = Modifier.Companion;
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv3 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                            int $i$f$Row = $changed$iv$iv3 << 6;
                            int $changed$iv$iv$iv3 = ($i$f$Row & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str9);
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                                $composer3.createNode(factory$iv$iv$iv3);
                            } else {
                                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                            int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope = RowScopeInstance.INSTANCE;
                            int i13 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 736750091, "C:OmegaForm.kt#ekthvz");
                            $composer3.startReplaceGroup(162313324);
                            ComposerKt.sourceInformation($composer3, "277@14051L86");
                            if (str7 != null && function6 != null) {
                                OmegaFormKt.OmegaPillButton(str7, null, OmegaIcons.INSTANCE.getPlus(), true, false, false, function6, $composer3, 3456, 50);
                            }
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(162318083);
                            ComposerKt.sourceInformation($composer3, "278@14204L73");
                            if (str8 != null && function7 != null) {
                                OmegaFormKt.OmegaPillButton(str8, null, omegaGlyphDef3, false, false, false, function7, $composer3, 0, 58);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i14 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i15 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 736143204, "C269@13404L51:OmegaForm.kt#ekthvz");
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef2, null, null, Dp.constructor-impl(28), omegaSkin.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3120, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
                    String str10 = str4;
                    TextKt.Text--4IGK_g(str5, (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer3, 0, 0, 65018);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                    TextKt.Text--4IGK_g(str6, (Modifier) null, omegaSkin.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer3, 0, 0, 65018);
                    $composer3.startReplaceGroup(975397443);
                    ComposerKt.sourceInformation($composer3, "275@13883L30,276@13930L365");
                    if (str7 == null) {
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier2;
            final String str4 = primary2;
            final Function0<Unit> function6 = function2;
            final String str5 = secondary2;
            final OmegaGlyphDef omegaGlyphDef2 = secondaryGlyph2;
            final Function0<Unit> function7 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaRichEmpty$lambda$21(glyph, title, body, modifier4, str4, function6, str5, omegaGlyphDef2, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x023e  */
    /* JADX WARN: Code duplicated, block: B:75:0x024a  */
    /* JADX WARN: Code duplicated, block: B:76:0x024e  */
    /* JADX WARN: Code duplicated, block: B:79:0x027c  */
    /* JADX WARN: Code duplicated, block: B:82:0x028f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0292  */
    /* JADX WARN: Code duplicated, block: B:87:0x0354  */
    public static final void OmegaPageScaffold(final String title, final Function0<Unit> function0, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4, Composer $composer, final int $changed, final int i) {
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3M10getLambda1$app_githubDebug;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function4, "content");
        Composer $composer2 = $composer.startRestartGroup(1849216691);
        ComposerKt.sourceInformation($composer2, "C(OmegaPageScaffold)P(3,2)293@14601L187:OmegaForm.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function5 = function3;
        } else if (($changed & 384) == 0) {
            function5 = function3;
            $dirty |= $composer2.changedInstance(function5) ? 256 : 128;
        } else {
            function5 = function3;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            function3M10getLambda1$app_githubDebug = i2 != 0 ? ComposableSingletons$OmegaFormKt.INSTANCE.m10getLambda1$app_githubDebug() : function5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1849216691, $dirty2, -1, "com.omegabot.ui.OmegaPageScaffold (OmegaForm.kt:292)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1694167886, "C294@14639L15,295@14663L119:OmegaForm.kt#ekthvz");
                OmegaComponentsKt.OmegaBackdrop(null, $composer2, 0, 1);
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope $this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2422 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, -147457026, "C296@14708L42,297@14763L9:OmegaForm.kt#ekthvz");
                    OmegaScreensKt.OmegaBar(title, function0, null, function3M10getLambda1$app_githubDebug, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 << 3) & 7168), 4);
                    function4.invoke($this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2422, $composer2, Integer.valueOf(((((6 >> 6) & 112) | 6) & 14) | (($dirty2 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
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
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope $this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2423 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -147457026, "C296@14708L42,297@14763L9:OmegaForm.kt#ekthvz");
                OmegaScreensKt.OmegaBar(title, function0, null, function3M10getLambda1$app_githubDebug, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 << 3) & 7168), 4);
                function4.invoke($this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2423, $composer2, Integer.valueOf(((((6 >> 6) & 112) | 6) & 14) | (($dirty2 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i8 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1694167886, "C294@14639L15,295@14663L119:OmegaForm.kt#ekthvz");
            OmegaComponentsKt.OmegaBackdrop(null, $composer2, 0, 1);
            Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv3 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope $this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2424 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -147457026, "C296@14708L42,297@14763L9:OmegaForm.kt#ekthvz");
                OmegaScreensKt.OmegaBar(title, function0, null, function3M10getLambda1$app_githubDebug, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 << 3) & 7168), 4);
                function4.invoke($this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2424, $composer2, Integer.valueOf(((((6 >> 6) & 112) | 6) & 14) | (($dirty2 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope $this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2425 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -147457026, "C296@14708L42,297@14763L9:OmegaForm.kt#ekthvz");
            OmegaScreensKt.OmegaBar(title, function0, null, function3M10getLambda1$app_githubDebug, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 << 3) & 7168), 4);
            function4.invoke($this$OmegaPageScaffold_u24lambda_u2423_u24lambda_u2425, $composer2, Integer.valueOf(((((6 >> 6) & 112) | 6) & 14) | (($dirty2 >> 6) & 112)));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            function3M10getLambda1$app_githubDebug = function5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function6 = function3M10getLambda1$app_githubDebug;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaFormKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaFormKt.OmegaPageScaffold$lambda$24(title, function0, function6, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
