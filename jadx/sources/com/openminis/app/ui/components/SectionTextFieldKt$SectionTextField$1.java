package com.openminis.app.ui.components;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SectionTextField.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
final class SectionTextFieldKt$SectionTextField$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ TextFieldColors $colors;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Modifier $fieldModifier;
    final /* synthetic */ MutableState<TextFieldValue> $fieldValue$delegate;
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ KeyboardActions $keyboardActions;
    final /* synthetic */ KeyboardOptions $keyboardOptions;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ TextStyle $mergedTextStyle;
    final /* synthetic */ Function1<String, Unit> $onValueChange;
    final /* synthetic */ String $placeholder;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ boolean $singleLine;
    final /* synthetic */ Function2<Composer, Integer, Unit> $trailingIcon;
    final /* synthetic */ String $value;
    final /* synthetic */ VisualTransformation $visualTransformation;

    /* JADX WARN: Multi-variable type inference failed */
    SectionTextFieldKt$SectionTextField$1(Modifier modifier, TextStyle textStyle, String str, Function1<? super String, Unit> function1, boolean z, boolean z2, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, VisualTransformation visualTransformation, MutableInteractionSource mutableInteractionSource, MutableState<TextFieldValue> mutableState, String str2, boolean z4, Function2<? super Composer, ? super Integer, Unit> function2, TextFieldColors textFieldColors, PaddingValues paddingValues) {
        this.$fieldModifier = modifier;
        this.$mergedTextStyle = textStyle;
        this.$value = str;
        this.$onValueChange = function1;
        this.$enabled = z;
        this.$readOnly = z2;
        this.$keyboardOptions = keyboardOptions;
        this.$keyboardActions = keyboardActions;
        this.$singleLine = z3;
        this.$maxLines = i;
        this.$visualTransformation = visualTransformation;
        this.$interactionSource = mutableInteractionSource;
        this.$fieldValue$delegate = mutableState;
        this.$placeholder = str2;
        this.$isError = z4;
        this.$trailingIcon = function2;
        this.$colors = textFieldColors;
        this.$contentPadding = paddingValues;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C155@7570L11,156@7645L11,143@6969L138,163@7967L1109,141@6893L2194:SectionTextField.kt#dpus3e");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-157318989, $changed, -1, "com.openminis.app.ui.components.SectionTextField.<anonymous> (SectionTextField.kt:141)");
            }
            TextFieldValue textFieldValueSectionTextField_izyzRew$lambda$2 = SectionTextFieldKt.SectionTextField_izyzRew$lambda$2(this.$fieldValue$delegate);
            Modifier modifierThen = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), SectionDesign.INSTANCE.m197getTextFieldMinHeightD9Ej5fM(), 0.0f, 2, (Object) null).then(this.$fieldModifier);
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default(this.$mergedTextStyle, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
            Brush solidColor = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), (DefaultConstructorMarker) null);
            $composer.startReplaceGroup(1297268709);
            ComposerKt.sourceInformation($composer, "CC(remember):SectionTextField.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$value) | $composer.changed(this.$onValueChange);
            final String str = this.$value;
            final Function1<String, Unit> function1 = this.$onValueChange;
            final MutableState<TextFieldValue> mutableState = this.$fieldValue$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.SectionTextFieldKt$SectionTextField$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return SectionTextFieldKt$SectionTextField$1.invoke$lambda$1$lambda$0(str, function1, mutableState, (TextFieldValue) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            final String str2 = this.$placeholder;
            final boolean z = this.$enabled;
            final boolean z2 = this.$singleLine;
            final VisualTransformation visualTransformation = this.$visualTransformation;
            final MutableInteractionSource mutableInteractionSource = this.$interactionSource;
            final boolean z3 = this.$isError;
            final Function2<Composer, Integer, Unit> function2 = this.$trailingIcon;
            final TextFieldColors textFieldColors = this.$colors;
            final PaddingValues paddingValues = this.$contentPadding;
            final MutableState<TextFieldValue> mutableState2 = this.$fieldValue$delegate;
            BasicTextFieldKt.BasicTextField(textFieldValueSectionTextField_izyzRew$lambda$2, (Function1) it$iv, modifierThen, this.$enabled, this.$readOnly, textStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, 0, this.$visualTransformation, (Function1) null, this.$interactionSource, solidColor, ComposableLambdaKt.rememberComposableLambda(2036539440, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.SectionTextFieldKt$SectionTextField$1.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> function3, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(function3, "innerTextField");
                    ComposerKt.sourceInformation($composer2, "C177@8663L380,164@8029L1033:SectionTextField.kt#dpus3e");
                    int $dirty = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty |= $composer2.changedInstance(function3) ? 4 : 2;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2036539440, $dirty2, -1, "com.openminis.app.ui.components.SectionTextField.<anonymous>.<anonymous> (SectionTextField.kt:164)");
                    }
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                    String text = SectionTextFieldKt.SectionTextField_izyzRew$lambda$2(mutableState2).getText();
                    final String it = str2;
                    $composer2.startReplaceGroup(925573518);
                    ComposerKt.sourceInformation($composer2, "*168@8260L12");
                    Function2 function2RememberComposableLambda = it == null ? null : ComposableLambdaKt.rememberComposableLambda(-502087355, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.SectionTextFieldKt$SectionTextField$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed3) {
                            ComposerKt.sourceInformation($composer3, "C168@8262L8:SectionTextField.kt#dpus3e");
                            if (($changed3 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-502087355, $changed3, -1, "com.openminis.app.ui.components.SectionTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SectionTextField.kt:168)");
                            }
                            TextKt.Text--4IGK_g(it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54);
                    $composer2.endReplaceGroup();
                    boolean z4 = z;
                    boolean z5 = z2;
                    VisualTransformation visualTransformation2 = visualTransformation;
                    InteractionSource interactionSource = mutableInteractionSource;
                    boolean z6 = z3;
                    Function2<Composer, Integer, Unit> function4 = function2;
                    TextFieldColors textFieldColors2 = textFieldColors;
                    PaddingValues paddingValues2 = paddingValues;
                    final boolean z7 = z;
                    final boolean z8 = z3;
                    final MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                    final TextFieldColors textFieldColors3 = textFieldColors;
                    outlinedTextFieldDefaults.DecorationBox(text, function3, z4, z5, visualTransformation2, interactionSource, z6, (Function2) null, function2RememberComposableLambda, (Function2) null, function4, (Function2) null, (Function2) null, (Function2) null, textFieldColors2, paddingValues2, ComposableLambdaKt.rememberComposableLambda(1848582211, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.SectionTextFieldKt.SectionTextField.1.2.2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed3) {
                            ComposerKt.sourceInformation($composer3, "C178@8715L306:SectionTextField.kt#dpus3e");
                            if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1848582211, $changed3, -1, "com.openminis.app.ui.components.SectionTextField.<anonymous>.<anonymous>.<anonymous> (SectionTextField.kt:178)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.ContainerBox-nbWgWpA(z7, z8, mutableInteractionSource2, textFieldColors3, SectionDesign.INSTANCE.getCardShape(), 0.0f, 0.0f, $composer3, 12607872, 96);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 12779520, 14155776, 14848);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, 0, 199680, 5120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String $value, Function1 $onValueChange, MutableState $fieldValue$delegate, TextFieldValue newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        $fieldValue$delegate.setValue(newValue);
        if (!Intrinsics.areEqual(newValue.getText(), $value)) {
            $onValueChange.invoke(newValue.getText());
        }
        return Unit.INSTANCE;
    }
}
