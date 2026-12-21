package com.openminis.app.ui.glass;

import android.content.Context;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.openminis.app.mibot.groups.GroupMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AmbientFog.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a\r\u0010\b\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\f\u001a%\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0018*\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001b\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010\u001d\u001a\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0002\u001a+\u0010 \u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010\u001d\u001aC\u0010!\u001a\u00020\u000e*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010/\u001a%\u00100\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u00101\u001a%\u00102\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u00101\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010+\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000¨\u00063²\u0006\n\u0010\u001f\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"FRAME_MS", "", "BREATH_PERIOD_S", "", "ambientMotionAllowed", "", "context", "Landroid/content/Context;", "rememberFogTime", "(Landroidx/compose/runtime/Composer;I)F", "rememberAmbientTime", "frameMs", "(JLandroidx/compose/runtime/Composer;II)F", "AmbientFog", "", "colors", "", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FOG_AGSL", "", "f4", "", "f4-8_81llA", "(J)[F", "ShaderFog", "time", "(Ljava/util/List;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "breath", "t", "BitmapFog", "drawFogLayer", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "tex", "Landroidx/compose/ui/graphics/ImageBitmap;", "tint", "alpha", "speedPxPerS", "scale", "drawFogLayer-cf5BqRc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/ImageBitmap;JFFFF)V", "SKY_AGSL", "SkyBackdrop", "sky", "Lcom/openminis/app/ui/glass/SkyColors;", "(Lcom/openminis/app/ui/glass/SkyColors;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ShaderSky", "(Lcom/openminis/app/ui/glass/SkyColors;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "BitmapSky", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AmbientFogKt {
    private static final float BREATH_PERIOD_S = 45.0f;
    private static final String FOG_AGSL = "\nuniform float2 res;\nuniform float t;\nuniform float breath;\nuniform float4 base0;\nuniform float4 base1;\nuniform float4 fog1;\nuniform float4 fog2;\n\nfloat hash(float2 p) {\n    p = fract(p * float2(123.34, 456.21));\n    p += dot(p, p + 45.32);\n    return fract(p.x * p.y);\n}\nfloat vnoise(float2 p) {\n    float2 i = floor(p);\n    float2 f = fract(p);\n    float a = hash(i);\n    float b = hash(i + float2(1.0, 0.0));\n    float c = hash(i + float2(0.0, 1.0));\n    float d = hash(i + float2(1.0, 1.0));\n    float2 u = f * f * (3.0 - 2.0 * f);\n    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);\n}\nfloat fbm(float2 p) {\n    float v = 0.0;\n    float a = 0.55;\n    for (int i = 0; i < 3; i++) {\n        v += a * vnoise(p);\n        p = p * 2.07 + float2(13.1, 7.7);\n        a *= 0.5;\n    }\n    return v;\n}\nhalf4 main(float2 xy) {\n    float2 uv = xy / res.y;\n    float y = clamp(xy.y / res.y, 0.0, 1.0);\n    float3 col = mix(base0.rgb, base1.rgb, y);\n    // Three layers, slow sideways drift at different speeds (parallax).\n    float f1 = fbm(uv * 1.3 + float2(t * 0.012, t * 0.002));\n    float f2 = fbm(uv * 2.1 + float2(-t * 0.020, 0.0) + 5.3);\n    float f3 = fbm(uv * 3.4 + float2(t * 0.034, -t * 0.004) + 11.7);\n    float m1 = smoothstep(0.30, 0.80, f1) * (0.80 + 0.20 * breath);\n    float m2 = smoothstep(0.38, 0.88, f2) * (0.85 + 0.15 * (1.0 - breath));\n    float m3 = smoothstep(0.45, 0.95, f3);\n    col = mix(col, fog1.rgb, m1 * 0.60);\n    col = mix(col, fog2.rgb, m2 * 0.45);\n    col = mix(col, float3(1.0), m3 * 0.08);\n    return half4(half3(col), 1.0);\n}\n";
    private static final long FRAME_MS = 40;
    private static final String SKY_AGSL = "\nuniform float2 res;\nuniform float t;\nuniform float breath;\nuniform float4 top;\nuniform float4 mid;\nuniform float4 bot;\nuniform float4 cloud;\nuniform float4 fog;\nuniform float stars;\nuniform float cover;\nuniform float fogAmt;\n\nfloat hash(float2 p) {\n    p = fract(p * float2(123.34, 456.21));\n    p += dot(p, p + 45.32);\n    return fract(p.x * p.y);\n}\nfloat vnoise(float2 p) {\n    float2 i = floor(p);\n    float2 f = fract(p);\n    float a = hash(i);\n    float b = hash(i + float2(1.0, 0.0));\n    float c = hash(i + float2(0.0, 1.0));\n    float d = hash(i + float2(1.0, 1.0));\n    float2 u = f * f * (3.0 - 2.0 * f);\n    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);\n}\nfloat fbm(float2 p) {\n    float v = 0.0;\n    float a = 0.55;\n    for (int i = 0; i < 4; i++) {\n        v += a * vnoise(p);\n        p = p * 2.03 + float2(17.1, 9.2);\n        a *= 0.5;\n    }\n    return v;\n}\nhalf4 main(float2 xy) {\n    float2 uv = xy / res.y;\n    float y = clamp(xy.y / res.y, 0.0, 1.0);\n    float3 col = y < 0.55 ? mix(top.rgb, mid.rgb, y / 0.55) : mix(mid.rgb, bot.rgb, (y - 0.55) / 0.45);\n\n    // Cloud bank: stretched fBm drifting slowly to the right.\n    float c = fbm(float2(uv.x * 1.1 + t * 0.006, uv.y * 2.2 - t * 0.0015));\n    float lo = 0.62 - cover * 0.28;\n    float cm = smoothstep(lo, lo + 0.22, c) * (1.0 - 0.45 * smoothstep(0.55, 1.0, y));\n    float shade = smoothstep(lo, lo + 0.5, fbm(float2(uv.x * 2.3 + t * 0.006 + 3.0, uv.y * 4.0)));\n\n    // Stars (night): sparse grid points, twinkling, behind clouds.\n    if (stars > 0.01) {\n        float2 cell = floor(xy / 22.0);\n        float h = hash(cell);\n        if (h > 0.965) {\n            float2 center = (cell + float2(hash(cell + 3.1), hash(cell + 7.7))) * 22.0;\n            float d = length(xy - center);\n            float tw = 0.6 + 0.4 * sin(t * (0.6 + h * 1.4) + h * 40.0);\n            float s = smoothstep(1.6, 0.0, d) * tw * stars * (1.0 - smoothstep(0.45, 0.9, y));\n            col += float3(s) * (1.0 - cm);\n        }\n    }\n\n    col = mix(col, mix(cloud.rgb, cloud.rgb * 0.86, shade), cm * 0.88);\n\n    // Two fog layers, opposite drift (parallax), breathing slowly.\n    float f1 = fbm(uv * 1.5 + float2(-t * 0.010, t * 0.0015) + 5.3);\n    float f2 = fbm(uv * 2.6 + float2(t * 0.018, 0.0) + 11.7);\n    float fm = smoothstep(0.38, 0.88, f1) * (0.35 + 0.65 * y) * (0.8 + 0.2 * breath);\n    float fm2 = smoothstep(0.45, 0.95, f2) * (0.25 + 0.75 * y);\n    col = mix(col, fog.rgb, fm * fogAmt * 0.65);\n    col = mix(col, fog.rgb, fm2 * fogAmt * 0.35);\n    return half4(half3(col), 1.0);\n}\n";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AmbientFog$lambda$5(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        AmbientFog(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BitmapFog$lambda$14(List list, float f, Modifier modifier, int i, Composer composer, int i2) {
        BitmapFog(list, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BitmapSky$lambda$27(SkyColors skyColors, float f, Modifier modifier, int i, Composer composer, int i2) {
        BitmapSky(skyColors, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShaderFog$lambda$9(List list, float f, Modifier modifier, int i, Composer composer, int i2) {
        ShaderFog(list, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShaderSky$lambda$19(SkyColors skyColors, float f, Modifier modifier, int i, Composer composer, int i2) {
        ShaderSky(skyColors, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkyBackdrop$lambda$15(SkyColors skyColors, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SkyBackdrop(skyColors, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean ambientMotionAllowed(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("power");
        PowerManager pm = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (pm != null && pm.isPowerSaveMode()) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Float fValueOf = Float.valueOf(1.0f);
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = fValueOf;
        }
        float scale = ((Number) objM13175constructorimpl).floatValue();
        return true ^ (scale == 0.0f);
    }

    private static final float rememberFogTime(Composer $composer, int $changed) {
        $composer.startReplaceGroup(443591730);
        ComposerKt.sourceInformation($composer, "C(rememberFogTime)71@2984L29:AmbientFog.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(443591730, $changed, -1, "com.openminis.app.ui.glass.rememberFogTime (AmbientFog.kt:71)");
        }
        float fRememberAmbientTime = rememberAmbientTime(40L, $composer, 6, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return fRememberAmbientTime;
    }

    public static final float rememberAmbientTime(long frameMs, Composer $composer, int $changed, int i) {
        $composer.startReplaceGroup(28829364);
        ComposerKt.sourceInformation($composer, "C(rememberAmbientTime)79@3261L7,80@3305L7,82@3407L90,83@3524L707,83@3502L729:AmbientFog.kt#ffyv6g");
        boolean z = true;
        long frameMs2 = (i & 1) != 0 ? 66L : frameMs;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(28829364, $changed, -1, "com.openminis.app.ui.glass.rememberAmbientTime (AmbientFog.kt:78)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd($composer);
        LifecycleOwner owner = (LifecycleOwner) objConsume2;
        $composer.startReplaceGroup(-1751878436);
        ComposerKt.sourceInformation($composer, "CC(remember):AmbientFog.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf((System.currentTimeMillis() / 1000) % 3600);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        MutableFloatState t$delegate = (MutableFloatState) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1751874075);
        ComposerKt.sourceInformation($composer, "CC(remember):AmbientFog.kt#9igjgp");
        boolean zChangedInstance = $composer.changedInstance(owner) | $composer.changedInstance(context);
        if (((($changed & 14) ^ 6) <= 4 || !$composer.changed(frameMs2)) && ($changed & 6) != 4) {
            z = false;
        }
        boolean invalid$iv = z | zChangedInstance;
        Object value$iv2 = $composer.rememberedValue();
        if (invalid$iv || value$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new AmbientFogKt$rememberAmbientTime$1$1(owner, context, frameMs2, t$delegate, null);
            $composer.updateRememberedValue(value$iv2);
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(owner, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer, 0);
        float fRememberAmbientTime$lambda$2 = rememberAmbientTime$lambda$2(t$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return fRememberAmbientTime$lambda$2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float rememberAmbientTime$lambda$2(MutableFloatState $t$delegate) {
        MutableFloatState $this$getValue$iv = $t$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    public static final void AmbientFog(final List<Color> colors, final Modifier modifier, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Composer $composer2 = $composer.startRestartGroup(306265315);
        ComposerKt.sourceInformation($composer2, "C(AmbientFog)107@4344L17:AmbientFog.kt#ffyv6g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(colors) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(306265315, $dirty, -1, "com.openminis.app.ui.glass.AmbientFog (AmbientFog.kt:106)");
            }
            float time = rememberFogTime($composer2, 0);
            if (Build.VERSION.SDK_INT >= 33) {
                $composer2.startReplaceGroup(894561749);
                ComposerKt.sourceInformation($composer2, "109@4435L33");
                ShaderFog(colors, time, modifier, $composer2, ($dirty & 14) | (($dirty << 3) & 896));
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(894616309);
                ComposerKt.sourceInformation($composer2, "111@4490L33");
                BitmapFog(colors, time, modifier, $composer2, ($dirty & 14) | (($dirty << 3) & 896));
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AmbientFogKt.AmbientFog$lambda$5(colors, modifier, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: f4-8_81llA, reason: not valid java name */
    private static final float[] m11175f48_81llA(long $this$f4_u2d8_81llA) {
        return new float[]{Color.m5209getRedimpl($this$f4_u2d8_81llA), Color.m5208getGreenimpl($this$f4_u2d8_81llA), Color.m5206getBlueimpl($this$f4_u2d8_81llA), 1.0f};
    }

    private static final void ShaderFog(final List<Color> list, final float time, final Modifier modifier, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1144553756);
        ComposerKt.sourceInformation($composer2, "C(ShaderFog)P(!1,2)174@6413L36,175@6485L506,175@6454L537:AmbientFog.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(time) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1144553756, $dirty, -1, "com.openminis.app.ui.glass.ShaderFog (AmbientFog.kt:173)");
            }
            $composer2.startReplaceGroup(1653223015);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new RuntimeShader(FOG_AGSL);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final RuntimeShader shader = (RuntimeShader) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            $composer2.startReplaceGroup(1653225789);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(shader) | (($dirty & 112) == 32) | $composer2.changedInstance(list);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AmbientFogKt.ShaderFog$lambda$8$lambda$7(shader, time, list, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AmbientFogKt.ShaderFog$lambda$9(list, time, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShaderFog$lambda$8$lambda$7(RuntimeShader $shader, float $time, List $colors, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (4294967295L & arg0$iv2);
        $shader.setFloatUniform("res", fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2));
        $shader.setFloatUniform("t", $time);
        $shader.setFloatUniform("breath", breath($time));
        $shader.setFloatUniform("base0", m11175f48_81llA(((Color) $colors.get(0)).m5213unboximpl()));
        $shader.setFloatUniform("base1", m11175f48_81llA(((Color) $colors.get(3)).m5213unboximpl()));
        $shader.setFloatUniform("fog1", m11175f48_81llA(((Color) $colors.get(1)).m5213unboximpl()));
        $shader.setFloatUniform("fog2", m11175f48_81llA(((Color) $colors.get(2)).m5213unboximpl()));
        DrawScope.m5775drawRectAsUm42w$default(Canvas, BrushKt.ShaderBrush($shader), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    private static final float breath(float t) {
        return (((float) Math.sin(((2.0f * t) * 3.1415927f) / BREATH_PERIOD_S)) * 0.5f) + 0.5f;
    }

    private static final void BitmapFog(final List<Color> list, final float time, final Modifier modifier, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-116481818);
        ComposerKt.sourceInformation($composer2, "C(BitmapFog)P(!1,2)194@7275L64,195@7355L65,196@7456L368,196@7425L399:AmbientFog.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(time) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-116481818, $dirty, -1, "com.openminis.app.ui.glass.BitmapFog (AmbientFog.kt:193)");
            }
            $composer2.startReplaceGroup(1151360825);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = FogTexture.INSTANCE.generate(7, 96, 3);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ImageBitmap far = (ImageBitmap) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1151363386);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = FogTexture.INSTANCE.generate(23, 96, 4);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final ImageBitmap near = (ImageBitmap) it$iv2;
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            $composer2.startReplaceGroup(1151366921);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(list) | (($dirty & 112) == 32) | $composer2.changedInstance(far) | $composer2.changedInstance(near);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AmbientFogKt.BitmapFog$lambda$13$lambda$12(list, time, far, near, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv3, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AmbientFogKt.BitmapFog$lambda$14(list, time, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit BitmapFog$lambda$13$lambda$12(List $colors, float $time, ImageBitmap $far, ImageBitmap $near, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        DrawScope.m5775drawRectAsUm42w$default(Canvas, Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{$colors.get(0), $colors.get(3)}), 0.0f, 0.0f, 0, 14, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        float b = breath($time);
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        m11174drawFogLayercf5BqRc(Canvas, $far, ((Color) $colors.get(1)).m5213unboximpl(), (0.15f * b) + 0.55f, Float.intBitsToFloat(bits$iv$iv$iv) * 0.012f, $time, 1.6f);
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
        m11174drawFogLayercf5BqRc(Canvas, $near, ((Color) $colors.get(2)).m5213unboximpl(), ((1.0f - b) * 0.1f) + 0.45f, (-Float.intBitsToFloat(bits$iv$iv$iv2)) * 0.022f, $time, 1.2f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: drawFogLayer-cf5BqRc, reason: not valid java name */
    private static final void m11174drawFogLayercf5BqRc(DrawScope $this$drawFogLayer_u2dcf5BqRc, ImageBitmap tex, long tint, float alpha, float speedPxPerS, float time, float scale) {
        int tile = RangesKt.coerceAtLeast(MathKt.roundToInt(Size.m5026getMaxDimensionimpl($this$drawFogLayer_u2dcf5BqRc.mo5782getSizeNHjbRc()) * scale), 1);
        float shift = (((speedPxPerS * time) % tile) + tile) % tile;
        ColorFilter filter = ColorFilter.INSTANCE.m5247tintxETnrds(tint, BlendMode.INSTANCE.m5142getSrcIn0nO6VwU());
        float x = -shift;
        long arg0$iv = $this$drawFogLayer_u2dcf5BqRc.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
        int top = MathKt.roundToInt((Float.intBitsToFloat(bits$iv$iv$iv) - tile) / 2.0f);
        while (true) {
            long arg0$iv2 = $this$drawFogLayer_u2dcf5BqRc.mo5782getSizeNHjbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
            if (x >= Float.intBitsToFloat(bits$iv$iv$iv2)) {
                return;
            }
            long jM8085getZeronOccac = IntOffset.INSTANCE.m8085getZeronOccac();
            int width$iv = tex.getWidth();
            int height$iv = tex.getHeight();
            long jM8112constructorimpl = IntSize.m8112constructorimpl((((long) width$iv) << 32) | (((long) height$iv) & 4294967295L));
            int x$iv = MathKt.roundToInt(x);
            DrawScope.m5765drawImageAZ2fEMs$default($this$drawFogLayer_u2dcf5BqRc, tex, jM8085getZeronOccac, jM8112constructorimpl, IntOffset.m8068constructorimpl((((long) x$iv) << 32) | (((long) top) & 4294967295L)), IntSize.m8112constructorimpl((((long) tile) & 4294967295L) | (((long) tile) << 32)), alpha, null, filter, 0, FilterQuality.INSTANCE.m5304getLowfv9h1I(), 320, null);
            x += tile;
            top = top;
        }
    }

    public static final void SkyBackdrop(final SkyColors sky, final Modifier modifier, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(sky, "sky");
        Composer $composer2 = $composer.startRestartGroup(-1193321405);
        ComposerKt.sourceInformation($composer2, "C(SkyBackdrop)P(1)355@13499L17:AmbientFog.kt#ffyv6g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sky) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1193321405, $dirty, -1, "com.openminis.app.ui.glass.SkyBackdrop (AmbientFog.kt:354)");
            }
            float time = rememberFogTime($composer2, 0);
            if (Build.VERSION.SDK_INT >= 33) {
                $composer2.startReplaceGroup(-704050285);
                ComposerKt.sourceInformation($composer2, "357@13590L30");
                ShaderSky(sky, time, modifier, $composer2, ($dirty & 14) | (($dirty << 3) & 896));
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-703998701);
                ComposerKt.sourceInformation($composer2, "359@13642L30");
                BitmapSky(sky, time, modifier, $composer2, ($dirty & 14) | (($dirty << 3) & 896));
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AmbientFogKt.SkyBackdrop$lambda$15(sky, modifier, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ShaderSky(final SkyColors sky, final float time, final Modifier modifier, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1254468920);
        ComposerKt.sourceInformation($composer2, "C(ShaderSky)P(1,2)366@13827L36,367@13899L630,367@13868L661:AmbientFog.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sky) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(time) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1254468920, $dirty, -1, "com.openminis.app.ui.glass.ShaderSky (AmbientFog.kt:365)");
            }
            $composer2.startReplaceGroup(1665364170);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new RuntimeShader(SKY_AGSL);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final RuntimeShader shader = (RuntimeShader) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            $composer2.startReplaceGroup(1665367068);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(shader) | (($dirty & 112) == 32) | (($dirty & 14) == 4);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AmbientFogKt.ShaderSky$lambda$18$lambda$17(shader, time, sky, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AmbientFogKt.ShaderSky$lambda$19(sky, time, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShaderSky$lambda$18$lambda$17(RuntimeShader $shader, float $time, SkyColors $sky, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (4294967295L & arg0$iv2);
        $shader.setFloatUniform("res", fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2));
        $shader.setFloatUniform("t", $time);
        $shader.setFloatUniform("breath", breath($time));
        $shader.setFloatUniform("top", m11175f48_81llA($sky.m11259getTop0d7_KjU()));
        $shader.setFloatUniform("mid", m11175f48_81llA($sky.m11258getMid0d7_KjU()));
        $shader.setFloatUniform(GroupMessage.ROLE_BOT, m11175f48_81llA($sky.m11255getBottom0d7_KjU()));
        $shader.setFloatUniform("cloud", m11175f48_81llA($sky.m11256getCloud0d7_KjU()));
        $shader.setFloatUniform("fog", m11175f48_81llA($sky.m11257getFog0d7_KjU()));
        $shader.setFloatUniform("stars", $sky.getStars());
        $shader.setFloatUniform("cover", $sky.getCover());
        $shader.setFloatUniform("fogAmt", $sky.getFogAmount());
        DrawScope.m5775drawRectAsUm42w$default(Canvas, BrushKt.ShaderBrush($shader), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    private static final void BitmapSky(final SkyColors sky, final float time, final Modifier modifier, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1788730286);
        ComposerKt.sourceInformation($composer2, "C(BitmapSky)P(1,2)386@14709L66,387@14790L64,388@14870L65,389@14956L179,393@15171L979,393@15140L1010:AmbientFog.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sky) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(time) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1788730286, $dirty2, -1, "com.openminis.app.ui.glass.BitmapSky (AmbientFog.kt:385)");
            }
            $composer2.startReplaceGroup(1163502622);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = FogTexture.INSTANCE.generate(41, 128, 3);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ImageBitmap clouds = (ImageBitmap) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1163505212);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = FogTexture.INSTANCE.generate(7, 96, 3);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final ImageBitmap far = (ImageBitmap) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1163507773);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = FogTexture.INSTANCE.generate(23, 96, 4);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final ImageBitmap near = (ImageBitmap) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1163510639);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Random r = new Random(1234L);
                ArrayList arrayList = new ArrayList(140);
                int i = 0;
                for (int i2 = 140; i < i2; i2 = 140) {
                    arrayList.add(new float[]{r.nextFloat(), r.nextFloat() * 0.6f, (r.nextFloat() * 1.4f) + 0.6f, r.nextFloat() * 6.28f});
                    i++;
                    r = r;
                }
                ArrayList value$iv4 = arrayList;
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final List starField = (List) it$iv4;
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            $composer2.startReplaceGroup(1163518319);
            ComposerKt.sourceInformation($composer2, "CC(remember):AmbientFog.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(starField) | (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32) | $composer2.changedInstance(clouds) | $composer2.changedInstance(far) | $composer2.changedInstance(near);
            Object value$iv5 = $composer2.rememberedValue();
            if (invalid$iv || value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function1() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AmbientFogKt.BitmapSky$lambda$26$lambda$25(sky, starField, time, clouds, far, near, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) value$iv5, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.AmbientFogKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AmbientFogKt.BitmapSky$lambda$27(sky, time, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BitmapSky$lambda$26$lambda$25(SkyColors $sky, List $starField, float $time, ImageBitmap $clouds, ImageBitmap $far, ImageBitmap $near, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = 0.0f;
        float f2 = 1.0f;
        DrawScope.m5775drawRectAsUm42w$default(Canvas, Brush.Companion.m5160verticalGradient8A3gB4$default(Brush.INSTANCE, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m5193boximpl($sky.m11259getTop0d7_KjU())), TuplesKt.to(Float.valueOf(0.55f), Color.m5193boximpl($sky.m11258getMid0d7_KjU())), TuplesKt.to(Float.valueOf(1.0f), Color.m5193boximpl($sky.m11255getBottom0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        if ($sky.getStars() > 0.01f) {
            Iterator it = $starField.iterator();
            while (it.hasNext()) {
                float[] s = (float[]) it.next();
                float tw = (((float) Math.sin((s[2] * $time) + s[3])) * 0.4f) + 0.6f;
                long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : RangesKt.coerceIn($sky.getStars() * tw * (f2 - s[1]), f, f2), (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f);
                float f3 = 1.1f + (s[2] * 0.5f);
                float f4 = s[0];
                long arg0$iv = Canvas.mo5782getSizeNHjbRc();
                int bits$iv$iv$iv = (int) (arg0$iv >> 32);
                float x$iv = f4 * Float.intBitsToFloat(bits$iv$iv$iv);
                float f5 = s[1];
                long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
                int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
                float y$iv = f5 * Float.intBitsToFloat(bits$iv$iv$iv2);
                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, jM5201copywmQWz5c, f3, Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, null, null, 0, 120, null);
                f = 0.0f;
                f2 = 1.0f;
            }
        }
        float b = breath($time);
        long jM11256getCloud0d7_KjU = $sky.m11256getCloud0d7_KjU();
        float cover = ($sky.getCover() * 0.35f) + 0.55f;
        long arg0$iv3 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv3 = (int) (arg0$iv3 >> 32);
        m11174drawFogLayercf5BqRc(Canvas, $clouds, jM11256getCloud0d7_KjU, cover, Float.intBitsToFloat(bits$iv$iv$iv3) * 0.006f, $time, 1.4f);
        long jM11257getFog0d7_KjU = $sky.m11257getFog0d7_KjU();
        float fogAmount = ((0.15f * b) + 0.35f) * $sky.getFogAmount();
        long arg0$iv4 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv4 = (int) (arg0$iv4 >> 32);
        m11174drawFogLayercf5BqRc(Canvas, $far, jM11257getFog0d7_KjU, fogAmount, (-Float.intBitsToFloat(bits$iv$iv$iv4)) * 0.01f, $time, 1.6f);
        long jM11257getFog0d7_KjU2 = $sky.m11257getFog0d7_KjU();
        float fogAmount2 = (((1.0f - b) * 0.1f) + 0.3f) * $sky.getFogAmount();
        long arg0$iv5 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv5 = (int) (arg0$iv5 >> 32);
        m11174drawFogLayercf5BqRc(Canvas, $near, jM11257getFog0d7_KjU2, fogAmount2, Float.intBitsToFloat(bits$iv$iv$iv5) * 0.018f, $time, 1.2f);
        return Unit.INSTANCE;
    }
}
