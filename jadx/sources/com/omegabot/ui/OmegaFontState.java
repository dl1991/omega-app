package com.omegabot.ui;

import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontWeight;
import com.openminis.app.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: OmegaFonts.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/omegabot/ui/OmegaFontState;", "", "<init>", "()V", "<set-?>", "Landroidx/compose/ui/text/font/FontFamily;", "family", "getFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "setFamily$app_githubDebug", "(Landroidx/compose/ui/text/font/FontFamily;)V", "family$delegate", "Landroidx/compose/runtime/MutableState;", "", "scale", "getScale", "()F", "setScale$app_githubDebug", "(F)V", "scale$delegate", "Landroidx/compose/runtime/MutableFloatState;", "code", "getCode", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaFontState {
    public static final int $stable = 0;
    public static final OmegaFontState INSTANCE = new OmegaFontState();

    /* JADX INFO: renamed from: family$delegate, reason: from kotlin metadata */
    private static final MutableState family = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: scale$delegate, reason: from kotlin metadata */
    private static final MutableFloatState scale = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.906f);
    private static final FontFamily code = FontFamilyKt.FontFamily(FontKt.m7474FontYpTlLL0$default(R.font.jetbrains_mono_regular, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null), FontKt.m7474FontYpTlLL0$default(R.font.jetbrains_mono_bold, FontWeight.INSTANCE.getBold(), 0, 0, 12, null));

    private OmegaFontState() {
    }

    public final FontFamily getFamily() {
        State $this$getValue$iv = family;
        return (FontFamily) $this$getValue$iv.getValue();
    }

    public final void setFamily$app_githubDebug(FontFamily fontFamily) {
        MutableState $this$setValue$iv = family;
        $this$setValue$iv.setValue(fontFamily);
    }

    public final float getScale() {
        FloatState $this$getValue$iv = scale;
        return $this$getValue$iv.getFloatValue();
    }

    public final void setScale$app_githubDebug(float f) {
        MutableFloatState $this$setValue$iv = scale;
        $this$setValue$iv.setFloatValue(f);
    }

    public final FontFamily getCode() {
        return code;
    }
}
