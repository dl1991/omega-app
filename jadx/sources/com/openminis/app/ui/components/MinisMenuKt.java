package com.openminis.app.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.speech.correction.LlmCorrectionStrategy;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.share.ChatShareImageStrips;
import com.openminis.app.ui.chat.share.ChatSharePngWriter;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MinisMenu.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a³\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00032\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a¢\u0006\u0002\b\u001c¢\u0006\u0002\b\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010 \u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010!¨\u0006\""}, d2 = {"MinisMenu", "", "expanded", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "offset", "Landroidx/compose/ui/unit/DpOffset;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "properties", "Landroidx/compose/ui/window/PopupProperties;", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "shadowElevation", "border", "Landroidx/compose/foundation/BorderStroke;", "minWidth", "alignEnd", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "MinisMenu--PrWQFw", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;FZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "MinisMenuDivider", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class MinisMenuKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisMenuDivider$lambda$7(Modifier modifier, int i, int i2, Composer composer, int i3) {
        MinisMenuDivider(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisMenu__PrWQFw$lambda$0(boolean z, Function0 function0, Modifier modifier, long j, ScrollState scrollState, PopupProperties popupProperties, Shape shape, long j2, float f, float f2, BorderStroke borderStroke, float f3, boolean z2, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        m166MinisMenuPrWQFw(z, function0, modifier, j, scrollState, popupProperties, shape, j2, f, f2, borderStroke, f3, z2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisMenu__PrWQFw$lambda$6(boolean z, Function0 function0, Modifier modifier, long j, ScrollState scrollState, PopupProperties popupProperties, Shape shape, long j2, float f, float f2, BorderStroke borderStroke, float f3, boolean z2, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        m166MinisMenuPrWQFw(z, function0, modifier, j, scrollState, popupProperties, shape, j2, f, f2, borderStroke, f3, z2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MinisMenu--PrWQFw, reason: not valid java name */
    public static final void m166MinisMenuPrWQFw(final boolean expanded, final Function0<Unit> function0, Modifier modifier, long offset, ScrollState scrollState, PopupProperties properties, Shape shape, long containerColor, float tonalElevation, float shadowElevation, BorderStroke border, float minWidth, boolean alignEnd, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int $changed1, final int i) {
        long v1$iv$iv;
        ScrollState scrollState2;
        Shape shape2;
        long containerColor2;
        BorderStroke border2;
        Modifier modifier2;
        PopupProperties properties2;
        float tonalElevation2;
        boolean alignEnd2;
        BorderStroke border3;
        float shadowElevation2;
        float minWidth2;
        long containerColor3;
        Shape shape3;
        ScrollState scrollState3;
        long offset2;
        int $dirty;
        int $dirty1;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(function0, "onDismissRequest");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer3 = $composer.startRestartGroup(529233401);
        ComposerKt.sourceInformation($composer3, "C(MinisMenu)P(4,8,6,7:c#ui.unit.DpOffset,10,9,12,2:c#ui.graphics.Color,13:c#ui.unit.Dp,11:c#ui.unit.Dp,1,5:c#ui.unit.Dp)120@6344L7,128@6761L580,141@7349L3341,125@6644L4046:MinisMenu.kt#dpus3e");
        int $dirty2 = $changed;
        int $dirty3 = $changed1;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(expanded) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(offset) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= ((i & 16) == 0 && $composer3.changed(scrollState)) ? 16384 : 8192;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty2 |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty2 |= $composer3.changed(properties) ? 131072 : ChatSharePngWriter.CHUNK;
        }
        if (($changed & 1572864) == 0) {
            $dirty2 |= ((i & 64) == 0 && $composer3.changed(shape)) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= ((i & 128) == 0 && $composer3.changed(containerColor)) ? 8388608 : 4194304;
        }
        int i5 = i & 256;
        if (i5 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(tonalElevation) ? 67108864 : 33554432;
        }
        int i6 = i & 512;
        if (i6 != 0) {
            $dirty2 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty2 |= $composer3.changed(shadowElevation) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty3 |= ((i & ChatShareImageStrips.STRIP) == 0 && $composer3.changed(border)) ? 4 : 2;
        }
        int i7 = i & 2048;
        if (i7 != 0) {
            $dirty3 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty3 |= $composer3.changed(minWidth) ? 32 : 16;
        }
        int i8 = i & LlmCorrectionStrategy.MIN_OUTPUT_TOKENS;
        if (i8 != 0) {
            $dirty3 |= 384;
        } else if (($changed1 & 384) == 0) {
            $dirty3 |= $composer3.changed(alignEnd) ? 256 : 128;
        }
        if ((i & 8192) != 0) {
            $dirty3 |= 3072;
        } else if (($changed1 & 3072) == 0) {
            $dirty3 |= $composer3.changedInstance(function3) ? 2048 : 1024;
        }
        if ((306783379 & $dirty2) == 306783378 && ($dirty3 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier2 = modifier;
            offset2 = offset;
            scrollState3 = scrollState;
            properties2 = properties;
            shape3 = shape;
            containerColor3 = containerColor;
            tonalElevation2 = tonalElevation;
            shadowElevation2 = shadowElevation;
            border3 = border;
            minWidth2 = minWidth;
            alignEnd2 = alignEnd;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "60@2586L21,74@3610L10,74@3643L11,96@4985L10,97@5049L11");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
                if (i3 != 0) {
                    float x$iv = Dp.constructor-impl(0);
                    float y$iv = Dp.constructor-impl(0);
                    long v1$iv$iv2 = Float.floatToRawIntBits(x$iv);
                    long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                    v1$iv$iv = DpOffset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv & 4294967295L));
                } else {
                    v1$iv$iv = offset;
                }
                if ((i & 16) != 0) {
                    scrollState2 = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
                    $dirty2 &= -57345;
                } else {
                    scrollState2 = scrollState;
                }
                PopupProperties properties3 = i4 != 0 ? new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null) : properties;
                if ((i & 64) != 0) {
                    shape2 = (Shape) RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM());
                    $dirty2 &= -3670017;
                } else {
                    shape2 = shape;
                }
                PopupProperties properties4 = properties3;
                if ((i & 128) != 0) {
                    containerColor2 = ChatColorsKt.getChatColors($composer3, 0).isDark() ? MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh-0d7_KjU() : Color.Companion.getWhite-0d7_KjU();
                    $dirty2 &= -29360129;
                } else {
                    v1$iv$iv = v1$iv$iv;
                    containerColor2 = containerColor;
                }
                float tonalElevation3 = i5 != 0 ? Dp.constructor-impl(3) : tonalElevation;
                float shadowElevation3 = i6 != 0 ? Dp.constructor-impl(6) : shadowElevation;
                if ((i & ChatShareImageStrips.STRIP) != 0) {
                    border2 = ChatColorsKt.getChatColors($composer3, 0).isDark() ? BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float) 0.5d), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU()) : BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                    $dirty3 &= -15;
                } else {
                    tonalElevation3 = tonalElevation3;
                    i7 = i7;
                    border2 = border;
                }
                float minWidth3 = i7 != 0 ? Dp.constructor-impl(180) : minWidth;
                if (i8 != 0) {
                    modifier2 = modifier3;
                    properties2 = properties4;
                    tonalElevation2 = tonalElevation3;
                    border3 = border2;
                    shadowElevation2 = shadowElevation3;
                    minWidth2 = minWidth3;
                    alignEnd2 = false;
                    containerColor3 = containerColor2;
                    shape3 = shape2;
                    scrollState3 = scrollState2;
                    offset2 = v1$iv$iv;
                    $dirty = $dirty2;
                    $dirty1 = $dirty3;
                } else {
                    modifier2 = modifier3;
                    properties2 = properties4;
                    tonalElevation2 = tonalElevation3;
                    alignEnd2 = alignEnd;
                    border3 = border2;
                    shadowElevation2 = shadowElevation3;
                    minWidth2 = minWidth3;
                    containerColor3 = containerColor2;
                    shape3 = shape2;
                    scrollState3 = scrollState2;
                    offset2 = v1$iv$iv;
                    $dirty = $dirty2;
                    $dirty1 = $dirty3;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 16) != 0) {
                    $dirty2 &= -57345;
                }
                if ((i & 64) != 0) {
                    $dirty2 &= -3670017;
                }
                if ((i & 128) != 0) {
                    $dirty2 &= -29360129;
                }
                if ((i & ChatShareImageStrips.STRIP) != 0) {
                    $dirty3 &= -15;
                }
                modifier2 = modifier;
                offset2 = offset;
                scrollState3 = scrollState;
                properties2 = properties;
                shape3 = shape;
                containerColor3 = containerColor;
                tonalElevation2 = tonalElevation;
                shadowElevation2 = shadowElevation;
                border3 = border;
                minWidth2 = minWidth;
                alignEnd2 = alignEnd;
                $dirty = $dirty2;
                $dirty1 = $dirty3;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(529233401, $dirty, $dirty1, "com.openminis.app.ui.components.MinisMenu (MinisMenu.kt:110)");
            }
            if (!expanded) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier2;
                    final long j = offset2;
                    final ScrollState scrollState4 = scrollState3;
                    final PopupProperties popupProperties = properties2;
                    final Shape shape4 = shape3;
                    final long j2 = containerColor3;
                    final float f = tonalElevation2;
                    final float f2 = shadowElevation2;
                    final BorderStroke borderStroke = border3;
                    final float f3 = minWidth2;
                    final boolean z = alignEnd2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisMenuKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisMenuKt.MinisMenu__PrWQFw$lambda$0(expanded, function0, modifier4, j, scrollState4, popupProperties, shape4, j2, f, f2, borderStroke, f3, z, function3, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int $dirty4 = $dirty;
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            final int offsetXPx = density.roundToPx-0680j_4(DpOffset.getX-D9Ej5fM(offset2));
            final int offsetYPx = density.roundToPx-0680j_4(DpOffset.getY-D9Ej5fM(offset2));
            final int marginXPx = density.roundToPx-0680j_4(MinisMenuPosition.INSTANCE.m169getHORIZONTAL_MARGIND9Ej5fM());
            final int marginYPx = density.roundToPx-0680j_4(MinisMenuPosition.INSTANCE.m171getVERTICAL_MARGIND9Ej5fM());
            $composer2.startReplaceGroup(-1223508533);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisMenu.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(offsetXPx) | $composer2.changed(offsetYPx) | (($dirty1 & 896) == 256) | $composer2.changed(marginXPx) | $composer2.changed(marginYPx);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                final boolean z2 = alignEnd2;
                Object value$iv = new PopupPositionProvider() { // from class: com.openminis.app.ui.components.MinisMenuKt$MinisMenu$2$1
                    /* JADX INFO: renamed from: calculatePosition-llwVHH4, reason: not valid java name */
                    public long m167calculatePositionllwVHH4(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
                        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
                        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
                        return MinisMenuPosition.INSTANCE.m168computevQeHgkA(anchorBounds, windowSize, popupContentSize, z2, offsetXPx, offsetYPx, marginXPx, marginYPx);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            final boolean z3 = alignEnd2;
            final Modifier modifier5 = modifier2;
            final float f4 = minWidth2;
            final Shape shape5 = shape3;
            final long j3 = containerColor3;
            final float f5 = tonalElevation2;
            final float f6 = shadowElevation2;
            final BorderStroke borderStroke2 = border3;
            final ScrollState scrollState5 = scrollState3;
            AndroidPopup_androidKt.Popup((MinisMenuKt$MinisMenu$2$1) it$iv, function0, properties2, ComposableLambdaKt.rememberComposableLambda(-410185317, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisMenuKt$MinisMenu$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C146@7679L3005,146@7660L3024:MinisMenu.kt#dpus3e");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-410185317, $changed2, -1, "com.openminis.app.ui.components.MinisMenu.<anonymous> (MinisMenu.kt:146)");
                        }
                        final boolean z4 = z3;
                        final Modifier modifier6 = modifier5;
                        final float f7 = f4;
                        final Shape shape6 = shape5;
                        final long j4 = j3;
                        final float f8 = f5;
                        final float f9 = f6;
                        final BorderStroke borderStroke3 = borderStroke2;
                        final ScrollState scrollState6 = scrollState5;
                        final Function3<ColumnScope, Composer, Integer, Unit> function4 = function3;
                        BoxWithConstraintsKt.BoxWithConstraints((Modifier) null, (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-659490319, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisMenuKt$MinisMenu$3.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
                                ComposerKt.sourceInformation($composer5, "C152@8143L71,166@8844L1830,158@8441L2233:MinisMenu.kt#dpus3e");
                                int $dirty5 = $changed3;
                                if (($changed3 & 6) == 0) {
                                    $dirty5 |= $composer5.changed($this$BoxWithConstraints) ? 4 : 2;
                                }
                                int $dirty6 = $dirty5;
                                if (($dirty6 & 19) == 18 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-659490319, $dirty6, -1, "com.openminis.app.ui.components.MinisMenu.<anonymous>.<anonymous> (MinisMenu.kt:147)");
                                }
                                float arg0$iv = $this$BoxWithConstraints.getMaxHeight-D9Ej5fM();
                                float arg0$iv2 = MinisMenuPosition.INSTANCE.m171getVERTICAL_MARGIND9Ej5fM();
                                final float maxMenuHeight = RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl(arg0$iv - Dp.constructor-impl(2 * arg0$iv2))), Dp.box-impl(Dp.constructor-impl(0))).unbox-impl();
                                $composer5.startReplaceGroup(974446860);
                                ComposerKt.sourceInformation($composer5, "CC(remember):MinisMenu.kt#9igjgp");
                                Object it$iv2 = $composer5.rememberedValue();
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                    MutableTransitionState $this$invoke_u24lambda_u241_u24lambda_u240 = new MutableTransitionState(false);
                                    $this$invoke_u24lambda_u241_u24lambda_u240.setTargetState(true);
                                    $composer5.updateRememberedValue($this$invoke_u24lambda_u241_u24lambda_u240);
                                    it$iv2 = $this$invoke_u24lambda_u241_u24lambda_u240;
                                }
                                MutableTransitionState visibleState = (MutableTransitionState) it$iv2;
                                $composer5.endReplaceGroup();
                                long origin = z4 ? TransformOriginKt.TransformOrigin(1.0f, 0.0f) : TransformOriginKt.TransformOrigin(0.0f, 0.0f);
                                EnterTransition enterTransitionPlus = EnterExitTransitionKt.scaleIn-L8ZKh-E(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.85f, origin).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
                                ExitTransition exitTransitionPlus = EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(120, 0, (Easing) null, 6, (Object) null), 0.0f, 0L, 6, (Object) null).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
                                final Modifier modifier7 = modifier6;
                                final float f10 = f7;
                                final Shape shape7 = shape6;
                                final long j5 = j4;
                                final float f11 = f8;
                                final float f12 = f9;
                                final BorderStroke borderStroke4 = borderStroke3;
                                final ScrollState scrollState7 = scrollState6;
                                final Function3<ColumnScope, Composer, Integer, Unit> function5 = function4;
                                AnimatedVisibilityKt.AnimatedVisibility(visibleState, (Modifier) null, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(1907635913, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisMenuKt.MinisMenu.3.1.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer6, int $changed4) {
                                        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
                                        ComposerKt.sourceInformation($composer6, "C187@10232L428,167@8862L1798:MinisMenu.kt#dpus3e");
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1907635913, $changed4, -1, "com.openminis.app.ui.components.MinisMenu.<anonymous>.<anonymous>.<anonymous> (MinisMenu.kt:167)");
                                        }
                                        Modifier modifier8 = SizeKt.heightIn-VpY3zN4$default(SizeKt.widthIn-VpY3zN4(IntrinsicKt.width(modifier7, IntrinsicSize.Max), f10, Dp.constructor-impl(280)), 0.0f, maxMenuHeight, 1, (Object) null);
                                        Shape shape8 = shape7;
                                        long j6 = j5;
                                        float f13 = f11;
                                        float f14 = RangesKt.coerceAtMost(Dp.box-impl(f12), Dp.box-impl(MinisMenuPosition.INSTANCE.m170getMAX_POPUP_SHADOW_ELEVATIOND9Ej5fM())).unbox-impl();
                                        BorderStroke borderStroke5 = borderStroke4;
                                        final ScrollState scrollState8 = scrollState7;
                                        final Function3<ColumnScope, Composer, Integer, Unit> function6 = function5;
                                        SurfaceKt.Surface-T9BRK9s(modifier8, shape8, j6, 0L, f13, f14, borderStroke5, ComposableLambdaKt.rememberComposableLambda(-2136104092, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisMenuKt.MinisMenu.3.1.1.1
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer7, int $changed5) {
                                                Function0 factory$iv$iv$iv;
                                                ComposerKt.sourceInformation($composer7, "C191@10497L145:MinisMenu.kt#dpus3e");
                                                if (($changed5 & 3) != 2 || !$composer7.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-2136104092, $changed5, -1, "com.openminis.app.ui.components.MinisMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisMenu.kt:191)");
                                                    }
                                                    Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, scrollState8, false, (FlingBehavior) null, false, 14, (Object) null);
                                                    Function3<ColumnScope, Composer, Integer, Unit> function7 = function6;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                                    int $changed$iv$iv = (0 << 3) & 112;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                                    CompositionLocalMap localMap$iv$iv = $composer7.getCurrentCompositionLocalMap();
                                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer7, modifier$iv);
                                                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                    if (!($composer7.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    $composer7.startReusableNode();
                                                    if ($composer7.getInserting()) {
                                                        factory$iv$iv$iv = factory$iv$iv$iv2;
                                                        $composer7.createNode(factory$iv$iv$iv);
                                                    } else {
                                                        factory$iv$iv$iv = factory$iv$iv$iv2;
                                                        $composer7.useNode();
                                                    }
                                                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer7);
                                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                                                    }
                                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                                    int i9 = ($changed$iv$iv$iv >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                    function7.invoke(ColumnScopeInstance.INSTANCE, $composer7, Integer.valueOf(((0 >> 6) & 112) | 6));
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    $composer7.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                $composer7.skipToGroupEnd();
                                            }
                                        }, $composer6, 54), $composer6, 12582912, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer5, 54), $composer5, MutableTransitionState.$stable | 199680, 18);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54), $composer4, 3072, 7);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ($dirty4 & 112) | 3072 | (($dirty4 >> 9) & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier6 = modifier2;
            final long j4 = offset2;
            final ScrollState scrollState6 = scrollState3;
            final PopupProperties popupProperties2 = properties2;
            final Shape shape6 = shape3;
            final long j5 = containerColor3;
            final float f7 = tonalElevation2;
            final float f8 = shadowElevation2;
            final BorderStroke borderStroke3 = border3;
            final float f9 = minWidth2;
            final boolean z4 = alignEnd2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisMenuKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisMenuKt.MinisMenu__PrWQFw$lambda$6(expanded, function0, modifier6, j4, scrollState6, popupProperties2, shape6, j5, f7, f8, borderStroke3, f9, z4, function3, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MinisMenuDivider(Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(947813314);
        ComposerKt.sourceInformation($composer2, "C(MinisMenuDivider)272@14113L10,273@14165L166:MinisMenu.kt#dpus3e");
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
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(947813314, $dirty2, -1, "com.openminis.app.ui.components.MinisMenuDivider (MinisMenu.kt:271)");
            }
            long tint = ChatColorsKt.getChatColors($composer2, 0).isDark() ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getBlack-0d7_KjU();
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4(modifier3, Dp.constructor-impl(14), Dp.constructor-impl(4)), Dp.constructor-impl(1), Color.copy-wmQWz5c$default(tint, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisMenuKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return MinisMenuKt.MinisMenuDivider$lambda$7(modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
