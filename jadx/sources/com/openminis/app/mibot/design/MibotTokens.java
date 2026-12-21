package com.openminis.app.mibot.design;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaSkin;
import com.omegabot.ui.OmegaSkinsKt;
import com.openminis.app.ui.glass.FrostTokens;
import com.openminis.app.ui.theme.ThemeKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: MibotUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b7\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u00102\u001a\u00020\u0012H\u0007¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0012H\u0007¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u00020\u0012H\u0007¢\u0006\u0004\b8\u00104J\u000f\u00109\u001a\u00020\u0012H\u0007¢\u0006\u0004\b:\u00104J\u000f\u0010;\u001a\u00020\u0012H\u0007¢\u0006\u0004\b<\u00104J\u000f\u0010=\u001a\u00020\u0012H\u0007¢\u0006\u0004\b>\u00104J\u000f\u0010?\u001a\u00020\u0012H\u0007¢\u0006\u0004\b@\u00104J\u000f\u0010A\u001a\u00020\u0012H\u0007¢\u0006\u0004\bB\u00104J\u000f\u0010C\u001a\u00020\u0012H\u0007¢\u0006\u0004\bD\u00104J\u000f\u0010E\u001a\u00020\u0012H\u0007¢\u0006\u0004\bF\u00104J\u000f\u0010G\u001a\u00020\u0012H\u0007¢\u0006\u0004\bH\u00104R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0016\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0018\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u001a\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u001c\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u001e\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010 \u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b!\u0010\u0014R\u0013\u0010\"\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b#\u0010\u0014R\u0013\u0010$\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b%\u0010\u0014R\u0013\u0010&\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b'\u0010\u0014R\u0013\u0010(\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b)\u0010\u0014R\u0013\u0010*\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b+\u0010\u0014R\u0013\u0010,\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b-\u0010\u0014R\u0013\u0010.\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b/\u0010\u0014R\u0013\u00100\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b1\u0010\u0014¨\u0006I"}, d2 = {"Lcom/openminis/app/mibot/design/MibotTokens;", "", "<init>", "()V", "CardRadius", "Landroidx/compose/ui/unit/Dp;", "getCardRadius-D9Ej5fM", "()F", "F", "RowRadius", "getRowRadius-D9Ej5fM", "ScreenPadding", "getScreenPadding-D9Ej5fM", "CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getCardShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "Slate", "Landroidx/compose/ui/graphics/Color;", "getSlate-0d7_KjU", "()J", "J", "Sky", "getSky-0d7_KjU", "Brick", "getBrick-0d7_KjU", "Green", "getGreen-0d7_KjU", "Purple", "getPurple-0d7_KjU", "Red", "getRed-0d7_KjU", "Teal", "getTeal-0d7_KjU", "Amber", "getAmber-0d7_KjU", "Taupe", "getTaupe-0d7_KjU", "Rose", "getRose-0d7_KjU", "Navy", "getNavy-0d7_KjU", "Steel", "getSteel-0d7_KjU", "Ok", "getOk-0d7_KjU", "Warn", "getWarn-0d7_KjU", "Err", "getErr-0d7_KjU", "hairline", "hairline-WaAFU9c", "(Landroidx/compose/runtime/Composer;I)J", "card", "card-WaAFU9c", "iconTint", "iconTint-WaAFU9c", "tile", "tile-WaAFU9c", "field", "field-WaAFU9c", "okColor", "okColor-WaAFU9c", "warnColor", "warnColor-WaAFU9c", "errColor", "errColor-WaAFU9c", "tonal", "tonal-WaAFU9c", UiStates.SELECTED, "selected-WaAFU9c", "accent", "accent-WaAFU9c", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MibotTokens {
    public static final int $stable = 0;
    public static final MibotTokens INSTANCE = new MibotTokens();
    private static final float CardRadius = MibotRadius.INSTANCE.m9783getCardD9Ej5fM();
    private static final float RowRadius = MibotRadius.INSTANCE.m9785getRowD9Ej5fM();
    private static final float ScreenPadding = MibotSpace.INSTANCE.m9791getScreenD9Ej5fM();
    private static final RoundedCornerShape CardShape = MibotRadius.INSTANCE.getCardShape();
    private static final long Slate = ColorKt.Color(4286351254L);
    private static final long Sky = ColorKt.Color(4284190191L);
    private static final long Brick = ColorKt.Color(4293954092L);
    private static final long Green = ColorKt.Color(4281316988L);
    private static final long Purple = ColorKt.Color(4288379887L);
    private static final long Red = ColorKt.Color(4293216333L);
    private static final long Teal = ColorKt.Color(4281381063L);
    private static final long Amber = ColorKt.Color(4292911152L);
    private static final long Taupe = ColorKt.Color(4288519587L);
    private static final long Rose = ColorKt.Color(4293421728L);
    private static final long Navy = ColorKt.Color(4285365493L);
    private static final long Steel = ColorKt.Color(4287532691L);
    private static final long Ok = ColorKt.Color(4281316988L);
    private static final long Warn = ColorKt.Color(4292911152L);
    private static final long Err = ColorKt.Color(4293216333L);

    private MibotTokens() {
    }

    /* JADX INFO: renamed from: getCardRadius-D9Ej5fM, reason: not valid java name */
    public final float m9801getCardRadiusD9Ej5fM() {
        return CardRadius;
    }

    /* JADX INFO: renamed from: getRowRadius-D9Ej5fM, reason: not valid java name */
    public final float m9809getRowRadiusD9Ej5fM() {
        return RowRadius;
    }

    /* JADX INFO: renamed from: getScreenPadding-D9Ej5fM, reason: not valid java name */
    public final float m9810getScreenPaddingD9Ej5fM() {
        return ScreenPadding;
    }

    public final RoundedCornerShape getCardShape() {
        return CardShape;
    }

    /* JADX INFO: renamed from: getSlate-0d7_KjU, reason: not valid java name */
    public final long m9812getSlate0d7_KjU() {
        return Slate;
    }

    /* JADX INFO: renamed from: getSky-0d7_KjU, reason: not valid java name */
    public final long m9811getSky0d7_KjU() {
        return Sky;
    }

    /* JADX INFO: renamed from: getBrick-0d7_KjU, reason: not valid java name */
    public final long m9800getBrick0d7_KjU() {
        return Brick;
    }

    /* JADX INFO: renamed from: getGreen-0d7_KjU, reason: not valid java name */
    public final long m9803getGreen0d7_KjU() {
        return Green;
    }

    /* JADX INFO: renamed from: getPurple-0d7_KjU, reason: not valid java name */
    public final long m9806getPurple0d7_KjU() {
        return Purple;
    }

    /* JADX INFO: renamed from: getRed-0d7_KjU, reason: not valid java name */
    public final long m9807getRed0d7_KjU() {
        return Red;
    }

    /* JADX INFO: renamed from: getTeal-0d7_KjU, reason: not valid java name */
    public final long m9815getTeal0d7_KjU() {
        return Teal;
    }

    /* JADX INFO: renamed from: getAmber-0d7_KjU, reason: not valid java name */
    public final long m9799getAmber0d7_KjU() {
        return Amber;
    }

    /* JADX INFO: renamed from: getTaupe-0d7_KjU, reason: not valid java name */
    public final long m9814getTaupe0d7_KjU() {
        return Taupe;
    }

    /* JADX INFO: renamed from: getRose-0d7_KjU, reason: not valid java name */
    public final long m9808getRose0d7_KjU() {
        return Rose;
    }

    /* JADX INFO: renamed from: getNavy-0d7_KjU, reason: not valid java name */
    public final long m9804getNavy0d7_KjU() {
        return Navy;
    }

    /* JADX INFO: renamed from: getSteel-0d7_KjU, reason: not valid java name */
    public final long m9813getSteel0d7_KjU() {
        return Steel;
    }

    /* JADX INFO: renamed from: getOk-0d7_KjU, reason: not valid java name */
    public final long m9805getOk0d7_KjU() {
        return Ok;
    }

    /* JADX INFO: renamed from: getWarn-0d7_KjU, reason: not valid java name */
    public final long m9816getWarn0d7_KjU() {
        return Warn;
    }

    /* JADX INFO: renamed from: getErr-0d7_KjU, reason: not valid java name */
    public final long m9802getErr0d7_KjU() {
        return Err;
    }

    /* JADX INFO: renamed from: hairline-WaAFU9c, reason: not valid java name */
    public final long m9817hairlineWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, -1536005374, "C(hairline)157@6417L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1536005374, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.hairline (MibotUi.kt:157)");
        }
        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localOmegaSkin);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM9381getEdge0d7_KjU = ((OmegaSkin) objConsume).m9381getEdge0d7_KjU();
        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9381getEdge0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9381getEdge0d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9381getEdge0d7_KjU) : 0.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM5201copywmQWz5c;
    }

    /* JADX INFO: renamed from: card-WaAFU9c, reason: not valid java name */
    public final long m9796cardWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, -77277380, "C(card)167@6850L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-77277380, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.card (MibotUi.kt:167)");
        }
        FrostTokens frostTokens = FrostTokens.INSTANCE;
        ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localMibotDark);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM11208flatXeAY9LY$default = FrostTokens.m11208flatXeAY9LY$default(frostTokens, ((Boolean) objConsume).booleanValue(), null, false, 6, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM11208flatXeAY9LY$default;
    }

    /* JADX INFO: renamed from: iconTint-WaAFU9c, reason: not valid java name */
    public final long m9818iconTintWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 250904128, "C(iconTint)172@7033L11:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(250904128, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.iconTint (MibotUi.kt:172)");
        }
        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return onSurfaceVariant;
    }

    /* JADX INFO: renamed from: tile-WaAFU9c, reason: not valid java name */
    public final long m9821tileWaAFU9c(Composer $composer, int $changed) {
        long jColor;
        ComposerKt.sourceInformationMarkerStart($composer, 1553744346, "C(tile)177@7189L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1553744346, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.tile (MibotUi.kt:177)");
        }
        ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localMibotDark);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (((Boolean) objConsume).booleanValue()) {
            long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            jColor = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.07f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f);
        } else {
            jColor = ColorKt.Color(252842516);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jColor;
    }

    /* JADX INFO: renamed from: field-WaAFU9c, reason: not valid java name */
    public final long m9798fieldWaAFU9c(Composer $composer, int $changed) {
        long jM5240getWhite0d7_KjU;
        int i;
        Object obj;
        float f;
        ComposerKt.sourceInformationMarkerStart($composer, -1049345334, "C(field)182@7374L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1049345334, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.field (MibotUi.kt:182)");
        }
        ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localMibotDark);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (((Boolean) objConsume).booleanValue()) {
            jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            i = 14;
            obj = null;
            f = 0.06f;
        } else {
            jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            i = 14;
            obj = null;
            f = 0.55f;
        }
        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM5201copywmQWz5c;
    }

    /* JADX INFO: renamed from: okColor-WaAFU9c, reason: not valid java name */
    public final long m9819okColorWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 528987319, "C(okColor)186@7551L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(528987319, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.okColor (MibotUi.kt:186)");
        }
        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localOmegaSkin);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM9387getOk0d7_KjU = ((OmegaSkin) objConsume).m9387getOk0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM9387getOk0d7_KjU;
    }

    /* JADX INFO: renamed from: warnColor-WaAFU9c, reason: not valid java name */
    public final long m9823warnColorWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1691763917, "C(warnColor)190@7663L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1691763917, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.warnColor (MibotUi.kt:190)");
        }
        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localOmegaSkin);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM9391getWarn0d7_KjU = ((OmegaSkin) objConsume).m9391getWarn0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM9391getWarn0d7_KjU;
    }

    /* JADX INFO: renamed from: errColor-WaAFU9c, reason: not valid java name */
    public final long m9797errColorWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 745950506, "C(errColor)194@7776L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(745950506, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.errColor (MibotUi.kt:194)");
        }
        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localOmegaSkin);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM9379getBad0d7_KjU = ((OmegaSkin) objConsume).m9379getBad0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM9379getBad0d7_KjU;
    }

    /* JADX INFO: renamed from: tonal-WaAFU9c, reason: not valid java name */
    public final long m9822tonalWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1872806030, "C(tonal)199@7957L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1872806030, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.tonal (MibotUi.kt:199)");
        }
        FrostTokens frostTokens = FrostTokens.INSTANCE;
        ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localMibotDark);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM11208flatXeAY9LY$default = FrostTokens.m11208flatXeAY9LY$default(frostTokens, ((Boolean) objConsume).booleanValue(), null, false, 6, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM11208flatXeAY9LY$default;
    }

    /* JADX INFO: renamed from: selected-WaAFU9c, reason: not valid java name */
    public final long m9820selectedWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 530483015, "C(selected)204@8138L11,204@8190L7:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(530483015, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.selected (MibotUi.kt:204)");
        }
        long primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
        ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localMibotDark);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(primary, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary) : ((Boolean) objConsume).booleanValue() ? 0.18f : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary) : 0.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM5201copywmQWz5c;
    }

    /* JADX INFO: renamed from: accent-WaAFU9c, reason: not valid java name */
    public final long m9795accentWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, -1376448906, "C(accent)209@8377L11:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1376448906, $changed, -1, "com.openminis.app.mibot.design.MibotTokens.accent (MibotUi.kt:209)");
        }
        long primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return primary;
    }
}
