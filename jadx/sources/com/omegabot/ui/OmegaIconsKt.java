package com.omegabot.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIcons.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001ai\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aG\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"OMEGA_STROKE", "", "OmegaGlyph", "", "icon", "Lcom/omegabot/ui/OmegaGlyphDef;", "contentDescription", "", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "tint", "Landroidx/compose/ui/graphics/Color;", "filled", "", "cutColor", "style", "Lcom/omegabot/ui/OmegaIconStyle;", "bare", "OmegaGlyph-vibLBgY", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;Landroidx/compose/ui/Modifier;FJZJLcom/omegabot/ui/OmegaIconStyle;ZLandroidx/compose/runtime/Composer;II)V", "OmegaClassicGlyph", "sem", "OmegaClassicGlyph-AWslF2k", "(Lcom/omegabot/ui/OmegaGlyphDef;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;FJZJLandroidx/compose/runtime/Composer;I)V", "OmegaTileGlyph", "OmegaTileGlyph-JKjFIXU", "(Lcom/omegabot/ui/OmegaGlyphDef;FJLandroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaIconsKt {
    public static final float OMEGA_STROKE = 1.75f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaClassicGlyph_AWslF2k$lambda$10(OmegaGlyphDef omegaGlyphDef, Modifier modifier, Modifier modifier2, float f, long j, boolean z, long j2, int i, Composer composer, int i2) {
        m172OmegaClassicGlyphAWslF2k(omegaGlyphDef, modifier, modifier2, f, j, z, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaGlyph_vibLBgY$lambda$3(OmegaGlyphDef omegaGlyphDef, String str, Modifier modifier, float f, long j, boolean z, long j2, OmegaIconStyle omegaIconStyle, boolean z2, int i, int i2, Composer composer, int i3) {
        m173OmegaGlyphvibLBgY(omegaGlyphDef, str, modifier, f, j, z, j2, omegaIconStyle, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaGlyph_vibLBgY$lambda$4(OmegaGlyphDef omegaGlyphDef, String str, Modifier modifier, float f, long j, boolean z, long j2, OmegaIconStyle omegaIconStyle, boolean z2, int i, int i2, Composer composer, int i3) {
        m173OmegaGlyphvibLBgY(omegaGlyphDef, str, modifier, f, j, z, j2, omegaIconStyle, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaTileGlyph_JKjFIXU$lambda$16(OmegaGlyphDef omegaGlyphDef, float f, long j, int i, Composer composer, int i2) {
        m174OmegaTileGlyphJKjFIXU(omegaGlyphDef, f, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: OmegaGlyph-vibLBgY, reason: not valid java name */
    public static final void m173OmegaGlyphvibLBgY(final OmegaGlyphDef icon, final String contentDescription, Modifier modifier, float size, long tint, boolean filled, long cutColor, OmegaIconStyle style, boolean bare, Composer $composer, final int $changed, final int i) {
        long j;
        boolean z;
        long tint2;
        Modifier modifier2;
        float size2;
        boolean bare2;
        OmegaIconStyle style2;
        int $dirty;
        long tint3;
        boolean filled2;
        long cutColor2;
        OPair oPair;
        Modifier modifierSemantics$default;
        float size3;
        Composer $composer2;
        int $dirty2;
        Modifier modifier3;
        int $dirty3;
        Map<String, OPair> mapForStyle;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer $composer3 = $composer.startRestartGroup(505891294);
        ComposerKt.sourceInformation($composer3, "C(OmegaGlyph)P(4,1,5,6:c#ui.unit.Dp,8:c#ui.graphics.Color,3,2:c#ui.graphics.Color,7):OmegaIcons.kt#ekthvz");
        int $dirty4 = $changed;
        if ((i & 1) != 0) {
            $dirty4 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty4 |= $composer3.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty4 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty4 |= $composer3.changed(contentDescription) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty4 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty4 |= $composer3.changed(modifier) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty4 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty4 |= $composer3.changed(size) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            if ((i & 16) == 0) {
                j = tint;
                int i4 = $composer3.changed(j) ? 16384 : 8192;
                $dirty4 |= i4;
            } else {
                j = tint;
            }
            $dirty4 |= i4;
        } else {
            j = tint;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty4 |= 196608;
            z = filled;
        } else if ((196608 & $changed) == 0) {
            z = filled;
            $dirty4 |= $composer3.changed(z) ? 131072 : 65536;
        } else {
            z = filled;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty4 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty4 |= $composer3.changed(cutColor) ? 1048576 : 524288;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty4 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty4 |= $composer3.changed(style) ? 8388608 : 4194304;
        }
        int i8 = i & 256;
        if (i8 != 0) {
            $dirty4 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty4 |= $composer3.changed(bare) ? 67108864 : 33554432;
        }
        if (($dirty4 & 38347923) == 38347922 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            size3 = size;
            cutColor2 = cutColor;
            style2 = style;
            bare2 = bare;
            $dirty3 = $dirty4;
            tint3 = j;
            filled2 = z;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "83@3594L7");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
                float size4 = i3 != 0 ? Dp.constructor-impl(24) : size;
                if ((i & 16) != 0) {
                    CompositionLocal this_$iv = ContentColorKt.getLocalContentColor();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer3.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    tint2 = ((Color) objConsume).unbox-impl();
                    $dirty4 &= -57345;
                } else {
                    tint2 = j;
                }
                boolean filled3 = i5 != 0 ? false : z;
                long cutColor3 = i6 != 0 ? Color.Companion.getTransparent-0d7_KjU() : cutColor;
                OmegaIconStyle style3 = i7 != 0 ? null : style;
                if (i8 != 0) {
                    modifier2 = modifier4;
                    size2 = size4;
                    style2 = style3;
                    $dirty = $dirty4;
                    tint3 = tint2;
                    bare2 = false;
                    filled2 = filled3;
                    cutColor2 = cutColor3;
                } else {
                    modifier2 = modifier4;
                    size2 = size4;
                    bare2 = bare;
                    style2 = style3;
                    $dirty = $dirty4;
                    tint3 = tint2;
                    filled2 = filled3;
                    cutColor2 = cutColor3;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 16) != 0) {
                    $dirty4 &= -57345;
                }
                cutColor2 = cutColor;
                style2 = style;
                bare2 = bare;
                $dirty = $dirty4;
                tint3 = j;
                filled2 = z;
                modifier2 = modifier;
                size2 = size;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(505891294, $dirty, -1, "com.omegabot.ui.OmegaGlyph (OmegaIcons.kt:88)");
            }
            $composer3.startReplaceGroup(2065443579);
            ComposerKt.sourceInformation($composer3, "89@3804L48");
            if (contentDescription != null) {
                Modifier modifier5 = Modifier.Companion;
                $composer3.startReplaceGroup(2065445146);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaIcons.kt#9igjgp");
                boolean invalid$iv = ($dirty & 112) == 32;
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaIconsKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return OmegaIconsKt.OmegaGlyph_vibLBgY$lambda$1$lambda$0(contentDescription, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                oPair = null;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier5, false, (Function1) it$iv, 1, (Object) null);
            } else {
                oPair = null;
                modifierSemantics$default = Modifier.Companion;
            }
            $composer3.endReplaceGroup();
            Modifier sem = modifierSemantics$default;
            OmegaIconStyle st = style2 == null ? OmegaIconState.INSTANCE.getStyle() : style2;
            $composer3.startReplaceGroup(2065455097);
            ComposerKt.sourceInformation($composer3, "96@4321L285");
            if (st == OmegaIconStyle.CLASSIC && !bare2) {
                int $this$dp$iv = Dp.compareTo-0680j_4(size2, Dp.constructor-impl(18));
                if ($this$dp$iv >= 0 && !OmegaTileStyle.INSTANCE.getPlain().contains(icon.getName())) {
                    boolean dim = OmegaTileStyle.INSTANCE.getNav().contains(icon.getName()) && !filled2;
                    long bg = OmegaTileStyle.INSTANCE.m405colorForvNxB06k(icon.getName());
                    Modifier modifier6 = SizeKt.size-3ABfNKs(modifier2.then(sem), size2);
                    float other$iv = Dp.constructor-impl(size2 * 0.28f);
                    Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier6, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(other$iv)), dim ? Color.copy-wmQWz5c$default(bg, 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : bg, (Shape) null, 2, (Object) null);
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
                        factory$iv$iv$iv = factory$iv$iv$iv2;
                        $composer3.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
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
                    int i9 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1618001319, "C99@4521L83:OmegaIcons.kt#ekthvz");
                    float other$iv2 = Dp.constructor-impl(size2 * 0.64f);
                    m174OmegaTileGlyphJKjFIXU(icon, other$iv2, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), dim ? 0.8f : 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, $dirty & 14);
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
                        final Modifier modifier7 = modifier2;
                        final float f = size2;
                        final long j2 = tint3;
                        final boolean z2 = filled2;
                        final long j3 = cutColor2;
                        final OmegaIconStyle omegaIconStyle = style2;
                        final boolean z3 = bare2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaIconsKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj, Object obj2) {
                                return OmegaIconsKt.OmegaGlyph_vibLBgY$lambda$3(icon, contentDescription, modifier7, f, j2, z2, j3, omegaIconStyle, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            size3 = size2;
            int $dirty5 = $dirty;
            Modifier modifier8 = modifier2;
            $composer3.endReplaceGroup();
            if (st != OmegaIconStyle.CLASSIC && (mapForStyle = OmegaIconData.INSTANCE.forStyle(st)) != null) {
                oPair = mapForStyle.get(icon.getName());
            }
            OPair pair = oPair;
            if (pair != null) {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(2065475510);
                ComposerKt.sourceInformation($composer2, "103@4752L76");
                $dirty2 = $dirty5;
                modifier3 = modifier8;
                OmegaIconStylesKt.m168OmegaStyledGlyphhyJjnnM(pair, st, filled2, tint3, size3, modifier8.then(sem), cutColor2, $composer2, (($dirty5 >> 9) & 896) | (($dirty5 >> 3) & 7168) | (($dirty5 << 3) & 57344) | (3670016 & $dirty5), 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2 = $composer3;
                $dirty2 = $dirty5;
                modifier3 = modifier8;
                $composer2.startReplaceGroup(2065478254);
                ComposerKt.sourceInformation($composer2, "104@4838L68");
                m172OmegaClassicGlyphAWslF2k(icon, sem, modifier3, size3, tint3, filled2, cutColor2, $composer2, ($dirty2 & 14) | ($dirty2 & 896) | ($dirty2 & 7168) | (57344 & $dirty2) | (458752 & $dirty2) | (3670016 & $dirty2));
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $dirty3 = $dirty2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier9 = modifier3;
            final float f2 = size3;
            final long j4 = tint3;
            final boolean z4 = filled2;
            final long j5 = cutColor2;
            final OmegaIconStyle omegaIconStyle2 = style2;
            final boolean z5 = bare2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaIconsKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaIconsKt.OmegaGlyph_vibLBgY$lambda$4(icon, contentDescription, modifier9, f2, j4, z4, j5, omegaIconStyle2, z5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaGlyph_vibLBgY$lambda$1$lambda$0(String $contentDescription, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $contentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: OmegaClassicGlyph-AWslF2k, reason: not valid java name */
    private static final void m172OmegaClassicGlyphAWslF2k(final OmegaGlyphDef icon, final Modifier sem, final Modifier modifier, final float size, final long tint, final boolean filled, final long cutColor, Composer $composer, final int $changed) {
        int $dirty;
        Composer $composer2 = $composer.startRestartGroup(-318025197);
        ComposerKt.sourceInformation($composer2, "C(OmegaClassicGlyph)P(2,4,3,5:c#ui.unit.Dp,6:c#ui.graphics.Color,1,0:c#ui.graphics.Color)109@5083L29,110@5155L1184,110@5117L1222:OmegaIcons.kt#ekthvz");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(sem) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changed(modifier) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(size) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changed(tint) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changed(filled) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty2 |= $composer2.changed(cutColor) ? 1048576 : 524288;
        }
        int $dirty3 = $dirty2;
        if ((599187 & $dirty3) != 599186 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-318025197, $dirty3, -1, "com.omegabot.ui.OmegaClassicGlyph (OmegaIcons.kt:108)");
            }
            $composer2.startReplaceGroup(-542398535);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaIcons.kt#9igjgp");
            boolean invalid$iv = ($dirty3 & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = icon.getPaths$app_githubDebug();
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final List paths = (List) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifier2 = SizeKt.size-3ABfNKs(modifier.then(sem), size);
            $composer2.startReplaceGroup(-542395076);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaIcons.kt#9igjgp");
            boolean invalid$iv2 = ((458752 & $dirty3) == 131072) | (($dirty3 & 14) == 4) | $composer2.changedInstance(paths) | ((57344 & $dirty3) == 16384) | ((3670016 & $dirty3) == 1048576);
            $dirty = $dirty3;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaIconsKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return OmegaIconsKt.OmegaClassicGlyph_AWslF2k$lambda$9$lambda$8(filled, icon, paths, tint, cutColor, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifier2, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaIconsKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaIconsKt.OmegaClassicGlyph_AWslF2k$lambda$10(icon, sem, modifier, size, tint, filled, cutColor, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f A[Catch: all -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x0040, B:19:0x006f, B:22:0x0089), top: B:65:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0089 A[Catch: all -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x0040, B:19:0x006f, B:22:0x0089), top: B:65:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2 A[Catch: all -> 0x01f1, TRY_LEAVE, TryCatch #0 {all -> 0x01f1, blocks: (B:16:0x0065, B:20:0x0072, B:26:0x0092, B:28:0x00b2), top: B:61:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9 A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7 A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0119 A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0122 A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x012a  */
    /* JADX WARN: Code duplicated, block: B:39:0x012d A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x014c A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0154 A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x016d A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0175 A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x017d A[Catch: all -> 0x01eb, TryCatch #3 {all -> 0x01eb, blocks: (B:30:0x00d4, B:31:0x00d9, B:33:0x00e7, B:34:0x0119, B:36:0x0122, B:40:0x0135, B:39:0x012d, B:41:0x014c, B:43:0x0154, B:44:0x016d, B:46:0x0175, B:48:0x017d, B:49:0x01b2), top: B:67:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e2 A[SYNTHETIC] */
    public static final Unit OmegaClassicGlyph_AWslF2k$lambda$9$lambda$8(boolean $filled, OmegaGlyphDef $icon, List $paths, long $tint, long $cutColor, DrawScope $this$Canvas) throws Throwable {
        long previousSize$iv$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
        boolean z;
        boolean fill;
        int index$iv;
        GlyphPart p;
        Path path;
        Float strokeWidth;
        float fFloatValue;
        DrawStyle stroke;
        long previousSize$iv$iv2;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv2;
        long j;
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float k = Size.getMinDimension-impl($this$Canvas.getSize-NH-jbRc()) / 24.0f;
        long pivot$iv = Offset.Companion.getZero-F1C5BW0();
        DrawContext $this$withTransform_u24lambda_u246$iv$iv3 = $this$Canvas.getDrawContext();
        long previousSize$iv$iv3 = $this$withTransform_u24lambda_u246$iv$iv3.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv$iv3.getCanvas().save();
        try {
            DrawTransform $this$scale_Fgt4K4Q_u24lambda_u242$iv = $this$withTransform_u24lambda_u246$iv$iv3.getTransform();
            $this$scale_Fgt4K4Q_u24lambda_u242$iv.scale-0AR0LA0(k, k, pivot$iv);
            if (!$filled) {
                z = false;
                fill = z;
                Iterable $this$forEachIndexed$iv = $icon.getParts();
                index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    p = (GlyphPart) item$iv;
                    int i = index$iv;
                    path = (Path) $paths.get(i);
                    strokeWidth = p.getStrokeWidth();
                    if (strokeWidth != null) {
                        fFloatValue = strokeWidth.floatValue();
                    } else {
                        fFloatValue = 1.75f;
                    }
                    float sw = fFloatValue;
                    stroke = new Stroke(sw, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null);
                    if (fill) {
                        previousSize$iv$iv2 = previousSize$iv$iv3;
                        $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv3;
                        if (p.getKind() == PartKind.S) {
                            DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                            DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                        } else if (p.getKind() == PartKind.D) {
                            if (Color.getAlpha-impl($cutColor) > 0.0f) {
                                j = $cutColor;
                            } else {
                                j = Color.Companion.getBlack-0d7_KjU();
                            }
                            DrawScope.drawPath-LG529CI$default($this$Canvas, path, j, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                        } else if (p.getKind() == PartKind.O) {
                            DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                        } else if (p.getKind() != PartKind.P) {
                            if (Color.getAlpha-impl($cutColor) > 0.0f) {
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, $cutColor, 0.0f, new Stroke(2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                            }
                            DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                            DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                        }
                    } else {
                        previousSize$iv$iv2 = previousSize$iv$iv3;
                        $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv3;
                        DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                    }
                    index$iv = index$iv2;
                    $this$withTransform_u24lambda_u246$iv$iv3 = $this$withTransform_u24lambda_u246$iv$iv2;
                    previousSize$iv$iv3 = previousSize$iv$iv2;
                }
                DrawContext $this$withTransform_u24lambda_u246$iv$iv4 = $this$withTransform_u24lambda_u246$iv$iv3;
                $this$withTransform_u24lambda_u246$iv$iv4.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv4.setSize-uvyYCjk(previousSize$iv$iv3);
                return Unit.INSTANCE;
            }
            try {
                if ($icon.getHasFilled()) {
                    z = true;
                } else {
                    z = false;
                }
                fill = z;
                Iterable $this$forEachIndexed$iv2 = $icon.getParts();
                index$iv = 0;
                while (r23.hasNext()) {
                    try {
                        int index$iv3 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        p = (GlyphPart) item$iv;
                        int i2 = index$iv;
                        path = (Path) $paths.get(i2);
                        strokeWidth = p.getStrokeWidth();
                        if (strokeWidth != null) {
                            fFloatValue = strokeWidth.floatValue();
                        } else {
                            fFloatValue = 1.75f;
                        }
                        float sw2 = fFloatValue;
                        stroke = new Stroke(sw2, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null);
                        if (fill) {
                            previousSize$iv$iv2 = previousSize$iv$iv3;
                            $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv3;
                            try {
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                            } catch (Throwable th) {
                                th = th;
                                $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                                previousSize$iv$iv = previousSize$iv$iv2;
                            }
                        } else {
                            previousSize$iv$iv2 = previousSize$iv$iv3;
                            $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv3;
                            if (p.getKind() == PartKind.S) {
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                            } else if (p.getKind() == PartKind.D) {
                                if (Color.getAlpha-impl($cutColor) > 0.0f) {
                                    j = $cutColor;
                                } else {
                                    j = Color.Companion.getBlack-0d7_KjU();
                                }
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, j, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                            } else if (p.getKind() == PartKind.O) {
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                            } else if (p.getKind() != PartKind.P) {
                                if (Color.getAlpha-impl($cutColor) > 0.0f) {
                                    DrawScope.drawPath-LG529CI$default($this$Canvas, path, $cutColor, 0.0f, new Stroke(2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                }
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                            }
                        }
                        index$iv = index$iv3;
                        $this$withTransform_u24lambda_u246$iv$iv3 = $this$withTransform_u24lambda_u246$iv$iv2;
                        previousSize$iv$iv3 = previousSize$iv$iv2;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv3;
                        previousSize$iv$iv = previousSize$iv$iv3;
                    }
                }
                DrawContext $this$withTransform_u24lambda_u246$iv$iv5 = $this$withTransform_u24lambda_u246$iv$iv3;
                $this$withTransform_u24lambda_u246$iv$iv5.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv5.setSize-uvyYCjk(previousSize$iv$iv3);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                previousSize$iv$iv = previousSize$iv$iv3;
                $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv3;
            }
        } catch (Throwable th4) {
            th = th4;
            previousSize$iv$iv = previousSize$iv$iv3;
            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv3;
        }
        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
        $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        throw th;
    }

    /* JADX INFO: renamed from: OmegaTileGlyph-JKjFIXU, reason: not valid java name */
    public static final void m174OmegaTileGlyphJKjFIXU(final OmegaGlyphDef icon, final float size, final long tint, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer $composer2 = $composer.startRestartGroup(758233442);
        ComposerKt.sourceInformation($composer2, "C(OmegaTileGlyph)P(!1,1:c#ui.unit.Dp,2:c#ui.graphics.Color)158@8264L29,159@8326L350,159@8298L378:OmegaIcons.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(size) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(758233442, $dirty2, -1, "com.omegabot.ui.OmegaTileGlyph (OmegaIcons.kt:157)");
            }
            $composer2.startReplaceGroup(-1277750023);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaIcons.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = icon.getPaths$app_githubDebug();
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final List paths = (List) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, size);
            $composer2.startReplaceGroup(-1277747718);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaIcons.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 14) == 4) | $composer2.changedInstance(paths) | (($dirty2 & 896) == 256);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaIconsKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return OmegaIconsKt.OmegaTileGlyph_JKjFIXU$lambda$15$lambda$14(icon, paths, tint, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifier, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaIconsKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaIconsKt.OmegaTileGlyph_JKjFIXU$lambda$16(icon, size, tint, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaTileGlyph_JKjFIXU$lambda$15$lambda$14(OmegaGlyphDef $icon, List $paths, long $tint, DrawScope $this$Canvas) throws Throwable {
        long previousSize$iv$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float k = Size.getMinDimension-impl($this$Canvas.getSize-NH-jbRc()) / 24.0f;
        long pivot$iv = Offset.Companion.getZero-F1C5BW0();
        DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$Canvas.getDrawContext();
        long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
        try {
            DrawTransform $this$scale_Fgt4K4Q_u24lambda_u242$iv = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
            $this$scale_Fgt4K4Q_u24lambda_u242$iv.scale-0AR0LA0(k, k, pivot$iv);
            Iterable $this$forEachIndexed$iv = $icon.getParts();
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                try {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        try {
                            CollectionsKt.throwIndexOverflow();
                        } catch (Throwable th) {
                            th = th;
                            previousSize$iv$iv = previousSize$iv$iv2;
                            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            throw th;
                        }
                    }
                    GlyphPart p = (GlyphPart) item$iv;
                    int i = index$iv;
                    Path path = (Path) $paths.get(i);
                    Float strokeWidth = p.getStrokeWidth();
                    long previousSize$iv$iv3 = previousSize$iv$iv2;
                    DrawContext $this$withTransform_u24lambda_u246$iv$iv3 = $this$withTransform_u24lambda_u246$iv$iv2;
                    try {
                        DrawScope.drawPath-LG529CI$default($this$Canvas, path, $tint, 0.0f, new Stroke((strokeWidth != null ? strokeWidth.floatValue() : 1.75f) * 1.25f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                        index$iv = index$iv2;
                        $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv3;
                        previousSize$iv$iv2 = previousSize$iv$iv3;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv3;
                        previousSize$iv$iv = previousSize$iv$iv3;
                        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                    previousSize$iv$iv = previousSize$iv$iv2;
                }
            }
            DrawContext $this$withTransform_u24lambda_u246$iv$iv4 = $this$withTransform_u24lambda_u246$iv$iv2;
            $this$withTransform_u24lambda_u246$iv$iv4.getCanvas().restore();
            $this$withTransform_u24lambda_u246$iv$iv4.setSize-uvyYCjk(previousSize$iv$iv2);
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
            previousSize$iv$iv = previousSize$iv$iv2;
            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
        }
    }
}
