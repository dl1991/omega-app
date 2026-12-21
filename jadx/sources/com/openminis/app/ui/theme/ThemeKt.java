package com.openminis.app.ui.theme;

import android.content.Context;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaChatColor;
import com.omegabot.ui.OmegaChatColorPrefs;
import com.omegabot.ui.OmegaComponentsKt;
import com.omegabot.ui.OmegaFontState;
import com.omegabot.ui.OmegaFonts;
import com.omegabot.ui.OmegaIconPrefs;
import com.omegabot.ui.OmegaMotionKt;
import com.omegabot.ui.OmegaPrefs;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaSkin;
import com.omegabot.ui.OmegaSkins;
import com.omegabot.ui.OmegaSkinsKt;
import com.omegabot.ui.OmegaThemeUnifyKt;
import com.openminis.app.ui.glass.FrostTokens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\r\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a>\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a(\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010 \u001a\u0014\u0010!\u001a\u00020\"*\u00020\"2\u0006\u0010#\u001a\u00020\rH\u0002\u001a\f\u0010$\u001a\u00020\"*\u00020\"H\u0002\u001a\u001c\u0010%\u001a\u00020&2\u0006\u0010#\u001a\u00020\r2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(H\u0002\u001a\u0010\u0010)\u001a\u00020&2\u0006\u0010#\u001a\u00020\rH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017\"\u0011\u0010\u001a\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0011\u0010\u001d\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006*²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002"}, d2 = {"LightColorScheme", "Landroidx/compose/material3/ColorScheme;", "DarkColorScheme", "minisFabColor", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;I)J", "MinisShapes", "Landroidx/compose/material3/Shapes;", "MinisTheme", "", "darkTheme", "", "fontScale", "", "mibot", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZFZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "MIBOT_MAX_FONT_SCALE", "LocalMibotActive", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalMibotActive", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalMibotDark", "getLocalMibotDark", "MibotLightColorScheme", "getMibotLightColorScheme", "()Landroidx/compose/material3/ColorScheme;", "MibotDarkColorScheme", "getMibotDarkColorScheme", "MinisAppearance", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "scale", "Landroidx/compose/ui/text/TextStyle;", "factor", "bidi", "mibotTypography", "Landroidx/compose/material3/Typography;", "family", "Landroidx/compose/ui/text/font/FontFamily;", "scaledTypography", "app_githubDebug", "omegaSkin", "Lcom/omegabot/ui/OmegaSkin;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThemeKt {
    public static final float MIBOT_MAX_FONT_SCALE = 1.15f;
    private static final ColorScheme LightColorScheme = ColorScheme.m2420copyCXl9yA$default(OmegaSkinsKt.omegaColorScheme(OmegaSkins.INSTANCE.getOpenBotDay()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, OmegaSkins.INSTANCE.getOpenBotDay().m9380getBg0d7_KjU(), 0, OmegaSkins.INSTANCE.getOpenBotDay().m9380getBg0d7_KjU(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -40961, 15, null);
    private static final ColorScheme DarkColorScheme = ColorScheme.m2420copyCXl9yA$default(OmegaSkinsKt.omegaColorScheme(OmegaSkins.INSTANCE.getOpenBot()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, OmegaSkins.INSTANCE.getOpenBot().m9380getBg0d7_KjU(), 0, OmegaSkins.INSTANCE.getOpenBot().m9380getBg0d7_KjU(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -40961, 15, null);
    private static final Shapes MinisShapes = new Shapes(RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM()), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9280getLargeD9Ej5fM()), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9281getSheetD9Ej5fM()));
    private static final ProvidableCompositionLocal<Boolean> LocalMibotActive = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.openminis.app.ui.theme.ThemeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ThemeKt.LocalMibotActive$lambda$6());
        }
    });
    private static final ProvidableCompositionLocal<Boolean> LocalMibotDark = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.openminis.app.ui.theme.ThemeKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ThemeKt.LocalMibotDark$lambda$7());
        }
    });
    private static final ColorScheme MibotLightColorScheme = OmegaSkinsKt.omegaColorScheme(OmegaSkins.INSTANCE.getOpenBotDay());
    private static final ColorScheme MibotDarkColorScheme = OmegaSkinsKt.omegaColorScheme(OmegaSkins.INSTANCE.getOpenBot());

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisAppearance$lambda$8(boolean z, Function2 function2, int i, Composer composer, int i2) {
        MinisAppearance(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisTheme$lambda$5(boolean z, float f, boolean z2, Function2 function2, int i, int i2, Composer composer, int i3) {
        MinisTheme(z, f, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final long minisFabColor(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1879258131);
        ComposerKt.sourceInformation($composer, "C(minisFabColor)35@1805L7:Theme.kt#fn1pr9");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1879258131, $changed, -1, "com.openminis.app.ui.theme.minisFabColor (Theme.kt:35)");
        }
        ProvidableCompositionLocal<ChatPalette> localChatPalette = ChatColorsKt.getLocalChatPalette();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localChatPalette);
        ComposerKt.sourceInformationMarkerEnd($composer);
        long jM12730getFabAccent0d7_KjU = ((ChatPalette) objConsume).m12730getFabAccent0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jM12730getFabAccent0d7_KjU;
    }

    public static final void MinisTheme(boolean darkTheme, float fontScale, boolean mibot, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        boolean darkTheme2;
        float f;
        boolean z;
        int $dirty;
        boolean darkTheme3;
        float fontScale2;
        boolean mibot2;
        ColorScheme colorScheme;
        Context omegaCtx;
        final ChatPalette chatPalette;
        float fontScale3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1039565730);
        ComposerKt.sourceInformation($composer2, "C(MinisTheme)P(1,2,3)58@3061L7,59@3098L67,60@3219L16,61@3284L72,74@4084L114,79@4549L76,80@4690L16,96@5439L1064,92@5320L1183:Theme.kt#fn1pr9");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            if ((i & 1) == 0) {
                darkTheme2 = darkTheme;
                int i2 = $composer2.changed(darkTheme2) ? 4 : 2;
                $dirty2 |= i2;
            } else {
                darkTheme2 = darkTheme;
            }
            $dirty2 |= i2;
        } else {
            darkTheme2 = darkTheme;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty2 |= 48;
            f = fontScale;
        } else if (($changed & 48) == 0) {
            f = fontScale;
            $dirty2 |= $composer2.changed(f) ? 32 : 16;
        } else {
            f = fontScale;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty2 |= 384;
            z = mibot;
        } else if (($changed & 384) == 0) {
            z = mibot;
            $dirty2 |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = mibot;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(content) ? 2048 : 1024;
        }
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            darkTheme3 = darkTheme2;
            fontScale3 = f;
            mibot2 = z;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "50@2648L21");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if ((i & 1) != 0) {
                    darkTheme2 = DarkThemeKt.isSystemInDarkTheme($composer2, 0);
                    $dirty2 &= -15;
                }
                float fontScale4 = i3 != 0 ? 1.0f : f;
                if (i4 != 0) {
                    $dirty = $dirty2;
                    darkTheme3 = darkTheme2;
                    fontScale2 = fontScale4;
                    mibot2 = false;
                } else {
                    $dirty = $dirty2;
                    darkTheme3 = darkTheme2;
                    fontScale2 = fontScale4;
                    mibot2 = z;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 1) != 0) {
                    $dirty2 &= -15;
                }
                $dirty = $dirty2;
                darkTheme3 = darkTheme2;
                fontScale2 = f;
                mibot2 = z;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1039565730, $dirty, -1, "com.openminis.app.ui.theme.MinisTheme (Theme.kt:56)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context omegaCtx2 = (Context) objConsume;
            $composer2.startReplaceGroup(549212217);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(omegaCtx2);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                OmegaPrefs.INSTANCE.init(omegaCtx2);
                $composer2.updateRememberedValue(0);
                it$iv = 0;
            }
            ((Number) it$iv).intValue();
            $composer2.endReplaceGroup();
            final State omegaSkin$delegate = SnapshotStateKt.collectAsState(OmegaPrefs.INSTANCE.getSkin(), null, $composer2, 0, 1);
            $composer2.startReplaceGroup(549218174);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(omegaCtx2);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = Boolean.valueOf(OmegaPrefs.INSTANCE.reduceMotion(omegaCtx2));
                $composer2.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            final boolean reduceMotion = ((Boolean) it$iv2).booleanValue();
            $composer2.endReplaceGroup();
            final boolean effectiveDark = mibot2 ? MinisTheme$lambda$1(omegaSkin$delegate).getDark() : darkTheme3;
            if (mibot2) {
                FrostTokens.INSTANCE.m11215setSkinDarkBaseY2TPw74(MinisTheme$lambda$1(omegaSkin$delegate).getDark() ? Color.m5193boximpl(MinisTheme$lambda$1(omegaSkin$delegate).m9389getSurface0d7_KjU()) : null);
                FrostTokens.INSTANCE.m11216setSkinLightBaseY2TPw74(!MinisTheme$lambda$1(omegaSkin$delegate).getDark() ? Color.m5193boximpl(MinisTheme$lambda$1(omegaSkin$delegate).m9389getSurface0d7_KjU()) : null);
            }
            $composer2.startReplaceGroup(549234131);
            ComposerKt.sourceInformation($composer2, "69@3819L73");
            if (mibot2) {
                colorScheme = OmegaMotionKt.animatedScheme(OmegaSkinsKt.omegaColorScheme(MinisTheme$lambda$1(omegaSkin$delegate)), reduceMotion, $composer2, 0);
            } else {
                colorScheme = darkTheme3 ? DarkColorScheme : LightColorScheme;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(549243816);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(omegaCtx2);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                OmegaFonts.INSTANCE.init(omegaCtx2);
                OmegaIconPrefs.INSTANCE.init(omegaCtx2);
                $composer2.updateRememberedValue(0);
                it$iv3 = 0;
            }
            ((Number) it$iv3).intValue();
            $composer2.endReplaceGroup();
            FontFamily omegaFamily = OmegaFontState.INSTANCE.getFamily();
            final float omegaScale = OmegaFontState.INSTANCE.getScale();
            Typography typography = mibot2 ? mibotTypography(fontScale2, omegaFamily) : scaledTypography(fontScale2);
            $composer2.startReplaceGroup(549258658);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(omegaCtx2);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                OmegaChatColorPrefs.INSTANCE.init(omegaCtx2);
                $composer2.updateRememberedValue(0);
                it$iv4 = 0;
            }
            ((Number) it$iv4).intValue();
            $composer2.endReplaceGroup();
            long omegaBubble = ((OmegaChatColor) SnapshotStateKt.collectAsState(OmegaChatColorPrefs.INSTANCE.getColor(), null, $composer2, 0, 1).getValue()).getColor();
            if (mibot2) {
                omegaCtx = omegaCtx2;
                chatPalette = OmegaThemeUnifyKt.m9398omegaChatPaletteWkMShQ(MinisTheme$lambda$1(omegaSkin$delegate), omegaBubble, OmegaComponentsKt.omegaCanvasColor(MinisTheme$lambda$1(omegaSkin$delegate)));
            } else {
                omegaCtx = omegaCtx2;
                chatPalette = darkTheme3 ? ChatColorsKt.getDarkChatPalette() : ChatColorsKt.getLightChatPalette();
            }
            final boolean z2 = mibot2;
            float fontScale5 = fontScale2;
            MaterialThemeKt.MaterialTheme(colorScheme, MinisShapes, typography, ComposableLambdaKt.rememberComposableLambda(173660682, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.theme.ThemeKt.MinisTheme.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:31:0x0078  */
                public final void invoke(Composer $composer3, int $changed2) {
                    Density capped;
                    ComposerKt.sourceInformation($composer3, "C100@5729L7,105@6081L416:Theme.kt#fn1pr9");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(173660682, $changed2, -1, "com.openminis.app.ui.theme.MinisTheme.<anonymous> (Theme.kt:100)");
                    }
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer3.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Density density = (Density) objConsume2;
                    float sysScale = z2 ? RangesKt.coerceAtMost(density.getFontScale(), 1.15f) : density.getFontScale();
                    float userScale = z2 ? omegaScale : 1.0f;
                    if (sysScale == density.getFontScale()) {
                        if (userScale == 1.0f) {
                            capped = density;
                        } else {
                            capped = DensityKt.Density(density.getDensity(), sysScale * userScale);
                        }
                    } else {
                        capped = DensityKt.Density(density.getDensity(), sysScale * userScale);
                    }
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ChatColorsKt.getLocalChatPalette().provides(chatPalette), ThemeKt.getLocalMibotActive().provides(Boolean.valueOf(z2)), ThemeKt.getLocalMibotDark().provides(Boolean.valueOf(effectiveDark)), OmegaSkinsKt.getLocalOmegaSkin().provides(ThemeKt.MinisTheme$lambda$1(omegaSkin$delegate)), OmegaSkinsKt.getLocalReduceMotion().provides(Boolean.valueOf(reduceMotion)), CompositionLocalsKt.getLocalDensity().provides(capped)}, content, $composer3, ProvidedValue.$stable);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 3120, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            fontScale3 = fontScale5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z3 = darkTheme3;
            final float f2 = fontScale3;
            final boolean z4 = mibot2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.theme.ThemeKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.MinisTheme$lambda$5(z3, f2, z4, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaSkin MinisTheme$lambda$1(State<OmegaSkin> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaSkin) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalMibotActive$lambda$6() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalMibotActive() {
        return LocalMibotActive;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalMibotDark$lambda$7() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalMibotDark() {
        return LocalMibotDark;
    }

    public static final ColorScheme getMibotLightColorScheme() {
        return MibotLightColorScheme;
    }

    public static final ColorScheme getMibotDarkColorScheme() {
        return MibotDarkColorScheme;
    }

    public static final void MinisAppearance(final boolean darkTheme, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(818548521);
        ComposerKt.sourceInformation($composer2, "C(MinisAppearance)P(1)170@9197L6,171@9240L10,172@9258L174,168@9075L357:Theme.kt#fn1pr9");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(darkTheme) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(818548521, $dirty2, -1, "com.openminis.app.ui.theme.MinisAppearance (Theme.kt:167)");
            }
            MaterialThemeKt.MaterialTheme(darkTheme ? DarkColorScheme : LightColorScheme, MaterialTheme.INSTANCE.getShapes($composer2, MaterialTheme.$stable), MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable), ComposableLambdaKt.rememberComposableLambda(2063949821, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.theme.ThemeKt.MinisAppearance.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C173@9268L158:Theme.kt#fn1pr9");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2063949821, $changed2, -1, "com.openminis.app.ui.theme.MinisAppearance.<anonymous> (Theme.kt:173)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(ChatColorsKt.getLocalChatPalette().provides(darkTheme ? ChatColorsKt.getDarkChatPalette() : ChatColorsKt.getLightChatPalette()), content, $composer3, ProvidedValue.$stable);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.theme.ThemeKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.MinisAppearance$lambda$8(darkTheme, content, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextStyle scale(TextStyle $this$scale, float factor) {
        if (factor == 1.0f) {
            return $this$scale;
        }
        long arg0$iv = $this$scale.m7411getFontSizeXSAIIZE();
        TextUnitKt.m8153checkArithmeticR2X_6o(arg0$iv);
        return $this$scale.m7406copyp1EtxEg((16777183 & 1) != 0 ? $this$scale.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? $this$scale.spanStyle.getFontSize() : TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(arg0$iv), TextUnit.m8140getValueimpl(arg0$iv) * factor), (16777183 & 4) != 0 ? $this$scale.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? $this$scale.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? $this$scale.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? $this$scale.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? $this$scale.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? $this$scale.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? $this$scale.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? $this$scale.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? $this$scale.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? $this$scale.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? $this$scale.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? $this$scale.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? $this$scale.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? $this$scale.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? $this$scale.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? $this$scale.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? $this$scale.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? $this$scale.platformStyle : null, (16777183 & 1048576) != 0 ? $this$scale.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? $this$scale.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? $this$scale.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? $this$scale.paragraphStyle.getTextMotion() : null);
    }

    private static final TextStyle bidi(TextStyle $this$bidi) {
        return $this$bidi.m7406copyp1EtxEg((16777183 & 1) != 0 ? $this$bidi.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? $this$bidi.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? $this$bidi.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? $this$bidi.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? $this$bidi.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? $this$bidi.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? $this$bidi.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? $this$bidi.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? $this$bidi.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? $this$bidi.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? $this$bidi.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? $this$bidi.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? $this$bidi.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? $this$bidi.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? $this$bidi.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? $this$bidi.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m7805getLefte0LSkKk(), (16777183 & 65536) != 0 ? $this$bidi.paragraphStyle.getTextDirection() : TextDirection.INSTANCE.m7816getContents_7Xco(), (16777183 & 131072) != 0 ? $this$bidi.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? $this$bidi.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? $this$bidi.platformStyle : null, (16777183 & 1048576) != 0 ? $this$bidi.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? $this$bidi.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? $this$bidi.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? $this$bidi.paragraphStyle.getTextMotion() : null);
    }

    static /* synthetic */ Typography mibotTypography$default(float f, FontFamily fontFamily, int i, Object obj) {
        if ((i & 2) != 0) {
            fontFamily = null;
        }
        return mibotTypography(f, fontFamily);
    }

    private static final Typography mibotTypography(float factor, FontFamily family) {
        Typography base = new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        FontWeight n = FontWeight.INSTANCE.getNormal();
        FontWeight md = FontWeight.INSTANCE.getMedium();
        FontWeight sb = FontWeight.INSTANCE.getSemiBold();
        return new Typography(mibotTypography$m(base.getDisplayLarge(), family, factor, 34.0f, 40.0f, n), mibotTypography$m(base.getDisplayMedium(), family, factor, 30.0f, 36.0f, n), mibotTypography$m(base.getDisplaySmall(), family, factor, 26.0f, 32.0f, n), mibotTypography$m(base.getHeadlineLarge(), family, factor, 24.0f, 30.0f, sb), mibotTypography$m(base.getHeadlineMedium(), family, factor, 22.0f, 28.0f, sb), mibotTypography$m(base.getHeadlineSmall(), family, factor, 20.0f, 26.0f, sb), mibotTypography$m(base.getTitleLarge(), family, factor, 17.0f, 23.0f, sb), mibotTypography$m(base.getTitleMedium(), family, factor, 14.5f, 20.0f, md), mibotTypography$m(base.getTitleSmall(), family, factor, 13.5f, 19.0f, md), mibotTypography$m(base.getBodyLarge(), family, factor, 14.0f, 20.0f, n), mibotTypography$m(base.getBodyMedium(), family, factor, 14.0f, 20.0f, n), mibotTypography$m(base.getBodySmall(), family, factor, 12.0f, 17.0f, n), mibotTypography$m(base.getLabelLarge(), family, factor, 13.5f, 18.0f, md), mibotTypography$m(base.getLabelMedium(), family, factor, 12.0f, 16.0f, md), mibotTypography$m(base.getLabelSmall(), family, factor, 11.0f, 15.0f, md));
    }

    private static final TextStyle mibotTypography$m(TextStyle $this$mibotTypography_u24m, FontFamily $family, float $factor, float size, float line, FontWeight weight) {
        return bidi(scale($this$mibotTypography_u24m.m7406copyp1EtxEg((16777183 & 1) != 0 ? $this$mibotTypography_u24m.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? $this$mibotTypography_u24m.spanStyle.getFontSize() : TextUnitKt.getSp(size), (16777183 & 4) != 0 ? $this$mibotTypography_u24m.spanStyle.getFontWeight() : weight, (16777183 & 8) != 0 ? $this$mibotTypography_u24m.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? $this$mibotTypography_u24m.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? $this$mibotTypography_u24m.spanStyle.getFontFamily() : $family == null ? FontFamily.INSTANCE.getDefault() : $family, (16777183 & 64) != 0 ? $this$mibotTypography_u24m.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? $this$mibotTypography_u24m.spanStyle.getLetterSpacing() : TextUnitKt.getSp(0), (16777183 & 256) != 0 ? $this$mibotTypography_u24m.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? $this$mibotTypography_u24m.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? $this$mibotTypography_u24m.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? $this$mibotTypography_u24m.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? $this$mibotTypography_u24m.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? $this$mibotTypography_u24m.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? $this$mibotTypography_u24m.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getLineHeight() : TextUnitKt.getSp(line), (16777183 & 262144) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? $this$mibotTypography_u24m.platformStyle : null, (16777183 & 1048576) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? $this$mibotTypography_u24m.paragraphStyle.getTextMotion() : null), $factor));
    }

    private static final Typography scaledTypography(float factor) {
        Typography base = new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        return new Typography(bidi(scale(base.getDisplayLarge(), factor)), bidi(scale(base.getDisplayMedium(), factor)), bidi(scale(base.getDisplaySmall(), factor)), bidi(scale(base.getHeadlineLarge(), factor)), bidi(scale(base.getHeadlineMedium(), factor)), bidi(scale(base.getHeadlineSmall(), factor)), bidi(scale(base.getTitleLarge(), factor)), bidi(scale(base.getTitleMedium(), factor)), bidi(scale(base.getTitleSmall(), factor)), bidi(scale(base.getBodyLarge(), factor)), bidi(scale(base.getBodyMedium(), factor)), bidi(scale(base.getBodySmall(), factor)), bidi(scale(base.getLabelLarge(), factor)), bidi(scale(base.getLabelMedium(), factor)), bidi(scale(base.getLabelSmall(), factor)));
    }
}
