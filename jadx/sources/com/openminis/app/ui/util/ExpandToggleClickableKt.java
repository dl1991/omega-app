package com.openminis.app.ui.util;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.Role;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.UiStates;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpandToggleClickable.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\u001aQ\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\f\"\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"expandToggleClickable", "Landroidx/compose/ui/Modifier;", "onClickLabel", "", InterfacesKt.DESCRIBED_ROLE, "Landroidx/compose/ui/semantics/Role;", "pressedShape", "Landroidx/compose/ui/graphics/Shape;", "onLongClick", "Lkotlin/Function0;", "", "onClick", "expandToggleClickable-UMe6uN4", "PRESSED_TINT_ALPHA", "", "app_githubDebug", UiStates.PRESSED, ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExpandToggleClickableKt {
    private static final float PRESSED_TINT_ALPHA = 0.06f;

    /* JADX INFO: renamed from: expandToggleClickable-UMe6uN4, reason: not valid java name */
    public static final Modifier m12773expandToggleClickableUMe6uN4(Modifier expandToggleClickable, final String onClickLabel, final Role role, final Shape pressedShape, final Function0<Unit> function0, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(expandToggleClickable, "$this$expandToggleClickable");
        Intrinsics.checkNotNullParameter(pressedShape, "pressedShape");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return ComposedModifierKt.composed$default(expandToggleClickable, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.openminis.app.ui.util.ExpandToggleClickableKt$expandToggleClickable$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
                long jM5238getTransparent0d7_KjU;
                Modifier modifierM304combinedClickableauXiCPI;
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                $composer.startReplaceGroup(2000358770);
                ComposerKt.sourceInformation($composer, "C47@2295L39,48@2366L25,49@2434L11:ExpandToggleClickable.kt#6d9wey");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2000358770, $changed, -1, "com.openminis.app.ui.util.expandToggleClickable.<anonymous> (ExpandToggleClickable.kt:47)");
                }
                $composer.startReplaceGroup(-2112985422);
                ComposerKt.sourceInformation($composer, "CC(remember):ExpandToggleClickable.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                MutableInteractionSource interaction = (MutableInteractionSource) it$iv;
                $composer.endReplaceGroup();
                if (invoke$lambda$1(PressInteractionKt.collectIsPressedAsState(interaction, $composer, 6))) {
                    long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                    jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(onSurface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface) : 0.0f);
                } else {
                    jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                }
                long tint = jM5238getTransparent0d7_KjU;
                Modifier base = BackgroundKt.m259backgroundbw27NRU(composed, tint, pressedShape);
                if (function0 == null) {
                    modifierM304combinedClickableauXiCPI = ClickableKt.m296clickableO2vRcR0(base, interaction, null, (24 & 4) != 0, (24 & 8) != 0 ? null : onClickLabel, (24 & 16) != 0 ? null : role, onClick);
                } else {
                    modifierM304combinedClickableauXiCPI = ClickableKt.m304combinedClickableauXiCPI(base, interaction, null, (444 & 4) != 0, (444 & 8) != 0 ? null : onClickLabel, (444 & 16) != 0 ? null : role, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function0, (444 & 128) != 0 ? null : null, (444 & 256) != 0, onClick);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return modifierM304combinedClickableauXiCPI;
            }

            private static final boolean invoke$lambda$1(State<Boolean> state) {
                Object thisObj$iv = state.getValue();
                return ((Boolean) thisObj$iv).booleanValue();
            }
        }, 1, null);
    }
}
