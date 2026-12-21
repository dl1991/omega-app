package com.openminis.app.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MinisButton.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u008f\u0001\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a\u008f\u0001\u0010\"\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a\u008f\u0001\u0010#\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a\u008f\u0001\u0010$\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a\u008f\u0001\u0010%\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a\u008f\u0001\u0010&\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"MinisButtonHeight", "Landroidx/compose/ui/unit/Dp;", "getMinisButtonHeight", "()F", "F", "MinisSmallButtonHeight", "getMinisSmallButtonHeight", "SmallButtonContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "MinisButton", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/ButtonColors;", "elevation", "Landroidx/compose/material3/ButtonElevation;", OutlinedTextFieldKt.BorderId, "Landroidx/compose/foundation/BorderStroke;", "contentPadding", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MinisOutlinedButton", "MinisTextButton", "MinisSmallButton", "MinisSmallOutlinedButton", "MinisSmallTextButton", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MinisButtonKt {
    private static final float MinisButtonHeight = Dp.m7946constructorimpl(48);
    private static final float MinisSmallButtonHeight = Dp.m7946constructorimpl(32);
    private static final PaddingValues SmallButtonContentPadding = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(4));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisButton$lambda$1(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Function3 function3, int i, int i2, Composer composer, int i3) {
        MinisButton(function0, modifier, z, shape, buttonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisOutlinedButton$lambda$3(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Function3 function3, int i, int i2, Composer composer, int i3) {
        MinisOutlinedButton(function0, modifier, z, shape, buttonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSmallButton$lambda$7(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Function3 function3, int i, int i2, Composer composer, int i3) {
        MinisSmallButton(function0, modifier, z, shape, buttonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSmallOutlinedButton$lambda$9(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Function3 function3, int i, int i2, Composer composer, int i3) {
        MinisSmallOutlinedButton(function0, modifier, z, shape, buttonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSmallTextButton$lambda$11(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Function3 function3, int i, int i2, Composer composer, int i3) {
        MinisSmallTextButton(function0, modifier, z, shape, buttonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisTextButton$lambda$5(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Function3 function3, int i, int i2, Composer composer, int i3) {
        MinisTextButton(function0, modifier, z, shape, buttonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final float getMinisButtonHeight() {
        return MinisButtonHeight;
    }

    public static final float getMinisSmallButtonHeight() {
        return MinisSmallButtonHeight;
    }

    public static final void MinisButton(final Function0<Unit> onClick, Modifier modifier, boolean enabled, Shape shape, ButtonColors colors, ButtonElevation elevation, BorderStroke border, PaddingValues contentPadding, MutableInteractionSource interactionSource, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Shape shape2;
        ButtonColors buttonColors;
        BorderStroke borderStroke;
        PaddingValues paddingValues;
        MutableInteractionSource mutableInteractionSource;
        boolean enabled2;
        Shape shape3;
        int $dirty;
        ButtonColors colors2;
        ButtonElevation elevation2;
        PaddingValues contentPadding2;
        ButtonElevation elevation3;
        BorderStroke border2;
        PaddingValues contentPadding3;
        Modifier modifier2;
        int $dirty2;
        MutableInteractionSource interactionSource2;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer3 = $composer.startRestartGroup(-1481744035);
        ComposerKt.sourceInformation($composer3, "C(MinisButton)P(8,7,5,9,1,4!1,3,6)46@1977L392:MinisButton.kt#dpus3e");
        int $dirty3 = $changed;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changedInstance(onClick) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changed(modifier) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty3 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty3 |= $composer3.changed(enabled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                shape2 = shape;
                int i4 = $composer3.changed(shape2) ? 2048 : 1024;
                $dirty3 |= i4;
            } else {
                shape2 = shape;
            }
            $dirty3 |= i4;
        } else {
            shape2 = shape;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            if ((i & 16) == 0) {
                buttonColors = colors;
                int i5 = $composer3.changed(buttonColors) ? 16384 : 8192;
                $dirty3 |= i5;
            } else {
                buttonColors = colors;
            }
            $dirty3 |= i5;
        } else {
            buttonColors = colors;
        }
        if ((196608 & $changed) == 0) {
            $dirty3 |= ((i & 32) == 0 && $composer3.changed(elevation)) ? 131072 : 65536;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty3 |= 1572864;
            borderStroke = border;
        } else if ((1572864 & $changed) == 0) {
            borderStroke = border;
            $dirty3 |= $composer3.changed(borderStroke) ? 1048576 : 524288;
        } else {
            borderStroke = border;
        }
        if (($changed & 12582912) == 0) {
            if ((i & 128) == 0) {
                paddingValues = contentPadding;
                int i7 = $composer3.changed(paddingValues) ? 8388608 : 4194304;
                $dirty3 |= i7;
            } else {
                paddingValues = contentPadding;
            }
            $dirty3 |= i7;
        } else {
            paddingValues = contentPadding;
        }
        int i8 = i & 256;
        if (i8 != 0) {
            $dirty3 |= 100663296;
            mutableInteractionSource = interactionSource;
        } else if (($changed & 100663296) == 0) {
            mutableInteractionSource = interactionSource;
            $dirty3 |= $composer3.changed(mutableInteractionSource) ? 67108864 : 33554432;
        } else {
            mutableInteractionSource = interactionSource;
        }
        if ((i & 512) != 0) {
            $dirty3 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty3 |= $composer3.changedInstance(content) ? 536870912 : 268435456;
        }
        if ((306783379 & $dirty3) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            enabled2 = enabled;
            elevation3 = elevation;
            shape3 = shape2;
            colors2 = buttonColors;
            border2 = borderStroke;
            interactionSource2 = mutableInteractionSource;
            contentPadding3 = paddingValues;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "38@1632L5,39@1681L14,40@1746L17");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier;
                enabled2 = i3 != 0 ? true : enabled;
                if ((i & 8) != 0) {
                    $dirty3 &= -7169;
                    shape3 = ButtonDefaults.INSTANCE.getShape($composer3, ButtonDefaults.$stable);
                } else {
                    shape3 = shape2;
                }
                if ((i & 16) != 0) {
                    $dirty = $dirty3 & (-57345);
                    colors2 = ButtonDefaults.INSTANCE.buttonColors($composer3, ButtonDefaults.$stable);
                } else {
                    $dirty = $dirty3;
                    colors2 = buttonColors;
                }
                if ((i & 32) != 0) {
                    elevation2 = ButtonDefaults.INSTANCE.m2342buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer3, ButtonDefaults.$stable << 15, 31);
                    $dirty &= -458753;
                } else {
                    elevation2 = elevation;
                }
                BorderStroke border3 = i6 != 0 ? null : border;
                if ((i & 128) != 0) {
                    contentPadding2 = ButtonDefaults.INSTANCE.getContentPadding();
                    $dirty &= -29360129;
                } else {
                    contentPadding2 = paddingValues;
                }
                if (i8 != 0) {
                    elevation3 = elevation2;
                    border2 = border3;
                    contentPadding3 = contentPadding2;
                    modifier2 = modifier4;
                    $dirty2 = $dirty;
                    interactionSource2 = null;
                } else {
                    elevation3 = elevation2;
                    border2 = border3;
                    contentPadding3 = contentPadding2;
                    modifier2 = modifier4;
                    $dirty2 = $dirty;
                    interactionSource2 = interactionSource;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty3 &= -7169;
                }
                if ((i & 16) != 0) {
                    $dirty3 &= -57345;
                }
                if ((i & 32) != 0) {
                    $dirty3 &= -458753;
                }
                if ((i & 128) != 0) {
                    enabled2 = enabled;
                    elevation3 = elevation;
                    shape3 = shape2;
                    colors2 = buttonColors;
                    border2 = borderStroke;
                    interactionSource2 = mutableInteractionSource;
                    contentPadding3 = paddingValues;
                    modifier2 = modifier;
                    $dirty2 = $dirty3 & (-29360129);
                } else {
                    enabled2 = enabled;
                    elevation3 = elevation;
                    shape3 = shape2;
                    colors2 = buttonColors;
                    border2 = borderStroke;
                    interactionSource2 = mutableInteractionSource;
                    contentPadding3 = paddingValues;
                    modifier2 = modifier;
                    $dirty2 = $dirty3;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1481744035, $dirty2, -1, "com.openminis.app.ui.components.MinisButton (MinisButton.kt:45)");
            }
            Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(modifier2, MinisButtonHeight, 0.0f, 2, null);
            $composer3.startReplaceGroup(319316502);
            ComposerKt.sourceInformation($composer3, "55@2296L39");
            if (interactionSource2 == null) {
                $composer3.startReplaceGroup(319317153);
                ComposerKt.sourceInformation($composer3, "CC(remember):MinisButton.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                mutableInteractionSource2 = (MutableInteractionSource) it$iv;
            } else {
                mutableInteractionSource2 = interactionSource2;
            }
            $composer3.endReplaceGroup();
            modifier3 = modifier2;
            $composer2 = $composer3;
            ButtonKt.Button(onClick, modifierM875heightInVpY3zN4$default, enabled2, shape3, colors2, elevation3, border2, contentPadding3, mutableInteractionSource2, content, $composer3, ($dirty2 & 14) | ($dirty2 & 896) | ($dirty2 & 7168) | (57344 & $dirty2) | (458752 & $dirty2) | (3670016 & $dirty2) | (29360128 & $dirty2) | (1879048192 & $dirty2), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z = enabled2;
            final Shape shape4 = shape3;
            final ButtonColors buttonColors2 = colors2;
            final ButtonElevation buttonElevation = elevation3;
            final BorderStroke borderStroke2 = border2;
            final PaddingValues paddingValues2 = contentPadding3;
            final MutableInteractionSource mutableInteractionSource3 = interactionSource2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisButtonKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisButtonKt.MinisButton$lambda$1(onClick, modifier5, z, shape4, buttonColors2, buttonElevation, borderStroke2, paddingValues2, mutableInteractionSource3, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MinisOutlinedButton(final Function0<Unit> onClick, Modifier modifier, boolean enabled, Shape shape, ButtonColors colors, ButtonElevation elevation, BorderStroke border, PaddingValues contentPadding, MutableInteractionSource interactionSource, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        boolean z;
        Shape shape2;
        ButtonColors buttonColors;
        ButtonElevation buttonElevation;
        Shape shape3;
        ButtonColors colors2;
        BorderStroke border2;
        PaddingValues contentPadding2;
        MutableInteractionSource interactionSource2;
        Modifier modifier2;
        boolean enabled2;
        Shape shape4;
        ButtonColors colors3;
        ButtonElevation elevation2;
        BorderStroke border3;
        PaddingValues contentPadding3;
        int $dirty;
        MutableInteractionSource mutableInteractionSource;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer3 = $composer.startRestartGroup(-51688165);
        ComposerKt.sourceInformation($composer3, "C(MinisOutlinedButton)P(8,7,5,9,1,4!1,3,6)73@2916L400:MinisButton.kt#dpus3e");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(onClick) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty2 |= 384;
            z = enabled;
        } else if (($changed & 384) == 0) {
            z = enabled;
            $dirty2 |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = enabled;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                shape2 = shape;
                int i4 = $composer3.changed(shape2) ? 2048 : 1024;
                $dirty2 |= i4;
            } else {
                shape2 = shape;
            }
            $dirty2 |= i4;
        } else {
            shape2 = shape;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            if ((i & 16) == 0) {
                buttonColors = colors;
                int i5 = $composer3.changed(buttonColors) ? 16384 : 8192;
                $dirty2 |= i5;
            } else {
                buttonColors = colors;
            }
            $dirty2 |= i5;
        } else {
            buttonColors = colors;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            buttonElevation = elevation;
        } else if ((196608 & $changed) == 0) {
            buttonElevation = elevation;
            $dirty2 |= $composer3.changed(buttonElevation) ? 131072 : 65536;
        } else {
            buttonElevation = elevation;
        }
        if (($changed & 1572864) == 0) {
            $dirty2 |= ((i & 64) == 0 && $composer3.changed(border)) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= ((i & 128) == 0 && $composer3.changed(contentPadding)) ? 8388608 : 4194304;
        }
        int i7 = i & 256;
        if (i7 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(interactionSource) ? 67108864 : 33554432;
        }
        if ((i & 512) != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changedInstance(content) ? 536870912 : 268435456;
        }
        if ((306783379 & $dirty2) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            border3 = border;
            contentPadding3 = contentPadding;
            interactionSource2 = interactionSource;
            enabled2 = z;
            shape4 = shape2;
            colors3 = buttonColors;
            elevation2 = buttonElevation;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "65@2533L13,66@2590L22,68@2697L39");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier;
                boolean enabled3 = i3 != 0 ? true : z;
                if ((i & 8) != 0) {
                    shape3 = ButtonDefaults.INSTANCE.getOutlinedShape($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i & 16) != 0) {
                    colors2 = ButtonDefaults.INSTANCE.outlinedButtonColors($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -57345;
                } else {
                    colors2 = buttonColors;
                }
                ButtonElevation elevation3 = i6 != 0 ? null : buttonElevation;
                if ((i & 64) != 0) {
                    border2 = ButtonDefaults.INSTANCE.outlinedButtonBorder(enabled3, $composer3, (($dirty2 >> 6) & 14) | (ButtonDefaults.$stable << 3), 0);
                    $dirty2 &= -3670017;
                } else {
                    border2 = border;
                }
                if ((i & 128) != 0) {
                    contentPadding2 = ButtonDefaults.INSTANCE.getContentPadding();
                    $dirty2 &= -29360129;
                } else {
                    contentPadding2 = contentPadding;
                }
                if (i7 != 0) {
                    interactionSource2 = null;
                    modifier2 = modifier4;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border3 = border2;
                    contentPadding3 = contentPadding2;
                    $dirty = $dirty2;
                } else {
                    interactionSource2 = interactionSource;
                    modifier2 = modifier4;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border3 = border2;
                    contentPadding3 = contentPadding2;
                    $dirty = $dirty2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty2 &= -7169;
                }
                if ((i & 16) != 0) {
                    $dirty2 &= -57345;
                }
                if ((i & 64) != 0) {
                    $dirty2 &= -3670017;
                }
                if ((i & 128) != 0) {
                    border3 = border;
                    contentPadding3 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2 & (-29360129);
                    enabled2 = z;
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                } else {
                    border3 = border;
                    contentPadding3 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2;
                    enabled2 = z;
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-51688165, $dirty, -1, "com.openminis.app.ui.components.MinisOutlinedButton (MinisButton.kt:72)");
            }
            Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(modifier2, MinisButtonHeight, 0.0f, 2, null);
            $composer3.startReplaceGroup(372994808);
            ComposerKt.sourceInformation($composer3, "82@3243L39");
            if (interactionSource2 == null) {
                $composer3.startReplaceGroup(372995459);
                ComposerKt.sourceInformation($composer3, "CC(remember):MinisButton.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                mutableInteractionSource = (MutableInteractionSource) it$iv;
            } else {
                mutableInteractionSource = interactionSource2;
            }
            $composer3.endReplaceGroup();
            modifier3 = modifier2;
            $composer2 = $composer3;
            ButtonKt.OutlinedButton(onClick, modifierM875heightInVpY3zN4$default, enabled2, shape4, colors3, elevation2, border3, contentPadding3, mutableInteractionSource, content, $composer3, ($dirty & 14) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty) | (458752 & $dirty) | (3670016 & $dirty) | (29360128 & $dirty) | (1879048192 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = enabled2;
            final Shape shape5 = shape4;
            final ButtonColors buttonColors2 = colors3;
            final ButtonElevation buttonElevation2 = elevation2;
            final BorderStroke borderStroke = border3;
            final PaddingValues paddingValues = contentPadding3;
            final MutableInteractionSource mutableInteractionSource2 = interactionSource2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisButtonKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisButtonKt.MinisOutlinedButton$lambda$3(onClick, modifier5, z2, shape5, buttonColors2, buttonElevation2, borderStroke, paddingValues, mutableInteractionSource2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MinisTextButton(final Function0<Unit> onClick, Modifier modifier, boolean enabled, Shape shape, ButtonColors colors, ButtonElevation elevation, BorderStroke border, PaddingValues contentPadding, MutableInteractionSource interactionSource, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        boolean z;
        Shape shape2;
        ButtonColors buttonColors;
        ButtonElevation buttonElevation;
        Shape shape3;
        ButtonColors colors2;
        PaddingValues contentPadding2;
        MutableInteractionSource interactionSource2;
        Modifier modifier2;
        boolean enabled2;
        Shape shape4;
        ButtonColors colors3;
        ButtonElevation elevation2;
        BorderStroke border2;
        PaddingValues contentPadding3;
        int $dirty;
        MutableInteractionSource mutableInteractionSource;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer3 = $composer.startRestartGroup(-1572020816);
        ComposerKt.sourceInformation($composer3, "C(MinisTextButton)P(8,7,5,9,1,4!1,3,6)100@3811L396:MinisButton.kt#dpus3e");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(onClick) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty2 |= 384;
            z = enabled;
        } else if (($changed & 384) == 0) {
            z = enabled;
            $dirty2 |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = enabled;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                shape2 = shape;
                int i4 = $composer3.changed(shape2) ? 2048 : 1024;
                $dirty2 |= i4;
            } else {
                shape2 = shape;
            }
            $dirty2 |= i4;
        } else {
            shape2 = shape;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            if ((i & 16) == 0) {
                buttonColors = colors;
                int i5 = $composer3.changed(buttonColors) ? 16384 : 8192;
                $dirty2 |= i5;
            } else {
                buttonColors = colors;
            }
            $dirty2 |= i5;
        } else {
            buttonColors = colors;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            buttonElevation = elevation;
        } else if ((196608 & $changed) == 0) {
            buttonElevation = elevation;
            $dirty2 |= $composer3.changed(buttonElevation) ? 131072 : 65536;
        } else {
            buttonElevation = elevation;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changed(border) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= ((i & 128) == 0 && $composer3.changed(contentPadding)) ? 8388608 : 4194304;
        }
        int i8 = i & 256;
        if (i8 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(interactionSource) ? 67108864 : 33554432;
        }
        if ((i & 512) != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changedInstance(content) ? 536870912 : 268435456;
        }
        if ((306783379 & $dirty2) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            border2 = border;
            contentPadding3 = contentPadding;
            interactionSource2 = interactionSource;
            enabled2 = z;
            shape4 = shape2;
            colors3 = buttonColors;
            elevation2 = buttonElevation;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "92@3476L9,93@3529L18");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier;
                boolean enabled3 = i3 != 0 ? true : z;
                if ((i & 8) != 0) {
                    shape3 = ButtonDefaults.INSTANCE.getTextShape($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i & 16) != 0) {
                    colors2 = ButtonDefaults.INSTANCE.textButtonColors($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -57345;
                } else {
                    colors2 = buttonColors;
                }
                ButtonElevation elevation3 = i6 != 0 ? null : buttonElevation;
                BorderStroke border3 = i7 != 0 ? null : border;
                if ((i & 128) != 0) {
                    contentPadding2 = ButtonDefaults.INSTANCE.getTextButtonContentPadding();
                    $dirty2 &= -29360129;
                } else {
                    contentPadding2 = contentPadding;
                }
                if (i8 != 0) {
                    interactionSource2 = null;
                    modifier2 = modifier4;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border2 = border3;
                    contentPadding3 = contentPadding2;
                    $dirty = $dirty2;
                } else {
                    interactionSource2 = interactionSource;
                    modifier2 = modifier4;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border2 = border3;
                    contentPadding3 = contentPadding2;
                    $dirty = $dirty2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty2 &= -7169;
                }
                if ((i & 16) != 0) {
                    $dirty2 &= -57345;
                }
                if ((i & 128) != 0) {
                    border2 = border;
                    contentPadding3 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2 & (-29360129);
                    enabled2 = z;
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                } else {
                    border2 = border;
                    contentPadding3 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2;
                    enabled2 = z;
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1572020816, $dirty, -1, "com.openminis.app.ui.components.MinisTextButton (MinisButton.kt:99)");
            }
            Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(modifier2, MinisButtonHeight, 0.0f, 2, null);
            $composer3.startReplaceGroup(338546723);
            ComposerKt.sourceInformation($composer3, "109@4134L39");
            if (interactionSource2 == null) {
                $composer3.startReplaceGroup(338547374);
                ComposerKt.sourceInformation($composer3, "CC(remember):MinisButton.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                mutableInteractionSource = (MutableInteractionSource) it$iv;
            } else {
                mutableInteractionSource = interactionSource2;
            }
            $composer3.endReplaceGroup();
            modifier3 = modifier2;
            $composer2 = $composer3;
            ButtonKt.TextButton(onClick, modifierM875heightInVpY3zN4$default, enabled2, shape4, colors3, elevation2, border2, contentPadding3, mutableInteractionSource, content, $composer3, ($dirty & 14) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty) | (458752 & $dirty) | (3670016 & $dirty) | (29360128 & $dirty) | (1879048192 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = enabled2;
            final Shape shape5 = shape4;
            final ButtonColors buttonColors2 = colors3;
            final ButtonElevation buttonElevation2 = elevation2;
            final BorderStroke borderStroke = border2;
            final PaddingValues paddingValues = contentPadding3;
            final MutableInteractionSource mutableInteractionSource2 = interactionSource2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisButtonKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisButtonKt.MinisTextButton$lambda$5(onClick, modifier5, z2, shape5, buttonColors2, buttonElevation2, borderStroke, paddingValues, mutableInteractionSource2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MinisSmallButton(final Function0<Unit> onClick, Modifier modifier, boolean enabled, Shape shape, ButtonColors colors, ButtonElevation elevation, BorderStroke border, PaddingValues contentPadding, MutableInteractionSource interactionSource, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        boolean z;
        Shape shape2;
        ButtonColors buttonColors;
        BorderStroke borderStroke;
        MutableInteractionSource mutableInteractionSource;
        boolean enabled2;
        Shape shape3;
        int $dirty;
        ButtonColors colors2;
        ButtonElevation elevation2;
        Modifier modifier2;
        ButtonElevation elevation3;
        BorderStroke border2;
        PaddingValues contentPadding2;
        int $dirty2;
        MutableInteractionSource interactionSource2;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer3 = $composer.startRestartGroup(1107530290);
        ComposerKt.sourceInformation($composer3, "C(MinisSmallButton)P(8,7,5,9,1,4!1,3,6)130@4904L474:MinisButton.kt#dpus3e");
        int $dirty3 = $changed;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changedInstance(onClick) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changed(modifier) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty3 |= 384;
            z = enabled;
        } else if (($changed & 384) == 0) {
            z = enabled;
            $dirty3 |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = enabled;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                shape2 = shape;
                int i4 = $composer3.changed(shape2) ? 2048 : 1024;
                $dirty3 |= i4;
            } else {
                shape2 = shape;
            }
            $dirty3 |= i4;
        } else {
            shape2 = shape;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            if ((i & 16) == 0) {
                buttonColors = colors;
                int i5 = $composer3.changed(buttonColors) ? 16384 : 8192;
                $dirty3 |= i5;
            } else {
                buttonColors = colors;
            }
            $dirty3 |= i5;
        } else {
            buttonColors = colors;
        }
        if ((196608 & $changed) == 0) {
            $dirty3 |= ((i & 32) == 0 && $composer3.changed(elevation)) ? 131072 : 65536;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty3 |= 1572864;
            borderStroke = border;
        } else if ((1572864 & $changed) == 0) {
            borderStroke = border;
            $dirty3 |= $composer3.changed(borderStroke) ? 1048576 : 524288;
        } else {
            borderStroke = border;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty3 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty3 |= $composer3.changed(contentPadding) ? 8388608 : 4194304;
        }
        int i8 = i & 256;
        if (i8 != 0) {
            $dirty3 |= 100663296;
            mutableInteractionSource = interactionSource;
        } else if (($changed & 100663296) == 0) {
            mutableInteractionSource = interactionSource;
            $dirty3 |= $composer3.changed(mutableInteractionSource) ? 67108864 : 33554432;
        } else {
            mutableInteractionSource = interactionSource;
        }
        if ((i & 512) != 0) {
            $dirty3 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty3 |= $composer3.changedInstance(content) ? 536870912 : 268435456;
        }
        if ((306783379 & $dirty3) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            elevation3 = elevation;
            contentPadding2 = contentPadding;
            enabled2 = z;
            shape3 = shape2;
            colors2 = buttonColors;
            border2 = borderStroke;
            interactionSource2 = mutableInteractionSource;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "122@4563L5,123@4612L14,124@4677L17");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier;
                enabled2 = i3 != 0 ? true : z;
                if ((i & 8) != 0) {
                    $dirty3 &= -7169;
                    shape3 = ButtonDefaults.INSTANCE.getShape($composer3, ButtonDefaults.$stable);
                } else {
                    shape3 = shape2;
                }
                if ((i & 16) != 0) {
                    $dirty = $dirty3 & (-57345);
                    colors2 = ButtonDefaults.INSTANCE.buttonColors($composer3, ButtonDefaults.$stable);
                } else {
                    $dirty = $dirty3;
                    colors2 = buttonColors;
                }
                if ((i & 32) != 0) {
                    elevation2 = ButtonDefaults.INSTANCE.m2342buttonElevationR_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer3, ButtonDefaults.$stable << 15, 31);
                    $dirty &= -458753;
                } else {
                    elevation2 = elevation;
                }
                BorderStroke border3 = i6 != 0 ? null : border;
                PaddingValues contentPadding3 = i7 != 0 ? SmallButtonContentPadding : contentPadding;
                if (i8 != 0) {
                    modifier2 = modifier4;
                    elevation3 = elevation2;
                    border2 = border3;
                    contentPadding2 = contentPadding3;
                    $dirty2 = $dirty;
                    interactionSource2 = null;
                } else {
                    modifier2 = modifier4;
                    elevation3 = elevation2;
                    border2 = border3;
                    contentPadding2 = contentPadding3;
                    $dirty2 = $dirty;
                    interactionSource2 = interactionSource;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty3 &= -7169;
                }
                if ((i & 16) != 0) {
                    $dirty3 &= -57345;
                }
                if ((i & 32) != 0) {
                    modifier2 = modifier;
                    elevation3 = elevation;
                    contentPadding2 = contentPadding;
                    enabled2 = z;
                    shape3 = shape2;
                    colors2 = buttonColors;
                    border2 = borderStroke;
                    interactionSource2 = mutableInteractionSource;
                    $dirty2 = $dirty3 & (-458753);
                } else {
                    modifier2 = modifier;
                    elevation3 = elevation;
                    contentPadding2 = contentPadding;
                    enabled2 = z;
                    shape3 = shape2;
                    colors2 = buttonColors;
                    border2 = borderStroke;
                    interactionSource2 = mutableInteractionSource;
                    $dirty2 = $dirty3;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1107530290, $dirty2, -1, "com.openminis.app.ui.components.MinisSmallButton (MinisButton.kt:129)");
            }
            Modifier modifierM872defaultMinSizeVpY3zN4$default = SizeKt.m872defaultMinSizeVpY3zN4$default(SizeKt.m875heightInVpY3zN4$default(modifier2, MinisSmallButtonHeight, 0.0f, 2, null), 0.0f, MinisSmallButtonHeight, 1, null);
            $composer3.startReplaceGroup(-1810885683);
            ComposerKt.sourceInformation($composer3, "141@5305L39");
            if (interactionSource2 == null) {
                $composer3.startReplaceGroup(-1810885032);
                ComposerKt.sourceInformation($composer3, "CC(remember):MinisButton.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                mutableInteractionSource2 = (MutableInteractionSource) it$iv;
            } else {
                mutableInteractionSource2 = interactionSource2;
            }
            $composer3.endReplaceGroup();
            modifier3 = modifier2;
            $composer2 = $composer3;
            ButtonKt.Button(onClick, modifierM872defaultMinSizeVpY3zN4$default, enabled2, shape3, colors2, elevation3, border2, contentPadding2, mutableInteractionSource2, content, $composer3, ($dirty2 & 14) | ($dirty2 & 896) | ($dirty2 & 7168) | (57344 & $dirty2) | (458752 & $dirty2) | (3670016 & $dirty2) | (29360128 & $dirty2) | (1879048192 & $dirty2), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = enabled2;
            final Shape shape4 = shape3;
            final ButtonColors buttonColors2 = colors2;
            final ButtonElevation buttonElevation = elevation3;
            final BorderStroke borderStroke2 = border2;
            final PaddingValues paddingValues = contentPadding2;
            final MutableInteractionSource mutableInteractionSource3 = interactionSource2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisButtonKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisButtonKt.MinisSmallButton$lambda$7(onClick, modifier5, z2, shape4, buttonColors2, buttonElevation, borderStroke2, paddingValues, mutableInteractionSource3, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MinisSmallOutlinedButton(final Function0<Unit> onClick, Modifier modifier, boolean enabled, Shape shape, ButtonColors colors, ButtonElevation elevation, BorderStroke border, PaddingValues contentPadding, MutableInteractionSource interactionSource, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Shape shape2;
        ButtonColors buttonColors;
        ButtonElevation buttonElevation;
        Shape shape3;
        ButtonColors colors2;
        BorderStroke border2;
        MutableInteractionSource interactionSource2;
        PaddingValues contentPadding2;
        int $dirty;
        Modifier modifier2;
        boolean enabled2;
        Shape shape4;
        ButtonColors colors3;
        ButtonElevation elevation2;
        BorderStroke border3;
        MutableInteractionSource mutableInteractionSource;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer3 = $composer.startRestartGroup(-1543448336);
        ComposerKt.sourceInformation($composer3, "C(MinisSmallOutlinedButton)P(8,7,5,9,1,4!1,3,6)159@5926L482:MinisButton.kt#dpus3e");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(onClick) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(enabled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                shape2 = shape;
                int i4 = $composer3.changed(shape2) ? 2048 : 1024;
                $dirty2 |= i4;
            } else {
                shape2 = shape;
            }
            $dirty2 |= i4;
        } else {
            shape2 = shape;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            if ((i & 16) == 0) {
                buttonColors = colors;
                int i5 = $composer3.changed(buttonColors) ? 16384 : 8192;
                $dirty2 |= i5;
            } else {
                buttonColors = colors;
            }
            $dirty2 |= i5;
        } else {
            buttonColors = colors;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            buttonElevation = elevation;
        } else if ((196608 & $changed) == 0) {
            buttonElevation = elevation;
            $dirty2 |= $composer3.changed(buttonElevation) ? 131072 : 65536;
        } else {
            buttonElevation = elevation;
        }
        if (($changed & 1572864) == 0) {
            $dirty2 |= ((i & 64) == 0 && $composer3.changed(border)) ? 1048576 : 524288;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(contentPadding) ? 8388608 : 4194304;
        }
        int i8 = i & 256;
        if (i8 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(interactionSource) ? 67108864 : 33554432;
        }
        if ((i & 512) != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changedInstance(content) ? 536870912 : 268435456;
        }
        if ((306783379 & $dirty2) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            enabled2 = enabled;
            border3 = border;
            contentPadding2 = contentPadding;
            interactionSource2 = interactionSource;
            shape4 = shape2;
            colors3 = buttonColors;
            elevation2 = buttonElevation;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "151@5547L13,152@5604L22,154@5711L39");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier;
                boolean enabled3 = i3 != 0 ? true : enabled;
                if ((i & 8) != 0) {
                    shape3 = ButtonDefaults.INSTANCE.getOutlinedShape($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i & 16) != 0) {
                    colors2 = ButtonDefaults.INSTANCE.outlinedButtonColors($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -57345;
                } else {
                    colors2 = buttonColors;
                }
                ButtonElevation elevation3 = i6 != 0 ? null : buttonElevation;
                if ((i & 64) != 0) {
                    border2 = ButtonDefaults.INSTANCE.outlinedButtonBorder(enabled3, $composer3, (($dirty2 >> 6) & 14) | (ButtonDefaults.$stable << 3), 0);
                    $dirty2 &= -3670017;
                } else {
                    border2 = border;
                }
                PaddingValues contentPadding3 = i7 != 0 ? SmallButtonContentPadding : contentPadding;
                if (i8 != 0) {
                    contentPadding2 = contentPadding3;
                    $dirty = $dirty2;
                    modifier2 = modifier4;
                    interactionSource2 = null;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border3 = border2;
                } else {
                    interactionSource2 = interactionSource;
                    contentPadding2 = contentPadding3;
                    $dirty = $dirty2;
                    modifier2 = modifier4;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border3 = border2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty2 &= -7169;
                }
                if ((i & 16) != 0) {
                    $dirty2 &= -57345;
                }
                if ((i & 64) != 0) {
                    enabled2 = enabled;
                    border3 = border;
                    contentPadding2 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2 & (-3670017);
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                } else {
                    enabled2 = enabled;
                    border3 = border;
                    contentPadding2 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2;
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1543448336, $dirty, -1, "com.openminis.app.ui.components.MinisSmallOutlinedButton (MinisButton.kt:158)");
            }
            Modifier modifierM872defaultMinSizeVpY3zN4$default = SizeKt.m872defaultMinSizeVpY3zN4$default(SizeKt.m875heightInVpY3zN4$default(modifier2, MinisSmallButtonHeight, 0.0f, 2, null), 0.0f, MinisSmallButtonHeight, 1, null);
            $composer3.startReplaceGroup(-497571825);
            ComposerKt.sourceInformation($composer3, "170@6335L39");
            if (interactionSource2 == null) {
                $composer3.startReplaceGroup(-497571174);
                ComposerKt.sourceInformation($composer3, "CC(remember):MinisButton.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                mutableInteractionSource = (MutableInteractionSource) it$iv;
            } else {
                mutableInteractionSource = interactionSource2;
            }
            $composer3.endReplaceGroup();
            modifier3 = modifier2;
            $composer2 = $composer3;
            ButtonKt.OutlinedButton(onClick, modifierM872defaultMinSizeVpY3zN4$default, enabled2, shape4, colors3, elevation2, border3, contentPadding2, mutableInteractionSource, content, $composer3, ($dirty & 14) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty) | (458752 & $dirty) | (3670016 & $dirty) | (29360128 & $dirty) | (1879048192 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z = enabled2;
            final Shape shape5 = shape4;
            final ButtonColors buttonColors2 = colors3;
            final ButtonElevation buttonElevation2 = elevation2;
            final BorderStroke borderStroke = border3;
            final PaddingValues paddingValues = contentPadding2;
            final MutableInteractionSource mutableInteractionSource2 = interactionSource2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisButtonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisButtonKt.MinisSmallOutlinedButton$lambda$9(onClick, modifier5, z, shape5, buttonColors2, buttonElevation2, borderStroke, paddingValues, mutableInteractionSource2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MinisSmallTextButton(final Function0<Unit> onClick, Modifier modifier, boolean enabled, Shape shape, ButtonColors colors, ButtonElevation elevation, BorderStroke border, PaddingValues contentPadding, MutableInteractionSource interactionSource, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Shape shape2;
        ButtonColors buttonColors;
        ButtonElevation buttonElevation;
        Shape shape3;
        ButtonColors colors2;
        MutableInteractionSource interactionSource2;
        PaddingValues contentPadding2;
        int $dirty;
        Modifier modifier2;
        boolean enabled2;
        Shape shape4;
        ButtonColors colors3;
        ButtonElevation elevation2;
        BorderStroke border2;
        MutableInteractionSource mutableInteractionSource;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer3 = $composer.startRestartGroup(-1169974267);
        ComposerKt.sourceInformation($composer3, "C(MinisSmallTextButton)P(8,7,5,9,1,4!1,3,6)188@6894L478:MinisButton.kt#dpus3e");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(onClick) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(enabled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                shape2 = shape;
                int i4 = $composer3.changed(shape2) ? 2048 : 1024;
                $dirty2 |= i4;
            } else {
                shape2 = shape;
            }
            $dirty2 |= i4;
        } else {
            shape2 = shape;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            if ((i & 16) == 0) {
                buttonColors = colors;
                int i5 = $composer3.changed(buttonColors) ? 16384 : 8192;
                $dirty2 |= i5;
            } else {
                buttonColors = colors;
            }
            $dirty2 |= i5;
        } else {
            buttonColors = colors;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            buttonElevation = elevation;
        } else if ((196608 & $changed) == 0) {
            buttonElevation = elevation;
            $dirty2 |= $composer3.changed(buttonElevation) ? 131072 : 65536;
        } else {
            buttonElevation = elevation;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changed(border) ? 1048576 : 524288;
        }
        int i8 = i & 128;
        if (i8 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(contentPadding) ? 8388608 : 4194304;
        }
        int i9 = i & 256;
        if (i9 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(interactionSource) ? 67108864 : 33554432;
        }
        if ((i & 512) != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changedInstance(content) ? 536870912 : 268435456;
        }
        if ((306783379 & $dirty2) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            enabled2 = enabled;
            border2 = border;
            contentPadding2 = contentPadding;
            interactionSource2 = interactionSource;
            shape4 = shape2;
            colors3 = buttonColors;
            elevation2 = buttonElevation;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "180@6573L9,181@6626L18");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier;
                boolean enabled3 = i3 != 0 ? true : enabled;
                if ((i & 8) != 0) {
                    shape3 = ButtonDefaults.INSTANCE.getTextShape($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i & 16) != 0) {
                    colors2 = ButtonDefaults.INSTANCE.textButtonColors($composer3, ButtonDefaults.$stable);
                    $dirty2 &= -57345;
                } else {
                    colors2 = buttonColors;
                }
                ButtonElevation elevation3 = i6 != 0 ? null : buttonElevation;
                BorderStroke border3 = i7 != 0 ? null : border;
                PaddingValues contentPadding3 = i8 != 0 ? SmallButtonContentPadding : contentPadding;
                if (i9 != 0) {
                    contentPadding2 = contentPadding3;
                    $dirty = $dirty2;
                    modifier2 = modifier4;
                    interactionSource2 = null;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border2 = border3;
                } else {
                    interactionSource2 = interactionSource;
                    contentPadding2 = contentPadding3;
                    $dirty = $dirty2;
                    modifier2 = modifier4;
                    enabled2 = enabled3;
                    shape4 = shape3;
                    colors3 = colors2;
                    elevation2 = elevation3;
                    border2 = border3;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty2 &= -7169;
                }
                if ((i & 16) != 0) {
                    enabled2 = enabled;
                    border2 = border;
                    contentPadding2 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2 & (-57345);
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                } else {
                    enabled2 = enabled;
                    border2 = border;
                    contentPadding2 = contentPadding;
                    interactionSource2 = interactionSource;
                    $dirty = $dirty2;
                    shape4 = shape2;
                    colors3 = buttonColors;
                    elevation2 = buttonElevation;
                    modifier2 = modifier;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1169974267, $dirty, -1, "com.openminis.app.ui.components.MinisSmallTextButton (MinisButton.kt:187)");
            }
            Modifier modifierM872defaultMinSizeVpY3zN4$default = SizeKt.m872defaultMinSizeVpY3zN4$default(SizeKt.m875heightInVpY3zN4$default(modifier2, MinisSmallButtonHeight, 0.0f, 2, null), 0.0f, MinisSmallButtonHeight, 1, null);
            $composer3.startReplaceGroup(-842993190);
            ComposerKt.sourceInformation($composer3, "199@7299L39");
            if (interactionSource2 == null) {
                $composer3.startReplaceGroup(-842992539);
                ComposerKt.sourceInformation($composer3, "CC(remember):MinisButton.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                mutableInteractionSource = (MutableInteractionSource) it$iv;
            } else {
                mutableInteractionSource = interactionSource2;
            }
            $composer3.endReplaceGroup();
            modifier3 = modifier2;
            $composer2 = $composer3;
            ButtonKt.TextButton(onClick, modifierM872defaultMinSizeVpY3zN4$default, enabled2, shape4, colors3, elevation2, border2, contentPadding2, mutableInteractionSource, content, $composer3, ($dirty & 14) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty) | (458752 & $dirty) | (3670016 & $dirty) | (29360128 & $dirty) | (1879048192 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z = enabled2;
            final Shape shape5 = shape4;
            final ButtonColors buttonColors2 = colors3;
            final ButtonElevation buttonElevation2 = elevation2;
            final BorderStroke borderStroke = border2;
            final PaddingValues paddingValues = contentPadding2;
            final MutableInteractionSource mutableInteractionSource2 = interactionSource2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisButtonKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisButtonKt.MinisSmallTextButton$lambda$11(onClick, modifier5, z, shape5, buttonColors2, buttonElevation2, borderStroke, paddingValues, mutableInteractionSource2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
