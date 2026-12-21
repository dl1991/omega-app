package com.openminis.app.ui.components;

import android.view.View;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.profileinstaller.ProfileVerifier;
import androidx.window.reflection.WindowExtensionsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: DocumentEditorField.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u000e*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u0010\u0010\u0018\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019\"\u0010\u0010\u001a\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002"}, d2 = {"DocumentEditorField", "", "value", "", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "placeholder", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "outlined", "", "ownScroll", "minHeight", "Landroidx/compose/ui/unit/Dp;", "DocumentEditorField-eKw1uXw", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Ljava/lang/String;Landroidx/compose/foundation/layout/PaddingValues;ZZFLandroidx/compose/runtime/Composer;II)V", "isSpecified", "Landroidx/compose/ui/graphics/Color;", "isSpecified-8_81llA", "(J)Z", "CARET_MARGIN", "F", "MIN_VISIBLE", "app_githubDebug", "held", "Landroidx/compose/ui/text/input/TextFieldValue;", WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroidx/compose/ui/text/TextLayoutResult;", "focused", "editorBottom", "", "editorHeight", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DocumentEditorFieldKt {
    private static final float CARET_MARGIN = Dp.m7946constructorimpl(24);
    private static final float MIN_VISIBLE = Dp.m7946constructorimpl(96);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DocumentEditorField_eKw1uXw$lambda$31(String str, Function1 function1, Modifier modifier, TextStyle textStyle, String str2, PaddingValues paddingValues, boolean z, boolean z2, float f, int i, int i2, Composer composer, int i3) {
        m11093DocumentEditorFieldeKw1uXw(str, function1, modifier, textStyle, str2, paddingValues, z, z2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: DocumentEditorField-eKw1uXw, reason: not valid java name */
    public static final void m11093DocumentEditorFieldeKw1uXw(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, TextStyle textStyle, String placeholder, PaddingValues contentPadding, boolean outlined, boolean ownScroll, float minHeight, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        TextStyle textStyle2;
        String placeholder2;
        Modifier.Companion modifier3;
        PaddingValues contentPadding2;
        boolean outlined2;
        boolean ownScroll2;
        float minHeight2;
        Modifier.Companion border;
        final MutableFloatState editorBottom$delegate;
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        Function0<ComposeUiNode> function1;
        int viewport;
        float least;
        Object value$iv;
        final MutableState held$delegate;
        final String str;
        Modifier modifier4;
        PaddingValues contentPadding3;
        float minHeight3;
        boolean outlined3;
        long outline;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer $composer3 = $composer.startRestartGroup(2065019145);
        ComposerKt.sourceInformation($composer3, "C(DocumentEditorField)P(8,3,2,7,6!1,4,5,1:c#ui.unit.Dp)122@5726L50,125@5944L7,126@5972L37,127@6028L52,128@6100L34,129@6168L3,131@6216L36,132@6277L33,133@6344L7,142@6737L281,142@6661L357,158@7370L7,163@7583L133,161@7516L2072:DocumentEditorField.kt#dpus3e");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onValueChange) ? 32 : 16;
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
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                textStyle2 = textStyle;
                int i3 = $composer3.changed(textStyle2) ? 2048 : 1024;
                $dirty |= i3;
            } else {
                textStyle2 = textStyle;
            }
            $dirty |= i3;
        } else {
            textStyle2 = textStyle;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            placeholder2 = placeholder;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            placeholder2 = placeholder;
            $dirty |= $composer3.changed(placeholder2) ? 16384 : 8192;
        } else {
            placeholder2 = placeholder;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changed(contentPadding) ? 131072 : 65536;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changed(outlined) ? 1048576 : 524288;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(ownScroll) ? 8388608 : 4194304;
        }
        int i8 = i & 256;
        if (i8 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(minHeight) ? 67108864 : 33554432;
        }
        if (($dirty & 38347923) == 38347922 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            outlined3 = outlined;
            ownScroll2 = ownScroll;
            minHeight3 = minHeight;
            textStyle2 = textStyle2;
            placeholder2 = placeholder2;
            $composer2 = $composer3;
            contentPadding3 = contentPadding;
            modifier4 = modifier2;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "113@5355L7");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier;
                if ((i & 8) != 0) {
                    ProvidableCompositionLocal<TextStyle> localTextStyle = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer3.consume(localTextStyle);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $dirty &= -7169;
                    textStyle2 = (TextStyle) objConsume;
                }
                if (i4 != 0) {
                    placeholder2 = null;
                }
                contentPadding2 = i5 != 0 ? PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12)) : contentPadding;
                outlined2 = i6 != 0 ? false : outlined;
                ownScroll2 = i7 != 0 ? true : ownScroll;
                minHeight2 = i8 != 0 ? Dp.m7946constructorimpl(0) : minHeight;
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty &= -7169;
                }
                modifier3 = modifier;
                contentPadding2 = contentPadding;
                outlined2 = outlined;
                ownScroll2 = ownScroll;
                minHeight2 = minHeight;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2065019145, $dirty, -1, "com.openminis.app.ui.components.DocumentEditorField (DocumentEditorField.kt:119)");
            }
            $composer3.startReplaceGroup(2003530384);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(value, 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            }
            MutableState held$delegate2 = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            TextFieldValue field = Intrinsics.areEqual(DocumentEditorField_eKw1uXw$lambda$1(held$delegate2).getText(), value) ? DocumentEditorField_eKw1uXw$lambda$1(held$delegate2) : TextFieldValue.m7627copy3r_uNRQ$default(DocumentEditorField_eKw1uXw$lambda$1(held$delegate2), value, EditorCaret.INSTANCE.m11095clampxdX6G0(DocumentEditorField_eKw1uXw$lambda$1(held$delegate2).getSelection(), value.length()), (TextRange) null, 4, (Object) null);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume2;
            $composer3.startReplaceGroup(2003538243);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = BringIntoViewRequesterKt.BringIntoViewRequester();
                $composer3.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            BringIntoViewRequester requester = (BringIntoViewRequester) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(2003540050);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            final MutableState layout$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(2003542336);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            final MutableState focused$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            int imeBottom = WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, $composer3, 6).getBottom(density);
            $composer3.startReplaceGroup(2003546050);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            PaddingValues contentPadding4 = contentPadding2;
            Modifier modifier5 = modifier3;
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer3.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            MutableFloatState editorBottom$delegate2 = (MutableFloatState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(2003547999);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv7);
                it$iv5 = value$iv7;
            }
            final MutableIntState editorHeight$delegate = (MutableIntState) it$iv5;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            int windowHeight = ((View) objConsume3).getRootView().getHeight();
            int overlap = ownScroll2 ? EditorCaret.INSTANCE.imeOverlap(DocumentEditorField_eKw1uXw$lambda$11(editorBottom$delegate2), windowHeight, imeBottom, DocumentEditorField_eKw1uXw$lambda$14(editorHeight$delegate), density.mo416roundToPx0680j_4(MIN_VISIBLE)) : 0;
            int viewport2 = DocumentEditorField_eKw1uXw$lambda$14(editorHeight$delegate) - overlap;
            float margin = density.mo422toPx0680j_4(CARET_MARGIN);
            Boolean boolValueOf = Boolean.valueOf(DocumentEditorField_eKw1uXw$lambda$8(focused$delegate));
            int overlap2 = overlap;
            TextRange textRangeM7368boximpl = TextRange.m7368boximpl(field.getSelection());
            Integer numValueOf = Integer.valueOf(imeBottom);
            Integer numValueOf2 = Integer.valueOf(viewport2);
            TextLayoutResult textLayoutResultDocumentEditorField_eKw1uXw$lambda$5 = DocumentEditorField_eKw1uXw$lambda$5(layout$delegate);
            Object[] objArr = {boolValueOf, textRangeM7368boximpl, numValueOf, numValueOf2, textLayoutResultDocumentEditorField_eKw1uXw$lambda$5 != null ? IntSize.m8109boximpl(textLayoutResultDocumentEditorField_eKw1uXw$lambda$5.getSize()) : null};
            $composer3.startReplaceGroup(2003562967);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(field) | $composer3.changedInstance(requester) | $composer3.changed(margin);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = (Function2) new DocumentEditorFieldKt$DocumentEditorField$1$1(field, requester, margin, focused$delegate, layout$delegate, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv6 = value$iv8;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv6, $composer3, 0);
            $composer3.startReplaceGroup(2003572581);
            ComposerKt.sourceInformation($composer3, "153@7268L6");
            if (outlined2) {
                Modifier.Companion companion = Modifier.INSTANCE;
                float fM7946constructorimpl = DocumentEditorField_eKw1uXw$lambda$8(focused$delegate) ? Dp.m7946constructorimpl(2) : Dp.m7946constructorimpl(1);
                if (DocumentEditorField_eKw1uXw$lambda$8(focused$delegate)) {
                    $composer3.startReplaceGroup(2003577061);
                    ComposerKt.sourceInformation($composer3, "152@7174L11");
                    outline = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                } else {
                    $composer3.startReplaceGroup(2003578309);
                    ComposerKt.sourceInformation($composer3, "152@7213L11");
                    outline = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline();
                }
                $composer3.endReplaceGroup();
                border = BorderKt.m272borderxT4_qwU(companion, fM7946constructorimpl, outline, MaterialTheme.INSTANCE.getShapes($composer3, MaterialTheme.$stable).getExtraSmall());
            } else {
                border = Modifier.INSTANCE;
            }
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<TextStyle> localTextStyle2 = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(localTextStyle2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextStyle mergedStyle = ((TextStyle) objConsume4).merge(textStyle2);
            $composer3.startReplaceGroup(2003584477);
            ComposerKt.sourceInformation($composer3, "159@7489L11");
            long textColor = m11094isSpecified8_81llA(mergedStyle.m7410getColor0d7_KjU()) ? mergedStyle.m7410getColor0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(2003589891);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            boolean outlined4 = outlined2;
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                editorBottom$delegate = editorBottom$delegate2;
                Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.components.DocumentEditorFieldKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DocumentEditorFieldKt.DocumentEditorField_eKw1uXw$lambda$20$lambda$19(editorHeight$delegate, editorBottom$delegate, (LayoutCoordinates) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv7 = value$iv9;
            } else {
                editorBottom$delegate = editorBottom$delegate2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier5, (Function1) it$iv7);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1626110222, "C179@8197L1385:DocumentEditorField.kt#dpus3e");
            $composer3.startReplaceGroup(745190900);
            ComposerKt.sourceInformation($composer3, "175@8090L21");
            Modifier scroller = ownScroll2 != 0 ? ScrollKt.verticalScroll$default(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, density.mo419toDpu2uoSUM(overlap2), 7, null).then(border), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null) : SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(border);
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, scroller);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 506590972, "C195@9018L26,197@9166L11,185@8561L114,198@9219L15,183@8482L767:DocumentEditorField.kt#dpus3e");
            if (ownScroll2 != 0) {
                viewport = viewport2;
                least = density.mo419toDpu2uoSUM(RangesKt.coerceAtLeast(viewport, 0));
            } else {
                viewport = viewport2;
                least = minHeight2;
            }
            Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(PaddingKt.padding(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), least, 0.0f, 2, null), contentPadding4), requester);
            $composer3.startReplaceGroup(-1230565002);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = new Function1() { // from class: com.openminis.app.ui.components.DocumentEditorFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DocumentEditorFieldKt.DocumentEditorField_eKw1uXw$lambda$30$lambda$29$lambda$24$lambda$23(focused$delegate, (FocusState) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv10);
            }
            $composer3.endReplaceGroup();
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierBringIntoViewRequester, (Function1) value$iv10);
            TextStyle textStyleM7406copyp1EtxEg = mergedStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? mergedStyle.spanStyle.m7321getColor0d7_KjU() : textColor, (16777183 & 2) != 0 ? mergedStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? mergedStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? mergedStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? mergedStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? mergedStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? mergedStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? mergedStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? mergedStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? mergedStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? mergedStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? mergedStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? mergedStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? mergedStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? mergedStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? mergedStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? mergedStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? mergedStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? mergedStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? mergedStyle.platformStyle : null, (16777183 & 1048576) != 0 ? mergedStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? mergedStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? mergedStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? mergedStyle.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary(), null);
            $composer3.startReplaceGroup(-1230579538);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            boolean invalid$iv2 = (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                held$delegate = held$delegate2;
                str = value;
                value$iv = new Function1() { // from class: com.openminis.app.ui.components.DocumentEditorFieldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DocumentEditorFieldKt.DocumentEditorField_eKw1uXw$lambda$30$lambda$29$lambda$26$lambda$25(str, onValueChange, held$delegate, (TextFieldValue) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv8;
                held$delegate = held$delegate2;
                str = value;
            }
            Function1 function2 = (Function1) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1230558581);
            ComposerKt.sourceInformation($composer3, "CC(remember):DocumentEditorField.kt#9igjgp");
            Object value$iv11 = $composer3.rememberedValue();
            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new Function1() { // from class: com.openminis.app.ui.components.DocumentEditorFieldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DocumentEditorFieldKt.DocumentEditorField_eKw1uXw$lambda$30$lambda$29$lambda$28$lambda$27(layout$delegate, (TextLayoutResult) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv11);
            }
            $composer3.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(field, (Function1<? super TextFieldValue, Unit>) function2, modifierOnFocusChanged, false, false, textStyleM7406copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) value$iv11, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, 0, 384, 45016);
            $composer3.startReplaceGroup(-1230556910);
            ComposerKt.sourceInformation($composer3, "204@9446L11,201@9324L234");
            if ((str.length() == 0) && placeholder2 != 0) {
                TextKt.m3225Text4IGK_g(placeholder2, PaddingKt.padding(Modifier.INSTANCE, contentPadding4), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, mergedStyle, $composer3, ($dirty >> 12) & 14, 0, 65528);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
            contentPadding3 = contentPadding4;
            minHeight3 = minHeight2;
            outlined3 = outlined4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier4;
            final TextStyle textStyle3 = textStyle2;
            final String str2 = placeholder2;
            final PaddingValues paddingValues = contentPadding3;
            final boolean z = outlined3;
            final boolean z2 = ownScroll2;
            final float f = minHeight3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.DocumentEditorFieldKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DocumentEditorFieldKt.DocumentEditorField_eKw1uXw$lambda$31(value, onValueChange, modifier6, textStyle3, str2, paddingValues, z, z2, f, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextFieldValue DocumentEditorField_eKw1uXw$lambda$1(MutableState<TextFieldValue> mutableState) {
        MutableState<TextFieldValue> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextLayoutResult DocumentEditorField_eKw1uXw$lambda$5(MutableState<TextLayoutResult> mutableState) {
        MutableState<TextLayoutResult> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DocumentEditorField_eKw1uXw$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void DocumentEditorField_eKw1uXw$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float DocumentEditorField_eKw1uXw$lambda$11(MutableFloatState $editorBottom$delegate) {
        MutableFloatState $this$getValue$iv = $editorBottom$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    private static final int DocumentEditorField_eKw1uXw$lambda$14(MutableIntState $editorHeight$delegate) {
        MutableIntState $this$getValue$iv = $editorHeight$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DocumentEditorField_eKw1uXw$lambda$20$lambda$19(MutableIntState $editorHeight$delegate, MutableFloatState $editorBottom$delegate, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long arg0$iv = it.mo6629getSizeYbymL2g();
        $editorHeight$delegate.setIntValue((int) (arg0$iv & 4294967295L));
        long arg0$iv2 = LayoutCoordinatesKt.positionInWindow(it);
        int bits$iv$iv$iv = (int) (arg0$iv2 & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv3 = it.mo6629getSizeYbymL2g();
        $editorBottom$delegate.setFloatValue(fIntBitsToFloat + ((int) (4294967295L & arg0$iv3)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DocumentEditorField_eKw1uXw$lambda$30$lambda$29$lambda$26$lambda$25(String $value, Function1 $onValueChange, MutableState $held$delegate, TextFieldValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $held$delegate.setValue(it);
        if (!Intrinsics.areEqual(it.getText(), $value)) {
            $onValueChange.invoke(it.getText());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DocumentEditorField_eKw1uXw$lambda$30$lambda$29$lambda$24$lambda$23(MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DocumentEditorField_eKw1uXw$lambda$9($focused$delegate, it.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DocumentEditorField_eKw1uXw$lambda$30$lambda$29$lambda$28$lambda$27(MutableState $layout$delegate, TextLayoutResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $layout$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: isSpecified-8_81llA, reason: not valid java name */
    private static final boolean m11094isSpecified8_81llA(long $this$isSpecified_u2d8_81llA) {
        return !Color.m5204equalsimpl0($this$isSpecified_u2d8_81llA, Color.INSTANCE.m5239getUnspecified0d7_KjU());
    }
}
