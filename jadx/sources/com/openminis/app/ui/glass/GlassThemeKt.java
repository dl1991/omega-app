package com.openminis.app.ui.glass;

import android.content.Context;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.openminis.app.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: GlassTheme.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a \u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"LocalGlassStyle", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/glass/GlassStyle;", "getLocalGlassStyle", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "currentGlassSettings", "Lcom/openminis/app/ui/glass/GlassSettings;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/glass/GlassSettings;", "GlassStyleTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "s"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GlassThemeKt {
    private static final ProvidableCompositionLocal<GlassStyle> LocalGlassStyle = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.openminis.app.ui.glass.GlassThemeKt$$ExternalSyntheticLambda0
        public final Object invoke() {
            return GlassStyle.DUSK;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit GlassStyleTheme$lambda$3(Function2 function2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        GlassStyleTheme(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit GlassStyleTheme$lambda$4(Function2 function2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        GlassStyleTheme(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<GlassStyle> getLocalGlassStyle() {
        return LocalGlassStyle;
    }

    public static final GlassSettings currentGlassSettings(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1378581770);
        ComposerKt.sourceInformation($composer, "C(currentGlassSettings)73@3506L7,74@3527L46,74@3574L16:GlassTheme.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1378581770, $changed, -1, "com.openminis.app.ui.glass.currentGlassSettings (GlassTheme.kt:72)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(1283986346);
        ComposerKt.sourceInformation($composer, "CC(remember):GlassTheme.kt#9igjgp");
        boolean invalid$iv = $composer.changed(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = GlassPrefs.INSTANCE.flow(context);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        State s$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, (CoroutineContext) null, $composer, 0, 1);
        GlassSettings glassSettingsCurrentGlassSettings$lambda$2 = currentGlassSettings$lambda$2(s$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return glassSettingsCurrentGlassSettings$lambda$2;
    }

    private static final GlassSettings currentGlassSettings$lambda$2(State<GlassSettings> state) {
        Object thisObj$iv = state.getValue();
        return (GlassSettings) thisObj$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void GlassStyleTheme(final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-1416897852);
        ComposerKt.sourceInformation($composer2, "C(GlassStyleTheme)91@4241L22,92@4321L11,93@4402L155,93@4345L212:GlassTheme.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1416897852, $dirty, -1, "com.openminis.app.ui.glass.GlassStyleTheme (GlassTheme.kt:85)");
            }
            $composer2.startReplaceGroup(-242740660);
            ComposerKt.sourceInformation($composer2, "86@4002L7,87@4079L7,88@4190L13,88@4133L70");
            CompositionLocal this_$iv = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (((Boolean) objConsume).booleanValue()) {
                CompositionLocal this_$iv2 = ThemeKt.getLocalMibotDark();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer2.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                CompositionLocalKt.CompositionLocalProvider(LocalGlassStyle.provides(((Boolean) objConsume2).booleanValue() ? GlassStyle.DUSK : GlassStyle.WARM), ComposableLambdaKt.rememberComposableLambda(1310439433, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassThemeKt.GlassStyleTheme.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C88@4192L9:GlassTheme.kt#ffyv6g");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1310439433, $changed2, -1, "com.openminis.app.ui.glass.GlassStyleTheme.<anonymous> (GlassTheme.kt:88)");
                        }
                        function2.invoke($composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassThemeKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return GlassThemeKt.GlassStyleTheme$lambda$3(function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            GlassStyle style = currentGlassSettings($composer2, 0).getStyle();
            final ColorScheme scheme = GlassPalette.INSTANCE.scheme(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable), style);
            CompositionLocalKt.CompositionLocalProvider(LocalGlassStyle.provides(style), ComposableLambdaKt.rememberComposableLambda(-783098364, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassThemeKt.GlassStyleTheme.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C94@4475L10,94@4510L6,94@4518L33,94@4412L139:GlassTheme.kt#ffyv6g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-783098364, $changed2, -1, "com.openminis.app.ui.glass.GlassStyleTheme.<anonymous> (GlassTheme.kt:94)");
                        }
                        Typography typography = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable);
                        Shapes shapes = MaterialTheme.INSTANCE.getShapes($composer3, MaterialTheme.$stable);
                        ColorScheme colorScheme = scheme;
                        final Function2<Composer, Integer, Unit> function3 = function2;
                        MaterialThemeKt.MaterialTheme(colorScheme, shapes, typography, ComposableLambdaKt.rememberComposableLambda(1536831152, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassThemeKt.GlassStyleTheme.3.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C95@4532L9:GlassTheme.kt#ffyv6g");
                                if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1536831152, $changed3, -1, "com.openminis.app.ui.glass.GlassStyleTheme.<anonymous>.<anonymous> (GlassTheme.kt:95)");
                                }
                                function3.invoke($composer4, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassThemeKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassThemeKt.GlassStyleTheme$lambda$4(function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
