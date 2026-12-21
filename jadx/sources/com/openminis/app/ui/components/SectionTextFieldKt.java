package com.openminis.app.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.speech.correction.LlmCorrectionStrategy;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.share.ChatShareImageStrips;
import com.openminis.app.ui.chat.share.ChatSharePngWriter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SectionTextField.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001aÒ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002"}, d2 = {"SectionTextField", "", "value", "", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "placeholder", "isError", "", "singleLine", "readOnly", "enabled", "maxLines", "", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "trailingIcon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "fieldModifier", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "SectionTextField-izyzRew", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZZZILandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Color;FLandroidx/compose/runtime/Composer;III)V", "app_githubDebug", "fieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class SectionTextFieldKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionTextField_izyzRew$lambda$4(String str, Function1 function1, Modifier modifier, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, VisualTransformation visualTransformation, Function2 function2, TextStyle textStyle, Modifier modifier2, Color color, float f, int i2, int i3, int i4, Composer composer, int i5) {
        m205SectionTextFieldizyzRew(str, function1, modifier, str2, z, z2, z3, z4, i, keyboardOptions, keyboardActions, visualTransformation, function2, textStyle, modifier2, color, f, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SectionTextField-izyzRew, reason: not valid java name */
    public static final void m205SectionTextFieldizyzRew(final String value, final Function1<? super String, Unit> function1, Modifier modifier, String placeholder, boolean isError, boolean singleLine, boolean readOnly, boolean enabled, int maxLines, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, VisualTransformation visualTransformation, Function2<? super Composer, ? super Integer, Unit> function2, TextStyle textStyle, Modifier fieldModifier, Color containerColor, float contentHorizontalPadding, Composer $composer, final int $changed, final int $changed1, final int i) {
        int maxLines2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        Modifier fieldModifier2;
        KeyboardActions keyboardActions2;
        boolean enabled2;
        VisualTransformation visualTransformation2;
        Function2<? super Composer, ? super Integer, Unit> function3;
        Color containerColor2;
        String placeholder2;
        int maxLines3;
        boolean isError2;
        boolean singleLine2;
        boolean readOnly2;
        int $dirty;
        TextStyle textStyle3;
        float contentHorizontalPadding2;
        int $dirty1;
        Modifier modifier2;
        float contentHorizontalPadding3;
        TextStyle textStyle4;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Composer $composer3 = $composer.startRestartGroup(1862029870);
        ComposerKt.sourceInformation($composer3, "C(SectionTextField)P(15,9,8,10,4,12,11,2,7,6,5,16,14,13,3,0:c#ui.graphics.Color,1:c#ui.unit.Dp)89@4176L39,94@4455L11,90@4259L376,106@5035L7,127@6331L87,140@6883L2210,136@6722L2371:SectionTextField.kt#dpus3e");
        int $dirty2 = $changed;
        int $dirty3 = $changed1;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 32 : 16;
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
            $dirty2 |= $composer3.changed(placeholder) ? 2048 : 1024;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changed(isError) ? 16384 : 8192;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty2 |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty2 |= $composer3.changed(singleLine) ? 131072 : 65536;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changed(readOnly) ? 1048576 : 524288;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(enabled) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty2 |= ((i & 256) == 0 && $composer3.changed(maxLines)) ? 67108864 : 33554432;
        }
        int i8 = i & 512;
        if (i8 != 0) {
            $dirty2 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty2 |= $composer3.changed(keyboardOptions) ? 536870912 : 268435456;
        }
        int i9 = i & ChatShareImageStrips.STRIP;
        if (i9 != 0) {
            $dirty3 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty3 |= $composer3.changed(keyboardActions) ? 4 : 2;
        }
        int i10 = i & 2048;
        if (i10 != 0) {
            $dirty3 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty3 |= $composer3.changed(visualTransformation) ? 32 : 16;
        }
        int i11 = i & LlmCorrectionStrategy.MIN_OUTPUT_TOKENS;
        if (i11 != 0) {
            $dirty3 |= 384;
        } else if (($changed1 & 384) == 0) {
            $dirty3 |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty3 |= ((i & 8192) == 0 && $composer3.changed(textStyle)) ? 2048 : 1024;
        }
        int i12 = i & 16384;
        if (i12 != 0) {
            $dirty3 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty3 |= $composer3.changed(fieldModifier) ? 16384 : 8192;
        }
        int i13 = i & 32768;
        if (i13 != 0) {
            $dirty3 |= 196608;
        } else if (($changed1 & 196608) == 0) {
            $dirty3 |= $composer3.changed(containerColor) ? 131072 : 65536;
        }
        int i14 = i & ChatSharePngWriter.CHUNK;
        if (i14 != 0) {
            $dirty3 |= 1572864;
        } else if (($changed1 & 1572864) == 0) {
            $dirty3 |= $composer3.changed(contentHorizontalPadding) ? 1048576 : 524288;
        }
        if (($dirty2 & 306783379) == 306783378 && (599187 & $dirty3) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            placeholder2 = placeholder;
            isError2 = isError;
            singleLine2 = singleLine;
            readOnly2 = readOnly;
            enabled2 = enabled;
            maxLines3 = maxLines;
            keyboardOptions2 = keyboardOptions;
            keyboardActions2 = keyboardActions;
            visualTransformation2 = visualTransformation;
            function3 = function2;
            textStyle4 = textStyle;
            fieldModifier2 = fieldModifier;
            containerColor2 = containerColor;
            contentHorizontalPadding3 = contentHorizontalPadding;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "62@2857L10");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
                String placeholder3 = i3 != 0 ? null : placeholder;
                boolean isError3 = i4 != 0 ? false : isError;
                boolean singleLine3 = i5 != 0 ? true : singleLine;
                boolean readOnly3 = i6 != 0 ? false : readOnly;
                boolean enabled3 = i7 != 0 ? true : enabled;
                if ((i & 256) != 0) {
                    maxLines2 = singleLine3 ? 1 : Integer.MAX_VALUE;
                    $dirty2 &= -234881025;
                } else {
                    maxLines2 = maxLines;
                }
                KeyboardOptions keyboardOptions3 = i8 != 0 ? KeyboardOptions.Companion.getDefault() : keyboardOptions;
                KeyboardActions keyboardActions3 = i9 != 0 ? KeyboardActions.Companion.getDefault() : keyboardActions;
                VisualTransformation visualTransformation3 = i10 != 0 ? VisualTransformation.Companion.getNone() : visualTransformation;
                Function2<? super Composer, ? super Integer, Unit> function4 = i11 != 0 ? null : function2;
                KeyboardOptions keyboardOptions4 = keyboardOptions3;
                if ((i & 8192) != 0) {
                    textStyle2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge();
                    $dirty3 &= -7169;
                } else {
                    textStyle2 = textStyle;
                }
                Modifier fieldModifier3 = i12 != 0 ? (Modifier) Modifier.Companion : fieldModifier;
                Color containerColor3 = i13 != 0 ? null : containerColor;
                if (i14 != 0) {
                    keyboardOptions2 = keyboardOptions4;
                    fieldModifier2 = fieldModifier3;
                    keyboardActions2 = keyboardActions3;
                    enabled2 = enabled3;
                    visualTransformation2 = visualTransformation3;
                    function3 = function4;
                    containerColor2 = containerColor3;
                    placeholder2 = placeholder3;
                    maxLines3 = maxLines2;
                    isError2 = isError3;
                    singleLine2 = singleLine3;
                    readOnly2 = readOnly3;
                    $dirty = $dirty2;
                    textStyle3 = textStyle2;
                    contentHorizontalPadding2 = Dp.constructor-impl(0);
                    $dirty1 = $dirty3;
                    modifier2 = modifier4;
                } else {
                    keyboardOptions2 = keyboardOptions4;
                    fieldModifier2 = fieldModifier3;
                    keyboardActions2 = keyboardActions3;
                    enabled2 = enabled3;
                    visualTransformation2 = visualTransformation3;
                    function3 = function4;
                    containerColor2 = containerColor3;
                    placeholder2 = placeholder3;
                    maxLines3 = maxLines2;
                    isError2 = isError3;
                    singleLine2 = singleLine3;
                    readOnly2 = readOnly3;
                    $dirty = $dirty2;
                    textStyle3 = textStyle2;
                    contentHorizontalPadding2 = contentHorizontalPadding;
                    $dirty1 = $dirty3;
                    modifier2 = modifier4;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 256) != 0) {
                    $dirty2 &= -234881025;
                }
                if ((i & 8192) != 0) {
                    modifier2 = modifier;
                    placeholder2 = placeholder;
                    isError2 = isError;
                    singleLine2 = singleLine;
                    readOnly2 = readOnly;
                    enabled2 = enabled;
                    maxLines3 = maxLines;
                    keyboardOptions2 = keyboardOptions;
                    keyboardActions2 = keyboardActions;
                    visualTransformation2 = visualTransformation;
                    function3 = function2;
                    textStyle3 = textStyle;
                    fieldModifier2 = fieldModifier;
                    containerColor2 = containerColor;
                    contentHorizontalPadding2 = contentHorizontalPadding;
                    $dirty1 = $dirty3 & (-7169);
                    $dirty = $dirty2;
                } else {
                    modifier2 = modifier;
                    placeholder2 = placeholder;
                    isError2 = isError;
                    singleLine2 = singleLine;
                    readOnly2 = readOnly;
                    enabled2 = enabled;
                    maxLines3 = maxLines;
                    keyboardOptions2 = keyboardOptions;
                    keyboardActions2 = keyboardActions;
                    visualTransformation2 = visualTransformation;
                    function3 = function2;
                    textStyle3 = textStyle;
                    fieldModifier2 = fieldModifier;
                    containerColor2 = containerColor;
                    contentHorizontalPadding2 = contentHorizontalPadding;
                    $dirty = $dirty2;
                    $dirty1 = $dirty3;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1862029870, $dirty, $dirty1, "com.openminis.app.ui.components.SectionTextField (SectionTextField.kt:88)");
            }
            $composer3.startReplaceGroup(-1727358365);
            ComposerKt.sourceInformation($composer3, "CC(remember):SectionTextField.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) it$iv;
            $composer3.endReplaceGroup();
            TextFieldColors colors = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, (TextSelectionColors) null, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer3, 1794048, 3504, 0, 0, 3072, 2147452815, 4095);
            PaddingValues contentPadding = PaddingKt.PaddingValues-YgX7TsA(contentHorizontalPadding2, SectionDesign.INSTANCE.m194getRowVerticalPaddingD9Ej5fM());
            CompositionLocal this_$iv = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextStyle mergedTextStyle = ((TextStyle) objConsume).merge(textStyle3);
            $composer3.startReplaceGroup(-1727289357);
            ComposerKt.sourceInformation($composer3, "CC(remember):SectionTextField.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(new TextFieldValue(value, TextRangeKt.TextRange(value.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState fieldValue$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            if (!Intrinsics.areEqual(SectionTextField_izyzRew$lambda$2(fieldValue$delegate).getText(), value)) {
                fieldValue$delegate.setValue(new TextFieldValue(value, TextRangeKt.TextRange(value.length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
            }
            $composer3.startReplaceGroup(-1727276089);
            ComposerKt.sourceInformation($composer3, "137@6779L11");
            long jM182cardColorWaAFU9c = containerColor2 == null ? SectionDesign.INSTANCE.m182cardColorWaAFU9c($composer3, 6) : containerColor2.unbox-impl();
            $composer3.endReplaceGroup();
            contentHorizontalPadding3 = contentHorizontalPadding2;
            textStyle4 = textStyle3;
            modifier3 = modifier2;
            $composer2 = $composer3;
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), SectionDesign.INSTANCE.getCardShape(), jM182cardColorWaAFU9c, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-157318989, true, new SectionTextFieldKt$SectionTextField$1(fieldModifier2, mergedTextStyle, value, function1, enabled2, readOnly2, keyboardOptions2, keyboardActions2, singleLine2, maxLines3, visualTransformation2, interactionSource, fieldValue$delegate, placeholder2, isError2, function3, colors, contentPadding), $composer2, 54), $composer2, 12582960, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final String str = placeholder2;
            final boolean z = isError2;
            final boolean z2 = singleLine2;
            final boolean z3 = readOnly2;
            final boolean z4 = enabled2;
            final int i15 = maxLines3;
            final KeyboardOptions keyboardOptions5 = keyboardOptions2;
            final KeyboardActions keyboardActions4 = keyboardActions2;
            final VisualTransformation visualTransformation4 = visualTransformation2;
            final Function2<? super Composer, ? super Integer, Unit> function5 = function3;
            final TextStyle textStyle5 = textStyle4;
            final Modifier modifier6 = fieldModifier2;
            final Color color = containerColor2;
            final float f = contentHorizontalPadding3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.SectionTextFieldKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return SectionTextFieldKt.SectionTextField_izyzRew$lambda$4(value, function1, modifier5, str, z, z2, z3, z4, i15, keyboardOptions5, keyboardActions4, visualTransformation4, function5, textStyle5, modifier6, color, f, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue SectionTextField_izyzRew$lambda$2(MutableState<TextFieldValue> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (TextFieldValue) $this$getValue$iv.getValue();
    }
}
