package com.openminis.app.ui.glass;

import android.graphics.RuntimeShader;
import android.os.Build;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Atmosphere.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a1\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0018\u001a%\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0016\u001a$\u0010\u001d\u001a\u00020\b*\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0010H\u0002\u001a\u001c\u0010\u001f\u001a\u00020\b*\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\u001c\u0010 \u001a\u00020\b*\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!²\u0006\f\u0010\"\u001a\u0004\u0018\u00010#X\u008a\u0084\u0002"}, d2 = {"f3", "", "Landroidx/compose/ui/graphics/Color;", "f3-8_81llA", "(J)[F", "ATMOS_AGSL", "", "AtmosphereBackdrop", "", "atmos", "Lcom/openminis/app/ui/glass/Atmos;", "motion", "Lcom/openminis/app/ui/glass/BackdropMotion;", "modifier", "Landroidx/compose/ui/Modifier;", "hazeOnly", "", "(Lcom/openminis/app/ui/glass/Atmos;Lcom/openminis/app/ui/glass/BackdropMotion;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "ShaderAtmosphere", "a", "time", "", "(Lcom/openminis/app/ui/glass/Atmos;FZLandroidx/compose/runtime/Composer;I)V", "BakedAtmosphere", "(Lcom/openminis/app/ui/glass/Atmos;ZLandroidx/compose/runtime/Composer;I)V", "PARTICLES", "", "WeatherOverlay", "animate", "drawStars", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawRain", "drawSnow", "app_githubDebug", "bmp", "Landroidx/compose/ui/graphics/ImageBitmap;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AtmosphereKt {
    private static final String ATMOS_AGSL = "\nuniform float2 res;\nuniform float t;\nuniform float3 top;\nuniform float3 mid;\nuniform float3 bottom;\nuniform float3 haze;\nuniform float hazeAmt;\nuniform float3 glow;\nuniform float2 glowPos;\nuniform float glowAmt;\nuniform float hazeOnly;\n\nfloat hash(float2 p) {\n    p = fract(p * float2(123.34, 456.21));\n    p += dot(p, p + 45.32);\n    return fract(p.x * p.y);\n}\nfloat vnoise(float2 p) {\n    float2 i = floor(p);\n    float2 f = fract(p);\n    float a = hash(i);\n    float b = hash(i + float2(1.0, 0.0));\n    float c = hash(i + float2(0.0, 1.0));\n    float d = hash(i + float2(1.0, 1.0));\n    float2 u = f * f * (3.0 - 2.0 * f);\n    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);\n}\nfloat fbm(float2 p) {\n    float v = 0.0;\n    float a = 0.5;\n    for (int i = 0; i < 4; i++) {\n        v += a * vnoise(p);\n        p = p * 2.03 + float2(17.1, 9.2);\n        a *= 0.5;\n    }\n    return v;\n}\nhalf4 main(float2 xy) {\n    float2 uv = xy / res;\n    float aspect = res.x / res.y;\n    float y = uv.y;\n    float3 col = y < 0.55 ? mix(top, mid, y / 0.55) : mix(mid, bottom, (y - 0.55) / 0.45);\n    float2 d = (uv - glowPos) * float2(aspect, 1.0);\n    col = mix(col, glow, glowAmt * exp(-dot(d, d) * 2.6));\n    // Volumetric haze: domain-warped fBm, drifting very slowly.\n    float2 p = float2(uv.x * aspect, uv.y) * 1.5;\n    float2 q = float2(fbm(p + float2(t * 0.010, 0.0)), fbm(p + float2(5.2, 1.3) - float2(0.0, t * 0.006)));\n    float n = fbm(p + 1.7 * q + float2(t * 0.004, 0.0));\n    float h = smoothstep(0.38, 0.82, n) * (0.55 + 0.45 * smoothstep(0.1, 1.0, y));\n    float dither = (hash(xy) - 0.5) / 255.0;\n    if (hazeOnly > 0.5) {\n        float a = clamp(h * hazeAmt * 1.6, 0.0, 1.0);\n        return half4(half3(haze * a), half(a));\n    }\n    col = mix(col, haze, h * hazeAmt) + dither;\n    return half4(half3(col), 1.0);\n}\n";
    private static final List<float[]> PARTICLES;

    /* JADX INFO: compiled from: Atmosphere.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BackdropMotion.values().length];
            try {
                iArr[BackdropMotion.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BackdropMotion.REDUCED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BackdropMotion.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit AtmosphereBackdrop$lambda$2(Atmos atmos, BackdropMotion backdropMotion, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        AtmosphereBackdrop(atmos, backdropMotion, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BakedAtmosphere$lambda$11(Atmos atmos, boolean z, int i, Composer composer, int i2) {
        BakedAtmosphere(atmos, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShaderAtmosphere$lambda$6(Atmos atmos, float f, boolean z, int i, Composer composer, int i2) {
        ShaderAtmosphere(atmos, f, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeatherOverlay$lambda$16(Atmos atmos, float f, boolean z, int i, Composer composer, int i2) {
        WeatherOverlay(atmos, f, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: f3-8_81llA, reason: not valid java name */
    private static final float[] m31f38_81llA(long $this$f3_u2d8_81llA) {
        return new float[]{Color.getRed-impl($this$f3_u2d8_81llA), Color.getGreen-impl($this$f3_u2d8_81llA), Color.getBlue-impl($this$f3_u2d8_81llA)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void AtmosphereBackdrop(final Atmos atmos, final BackdropMotion motion, Modifier modifier, boolean hazeOnly, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        boolean z;
        boolean hazeOnly2;
        float fFloatValue;
        Composer $composer2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(atmos, "atmos");
        Intrinsics.checkNotNullParameter(motion, "motion");
        Composer $composer3 = $composer.startRestartGroup(1387431861);
        ComposerKt.sourceInformation($composer3, "C(AtmosphereBackdrop)P(!1,3,2)192@8081L450:Atmosphere.kt#ffyv6g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(atmos) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(motion) ? 32 : 16;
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
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            z = hazeOnly;
        } else if (($changed & 3072) == 0) {
            z = hazeOnly;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = hazeOnly;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            hazeOnly2 = i3 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1387431861, $dirty2, -1, "com.openminis.app.ui.glass.AtmosphereBackdrop (Atmosphere.kt:185)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[motion.ordinal()]) {
                case 1:
                    modifier4 = modifier4;
                    $composer3.startReplaceGroup(267250662);
                    ComposerKt.sourceInformation($composer3, "187@7802L24");
                    float fRememberAmbientTime = AmbientFogKt.rememberAmbientTime(33L, $composer3, 6, 0);
                    $composer3.endReplaceGroup();
                    fFloatValue = fRememberAmbientTime;
                    break;
                case 2:
                    modifier4 = modifier4;
                    $composer3.startReplaceGroup(267252559);
                    ComposerKt.sourceInformation($composer3, "188@7861L25");
                    float fRememberAmbientTime2 = AmbientFogKt.rememberAmbientTime(125L, $composer3, 6, 0) * 0.35f;
                    $composer3.endReplaceGroup();
                    fFloatValue = fRememberAmbientTime2;
                    break;
                case 3:
                    $composer3.startReplaceGroup(-304965265);
                    ComposerKt.sourceInformation($composer3, "190@8001L69");
                    $composer3.startReplaceGroup(267257075);
                    ComposerKt.sourceInformation($composer3, "CC(remember):Atmosphere.kt#9igjgp");
                    Object it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = Float.valueOf((System.currentTimeMillis() / 1000) % 3600);
                        $composer3.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    fFloatValue = ((Number) it$iv).floatValue();
                    $composer3.endReplaceGroup();
                    $composer3.endReplaceGroup();
                    break;
                default:
                    $composer3.startReplaceGroup(267249455);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            float time = fFloatValue;
            Modifier modifier5 = modifier4;
            Modifier modifier$iv = SizeKt.fillMaxSize$default(modifier5, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            Composer $composer$iv = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2133020256, "C:Atmosphere.kt#ffyv6g");
            if (Build.VERSION.SDK_INT >= 33) {
                $composer$iv.startReplaceGroup(2133068150);
                ComposerKt.sourceInformation($composer$iv, "194@8192L39");
                ShaderAtmosphere(atmos, time, hazeOnly2, $composer$iv, ($dirty2 & 14) | (($dirty2 >> 3) & 896));
                $composer$iv.endReplaceGroup();
            } else {
                $composer$iv.startReplaceGroup(2133136381);
                ComposerKt.sourceInformation($composer$iv, "196@8261L32");
                BakedAtmosphere(atmos, hazeOnly2, $composer$iv, ($dirty2 & 14) | (($dirty2 >> 6) & 112));
                $composer$iv.endReplaceGroup();
            }
            if (!hazeOnly2 && motion != BackdropMotion.OFF) {
                $composer$iv.startReplaceGroup(-2009395560);
                ComposerKt.sourceInformation($composer$iv, "198@8359L43");
                WeatherOverlay(atmos, time, true, $composer$iv, 384 | ($dirty2 & 14));
                $composer$iv.endReplaceGroup();
                $composer$iv = $composer$iv;
                $composer2 = $composer$iv;
                modifier3 = modifier5;
                hazeOnly2 = hazeOnly2;
                $composer3 = $composer3;
            } else {
                if (hazeOnly2 || atmos.getStars() <= 0.01f) {
                    $composer2 = $composer$iv;
                    modifier3 = modifier5;
                    $composer2.startReplaceGroup(2133410421);
                } else {
                    $composer$iv.startReplaceGroup(-2009392492);
                    ComposerKt.sourceInformation($composer$iv, "199@8454L71");
                    modifier3 = modifier5;
                    $composer2 = $composer$iv;
                    WeatherOverlay(atmos.m23copyHJUTxJo((7896 & 1) != 0 ? atmos.top : 0L, (7896 & 2) != 0 ? atmos.mid : 0L, (7896 & 4) != 0 ? atmos.bottom : 0L, (7896 & 8) != 0 ? atmos.haze : 0L, (7896 & 16) != 0 ? atmos.hazeAmount : 0.0f, (7896 & 32) != 0 ? atmos.glow : 0L, (7896 & 64) != 0 ? atmos.glowX : 0.0f, (7896 & 128) != 0 ? atmos.glowY : 0.0f, (7896 & 256) != 0 ? atmos.glowAmount : 0.0f, (7896 & 512) != 0 ? atmos.stars : 0.0f, (7896 & 1024) != 0 ? atmos.rain : 0.0f, (7896 & 2048) != 0 ? atmos.snow : 0.0f, (7896 & 4096) != 0 ? atmos.dark : false), time, false, $composer2, 384);
                }
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            hazeOnly2 = z;
            $composer3 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            final boolean z2 = hazeOnly2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AtmosphereKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return AtmosphereKt.AtmosphereBackdrop$lambda$2(atmos, motion, modifier6, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ShaderAtmosphere(final Atmos a, final float time, final boolean hazeOnly, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(547114881);
        ComposerKt.sourceInformation($composer2, "C(ShaderAtmosphere)P(!1,2)206@8680L38,207@8754L651,207@8723L682:Atmosphere.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(a) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(time) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(hazeOnly) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(547114881, $dirty, -1, "com.openminis.app.ui.glass.ShaderAtmosphere (Atmosphere.kt:205)");
            }
            $composer2.startReplaceGroup(93910723);
            ComposerKt.sourceInformation($composer2, "CC(remember):Atmosphere.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new RuntimeShader(ATMOS_AGSL);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final RuntimeShader shader = (RuntimeShader) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer2.startReplaceGroup(93913704);
            ComposerKt.sourceInformation($composer2, "CC(remember):Atmosphere.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(shader) | (($dirty & 112) == 32) | (($dirty & 14) == 4) | (($dirty & 896) == 256);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.glass.AtmosphereKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return AtmosphereKt.ShaderAtmosphere$lambda$5$lambda$4(shader, time, a, hazeOnly, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv2, $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AtmosphereKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return AtmosphereKt.ShaderAtmosphere$lambda$6(a, time, hazeOnly, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShaderAtmosphere$lambda$5$lambda$4(RuntimeShader $shader, float $time, Atmos $a, boolean $hazeOnly, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        long arg0$iv = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (4294967295L & arg0$iv2);
        $shader.setFloatUniform("res", fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2));
        $shader.setFloatUniform("t", $time);
        $shader.setFloatUniform("top", m31f38_81llA($a.m28getTop0d7_KjU()));
        $shader.setFloatUniform("mid", m31f38_81llA($a.m27getMid0d7_KjU()));
        $shader.setFloatUniform("bottom", m31f38_81llA($a.m24getBottom0d7_KjU()));
        $shader.setFloatUniform("haze", m31f38_81llA($a.m26getHaze0d7_KjU()));
        $shader.setFloatUniform("hazeAmt", $a.getHazeAmount());
        $shader.setFloatUniform("glow", m31f38_81llA($a.m25getGlow0d7_KjU()));
        $shader.setFloatUniform("glowPos", $a.getGlowX(), $a.getGlowY());
        $shader.setFloatUniform("glowAmt", $a.getGlowAmount());
        $shader.setFloatUniform("hazeOnly", $hazeOnly ? 1.0f : 0.0f);
        DrawScope.drawRect-AsUm42w$default($this$Canvas, BrushKt.ShaderBrush($shader), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        return Unit.INSTANCE;
    }

    private static final void BakedAtmosphere(final Atmos a, final boolean hazeOnly, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1184985575);
        ComposerKt.sourceInformation($composer2, "C(BakedAtmosphere)227@9617L122,227@9571L168,230@9775L583,230@9744L614:Atmosphere.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(a) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(hazeOnly) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1184985575, $dirty2, -1, "com.openminis.app.ui.glass.BakedAtmosphere (Atmosphere.kt:226)");
            }
            Boolean boolValueOf = Boolean.valueOf(hazeOnly);
            $composer2.startReplaceGroup(303581521);
            ComposerKt.sourceInformation($composer2, "CC(remember):Atmosphere.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new AtmosphereKt$BakedAtmosphere$bmp$2$1(a, hazeOnly, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            final State bmp$delegate = SnapshotStateKt.produceState((Object) null, a, boolValueOf, (Function2) it$iv, $composer2, (($dirty2 << 3) & 112) | 6 | (($dirty2 << 3) & 896));
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer2.startReplaceGroup(303587038);
            ComposerKt.sourceInformation($composer2, "CC(remember):Atmosphere.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(bmp$delegate) | (($dirty2 & 112) == 32) | (($dirty2 & 14) == 4);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.glass.AtmosphereKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return AtmosphereKt.BakedAtmosphere$lambda$10$lambda$9(hazeOnly, a, bmp$delegate, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv2, $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AtmosphereKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return AtmosphereKt.BakedAtmosphere$lambda$11(a, hazeOnly, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ImageBitmap BakedAtmosphere$lambda$8(State<? extends ImageBitmap> state) {
        Object thisObj$iv = state.getValue();
        return (ImageBitmap) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BakedAtmosphere$lambda$10$lambda$9(boolean $hazeOnly, Atmos $a, State $bmp$delegate, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        ImageBitmap b = BakedAtmosphere$lambda$8($bmp$delegate);
        if (b == null) {
            if (!$hazeOnly) {
                DrawScope.drawRect-AsUm42w$default($this$Canvas, Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl($a.m28getTop0d7_KjU())), TuplesKt.to(Float.valueOf(0.55f), Color.box-impl($a.m27getMid0d7_KjU())), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl($a.m24getBottom0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
            }
            return Unit.INSTANCE;
        }
        long j = IntOffset.Companion.getZero-nOcc-ac();
        int width$iv = b.getWidth();
        int height$iv = b.getHeight();
        long j2 = IntSize.constructor-impl((((long) width$iv) << 32) | (((long) height$iv) & 4294967295L));
        long j3 = IntOffset.Companion.getZero-nOcc-ac();
        long arg0$iv = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        int width$iv2 = RangesKt.coerceAtLeast(MathKt.roundToInt(Float.intBitsToFloat(bits$iv$iv$iv)), 1);
        long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        int height$iv2 = RangesKt.coerceAtLeast(MathKt.roundToInt(Float.intBitsToFloat(bits$iv$iv$iv2)), 1);
        DrawScope.drawImage-AZ2fEMs$default($this$Canvas, b, j, j2, j3, IntSize.constructor-impl((((long) height$iv2) & 4294967295L) | (((long) width$iv2) << 32)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, FilterQuality.Companion.getLow-f-v9h1I(), 480, (Object) null);
        return Unit.INSTANCE;
    }

    static {
        Ref.IntRef s = new Ref.IntRef();
        s.element = 625341585;
        ArrayList arrayList = new ArrayList(80);
        for (int i = 0; i < 80; i++) {
            arrayList.add(new float[]{PARTICLES$lambda$13$rnd(s), PARTICLES$lambda$13$rnd(s), PARTICLES$lambda$13$rnd(s), PARTICLES$lambda$13$rnd(s)});
        }
        PARTICLES = arrayList;
    }

    private static final float PARTICLES$lambda$13$rnd(Ref.IntRef s) {
        s.element ^= s.element << 13;
        s.element ^= s.element >>> 17;
        s.element ^= s.element << 5;
        return ((s.element >>> 8) & 65535) / 65535.0f;
    }

    private static final void WeatherOverlay(final Atmos a, final float time, final boolean animate, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(963648012);
        ComposerKt.sourceInformation($composer2, "C(WeatherOverlay)P(!1,2)339@14826L156,339@14795L187:Atmosphere.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(a) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(time) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(animate) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(963648012, $dirty, -1, "com.openminis.app.ui.glass.WeatherOverlay (Atmosphere.kt:338)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer2.startReplaceGroup(-1001656690);
            ComposerKt.sourceInformation($composer2, "CC(remember):Atmosphere.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 112) == 32) | (($dirty & 896) == 256);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.glass.AtmosphereKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return AtmosphereKt.WeatherOverlay$lambda$15$lambda$14(a, time, animate, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv, $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AtmosphereKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return AtmosphereKt.WeatherOverlay$lambda$16(a, time, animate, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeatherOverlay$lambda$15$lambda$14(Atmos $a, float $time, boolean $animate, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        if ($a.getStars() > 0.01f) {
            drawStars($this$Canvas, $a, $time, $animate);
        }
        if ($a.getRain() > 0.01f) {
            drawRain($this$Canvas, $a, $time);
        }
        if ($a.getSnow() > 0.01f) {
            drawSnow($this$Canvas, $a, $time);
        }
        return Unit.INSTANCE;
    }

    private static final void drawStars(DrawScope $this$drawStars, Atmos a, float time, boolean animate) {
        for (int i = 0; i < 60; i++) {
            float[] p = PARTICLES.get(i);
            float y = p[1] * p[1] * 0.62f;
            float tw = animate ? (((float) Math.sin((((p[2] * 1.4f) + 0.6f) * time) + (p[3] * 6.28f))) * 0.4f) + 0.6f : 0.8f;
            float alpha = RangesKt.coerceIn(a.getStars() * tw * ((p[3] * 0.32f) + 0.18f) * (1.0f - y), 0.0f, 0.5f);
            long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            float density = ((p[3] * 0.8f) + 0.5f) * $this$drawStars.getDensity();
            float f = p[0];
            long arg0$iv = $this$drawStars.getSize-NH-jbRc();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float x$iv = f * Float.intBitsToFloat(bits$iv$iv$iv);
            long arg0$iv2 = $this$drawStars.getSize-NH-jbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
            float y$iv = Float.intBitsToFloat(bits$iv$iv$iv2) * y;
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            DrawScope.drawCircle-VaOC9Bg$default($this$drawStars, j, density, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        }
    }

    private static final void drawRain(DrawScope $this$drawRain, Atmos a, float time) {
        int count = RangesKt.coerceIn(MathKt.roundToInt(24 * a.getRain()), 0, 40);
        long c = Color.copy-wmQWz5c$default(ColorKt.Color(a.getDark() ? 4290298576L : 4284245616L), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        float len = $this$drawRain.getDensity() * 22.0f;
        int i = 0;
        while (i < count) {
            float[] p = PARTICLES.get(i);
            float speed = (p[2] * 0.25f) + 0.35f;
            float f = ((p[1] + (time * speed)) % 1.15f) - 0.08f;
            long arg0$iv = $this$drawRain.getSize-NH-jbRc();
            float len2 = len;
            int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
            float y = Float.intBitsToFloat(bits$iv$iv$iv) * f;
            float f2 = p[0];
            long arg0$iv2 = $this$drawRain.getSize-NH-jbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
            float x = f2 * Float.intBitsToFloat(bits$iv$iv$iv2);
            float l = len2 * ((p[3] * 0.6f) + 0.7f);
            long v1$iv$iv = Float.floatToRawIntBits(x);
            long v2$iv$iv = Float.floatToRawIntBits(y);
            long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float x$iv = x - (0.12f * l);
            float y$iv = y + l;
            long v1$iv$iv2 = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
            DrawScope.drawLine-NGM6Ib0$default($this$drawRain, c, j, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), $this$drawRain.getDensity() * 0.8f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
            i++;
            len = len2;
        }
    }

    private static final void drawSnow(DrawScope $this$drawSnow, Atmos a, float time) {
        int count = RangesKt.coerceIn(MathKt.roundToInt(36 * a.getSnow()), 0, 60);
        long c = a.getDark() ? Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.copy-wmQWz5c$default(ColorKt.Color(4289640127L), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        for (int i = 0; i < count; i++) {
            float[] p = PARTICLES.get((i + 20) % PARTICLES.size());
            float speed = (p[2] * 0.03f) + 0.025f;
            float f = ((p[1] + (time * speed)) % 1.1f) - 0.05f;
            long arg0$iv = $this$drawSnow.getSize-NH-jbRc();
            int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
            float y = Float.intBitsToFloat(bits$iv$iv$iv) * f;
            float fSin = p[0] + (((float) Math.sin((0.5f * time) + (p[3] * 6.28f))) * 0.015f);
            long arg0$iv2 = $this$drawSnow.getSize-NH-jbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
            float x = Float.intBitsToFloat(bits$iv$iv$iv2) * fSin;
            float density = ((p[3] * 1.3f) + 0.9f) * $this$drawSnow.getDensity();
            long v1$iv$iv = Float.floatToRawIntBits(x);
            long v2$iv$iv = Float.floatToRawIntBits(y);
            DrawScope.drawCircle-VaOC9Bg$default($this$drawSnow, c, density, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        }
    }
}
