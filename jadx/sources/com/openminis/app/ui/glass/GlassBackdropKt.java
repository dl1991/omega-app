package com.openminis.app.ui.glass;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.omegabot.ui.OmegaComponentsKt;
import com.omegabot.ui.OmegaSkin;
import com.omegabot.ui.OmegaSkinsKt;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.theme.ThemeKt;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: GlassBackdrop.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0002\u0010\u0007\u001a!\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a'\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002"}, d2 = {"rememberWeather", "Lcom/openminis/app/ui/glass/WeatherKind;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/glass/WeatherKind;", "rememberPhotoBitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "path", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;", "GlassBackdrop", "", "modifier", "Landroidx/compose/ui/Modifier;", Routes.SETTINGS, "Lcom/openminis/app/ui/glass/GlassSettings;", "(Landroidx/compose/ui/Modifier;Lcom/openminis/app/ui/glass/GlassSettings;Landroidx/compose/runtime/Composer;II)V", "AmbientGradient", "style", "Lcom/openminis/app/ui/glass/GlassStyle;", "motion", "Lcom/openminis/app/ui/glass/BackdropMotion;", "(Landroidx/compose/ui/Modifier;Lcom/openminis/app/ui/glass/GlassStyle;Lcom/openminis/app/ui/glass/BackdropMotion;Landroidx/compose/runtime/Composer;II)V", "MibotBackdrop", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "weather", "bmp", "hour", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GlassBackdropKt {

    /* JADX INFO: compiled from: GlassBackdrop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BackdropMode.values().length];
            try {
                iArr[BackdropMode.PHOTO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BackdropMode.AMBIENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BackdropMode.PLAIN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AmbientGradient$lambda$11(Modifier modifier, GlassStyle glassStyle, BackdropMotion backdropMotion, int i, int i2, Composer composer, int i3) {
        AmbientGradient(modifier, glassStyle, backdropMotion, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Unit AmbientGradient$lambda$13(Modifier modifier, GlassStyle glassStyle, BackdropMotion backdropMotion, int i, int i2, Composer composer, int i3) {
        AmbientGradient(modifier, glassStyle, backdropMotion, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AmbientGradient$lambda$15(Modifier modifier, GlassStyle glassStyle, BackdropMotion backdropMotion, int i, int i2, Composer composer, int i3) {
        AmbientGradient(modifier, glassStyle, backdropMotion, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassBackdrop$lambda$6(Modifier modifier, GlassSettings glassSettings, int i, int i2, Composer composer, int i3) {
        GlassBackdrop(modifier, glassSettings, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotBackdrop$lambda$20(Modifier modifier, int i, int i2, Composer composer, int i3) {
        MibotBackdrop(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final WeatherKind rememberWeather(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1591266017);
        ComposerKt.sourceInformation($composer, "C(rememberWeather)28@1117L7,29@1178L126,29@1144L160:GlassBackdrop.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1591266017, $changed, -1, "com.openminis.app.ui.glass.rememberWeather (GlassBackdrop.kt:27)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        WeatherKind weatherKind = WeatherKind.UNKNOWN;
        $composer.startReplaceGroup(1054654351);
        ComposerKt.sourceInformation($composer, "CC(remember):GlassBackdrop.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = (Function2) new GlassBackdropKt$rememberWeather$weather$2$1(context, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        State weather$delegate = SnapshotStateKt.produceState(weatherKind, (Function2) it$iv, $composer, 6);
        WeatherKind weatherKindRememberWeather$lambda$1 = rememberWeather$lambda$1(weather$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return weatherKindRememberWeather$lambda$1;
    }

    private static final WeatherKind rememberWeather$lambda$1(State<? extends WeatherKind> state) {
        Object thisObj$iv = state.getValue();
        return (WeatherKind) thisObj$iv;
    }

    private static final ImageBitmap rememberPhotoBitmap(String path, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1469532389);
        ComposerKt.sourceInformation($composer, "C(rememberPhotoBitmap)40@1456L179,40@1417L218:GlassBackdrop.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1469532389, $changed, -1, "com.openminis.app.ui.glass.rememberPhotoBitmap (GlassBackdrop.kt:39)");
        }
        $composer.startReplaceGroup(1517277905);
        ComposerKt.sourceInformation($composer, "CC(remember):GlassBackdrop.kt#9igjgp");
        boolean invalid$iv = ((($changed & 14) ^ 6) > 4 && $composer.changed(path)) || ($changed & 6) == 4;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = (Function2) new GlassBackdropKt$rememberPhotoBitmap$bmp$2$1(path, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        State bmp$delegate = SnapshotStateKt.produceState((Object) null, path, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer, (($changed << 3) & 112) | 6);
        ImageBitmap imageBitmapRememberPhotoBitmap$lambda$3 = rememberPhotoBitmap$lambda$3(bmp$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return imageBitmapRememberPhotoBitmap$lambda$3;
    }

    private static final ImageBitmap rememberPhotoBitmap$lambda$3(State<? extends ImageBitmap> state) {
        Object thisObj$iv = state.getValue();
        return (ImageBitmap) thisObj$iv;
    }

    public static final void GlassBackdrop(Modifier modifier, GlassSettings settings, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        GlassSettings glassSettings;
        int $dirty;
        final Modifier modifier3;
        final GlassSettings settings2;
        int $dirty2;
        long c;
        Composer $composer2 = $composer.startRestartGroup(-700961040);
        ComposerKt.sourceInformation($composer2, "C(GlassBackdrop):GlassBackdrop.kt#ffyv6g");
        int $dirty3 = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty3 |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty3 |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 48) == 0) {
            if ((i & 2) == 0) {
                glassSettings = settings;
                int i3 = $composer2.changed(glassSettings) ? 32 : 16;
                $dirty3 |= i3;
            } else {
                glassSettings = settings;
            }
            $dirty3 |= i3;
        } else {
            glassSettings = settings;
        }
        if (($dirty3 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            settings2 = glassSettings;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "*56@1975L7,57@2004L38,57@2043L16");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i & 2) != 0) {
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Context ctx = (Context) objConsume;
                    $composer2.startReplaceGroup(-1603720863);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassBackdrop.kt#9igjgp");
                    boolean invalid$iv = $composer2.changed(ctx);
                    Object it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = GlassPrefs.INSTANCE.flow(ctx);
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer2.endReplaceGroup();
                    settings2 = (GlassSettings) SnapshotStateKt.collectAsState((StateFlow) it$iv, null, $composer2, 0, 1).getValue();
                    $dirty = $dirty3 & (-113);
                    modifier3 = modifier4;
                } else {
                    $dirty = $dirty3;
                    modifier3 = modifier4;
                    settings2 = glassSettings;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty3 &= -113;
                }
                $dirty = $dirty3;
                modifier3 = modifier2;
                settings2 = glassSettings;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-700961040, $dirty, -1, "com.openminis.app.ui.glass.GlassBackdrop (GlassBackdrop.kt:59)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[settings2.getMode().ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(-600426892);
                    ComposerKt.sourceInformation($composer2, "62@2158L39");
                    ImageBitmap bmp = rememberPhotoBitmap(settings2.getPhotoPath(), $composer2, 0);
                    if (bmp != null) {
                        $composer2.startReplaceGroup(-600341456);
                        ComposerKt.sourceInformation($composer2, "64@2245L214");
                        $dirty2 = $dirty;
                        ImageKt.m326Image5hnEew(bmp, null, SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, $composer2, 24624, 232);
                        $composer2.endReplaceGroup();
                    } else {
                        $dirty2 = $dirty;
                        $composer2.startReplaceGroup(-600095657);
                        ComposerKt.sourceInformation($composer2, "71@2513L23");
                        OmegaComponentsKt.OmegaBackdrop(modifier3, $composer2, $dirty2 & 14, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(-573539268);
                    ComposerKt.sourceInformation($composer2, "75@2775L7");
                    ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer2.consume(localMibotActive);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (((Boolean) objConsume2).booleanValue()) {
                        $composer2.startReplaceGroup(-573537069);
                        ComposerKt.sourceInformation($composer2, "75@2800L23");
                        OmegaComponentsKt.OmegaBackdrop(modifier3, $composer2, $dirty & 14, 0);
                    } else {
                        $composer2.startReplaceGroup(-573536106);
                        ComposerKt.sourceInformation($composer2, "75@2829L58");
                        AmbientGradient(modifier3, settings2.getStyle(), settings2.getMotion(), $composer2, $dirty & 14, 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endReplaceGroup();
                    $dirty2 = $dirty;
                    break;
                case 3:
                    $composer2.startReplaceGroup(-599651582);
                    ComposerKt.sourceInformation($composer2, "77@2985L7,80@3255L41");
                    ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = $composer2.consume(localMibotDark);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ((Boolean) objConsume3).booleanValue();
                    $composer2.startReplaceGroup(-573530101);
                    ComposerKt.sourceInformation($composer2, "79@3180L7");
                    if (settings2.getSolidColor() != 0) {
                        c = ColorKt.Color(settings2.getSolidColor());
                    } else {
                        ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume4 = $composer2.consume(localOmegaSkin);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        c = OmegaComponentsKt.omegaCanvasColor((OmegaSkin) objConsume4);
                    }
                    $composer2.endReplaceGroup();
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), c, null, 2, null), $composer2, 0);
                    $composer2.endReplaceGroup();
                    $dirty2 = $dirty;
                    break;
                default:
                    $composer2.startReplaceGroup(-573558869);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassBackdropKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassBackdropKt.GlassBackdrop$lambda$6(modifier3, settings2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AmbientGradient(final Modifier modifier, final GlassStyle style, BackdropMotion motion, Composer $composer, final int $changed, final int i) {
        BackdropMotion backdropMotion;
        BackdropMotion motion2;
        Composer $composer2 = $composer.startRestartGroup(-436478786);
        ComposerKt.sourceInformation($composer2, "C(AmbientGradient)P(!1,2)87@3461L17,89@3572L80,90@3678L134,90@3657L155,107@4304L138,110@4447L28:GlassBackdrop.kt#ffyv6g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(style) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            backdropMotion = motion;
        } else if (($changed & 384) == 0) {
            backdropMotion = motion;
            $dirty |= $composer2.changed(backdropMotion) ? 256 : 128;
        } else {
            backdropMotion = motion;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            motion2 = i2 != 0 ? BackdropMotion.FULL : backdropMotion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-436478786, $dirty2, -1, "com.openminis.app.ui.glass.AmbientGradient (GlassBackdrop.kt:86)");
            }
            WeatherKind weather = rememberWeather($composer2, 0);
            $composer2.startReplaceGroup(-1363594366);
            ComposerKt.sourceInformation($composer2, "CC(remember):GlassBackdrop.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotIntStateKt.mutableIntStateOf(Calendar.getInstance().get(11));
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableIntState hour$delegate = (MutableIntState) it$iv;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1363590920);
            ComposerKt.sourceInformation($composer2, "CC(remember):GlassBackdrop.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new GlassBackdropKt$AmbientGradient$1$1(hour$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer2, 6);
            $composer2.startReplaceGroup(-1363586392);
            ComposerKt.sourceInformation($composer2, "96@3865L7,98@3987L23");
            ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMibotActive);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (((Boolean) objConsume).booleanValue()) {
                OmegaComponentsKt.OmegaBackdrop(modifier, $composer2, $dirty2 & 14, 0);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final BackdropMotion backdropMotion2 = motion2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassBackdropKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GlassBackdropKt.AmbientGradient$lambda$11(modifier, style, backdropMotion2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1363579348);
            ComposerKt.sourceInformation($composer2, "102@4110L7,103@4138L75,104@4222L43");
            $composer2.endReplaceGroup();
            int iAmbientGradient$lambda$8 = AmbientGradient$lambda$8(hour$delegate);
            $composer2.startReplaceGroup(-1363570884);
            ComposerKt.sourceInformation($composer2, "CC(remember):GlassBackdrop.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(iAmbientGradient$lambda$8) | $composer2.changed(weather) | (($dirty2 & 112) == 32);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                AmbientPalette ambientPalette = AmbientPalette.INSTANCE;
                AmbientPalette ambientPalette2 = AmbientPalette.INSTANCE;
                AmbientPalette ambientPalette3 = AmbientPalette.INSTANCE;
                int $i$f$cache = AmbientGradient$lambda$8(hour$delegate);
                Object value$iv3 = ambientPalette.styled(ambientPalette2.colors(ambientPalette3.phaseFor($i$f$cache), weather), style);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            List colors = (List) it$iv3;
            $composer2.endReplaceGroup();
            AmbientFogKt.AmbientFog(colors, modifier, $composer2, ($dirty2 << 3) & 112, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            motion2 = backdropMotion;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final BackdropMotion backdropMotion3 = motion2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassBackdropKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassBackdropKt.AmbientGradient$lambda$15(modifier, style, backdropMotion3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int AmbientGradient$lambda$8(MutableIntState $hour$delegate) {
        MutableIntState $this$getValue$iv = $hour$delegate;
        return $this$getValue$iv.getIntValue();
    }

    public static final void MibotBackdrop(Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        long veil;
        Composer $composer2 = $composer.startRestartGroup(1896099438);
        ComposerKt.sourceInformation($composer2, "C(MibotBackdrop)119@4729L7,120@4757L46,120@4804L16,121@4878L7,122@4890L1047:GlassBackdrop.kt#ffyv6g");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1896099438, $dirty, -1, "com.openminis.app.ui.glass.MibotBackdrop (GlassBackdrop.kt:118)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-1208107527);
            ComposerKt.sourceInformation($composer2, "CC(remember):GlassBackdrop.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(context);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = GlassPrefs.INSTANCE.flow(context);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            State settings$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, null, $composer2, 0, 1);
            ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localMibotDark);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean dark = ((Boolean) objConsume2).booleanValue();
            Modifier modifier$iv = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier modifier$iv$iv = modifier3;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1391890975, "C:GlassBackdrop.kt#ffyv6g");
            if (MibotBackdrop$lambda$17(settings$delegate).getMode() != BackdropMode.PHOTO) {
                $composer2.startReplaceGroup(-786383367);
                ComposerKt.sourceInformation($composer2, "124@5066L15");
                OmegaComponentsKt.OmegaBackdrop(null, $composer2, 0, 1);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-786382676);
                ComposerKt.sourceInformation($composer2, "124@5087L34");
                GlassBackdrop(null, MibotBackdrop$lambda$17(settings$delegate), $composer2, 0, 1);
                $composer2.endReplaceGroup();
            }
            $composer2.startReplaceGroup(-786380533);
            ComposerKt.sourceInformation($composer2, "128@5456L44,131@5652L136,132@5805L102");
            if (MibotBackdrop$lambda$17(settings$delegate).getMode() == BackdropMode.PHOTO && MibotBackdrop$lambda$17(settings$delegate).getPhotoPath() != null) {
                if (!dark) {
                    long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                    veil = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : RangesKt.coerceIn(MibotBackdrop$lambda$17(settings$delegate).getDim() * 0.85f, 0.15f, 0.85f), (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f);
                } else {
                    long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                    veil = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : RangesKt.coerceIn(MibotBackdrop$lambda$17(settings$delegate).getDim(), 0.15f, 0.9f), (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
                }
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), veil, null, 2, null), $composer2, 0);
                if (MibotBackdrop$lambda$17(settings$delegate).getFogOverPhoto()) {
                    $composer2.startReplaceGroup(-786364494);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassBackdrop.kt#9igjgp");
                    boolean invalid$iv2 = $composer2.changed(dark);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = AtmospherePalette.INSTANCE.of(dark, Calendar.getInstance().get(11), WeatherKind.UNKNOWN);
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    Atmos atmos = (Atmos) it$iv2;
                    $composer2.endReplaceGroup();
                    AtmosphereKt.AtmosphereBackdrop(atmos.m11183copyHJUTxJo((7896 & 1) != 0 ? atmos.top : 0L, (7896 & 2) != 0 ? atmos.mid : 0L, (7896 & 4) != 0 ? atmos.bottom : 0L, (7896 & 8) != 0 ? atmos.haze : 0L, (7896 & 16) != 0 ? atmos.hazeAmount : atmos.getHazeAmount() * 1.4f, (7896 & 32) != 0 ? atmos.glow : 0L, (7896 & 64) != 0 ? atmos.glowX : 0.0f, (7896 & 128) != 0 ? atmos.glowY : 0.0f, (7896 & 256) != 0 ? atmos.glowAmount : 0.0f, (7896 & 512) != 0 ? atmos.stars : 0.0f, (7896 & 1024) != 0 ? atmos.rain : 0.0f, (7896 & 2048) != 0 ? atmos.snow : 0.0f, (7896 & 4096) != 0 ? atmos.dark : false), MibotBackdrop$lambda$17(settings$delegate).getMotion(), null, true, $composer2, 3072, 4);
                }
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier$iv$iv;
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassBackdropKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassBackdropKt.MibotBackdrop$lambda$20(modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final GlassSettings MibotBackdrop$lambda$17(State<GlassSettings> state) {
        Object thisObj$iv = state.getValue();
        return (GlassSettings) thisObj$iv;
    }
}
