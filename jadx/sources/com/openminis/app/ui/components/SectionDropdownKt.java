package com.openminis.app.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ExposedDropdownMenuBoxScope;
import androidx.compose.material3.ExposedDropdownMenu_androidKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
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
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.share.ChatShareImageStrips;
import com.openminis.app.ui.chat.share.ChatSharePngWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SectionDropdown.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\r0\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"SectionDropdown", "", "T", "selected", "items", "", "onSelect", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "itemLabel", "", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "(Ljava/lang/Object;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "expanded"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class SectionDropdownKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionDropdown$lambda$6(Object obj, List list, Function1 function1, Modifier modifier, boolean z, Function1 function2, TextStyle textStyle, int i, int i2, Composer composer, int i3) {
        SectionDropdown(obj, list, function1, modifier, z, function2, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final <T> void SectionDropdown(final T t, final List<? extends T> list, final Function1<? super T, Unit> function1, Modifier modifier, boolean enabled, Function1<? super T, String> function2, TextStyle textStyle, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean enabled2;
        Function1<? super T, String> function3;
        TextStyle textStyle2;
        Modifier modifier3;
        int $dirty;
        boolean enabled3;
        Function1<? super T, String> function4;
        TextStyle textStyle3;
        boolean enabled4;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(761002009);
        ComposerKt.sourceInformation($composer2, "C(SectionDropdown)P(5,2,4,3)55@2379L34,56@2442L39,57@2525L316,70@3081L7,72@3149L11,75@3253L2634,71@3110L2777:SectionDropdown.kt#dpus3e");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= ($changed & 8) == 0 ? $composer2.changed(t) : $composer2.changedInstance(t) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty2 |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 2048 : ChatShareImageStrips.STRIP;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty2 |= 24576;
            enabled2 = enabled;
        } else if (($changed & 24576) == 0) {
            enabled2 = enabled;
            $dirty2 |= $composer2.changed(enabled2) ? 16384 : 8192;
        } else {
            enabled2 = enabled;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty2 |= 196608;
            function3 = function2;
        } else if ((196608 & $changed) == 0) {
            function3 = function2;
            $dirty2 |= $composer2.changedInstance(function3) ? 131072 : ChatSharePngWriter.CHUNK;
        } else {
            function3 = function2;
        }
        if ((1572864 & $changed) == 0) {
            if ((i & 64) == 0) {
                textStyle2 = textStyle;
                int i5 = $composer2.changed(textStyle2) ? 1048576 : 524288;
                $dirty2 |= i5;
            } else {
                textStyle2 = textStyle;
            }
            $dirty2 |= i5;
        } else {
            textStyle2 = textStyle;
        }
        if ((599187 & $dirty2) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            enabled4 = enabled2;
            modifier4 = modifier2;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "52@2273L17,53@2333L10");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
                if (i3 != 0) {
                    enabled2 = true;
                }
                if (i4 != 0) {
                    $composer2.startReplaceGroup(1538571891);
                    ComposerKt.sourceInformation($composer2, "CC(remember):SectionDropdown.kt#9igjgp");
                    Object it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.SectionDropdownKt$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return String.valueOf(obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer2.endReplaceGroup();
                    function3 = (Function1) it$iv;
                }
                if ((i & 64) != 0) {
                    $dirty = $dirty2 & (-3670017);
                    textStyle3 = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge();
                    enabled3 = enabled2;
                    function4 = function3;
                } else {
                    $dirty = $dirty2;
                    enabled3 = enabled2;
                    function4 = function3;
                    textStyle3 = textStyle2;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 64) != 0) {
                    $dirty2 &= -3670017;
                }
                $dirty = $dirty2;
                modifier3 = modifier2;
                enabled3 = enabled2;
                function4 = function3;
                textStyle3 = textStyle2;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(761002009, $dirty, -1, "com.openminis.app.ui.components.SectionDropdown (SectionDropdown.kt:54)");
            }
            $composer2.startReplaceGroup(1538575300);
            ComposerKt.sourceInformation($composer2, "CC(remember):SectionDropdown.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState expanded$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1538577321);
            ComposerKt.sourceInformation($composer2, "CC(remember):SectionDropdown.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) it$iv3;
            $composer2.endReplaceGroup();
            TextFieldColors colors = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, (TextSelectionColors) null, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 1794048, 3504, 0, 0, 3072, 2147469199, 4095);
            PaddingValues contentPadding = PaddingKt.PaddingValues-YgX7TsA(SectionDesign.INSTANCE.m192getRowHorizontalPaddingD9Ej5fM(), SectionDesign.INSTANCE.m194getRowVerticalPaddingD9Ej5fM());
            String displayText = (String) function4.invoke(t);
            CompositionLocal this_$iv = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextStyle mergedTextStyle = ((TextStyle) objConsume).merge(textStyle3);
            boolean enabled5 = enabled3;
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), SectionDesign.INSTANCE.getCardShape(), SectionDesign.INSTANCE.m182cardColorWaAFU9c($composer2, 6), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1870124126, true, new AnonymousClass2(enabled3, expanded$delegate, mergedTextStyle, displayText, interactionSource, colors, contentPadding, list, function1, function4), $composer2, 54), $composer2, 12582960, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled4 = enabled5;
            modifier4 = modifier3;
            function3 = function4;
            textStyle2 = textStyle3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier4;
            final boolean z = enabled4;
            final Function1<? super T, String> function5 = function3;
            final TextStyle textStyle4 = textStyle2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.SectionDropdownKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return SectionDropdownKt.SectionDropdown$lambda$6(t, list, function1, modifier5, z, function5, textStyle4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SectionDropdown$lambda$3(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SectionDropdown$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2, reason: invalid class name */
    /* JADX INFO: compiled from: SectionDropdown.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ TextFieldColors $colors;
        final /* synthetic */ PaddingValues $contentPadding;
        final /* synthetic */ String $displayText;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ Function1<T, String> $itemLabel;
        final /* synthetic */ List<T> $items;
        final /* synthetic */ TextStyle $mergedTextStyle;
        final /* synthetic */ Function1<T, Unit> $onSelect;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(boolean z, MutableState<Boolean> mutableState, TextStyle textStyle, String str, MutableInteractionSource mutableInteractionSource, TextFieldColors textFieldColors, PaddingValues paddingValues, List<? extends T> list, Function1<? super T, Unit> function1, Function1<? super T, String> function2) {
            this.$enabled = z;
            this.$expanded$delegate = mutableState;
            this.$mergedTextStyle = textStyle;
            this.$displayText = str;
            this.$interactionSource = mutableInteractionSource;
            this.$colors = textFieldColors;
            this.$contentPadding = paddingValues;
            this.$items = list;
            this.$onSelect = function1;
            this.$itemLabel = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C78@3351L37,80@3448L2433,76@3263L2618:SectionDropdown.kt#dpus3e");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1870124126, $changed, -1, "com.openminis.app.ui.components.SectionDropdown.<anonymous> (SectionDropdown.kt:76)");
                }
                boolean zSectionDropdown$lambda$3 = SectionDropdownKt.SectionDropdown$lambda$3(this.$expanded$delegate);
                $composer.startReplaceGroup(889402438);
                ComposerKt.sourceInformation($composer, "CC(remember):SectionDropdown.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$enabled);
                final boolean z = this.$enabled;
                final MutableState<Boolean> mutableState = this.$expanded$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return SectionDropdownKt.AnonymousClass2.invoke$lambda$1$lambda$0(z, mutableState, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(zSectionDropdown$lambda$3, (Function1) it$iv, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1465014284, true, new C00112(this.$mergedTextStyle, this.$displayText, this.$enabled, this.$interactionSource, this.$colors, this.$contentPadding, this.$expanded$delegate, this.$items, this.$onSelect, this.$itemLabel), $composer, 54), $composer, 3456, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(boolean $enabled, MutableState $expanded$delegate, boolean it) {
            if ($enabled) {
                SectionDropdownKt.SectionDropdown$lambda$4($expanded$delegate, !SectionDropdownKt.SectionDropdown$lambda$3($expanded$delegate));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SectionDropdown.kt */
        @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        static final class C00112 implements Function3<ExposedDropdownMenuBoxScope, Composer, Integer, Unit> {
            final /* synthetic */ TextFieldColors $colors;
            final /* synthetic */ PaddingValues $contentPadding;
            final /* synthetic */ String $displayText;
            final /* synthetic */ boolean $enabled;
            final /* synthetic */ MutableState<Boolean> $expanded$delegate;
            final /* synthetic */ MutableInteractionSource $interactionSource;
            final /* synthetic */ Function1<T, String> $itemLabel;
            final /* synthetic */ List<T> $items;
            final /* synthetic */ TextStyle $mergedTextStyle;
            final /* synthetic */ Function1<T, Unit> $onSelect;

            /* JADX WARN: Multi-variable type inference failed */
            C00112(TextStyle textStyle, String str, boolean z, MutableInteractionSource mutableInteractionSource, TextFieldColors textFieldColors, PaddingValues paddingValues, MutableState<Boolean> mutableState, List<? extends T> list, Function1<? super T, Unit> function1, Function1<? super T, String> function2) {
                this.$mergedTextStyle = textStyle;
                this.$displayText = str;
                this.$enabled = z;
                this.$interactionSource = mutableInteractionSource;
                this.$colors = textFieldColors;
                this.$contentPadding = paddingValues;
                this.$expanded$delegate = mutableState;
                this.$items = list;
                this.$onSelect = function1;
                this.$itemLabel = function2;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ExposedDropdownMenuBoxScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ExposedDropdownMenuBoxScope $this$ExposedDropdownMenuBox, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$ExposedDropdownMenuBox, "$this$ExposedDropdownMenuBox");
                ComposerKt.sourceInformation($composer, "C90@3861L11,91@3940L11,83@3547L2,94@4084L1288,81@3462L1925,124@5493L20,125@5529L342,122@5400L471:SectionDropdown.kt#dpus3e");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= ($changed & 8) == 0 ? $composer.changed($this$ExposedDropdownMenuBox) : $composer.changedInstance($this$ExposedDropdownMenuBox) ? 4 : 2;
                }
                if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1465014284, $dirty, -1, "com.openminis.app.ui.components.SectionDropdown.<anonymous>.<anonymous> (SectionDropdown.kt:81)");
                    }
                    Modifier modifier = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default($this$ExposedDropdownMenuBox.menuAnchor(Modifier.Companion), 0.0f, 1, (Object) null), SectionDesign.INSTANCE.m193getRowMinHeightD9Ej5fM(), 0.0f, 2, (Object) null);
                    TextStyle textStyle = TextStyle.copy-p1EtxEg$default(this.$mergedTextStyle, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
                    Brush solidColor = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), (DefaultConstructorMarker) null);
                    String str = this.$displayText;
                    $composer.startReplaceGroup(-413158110);
                    ComposerKt.sourceInformation($composer, "CC(remember):SectionDropdown.kt#9igjgp");
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2$2$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return SectionDropdownKt.AnonymousClass2.C00112.invoke$lambda$1$lambda$0((String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    final String str2 = this.$displayText;
                    final boolean z = this.$enabled;
                    final MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                    final TextFieldColors textFieldColors = this.$colors;
                    final PaddingValues paddingValues = this.$contentPadding;
                    BasicTextFieldKt.BasicTextField(str, (Function1) it$iv, modifier, this.$enabled, true, textStyle, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, this.$interactionSource, solidColor, ComposableLambdaKt.rememberComposableLambda(-347130191, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.SectionDropdownKt.SectionDropdown.2.2.2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter(function2, "innerTextField");
                            ComposerKt.sourceInformation($composer2, "C110@4921L410,95@4150L1204:SectionDropdown.kt#dpus3e");
                            int $dirty2 = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty2 |= $composer2.changedInstance(function2) ? 4 : 2;
                            }
                            int $dirty3 = $dirty2;
                            if (($dirty3 & 19) == 18 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-347130191, $dirty3, -1, "com.openminis.app.ui.components.SectionDropdown.<anonymous>.<anonymous>.<anonymous> (SectionDropdown.kt:95)");
                            }
                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                            VisualTransformation none = VisualTransformation.Companion.getNone();
                            String str3 = str2;
                            boolean z2 = z;
                            InteractionSource interactionSource = mutableInteractionSource;
                            Function2<Composer, Integer, Unit> function2M124getLambda1$app_githubDebug = ComposableSingletons$SectionDropdownKt.INSTANCE.m124getLambda1$app_githubDebug();
                            TextFieldColors textFieldColors2 = textFieldColors;
                            PaddingValues paddingValues2 = paddingValues;
                            final boolean z3 = z;
                            final MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                            final TextFieldColors textFieldColors3 = textFieldColors;
                            outlinedTextFieldDefaults.DecorationBox(str3, function2, z2, true, none, interactionSource, false, (Function2) null, (Function2) null, (Function2) null, function2M124getLambda1$app_githubDebug, (Function2) null, (Function2) null, (Function2) null, textFieldColors2, paddingValues2, ComposableLambdaKt.rememberComposableLambda(2100439940, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.SectionDropdownKt.SectionDropdown.2.2.2.1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed3) {
                                    ComposerKt.sourceInformation($composer3, "C111@4977L328:SectionDropdown.kt#dpus3e");
                                    if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(2100439940, $changed3, -1, "com.openminis.app.ui.components.SectionDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SectionDropdown.kt:111)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.ContainerBox-nbWgWpA(z3, false, mutableInteractionSource2, textFieldColors3, SectionDesign.INSTANCE.getCardShape(), 0.0f, 0.0f, $composer3, 12607920, 96);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }
                            }, $composer2, 54), $composer2, (($dirty3 << 3) & 112) | 224256, 14352390, 15296);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), $composer, 100687920, 199680, 7872);
                    boolean zSectionDropdown$lambda$3 = SectionDropdownKt.SectionDropdown$lambda$3(this.$expanded$delegate);
                    $composer.startReplaceGroup(-413095820);
                    ComposerKt.sourceInformation($composer, "CC(remember):SectionDropdown.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$expanded$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2$2$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return SectionDropdownKt.AnonymousClass2.C00112.invoke$lambda$3$lambda$2(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    $this$ExposedDropdownMenuBox.ExposedDropdownMenu-vNxi1II(zSectionDropdown$lambda$3, (Function0) it$iv2, (Modifier) null, (ScrollState) null, false, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1911971278, true, new AnonymousClass4(this.$items, this.$onSelect, this.$itemLabel, this.$expanded$delegate), $composer, 54), $composer, 48, (ExposedDropdownMenuBoxScope.$stable << 3) | 6 | (($dirty << 3) & 112), 1020);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2$2$4, reason: invalid class name */
            /* JADX INFO: compiled from: SectionDropdown.kt */
            @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
            static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                final /* synthetic */ MutableState<Boolean> $expanded$delegate;
                final /* synthetic */ Function1<T, String> $itemLabel;
                final /* synthetic */ List<T> $items;
                final /* synthetic */ Function1<T, Unit> $onSelect;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass4(List<? extends T> list, Function1<? super T, Unit> function1, Function1<? super T, String> function2, MutableState<Boolean> mutableState) {
                    this.$items = list;
                    this.$onSelect = function1;
                    this.$itemLabel = function2;
                    this.$expanded$delegate = mutableState;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$ExposedDropdownMenu, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$ExposedDropdownMenu, "$this$ExposedDropdownMenu");
                    ComposerKt.sourceInformation($composer, "C*128@5640L25,129@5701L115,127@5591L248:SectionDropdown.kt#dpus3e");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1911971278, $changed, -1, "com.openminis.app.ui.components.SectionDropdown.<anonymous>.<anonymous>.<anonymous> (SectionDropdown.kt:126)");
                        }
                        Iterable $this$forEach$iv = this.$items;
                        final Function1 function1 = this.$onSelect;
                        final Function1 function2 = this.$itemLabel;
                        final MutableState<Boolean> mutableState = this.$expanded$delegate;
                        for (final Object element$iv : $this$forEach$iv) {
                            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-233784929, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2$2$4$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed2) {
                                    ComposerKt.sourceInformation($composer2, "C128@5642L21:SectionDropdown.kt#dpus3e");
                                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-233784929, $changed2, -1, "com.openminis.app.ui.components.SectionDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SectionDropdown.kt:128)");
                                    }
                                    TextKt.Text--4IGK_g((String) function2.invoke(element$iv), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer, 54);
                            $composer.startReplaceGroup(251396177);
                            ComposerKt.sourceInformation($composer, "CC(remember):SectionDropdown.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(element$iv);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.components.SectionDropdownKt$SectionDropdown$2$2$4$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return SectionDropdownKt.AnonymousClass2.C00112.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(function1, element$iv, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
                            mutableState = mutableState;
                            function1 = function1;
                            function2 = function2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onSelect, Object $item, MutableState $expanded$delegate) {
                    SectionDropdownKt.SectionDropdown$lambda$4($expanded$delegate, false);
                    $onSelect.invoke($item);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState $expanded$delegate) {
                SectionDropdownKt.SectionDropdown$lambda$4($expanded$delegate, false);
                return Unit.INSTANCE;
            }
        }
    }
}
