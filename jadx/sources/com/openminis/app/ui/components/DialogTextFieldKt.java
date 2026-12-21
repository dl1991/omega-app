package com.openminis.app.ui.components;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import androidx.compose.ui.unit.Dp;
import com.openminis.app.speech.correction.LlmCorrectionStrategy;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.share.ChatShareImageStrips;
import com.openminis.app.ui.chat.share.ChatSharePngWriter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DialogTextField.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aº\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, d2 = {"DialogTextField", "", "value", "", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "placeholder", "isError", "", "singleLine", "enabled", "readOnly", "maxLines", "", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "trailingIcon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "fieldModifier", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZZZILandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class DialogTextFieldKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogTextField$lambda$1(String str, Function1 function1, Modifier modifier, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, VisualTransformation visualTransformation, Function2 function2, TextStyle textStyle, Modifier modifier2, int i2, int i3, int i4, Composer composer, int i5) {
        DialogTextField(str, function1, modifier, str2, z, z2, z3, z4, i, keyboardOptions, keyboardActions, visualTransformation, function2, textStyle, modifier2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    public static final void DialogTextField(final String value, final Function1<? super String, Unit> function1, Modifier modifier, String placeholder, boolean isError, boolean singleLine, boolean enabled, boolean readOnly, int maxLines, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, VisualTransformation visualTransformation, Function2<? super Composer, ? super Integer, Unit> function2, TextStyle textStyle, Modifier fieldModifier, Composer $composer, final int $changed, final int $changed1, final int i) {
        boolean singleLine2;
        boolean enabled2;
        int maxLines2;
        TextStyle textStyle2;
        KeyboardOptions keyboardOptions2;
        int $dirty;
        KeyboardActions keyboardActions2;
        String placeholder2;
        VisualTransformation visualTransformation2;
        boolean readOnly2;
        Function2<? super Composer, ? super Integer, Unit> function3;
        int maxLines3;
        boolean singleLine3;
        boolean enabled3;
        boolean isError2;
        Modifier fieldModifier2;
        TextStyle textStyle3;
        Modifier modifier2;
        int $dirty2;
        Composer $composer2;
        Modifier fieldModifier3;
        TextStyle textStyle4;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Composer $composer3 = $composer.startRestartGroup(-400561757);
        ComposerKt.sourceInformation($composer3, "C(DialogTextField)P(13,7,6,8,2,10!1,9,5,4,3,14,12,11)53@2394L39,54@2477L8,62@3034L7,73@3455L11,74@3526L11,81@3820L625,63@3063L1389:DialogTextField.kt#dpus3e");
        int $dirty3 = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty3 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty3 |= $composer3.changed(modifier) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty3 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty3 |= $composer3.changed(placeholder) ? 2048 : 1024;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty3 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty3 |= $composer3.changed(isError) ? 16384 : 8192;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty3 |= 196608;
            singleLine2 = singleLine;
        } else if (($changed & 196608) == 0) {
            singleLine2 = singleLine;
            $dirty3 |= $composer3.changed(singleLine2) ? 131072 : ChatSharePngWriter.CHUNK;
        } else {
            singleLine2 = singleLine;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty3 |= 1572864;
            enabled2 = enabled;
        } else if (($changed & 1572864) == 0) {
            enabled2 = enabled;
            $dirty3 |= $composer3.changed(enabled2) ? 1048576 : 524288;
        } else {
            enabled2 = enabled;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty3 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty3 |= $composer3.changed(readOnly) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty3 |= ((i & 256) == 0 && $composer3.changed(maxLines)) ? 67108864 : 33554432;
        }
        int i8 = i & 512;
        if (i8 != 0) {
            $dirty3 |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty3 |= $composer3.changed(keyboardOptions) ? 536870912 : 268435456;
        }
        int i9 = i & ChatShareImageStrips.STRIP;
        if (i9 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(keyboardActions) ? 4 : 2;
        }
        int i10 = i & 2048;
        if (i10 != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changed(visualTransformation) ? 32 : 16;
        }
        int i11 = i & LlmCorrectionStrategy.MIN_OUTPUT_TOKENS;
        if (i11 != 0) {
            $dirty1 |= 384;
        } else if (($changed1 & 384) == 0) {
            $dirty1 |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= ((i & 8192) == 0 && $composer3.changed(textStyle)) ? 2048 : 1024;
        }
        int i12 = i & 16384;
        if (i12 != 0) {
            $dirty1 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer3.changed(fieldModifier) ? 16384 : 8192;
        }
        if (($dirty3 & 306783379) == 306783378 && ($dirty1 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier;
            placeholder2 = placeholder;
            isError2 = isError;
            readOnly2 = readOnly;
            maxLines3 = maxLines;
            keyboardOptions2 = keyboardOptions;
            keyboardActions2 = keyboardActions;
            visualTransformation2 = visualTransformation;
            function3 = function2;
            textStyle4 = textStyle;
            fieldModifier3 = fieldModifier;
            $composer2 = $composer3;
            singleLine3 = singleLine2;
            enabled3 = enabled2;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "50@2300L10");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
                String placeholder3 = i3 != 0 ? null : placeholder;
                boolean isError3 = i4 != 0 ? false : isError;
                if (i5 != 0) {
                    singleLine2 = true;
                }
                if (i6 != 0) {
                    enabled2 = true;
                }
                boolean readOnly3 = i7 != 0 ? false : readOnly;
                if ((i & 256) != 0) {
                    maxLines2 = singleLine2 ? 1 : Integer.MAX_VALUE;
                    $dirty3 &= -234881025;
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
                    $dirty1 &= -7169;
                } else {
                    textStyle2 = textStyle;
                }
                if (i12 != 0) {
                    keyboardOptions2 = keyboardOptions4;
                    keyboardActions2 = keyboardActions3;
                    placeholder2 = placeholder3;
                    visualTransformation2 = visualTransformation3;
                    readOnly2 = readOnly3;
                    function3 = function4;
                    maxLines3 = maxLines2;
                    singleLine3 = singleLine2;
                    enabled3 = enabled2;
                    isError2 = isError3;
                    textStyle3 = textStyle2;
                    fieldModifier2 = (Modifier) Modifier.Companion;
                    $dirty = $dirty1;
                    modifier2 = modifier4;
                    $dirty2 = $dirty3;
                } else {
                    keyboardOptions2 = keyboardOptions4;
                    $dirty = $dirty1;
                    keyboardActions2 = keyboardActions3;
                    placeholder2 = placeholder3;
                    visualTransformation2 = visualTransformation3;
                    readOnly2 = readOnly3;
                    function3 = function4;
                    maxLines3 = maxLines2;
                    singleLine3 = singleLine2;
                    enabled3 = enabled2;
                    isError2 = isError3;
                    fieldModifier2 = fieldModifier;
                    textStyle3 = textStyle2;
                    modifier2 = modifier4;
                    $dirty2 = $dirty3;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 256) != 0) {
                    $dirty3 &= -234881025;
                }
                if ((i & 8192) != 0) {
                    modifier2 = modifier;
                    placeholder2 = placeholder;
                    isError2 = isError;
                    readOnly2 = readOnly;
                    maxLines3 = maxLines;
                    keyboardOptions2 = keyboardOptions;
                    keyboardActions2 = keyboardActions;
                    visualTransformation2 = visualTransformation;
                    function3 = function2;
                    textStyle3 = textStyle;
                    fieldModifier2 = fieldModifier;
                    $dirty2 = $dirty3;
                    singleLine3 = singleLine2;
                    enabled3 = enabled2;
                    $dirty = $dirty1 & (-7169);
                } else {
                    modifier2 = modifier;
                    placeholder2 = placeholder;
                    isError2 = isError;
                    readOnly2 = readOnly;
                    maxLines3 = maxLines;
                    keyboardOptions2 = keyboardOptions;
                    keyboardActions2 = keyboardActions;
                    visualTransformation2 = visualTransformation;
                    function3 = function2;
                    textStyle3 = textStyle;
                    fieldModifier2 = fieldModifier;
                    $dirty2 = $dirty3;
                    $dirty = $dirty1;
                    singleLine3 = singleLine2;
                    enabled3 = enabled2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-400561757, $dirty2, $dirty, "com.openminis.app.ui.components.DialogTextField (DialogTextField.kt:52)");
            }
            $composer3.startReplaceGroup(-128551112);
            ComposerKt.sourceInformation($composer3, "CC(remember):DialogTextField.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableInteractionSource interactionSource = (MutableInteractionSource) it$iv;
            $composer3.endReplaceGroup();
            final TextFieldColors colors = OutlinedTextFieldDefaults.INSTANCE.colors($composer3, 6);
            final PaddingValues contentPadding = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(16), Dp.constructor-impl(6));
            CompositionLocal this_$iv = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextStyle mergedTextStyle = ((TextStyle) objConsume).merge(textStyle3);
            final String str = placeholder2;
            final boolean z = enabled3;
            final boolean z2 = singleLine3;
            final VisualTransformation visualTransformation4 = visualTransformation2;
            final boolean z3 = isError2;
            final Function2<? super Composer, ? super Integer, Unit> function5 = function3;
            $composer2 = $composer3;
            fieldModifier3 = fieldModifier2;
            textStyle4 = textStyle3;
            modifier3 = modifier2;
            BasicTextFieldKt.BasicTextField(value, function1, SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), Dp.constructor-impl(42), 0.0f, 2, (Object) null).then(fieldModifier2), enabled3, readOnly2, TextStyle.copy-p1EtxEg$default(mergedTextStyle, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null), keyboardOptions2, keyboardActions2, singleLine3, maxLines3, 0, visualTransformation2, (Function1) null, interactionSource, new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(642096544, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.DialogTextFieldKt.DialogTextField.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> function6, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(function6, "innerTextField");
                    ComposerKt.sourceInformation($composer4, "C82@3878L557:DialogTextField.kt#dpus3e");
                    int $dirty4 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty4 |= $composer4.changedInstance(function6) ? 4 : 2;
                    }
                    if (($dirty4 & 19) == 18 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(642096544, $dirty4, -1, "com.openminis.app.ui.components.DialogTextField.<anonymous> (DialogTextField.kt:82)");
                    }
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                    final String it = str;
                    $composer4.startReplaceGroup(-1566549500);
                    ComposerKt.sourceInformation($composer4, "*86@4083L12");
                    Function2 function2RememberComposableLambda = it == null ? null : ComposableLambdaKt.rememberComposableLambda(-1205806092, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.DialogTextFieldKt$DialogTextField$1$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer5, int $changed3) {
                            ComposerKt.sourceInformation($composer5, "C86@4085L8:DialogTextField.kt#dpus3e");
                            if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                $composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1205806092, $changed3, -1, "com.openminis.app.ui.components.DialogTextField.<anonymous>.<anonymous>.<anonymous> (DialogTextField.kt:86)");
                            }
                            TextKt.Text--4IGK_g(it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer4, 54);
                    $composer4.endReplaceGroup();
                    outlinedTextFieldDefaults.DecorationBox(value, function6, z, z2, visualTransformation4, interactionSource, z3, (Function2) null, function2RememberComposableLambda, (Function2) null, function5, (Function2) null, (Function2) null, (Function2) null, colors, contentPadding, (Function2) null, $composer4, (($dirty4 << 3) & 112) | 12779520, 12779520, 80384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 >> 9) & 7168) | (($dirty2 >> 9) & 57344) | (($dirty2 >> 9) & 3670016) | (($dirty << 21) & 29360128) | (234881024 & ($dirty2 << 9)) | (($dirty2 << 3) & 1879048192), ($dirty & 112) | 199680, 5120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final String str2 = placeholder2;
            final boolean z4 = isError2;
            final boolean z5 = singleLine3;
            final boolean z6 = enabled3;
            final boolean z7 = readOnly2;
            final int i13 = maxLines3;
            final KeyboardOptions keyboardOptions5 = keyboardOptions2;
            final KeyboardActions keyboardActions4 = keyboardActions2;
            final VisualTransformation visualTransformation5 = visualTransformation2;
            final Function2<? super Composer, ? super Integer, Unit> function6 = function3;
            final TextStyle textStyle5 = textStyle4;
            final Modifier modifier6 = fieldModifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.DialogTextFieldKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return DialogTextFieldKt.DialogTextField$lambda$1(value, function1, modifier5, str2, z4, z5, z6, z7, i13, keyboardOptions5, keyboardActions4, visualTransformation5, function6, textStyle5, modifier6, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
