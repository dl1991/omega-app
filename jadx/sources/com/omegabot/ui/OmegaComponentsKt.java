package com.omegabot.ui;

import android.content.Context;
import android.graphics.RuntimeShader;
import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.uistate.UiStates;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: OmegaComponents.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\t\u001aW\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000b¢\u0006\u0002\u0010\u001d\u001aA\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\r\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b!\u0010\"\u001a+\u0010'\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+\u001a?\u0010,\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020)2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010.\u001a\u00020\u0006H\u0007¢\u0006\u0004\b/\u00100\u001aO\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000107H\u0007¢\u0006\u0004\b8\u00109\u001aF\u0010:\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020<2\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001072\u0011\u0010=\u001a\r\u0012\u0004\u0012\u00020\u000107¢\u0006\u0002\b>H\u0007¢\u0006\u0002\u0010?\u001aC\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\b\b\u0002\u0010B\u001a\u00020)2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000107H\u0007¢\u0006\u0002\u0010C\u001a\u001f\u0010D\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010E\u001a)\u0010F\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010G\u001a\u00020)H\u0007¢\u0006\u0002\u0010H\u001a=\u0010I\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00162\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010K2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010L\u001a\u00020)H\u0007¢\u0006\u0002\u0010M\u001aA\u0010N\u001a\u00020\u00012\f\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u001a2\u0006\u0010Q\u001a\u00020\u00162\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010K2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010S\u001a\u001f\u0010T\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010E\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0013\u0010#\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%\"\u0014\u0010U\u001a\u00020\u0012X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bV\u0010W¨\u0006X²\u0006\n\u0010Y\u001a\u00020ZX\u008a\u0084\u0002²\u0006\n\u0010[\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\\\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010]\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010^\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010_\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010`\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010^\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010a\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010b\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010c\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010d\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010e\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010e\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010f\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010e\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010f\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010g\u001a\u00020\u0012X\u008a\u0084\u0002"}, d2 = {"OmegaBackdrop", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "omegaCanvasColor", "Landroidx/compose/ui/graphics/Color;", "s", "Lcom/omegabot/ui/OmegaSkin;", "(Lcom/omegabot/ui/OmegaSkin;)J", "ORB_AGSL", "", "OmegaOrb", "state", "Lcom/omegabot/ui/OrbState;", "size", "Landroidx/compose/ui/unit/Dp;", "level", "", "tintA", "tintB", "breatheMs", "", "OmegaOrb-moGryEg", "(Lcom/omegabot/ui/OrbState;Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;ILandroidx/compose/runtime/Composer;II)V", "pebblePalette", "", "pebbleColor", HintConstants.AUTOFILL_HINT_NAME, "(Ljava/lang/String;)J", "PebbleFace", "Lcom/omegabot/ui/PebbleState;", "color", "PebbleFace-x_T_1hU", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;FLcom/omegabot/ui/PebbleState;Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;II)V", "OmegaFaceGrey", "getOmegaFaceGrey", "()J", "J", "OmegaFace", CustomTabsCallback.ONLINE_EXTRAS_KEY, "", "OmegaFace-Kz89ssw", "(FLandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "LiveDot", "pulse", "ring", "LiveDot-ooI7E80", "(JLandroidx/compose/ui/Modifier;ZFJLandroidx/compose/runtime/Composer;II)V", "GlassCircleButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "tint", "onClick", "Lkotlin/Function0;", "GlassCircleButton-hrj1xCI", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Color;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "GlassCard", "shape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "content", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/shape/RoundedCornerShape;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "GradientButton", "text", "enabled", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SectionLabel", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ThoughtStream", "active", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "AutonomyDial", "onChange", "Lkotlin/Function1;", "compact", "(ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "OmegaTabBar", "items", "Lcom/omegabot/ui/OmegaTabItem;", UiStates.SELECTED, "onSelect", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TelemetryChip", "TAU", "getTAU$annotations", "()V", "app_githubDebug", "scene", "Lcom/omegabot/ui/OmegaScene;", "ta", "tb", "time", "breathe", "energy", "react", "blink", "wobble", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "shift", "x", "col", "lift"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaComponentsKt {
    private static final String ORB_AGSL = "\nuniform float2 res;\nuniform float time;\nuniform float energy;\nlayout(color) uniform half4 c1;\nlayout(color) uniform half4 c2;\nfloat hash(float2 p){ return fract(sin(dot(p, float2(127.1,311.7)))*43758.5453); }\nfloat noise(float2 p){ float2 i=floor(p); float2 f=fract(p); float2 u=f*f*(3.0-2.0*f);\n  return mix(mix(hash(i),hash(i+float2(1,0)),u.x), mix(hash(i+float2(0,1)),hash(i+float2(1,1)),u.x), u.y); }\nhalf4 main(float2 fc){\n  float2 uv=(fc - res*0.5)/(res.y*0.5);\n  float r=length(uv);\n  float ang=atan(uv.y, uv.x);\n  float n = noise(uv*2.4 + float2(time*0.35, -time*0.28)) + 0.5*noise(uv*5.0 - time*0.6*energy);\n  float edge = 0.86 + 0.06*sin(ang*3.0 + time*1.3*energy) + 0.05*(n-0.7);\n  float body = smoothstep(edge, edge-0.06, r);\n  float mixv = clamp(0.5 + 0.5*sin(ang + time*0.7*energy + n*2.5), 0.0, 1.0);\n  half3 col = mix(c1.rgb, c2.rgb, half(mixv));\n  col += half3(0.9)*half(pow(max(0.0, 1.0 - length(uv - float2(-0.28,-0.32))*1.9), 3.0))*0.55;\n  float glow = smoothstep(0.99, 0.80, r)*0.30;\n  half a = half(max(body, glow*(1.0-body)));\n  return half4(col*a, a);\n}\n";
    private static final List<Color> pebblePalette = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4294942531L)), Color.m5193boximpl(ColorKt.Color(4294929242L)), Color.m5193boximpl(ColorKt.Color(4289170426L)), Color.m5193boximpl(ColorKt.Color(4284524026L)), Color.m5193boximpl(ColorKt.Color(4281652121L)), Color.m5193boximpl(ColorKt.Color(4294626325L)), Color.m5193boximpl(ColorKt.Color(4280472558L)), Color.m5193boximpl(ColorKt.Color(4294210230L)), Color.m5193boximpl(ColorKt.Color(4288931381L))});
    private static final long OmegaFaceGrey = ColorKt.Color(4288782762L);
    private static final float TAU = 6.2831855f;

    /* JADX INFO: compiled from: OmegaComponents.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OrbState.values().length];
            try {
                iArr[OrbState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OrbState.THINKING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OrbState.SPEAKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OrbState.ACTING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PebbleState.values().length];
            try {
                iArr2[PebbleState.WORKING.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[PebbleState.WAITING.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[PebbleState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AutonomyDial$lambda$56(int i, Function1 function1, Modifier modifier, boolean z, int i2, int i3, Composer composer, int i4) {
        AutonomyDial(i, function1, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassCard$lambda$45(Modifier modifier, RoundedCornerShape roundedCornerShape, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        GlassCard(modifier, roundedCornerShape, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassCircleButton_hrj1xCI$lambda$43(ImageVector imageVector, String str, Modifier modifier, float f, Color color, Function0 function0, int i, int i2, Composer composer, int i3) {
        m9137GlassCircleButtonhrj1xCI(imageVector, str, modifier, f, color, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GradientButton$lambda$49(String str, Modifier modifier, ImageVector imageVector, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        GradientButton(str, modifier, imageVector, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveDot_ooI7E80$lambda$41(long j, Modifier modifier, boolean z, float f, long j2, int i, int i2, Composer composer, int i3) {
        m9138LiveDotooI7E80(j, modifier, z, f, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaBackdrop$lambda$4(Modifier modifier, int i, int i2, Composer composer, int i3) {
        OmegaBackdrop(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaFace_Kz89ssw$lambda$36(float f, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        m9139OmegaFaceKz89ssw(f, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOrb_moGryEg$lambda$22(OrbState orbState, Modifier modifier, float f, float f2, Color color, Color color2, int i, int i2, int i3, Composer composer, int i4) {
        m9140OmegaOrbmoGryEg(orbState, modifier, f, f2, color, color2, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaTabBar$lambda$57(List list, int i, Function1 function1, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        OmegaTabBar(list, i, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PebbleFace_x_T_1hU$lambda$35(String str, Modifier modifier, float f, PebbleState pebbleState, Color color, int i, int i2, Composer composer, int i3) {
        m9141PebbleFacex_T_1hU(str, modifier, f, pebbleState, color, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionLabel$lambda$50(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SectionLabel(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TelemetryChip$lambda$58(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TelemetryChip(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThoughtStream$lambda$55(String str, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        ThoughtStream(str, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ void getTAU$annotations() {
    }

    public static final void OmegaBackdrop(Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier.Companion modifier3;
        Composer $composer2 = $composer.startRestartGroup(205525720);
        ComposerKt.sourceInformation($composer2, "C(OmegaBackdrop)92@4753L7,92@4725L36,93@4818L7,94@4855L46,95@4941L16,96@4993L59,96@4962L90:OmegaComponents.kt#ekthvz");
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
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(205525720, $dirty, -1, "com.omegabot.ui.OmegaBackdrop (OmegaComponents.kt:91)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final OmegaSkin s = OmegaMotionKt.animatedSkin((OmegaSkin) objConsume, $composer2, 0);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume2;
            $composer2.startReplaceGroup(-2098574874);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(ctx);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                OmegaScenePrefs.INSTANCE.init(ctx);
                $composer2.updateRememberedValue(0);
                it$iv = 0;
            }
            ((Number) it$iv).intValue();
            $composer2.endReplaceGroup();
            final State scene$delegate = SnapshotStateKt.collectAsState(OmegaScenePrefs.INSTANCE.getScene(), null, $composer2, 0, 1);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null);
            $composer2.startReplaceGroup(-2098570445);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(s) | $composer2.changed(scene$delegate);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaComponentsKt.OmegaBackdrop$lambda$3$lambda$2(s, scene$delegate, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.OmegaBackdrop$lambda$4(modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final OmegaScene OmegaBackdrop$lambda$1(State<? extends OmegaScene> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaScene) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaBackdrop$lambda$3$lambda$2(OmegaSkin $s, State $scene$delegate, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        DrawScope.m5776drawRectnJ9OG0$default(Canvas, omegaCanvasColor($s), 0L, 0L, 0.0f, null, null, 0, 126, null);
        OmegaOpenBotKt.drawOmegaScene(Canvas, OmegaBackdrop$lambda$1($scene$delegate), $s);
        return Unit.INSTANCE;
    }

    public static final long omegaCanvasColor(OmegaSkin s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return (!s.getDark() || StringsKt.startsWith$default(s.getId(), "openbot", false, 2, (Object) null)) ? s.m9380getBg0d7_KjU() : Color.INSTANCE.m5229getBlack0d7_KjU();
    }

    /* JADX WARN: Code duplicated, block: B:199:0x0615  */
    /* JADX INFO: renamed from: OmegaOrb-moGryEg, reason: not valid java name */
    public static final void m9140OmegaOrbmoGryEg(final OrbState state, Modifier modifier, float size, float level, Color tintA, Color tintB, int breatheMs, Composer $composer, final int $changed, final int i) {
        float size2;
        float level2;
        Color tintA2;
        Color tintB2;
        int i2;
        int breatheMs2;
        float energyTarget;
        float level3;
        float fCoerceIn;
        float level4;
        Object value$iv;
        Modifier modifier2;
        float size3;
        Function0<ComposeUiNode> function0;
        Color tintB3;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer $composer2 = $composer.startRestartGroup(587994986);
        ComposerKt.sourceInformation($composer2, "C(OmegaOrb)P(4,2,3:c#ui.unit.Dp,1,5:c#ui.graphics.Color,6:c#ui.graphics.Color)154@7289L7,154@7261L36,155@7312L69,156@7396L70,158@7551L7,159@7571L41,160@7631L131,161@7784L152,163@8096L96,164@8210L178,166@8521L210,172@8891L34,172@8853L1692:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(state) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            size2 = size;
        } else if (($changed & 384) == 0) {
            size2 = size;
            $dirty |= $composer2.changed(size2) ? 256 : 128;
        } else {
            size2 = size;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty |= 3072;
            level2 = level;
        } else if (($changed & 3072) == 0) {
            level2 = level;
            $dirty |= $composer2.changed(level2) ? 2048 : 1024;
        } else {
            level2 = level;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            tintA2 = tintA;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            tintA2 = tintA;
            $dirty |= $composer2.changed(tintA2) ? 16384 : 8192;
        } else {
            tintA2 = tintA;
        }
        int i7 = i & 32;
        if (i7 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            tintB2 = tintB;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            tintB2 = tintB;
            $dirty |= $composer2.changed(tintB2) ? 131072 : 65536;
        } else {
            tintB2 = tintB;
        }
        int i8 = i & 64;
        if (i8 != 0) {
            $dirty |= 1572864;
            i2 = breatheMs;
        } else if (($changed & 1572864) == 0) {
            i2 = breatheMs;
            $dirty |= $composer2.changed(i2) ? 1048576 : 524288;
        } else {
            i2 = breatheMs;
        }
        if (($dirty & 599187) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier2 = modifier;
            size3 = size2;
            level4 = level2;
            breatheMs2 = i2;
            tintB3 = tintB2;
        } else {
            Modifier modifier3 = i3 != 0 ? Modifier.INSTANCE : modifier;
            if (i4 != 0) {
                size2 = Dp.m7946constructorimpl(120);
            }
            if (i5 != 0) {
                level2 = 0.0f;
            }
            if (i6 != 0) {
                tintA2 = null;
            }
            if (i7 != 0) {
                tintB2 = null;
            }
            breatheMs2 = i8 != 0 ? 2600 : i2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(587994986, $dirty, -1, "com.omegabot.ui.OmegaOrb (OmegaComponents.kt:153)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin skin = OmegaMotionKt.animatedSkin((OmegaSkin) objConsume, $composer2, 0);
            Modifier modifier4 = modifier3;
            float size4 = size2;
            float level5 = level2;
            final OmegaSkin s = skin.m9376copymzUxJcs((114703 & 1) != 0 ? skin.id : null, (114703 & 2) != 0 ? skin.name : null, (114703 & 4) != 0 ? skin.tagline : null, (114703 & 8) != 0 ? skin.dark : false, (114703 & 16) != 0 ? skin.bg : 0L, (114703 & 32) != 0 ? skin.surface : 0L, (114703 & 64) != 0 ? skin.surface2 : 0L, (114703 & 128) != 0 ? skin.edge : 0L, (114703 & 256) != 0 ? skin.ink : 0L, (114703 & 512) != 0 ? skin.ink2 : 0L, (114703 & 1024) != 0 ? skin.ink3 : 0L, (114703 & 2048) != 0 ? skin.accent : OmegaOrb_moGryEg$lambda$5(SingleValueAnimationKt.m123animateColorAsStateeuL9pac(tintA2 != null ? tintA2.m5213unboximpl() : skin.m9377getAccent0d7_KjU(), AnimationSpecKt.tween$default(400, 0, null, 6, null), "orbA", null, $composer2, 432, 8)), (114703 & 4096) != 0 ? skin.accent2 : OmegaOrb_moGryEg$lambda$6(SingleValueAnimationKt.m123animateColorAsStateeuL9pac(tintB2 != null ? tintB2.m5213unboximpl() : skin.m9378getAccent20d7_KjU(), AnimationSpecKt.tween$default(400, 0, null, 6, null), "orbB", null, $composer2, 432, 8)), (114703 & 8192) != 0 ? skin.onAccent : 0L, (114703 & 16384) != 0 ? skin.ok : 0L, (114703 & 32768) != 0 ? skin.warn : 0L, (114703 & 65536) != 0 ? skin.bad : 0L);
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean reduce = ((Boolean) objConsume2).booleanValue();
            InfiniteTransition t = InfiniteTransitionKt.rememberInfiniteTransition("orb", $composer2, 6, 0);
            State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(t, 0.0f, 1000.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(reduce ? 1000000000 : DurationKt.NANOS_IN_MILLIS, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), "time", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            State<Float> stateAnimateFloat2 = InfiniteTransitionKt.animateFloat(t, 0.94f, 1.04f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(RangesKt.coerceAtLeast(breatheMs2, 400), 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "breathe", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                    energyTarget = 0.6f;
                    break;
                case 2:
                    energyTarget = 2.4f;
                    break;
                case 3:
                    energyTarget = 1.4f;
                    break;
                case 4:
                    energyTarget = 1.8f;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(energyTarget, AnimationSpecKt.spring$default(0.0f, 50.0f, null, 5, null), 0.0f, "energy", null, $composer2, 3120, 20);
            if (state == OrbState.SPEAKING) {
                level3 = level5;
                fCoerceIn = (RangesKt.coerceIn(level3, 0.0f, 1.0f) * 0.12f) + 1.0f;
            } else {
                level3 = level5;
                fCoerceIn = 1.0f;
            }
            level4 = level3;
            final float scale = ((!reduce && state == OrbState.IDLE) ? OmegaOrb_moGryEg$lambda$8(stateAnimateFloat2) : 1.0f) * OmegaOrb_moGryEg$lambda$10(AnimateAsStateKt.animateFloatAsState(fCoerceIn, AnimationSpecKt.spring$default(0.5f, 1500.0f, null, 4, null), 0.0f, "pulse", null, $composer2, 3120, 20)) * OmegaOrb_moGryEg$lambda$11(AnimateAsStateKt.animateFloatAsState((reduce || !(state == OrbState.THINKING || state == OrbState.ACTING)) ? 1.0f : 1.07f, AnimationSpecKt.spring$default(0.45f, 200.0f, null, 4, null), 0.0f, "react", null, $composer2, 3120, 20));
            final float sec = OmegaOrb_moGryEg$lambda$7(stateAnimateFloat);
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(modifier4, size4);
            $composer2.startReplaceGroup(1377571167);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(scale);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaComponentsKt.OmegaOrb_moGryEg$lambda$13$lambda$12(scale, (GraphicsLayerScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = GraphicsLayerModifierKt.graphicsLayer(modifierM887size3ABfNKs, (Function1) value$iv);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            modifier2 = modifier4;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            size3 = size4;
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
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            $composer2.startReplaceGroup(-1506048278);
            ComposerKt.sourceInformation($composer2, "C187@9839L700,187@9808L731:OmegaComponents.kt#ekthvz");
            $composer2.startReplaceGroup(-464224939);
            ComposerKt.sourceInformation($composer2, "174@9056L52,176@9186L562,176@9155L593");
            if (Build.VERSION.SDK_INT >= 33) {
                $composer2.startReplaceGroup(-464223088);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(new OrbShader());
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    Object value$iv2 = (OrbShader) objM13175constructorimpl;
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                final OrbShader sh2 = (OrbShader) it$iv2;
                $composer2.endReplaceGroup();
                if (sh2 != null) {
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer2.startReplaceGroup(-464218418);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
                    boolean invalid$iv2 = $composer2.changedInstance(sh2) | $composer2.changed(sec) | $composer2.changed(stateAnimateFloatAsState) | $composer2.changed(s);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OmegaComponentsKt.OmegaOrb_moGryEg$lambda$21$lambda$17$lambda$16(sh2, sec, s, stateAnimateFloatAsState, (DrawScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv3, $composer2, 6);
                    $composer2.endReplaceGroup();
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                tintB3 = tintB2;
            }
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-464197384);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(r58) | $composer2.changed(sec) | $composer2.changed(r59);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaComponentsKt.OmegaOrb_moGryEg$lambda$21$lambda$20$lambda$19(s, sec, stateAnimateFloatAsState, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default2, (Function1) it$iv4, $composer2, 6);
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tintB3 = tintB2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier2;
            final float f = size3;
            final float f2 = level4;
            final Color color = tintA2;
            final Color color2 = tintB3;
            final int i11 = breatheMs2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.OmegaOrb_moGryEg$lambda$22(state, modifier5, f, f2, color, color2, i11, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long OmegaOrb_moGryEg$lambda$5(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m5213unboximpl();
    }

    private static final long OmegaOrb_moGryEg$lambda$6(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m5213unboximpl();
    }

    private static final float OmegaOrb_moGryEg$lambda$7(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    private static final float OmegaOrb_moGryEg$lambda$8(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    private static final float OmegaOrb_moGryEg$lambda$9(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    private static final float OmegaOrb_moGryEg$lambda$10(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    private static final float OmegaOrb_moGryEg$lambda$11(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOrb_moGryEg$lambda$13$lambda$12(float $scale, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX($scale);
        graphicsLayer.setScaleY($scale);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOrb_moGryEg$lambda$21$lambda$17$lambda$16(OrbShader $sh, float $sec, OmegaSkin $s, State $energy$delegate, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        RuntimeShader shader = $sh.getShader();
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (4294967295L & arg0$iv2);
        shader.setFloatUniform("res", fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2));
        $sh.getShader().setFloatUniform("time", $sec);
        $sh.getShader().setFloatUniform("energy", OmegaOrb_moGryEg$lambda$9($energy$delegate));
        $sh.getShader().setColorUniform("c1", android.graphics.Color.valueOf(Color.m5209getRedimpl($s.m9377getAccent0d7_KjU()), Color.m5208getGreenimpl($s.m9377getAccent0d7_KjU()), Color.m5206getBlueimpl($s.m9377getAccent0d7_KjU())).toArgb());
        $sh.getShader().setColorUniform("c2", android.graphics.Color.valueOf(Color.m5209getRedimpl($s.m9378getAccent20d7_KjU()), Color.m5208getGreenimpl($s.m9378getAccent20d7_KjU()), Color.m5206getBlueimpl($s.m9378getAccent20d7_KjU())).toArgb());
        DrawScope.m5775drawRectAsUm42w$default(Canvas, BrushKt.ShaderBrush($sh.getShader()), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOrb_moGryEg$lambda$21$lambda$20$lambda$19(OmegaSkin $s, float $sec, State $energy$delegate, DrawScope Canvas) throws Throwable {
        long previousSize$iv$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float r = Size.m5027getMinDimensionimpl(Canvas.mo5782getSizeNHjbRc()) / 2.0f;
        long c = Canvas.mo5781getCenterF1C5BW0();
        Brush.Companion companion = Brush.INSTANCE;
        long jM9377getAccent0d7_KjU = $s.m9377getAccent0d7_KjU();
        DrawScope.m5762drawCircleV9BoPsw$default(Canvas, companion.m5166radialGradientP_VxKs((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU) : 0.0f)), Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU())}), (8 & 2) != 0 ? Offset.INSTANCE.m4974getUnspecifiedF1C5BW0() : c, (8 & 4) != 0 ? Float.POSITIVE_INFINITY : r, (8 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0), r, c, 0.0f, null, null, 0, 120, null);
        float degrees$iv = 40.0f * $sec * OmegaOrb_moGryEg$lambda$9($energy$delegate);
        long pivot$iv = Canvas.mo5781getCenterF1C5BW0();
        DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = Canvas.getDrawContext();
        long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.mo5703getSizeNHjbRc();
        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
        try {
            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
            $this$rotate_Rg1IO4c_u24lambda_u240$iv.mo5709rotateUv8p0NA(degrees$iv, pivot$iv);
            Brush.Companion companion2 = Brush.INSTANCE;
            long jM9378getAccent20d7_KjU = $s.m9378getAccent20d7_KjU();
            try {
                DrawScope.m5762drawCircleV9BoPsw$default(Canvas, companion2.m5168sweepGradientUv8p0NA(CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl($s.m9377getAccent0d7_KjU()), Color.m5193boximpl($s.m9378getAccent20d7_KjU()), Color.m5193boximpl($s.m9377getAccent0d7_KjU()), Color.m5193boximpl(Color.m5201copywmQWz5c(jM9378getAccent20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9378getAccent20d7_KjU) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9378getAccent20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9378getAccent20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9378getAccent20d7_KjU) : 0.0f)), Color.m5193boximpl($s.m9377getAccent0d7_KjU())}), c), 0.86f * r, c, 0.0f, null, null, 0, 120, null);
                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv2.mo5704setSizeuvyYCjk(previousSize$iv$iv2);
                float x$iv = ((float) Math.cos(OmegaOrb_moGryEg$lambda$9($energy$delegate) * $sec)) * r * 0.18f;
                float y$iv = ((float) Math.sin(1.3f * $sec * OmegaOrb_moGryEg$lambda$9($energy$delegate))) * r * 0.18f;
                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                Brush.Companion companion3 = Brush.INSTANCE;
                long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                List listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f)), Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU())});
                long jM4964plusMKHz9U = Offset.m4964plusMKHz9U(c, jM4951constructorimpl);
                float x$iv2 = r * 0.25f;
                float y$iv2 = r * 0.3f;
                long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
                long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
                long v2$iv$iv3 = (v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L);
                long jM4964plusMKHz9U2 = Offset.m4964plusMKHz9U(c, jM4951constructorimpl);
                float x$iv3 = r * 0.25f;
                float y$iv3 = 0.3f * r;
                long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
                int $i$f$Offset = Float.floatToRawIntBits(y$iv3);
                long v2$iv$iv4 = $i$f$Offset;
                DrawScope.m5762drawCircleV9BoPsw$default(Canvas, companion3.m5166radialGradientP_VxKs((List<Color>) listListOf, (8 & 2) != 0 ? Offset.INSTANCE.m4974getUnspecifiedF1C5BW0() : Offset.m4963minusMKHz9U(jM4964plusMKHz9U, Offset.m4951constructorimpl(v2$iv$iv3)), (8 & 4) != 0 ? Float.POSITIVE_INFINITY : r * 0.6f, (8 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0), r * 0.6f, Offset.m4963minusMKHz9U(jM4964plusMKHz9U2, Offset.m4951constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv4 & 4294967295L))), 0.0f, null, null, 0, 120, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                previousSize$iv$iv = previousSize$iv$iv2;
                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv.mo5704setSizeuvyYCjk(previousSize$iv$iv);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            previousSize$iv$iv = previousSize$iv$iv2;
            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
        }
    }

    public static final long pebbleColor(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return pebblePalette.get((name.hashCode() & Integer.MAX_VALUE) % pebblePalette.size()).m5213unboximpl();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0253  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:138:0x044a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0455  */
    /* JADX WARN: Code duplicated, block: B:141:0x045a  */
    /* JADX WARN: Code duplicated, block: B:142:0x045f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0464  */
    /* JADX WARN: Code duplicated, block: B:150:0x0496  */
    /* JADX WARN: Code duplicated, block: B:154:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dd  */
    /* JADX INFO: renamed from: PebbleFace-x_T_1hU, reason: not valid java name */
    public static final void m9141PebbleFacex_T_1hU(final String name, Modifier modifier, float size, PebbleState state, Color color, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float size2;
        PebbleState state2;
        Color color2;
        int $dirty;
        final int phase;
        boolean invalid$iv;
        Object it$iv;
        final boolean working;
        Modifier modifier3;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        BoxScopeInstance boxScopeInstance;
        boolean invalid$iv2;
        Object it$iv2;
        Composer $composer2;
        boolean invalid$iv3;
        Object value$iv;
        long jM9378getAccent20d7_KjU;
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        Composer $composer3 = $composer.startRestartGroup(-461865397);
        ComposerKt.sourceInformation($composer3, "C(PebbleFace)P(2,1,3:c#ui.unit.Dp,4,0:c#ui.graphics.Color)217@11355L7,218@11398L7,220@11457L44,221@11518L56,222@11596L124,223@11790L103,223@11740L172,227@11933L109,229@12105L1851:OmegaComponents.kt#ekthvz");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(name) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty2 |= 384;
            size2 = size;
        } else if (($changed & 384) == 0) {
            size2 = size;
            $dirty2 |= $composer3.changed(size2) ? 256 : 128;
        } else {
            size2 = size;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty2 |= 3072;
            state2 = state;
        } else if (($changed & 3072) == 0) {
            state2 = state;
            $dirty2 |= $composer3.changed(state2) ? 2048 : 1024;
        } else {
            state2 = state;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
            color2 = color;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            color2 = color;
            $dirty2 |= $composer3.changed(color2) ? 16384 : 8192;
        } else {
            color2 = color;
        }
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty2;
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            float size3 = i3 != 0 ? Dp.m7946constructorimpl(46) : size2;
            PebbleState state3 = i4 != 0 ? PebbleState.IDLE : state2;
            Color color3 = i5 != 0 ? null : color2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-461865397, $dirty2, -1, "com.omegabot.ui.PebbleFace (OmegaComponents.kt:216)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final boolean reduce = ((Boolean) objConsume2).booleanValue();
            final long c = color3 != null ? color3.m5213unboximpl() : pebbleColor(name);
            InfiniteTransition t = InfiniteTransitionKt.rememberInfiniteTransition("pebble", $composer3, 6, 0);
            $composer3.startReplaceGroup(-2131683902);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
            boolean invalid$iv4 = ($dirty2 & 14) == 4;
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv4) {
                $dirty = $dirty2;
            } else {
                $dirty = $dirty2;
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                }
                phase = ((Number) it$iv3).intValue();
                $composer3.endReplaceGroup();
                Color color4 = color3;
                final State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(t, 0.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(phase + 2400, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "b", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
                $composer3.startReplaceGroup(-2131675151);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
                invalid$iv = $composer3.changed(phase);
                it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$26$lambda$25(phase, (KeyframesSpec.KeyframesSpecConfig) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer3.endReplaceGroup();
                final State<Float> stateAnimateFloat2 = InfiniteTransitionKt.animateFloat(t, 1.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) it$iv), null, 0L, 6, null), "blink", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
                final State<Float> stateAnimateFloat3 = InfiniteTransitionKt.animateFloat(t, -1.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(260, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "w", $composer3, InfiniteTransition.$stable | 24960 | (InfiniteRepeatableSpec.$stable << 9), 0);
                if (state3 == PebbleState.WORKING || reduce) {
                    working = false;
                } else {
                    working = true;
                }
                Modifier modifier$iv = SizeKt.m887size3ABfNKs(modifier4, size3);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
                modifier3 = modifier4;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                float size4 = size3;
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i7 = ((0 >> 6) & 112) | 6;
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -2095882744, "C230@12184L251,235@12437L1146,230@12140L1443:OmegaComponents.kt#ekthvz");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(-206156604);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
                invalid$iv2 = $composer3.changed(reduce) | $composer3.changed(stateAnimateFloat) | $composer3.changed(working) | $composer3.changed(stateAnimateFloat3);
                it$iv2 = $composer3.rememberedValue();
                if (!invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$34$lambda$30$lambda$29(reduce, working, stateAnimateFloat, stateAnimateFloat3, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer3.endReplaceGroup();
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) it$iv2);
                $composer3.startReplaceGroup(-206147613);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
                $composer2 = $composer3;
                invalid$iv3 = $composer3.changed(c) | $composer3.changed(reduce) | $composer3.changed(stateAnimateFloat2) | $composer3.changed(working) | $composer3.changed(stateAnimateFloat3);
                Object it$iv4 = $composer3.rememberedValue();
                if (!invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    final boolean z2 = working;
                    value$iv = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$34$lambda$33$lambda$32(c, reduce, z2, stateAnimateFloat2, stateAnimateFloat3, (DrawScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv4;
                }
                r15.endReplaceGroup();
                CanvasKt.Canvas(modifierGraphicsLayer, (Function1) value$iv, $composer3, 0);
                $composer3.startReplaceGroup(-206111441);
                ComposerKt.sourceInformation($composer3, "255@13781L159");
                if (state3 != PebbleState.OFF) {
                    switch (WhenMappings.$EnumSwitchMapping$1[state3.ordinal()]) {
                        case 1:
                            jM9378getAccent20d7_KjU = s.m9378getAccent20d7_KjU();
                            break;
                        case 2:
                            jM9378getAccent20d7_KjU = s.m9391getWarn0d7_KjU();
                            break;
                        case 3:
                            jM9378getAccent20d7_KjU = s.m9379getBad0d7_KjU();
                            break;
                        default:
                            jM9378getAccent20d7_KjU = s.m9387getOk0d7_KjU();
                            break;
                    }
                    long dot = jM9378getAccent20d7_KjU;
                    Modifier modifierM789offsetVpY3zN4 = OffsetKt.m789offsetVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m7946constructorimpl(1), Dp.m7946constructorimpl(1));
                    if (state3 != PebbleState.WORKING || state3 == PebbleState.WAITING) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m9138LiveDotooI7E80(dot, modifierM789offsetVpY3zN4, z, 0.0f, s.m9380getBg0d7_KjU(), $composer3, 0, 8);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                color2 = color4;
                state2 = state3;
                size2 = size4;
            }
            Object value$iv4 = Integer.valueOf((name.hashCode() & 65535) % 1000);
            $composer3.updateRememberedValue(value$iv4);
            it$iv3 = value$iv4;
            phase = ((Number) it$iv3).intValue();
            $composer3.endReplaceGroup();
            Color color5 = color3;
            final State stateAnimateFloat4 = InfiniteTransitionKt.animateFloat(t, 0.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(phase + 2400, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "b", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            $composer3.startReplaceGroup(-2131675151);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
            invalid$iv = $composer3.changed(phase);
            it$iv = $composer3.rememberedValue();
            if (invalid$iv) {
                Object value$iv5 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$26$lambda$25(phase, (KeyframesSpec.KeyframesSpecConfig) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv = value$iv5;
            } else {
                Object value$iv6 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$26$lambda$25(phase, (KeyframesSpec.KeyframesSpecConfig) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv = value$iv6;
            }
            $composer3.endReplaceGroup();
            final State stateAnimateFloat5 = InfiniteTransitionKt.animateFloat(t, 1.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) it$iv), null, 0L, 6, null), "blink", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            final State stateAnimateFloat6 = InfiniteTransitionKt.animateFloat(t, -1.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(260, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "w", $composer3, InfiniteTransition.$stable | 24960 | (InfiniteRepeatableSpec.$stable << 9), 0);
            if (state3 == PebbleState.WORKING) {
                working = false;
            } else {
                working = false;
            }
            Modifier modifier$iv2 = SizeKt.m887size3ABfNKs(modifier4, size3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            modifier3 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            float size5 = size3;
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i9 = ((0 >> 6) & 112) | 6;
            boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -2095882744, "C230@12184L251,235@12437L1146,230@12140L1443:OmegaComponents.kt#ekthvz");
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer3.startReplaceGroup(-206156604);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
            invalid$iv2 = $composer3.changed(reduce) | $composer3.changed(stateAnimateFloat4) | $composer3.changed(working) | $composer3.changed(stateAnimateFloat6);
            it$iv2 = $composer3.rememberedValue();
            if (!invalid$iv2) {
            }
            Object value$iv7 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$34$lambda$30$lambda$29(reduce, working, stateAnimateFloat4, stateAnimateFloat6, (GraphicsLayerScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv7);
            it$iv2 = value$iv7;
            $composer3.endReplaceGroup();
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default2, (Function1) it$iv2);
            $composer3.startReplaceGroup(-206147613);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
            $composer2 = $composer3;
            invalid$iv3 = $composer3.changed(c) | $composer3.changed(reduce) | $composer3.changed(stateAnimateFloat5) | $composer3.changed(working) | $composer3.changed(stateAnimateFloat6);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv3) {
            }
            final boolean z3 = working;
            value$iv = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$34$lambda$33$lambda$32(c, reduce, z3, stateAnimateFloat5, stateAnimateFloat6, (DrawScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv);
            r15.endReplaceGroup();
            CanvasKt.Canvas(modifierGraphicsLayer2, (Function1) value$iv, $composer3, 0);
            $composer3.startReplaceGroup(-206111441);
            ComposerKt.sourceInformation($composer3, "255@13781L159");
            if (state3 != PebbleState.OFF) {
                switch (WhenMappings.$EnumSwitchMapping$1[state3.ordinal()]) {
                    case 1:
                        jM9378getAccent20d7_KjU = s.m9378getAccent20d7_KjU();
                        break;
                    case 2:
                        jM9378getAccent20d7_KjU = s.m9391getWarn0d7_KjU();
                        break;
                    case 3:
                        jM9378getAccent20d7_KjU = s.m9379getBad0d7_KjU();
                        break;
                    default:
                        jM9378getAccent20d7_KjU = s.m9387getOk0d7_KjU();
                        break;
                }
                long dot2 = jM9378getAccent20d7_KjU;
                Modifier modifierM789offsetVpY3zN5 = OffsetKt.m789offsetVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m7946constructorimpl(1), Dp.m7946constructorimpl(1));
                if (state3 != PebbleState.WORKING) {
                    z = true;
                } else {
                    z = true;
                }
                m9138LiveDotooI7E80(dot2, modifierM789offsetVpY3zN5, z, 0.0f, s.m9380getBg0d7_KjU(), $composer3, 0, 8);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            color2 = color5;
            state2 = state3;
            size2 = size5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f = size2;
            final PebbleState pebbleState = state2;
            final Color color6 = color2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.PebbleFace_x_T_1hU$lambda$35(name, modifier5, f, pebbleState, color6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float PebbleFace_x_T_1hU$lambda$24(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    private static final float PebbleFace_x_T_1hU$lambda$27(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PebbleFace_x_T_1hU$lambda$26$lambda$25(int $phase, KeyframesSpec.KeyframesSpecConfig keyframes) {
        Intrinsics.checkNotNullParameter(keyframes, "$this$keyframes");
        keyframes.setDurationMillis(($phase * 2) + 4200);
        Float fValueOf = Float.valueOf(1.0f);
        keyframes.at(fValueOf, 0);
        keyframes.at(fValueOf, 3900);
        keyframes.at(Float.valueOf(0.1f), 3990);
        keyframes.at(fValueOf, 4100);
        return Unit.INSTANCE;
    }

    private static final float PebbleFace_x_T_1hU$lambda$28(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PebbleFace_x_T_1hU$lambda$34$lambda$30$lambda$29(boolean $reduce, boolean $working, State $breathe$delegate, State $wobble$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float sy = $reduce ? 1.0f : 1.0f + (PebbleFace_x_T_1hU$lambda$24($breathe$delegate) * 0.035f);
        graphicsLayer.setScaleY(sy);
        graphicsLayer.setScaleX(2.0f - sy);
        graphicsLayer.setRotationZ($working ? PebbleFace_x_T_1hU$lambda$28($wobble$delegate) * 4.0f : 0.0f);
        graphicsLayer.setTranslationY($working ? (-Math.abs(PebbleFace_x_T_1hU$lambda$28($wobble$delegate))) * 2.0f : 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PebbleFace_x_T_1hU$lambda$34$lambda$33$lambda$32(long $c, boolean $reduce, boolean $working, State $blink$delegate, State $wobble$delegate, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float w = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float h = Float.intBitsToFloat(bits$iv$iv$iv2) * 0.86f;
        long arg0$iv3 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
        float top = Float.intBitsToFloat(bits$iv$iv$iv3) * 0.07f;
        Path body = AndroidPath_androidKt.Path();
        body.moveTo(0.0f, top + (h * 0.5f));
        body.cubicTo(0.0f, top + (h * 0.18f), w * 0.18f, top, w * 0.5f, top);
        body.cubicTo(w * 0.82f, top, w, top + (h * 0.18f), w, top + (h * 0.5f));
        body.cubicTo(w, top + (h * 0.82f), w * 0.82f, top + h, w * 0.5f, top + h);
        body.cubicTo(w * 0.18f, top + h, 0.0f, top + (h * 0.82f), 0.0f, top + (h * 0.5f));
        body.close();
        DrawScope.m5771drawPathGBMwjPU$default(Canvas, body, Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl($c), Color.m5193boximpl(Color.m5201copywmQWz5c($c, (14 & 1) != 0 ? Color.m5205getAlphaimpl($c) : 0.0f, (14 & 2) != 0 ? Color.m5209getRedimpl($c) : Color.m5209getRedimpl($c) * 0.82f, (14 & 4) != 0 ? Color.m5208getGreenimpl($c) : Color.m5208getGreenimpl($c) * 0.82f, (14 & 8) != 0 ? Color.m5206getBlueimpl($c) : Color.m5206getBlueimpl($c) * 0.82f))}), top, top + h, 0, 8, (Object) null), 0.0f, null, null, 0, 60, null);
        long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
        long eye = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
        float ew = 0.1f * w;
        float eh = h * 0.17f * ($reduce ? 1.0f : PebbleFace_x_T_1hU$lambda$27($blink$delegate));
        float ey = top + (0.33f * h) + (((0.17f * h) - eh) / 2.0f);
        float gap = w * 0.11f;
        float look = $working ? PebbleFace_x_T_1hU$lambda$28($wobble$delegate) * w * 0.02f : 0.0f;
        float x$iv = (((w * 0.5f) - gap) - ew) + look;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(ey);
        long v1$iv$iv2 = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long v1$iv$iv3 = Float.floatToRawIntBits(ew);
        long v2$iv$iv2 = Float.floatToRawIntBits(eh);
        DrawScope.m5770drawOvalnJ9OG0$default(Canvas, eye, v1$iv$iv2, Size.m5019constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, null, null, 0, 120, null);
        float x$iv2 = (0.5f * w) + gap + look;
        long v1$iv$iv4 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv3 = Float.floatToRawIntBits(ey);
        long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv4 << 32) | (v2$iv$iv3 & 4294967295L));
        long v1$iv$iv5 = Float.floatToRawIntBits(ew);
        long v2$iv$iv4 = Float.floatToRawIntBits(eh);
        DrawScope.m5770drawOvalnJ9OG0$default(Canvas, eye, jM4951constructorimpl, Size.m5019constructorimpl((v1$iv$iv5 << 32) | (v2$iv$iv4 & 4294967295L)), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    public static final long getOmegaFaceGrey() {
        return OmegaFaceGrey;
    }

    /* JADX INFO: renamed from: OmegaFace-Kz89ssw, reason: not valid java name */
    public static final void m9139OmegaFaceKz89ssw(final float size, Modifier modifier, boolean online, Composer $composer, final int $changed, final int i) {
        Composer $composer2 = $composer.startRestartGroup(-1479809229);
        ComposerKt.sourceInformation($composer2, "C(OmegaFace)P(2:c#ui.unit.Dp)269@14333L124:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(size) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(online) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i3 != 0) {
                online = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1479809229, $dirty2, -1, "com.omegabot.ui.OmegaFace (OmegaComponents.kt:268)");
            }
            m9141PebbleFacex_T_1hU(OpenRouterAuth.KEY_LABEL, modifier, size, online ? PebbleState.IDLE : PebbleState.OFF, Color.m5193boximpl(OmegaFaceGrey), $composer2, ($dirty2 & 112) | 24582 | (($dirty2 << 6) & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier2 = modifier;
            final boolean z = online;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.OmegaFace_Kz89ssw$lambda$36(size, modifier2, z, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: LiveDot-ooI7E80, reason: not valid java name */
    public static final void m9138LiveDotooI7E80(final long color, Modifier modifier, boolean pulse, float size, long ring, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        float size2;
        long ring2;
        boolean pulse2;
        float size3;
        Modifier modifier3;
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-1890353612);
        ComposerKt.sourceInformation($composer2, "C(LiveDot)P(0:c#ui.graphics.Color!2,4:c#ui.unit.Dp,3:c#ui.graphics.Color)274@14641L7,275@14661L41,276@14718L89,277@14812L362:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(color) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            z = pulse;
        } else if (($changed & 384) == 0) {
            z = pulse;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = pulse;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            size2 = size;
        } else if (($changed & 3072) == 0) {
            size2 = size;
            $dirty |= $composer2.changed(size2) ? 2048 : 1024;
        } else {
            size2 = size;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            ring2 = ring;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            ring2 = ring;
            $dirty |= $composer2.changed(ring2) ? 16384 : 8192;
        } else {
            ring2 = ring;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            pulse2 = z;
            size3 = size2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            pulse2 = i3 != 0 ? true : z;
            if (i4 != 0) {
                size2 = Dp.m7946constructorimpl(10);
            }
            if (i5 != 0) {
                ring2 = Color.INSTANCE.m5238getTransparent0d7_KjU();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1890353612, $dirty, -1, "com.omegabot.ui.LiveDot (OmegaComponents.kt:273)");
            }
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            InfiniteTransition t = InfiniteTransitionKt.rememberInfiniteTransition("dot", $composer2, 6, 0);
            size3 = size2;
            final State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(t, 0.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1400, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            float other$iv = Dp.m7946constructorimpl(6);
            Modifier modifier$iv = SizeKt.m887size3ABfNKs(modifier4, Dp.m7946constructorimpl(size3 + other$iv));
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            modifier3 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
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
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i7 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 81199313, "C279@15067L101:OmegaComponents.kt#ekthvz");
            $composer2.startReplaceGroup(1526639876);
            ComposerKt.sourceInformation($composer2, "278@14951L75,278@14913L145");
            if (pulse2 && !reduce) {
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, size3);
                $composer2.startReplaceGroup(1526641704);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(stateAnimateFloat);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaComponentsKt.LiveDot_ooI7E80$lambda$40$lambda$39$lambda$38(stateAnimateFloat, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                BoxKt.Box(BackgroundKt.m259backgroundbw27NRU(GraphicsLayerModifierKt.graphicsLayer(modifierM887size3ABfNKs, (Function1) it$iv), color, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            BoxKt.Box(BackgroundKt.m259backgroundbw27NRU(PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, size3), Dp.m7946constructorimpl(2), ring2, RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl(1)), color, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = pulse2;
            final float f = size3;
            final long j = ring2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.LiveDot_ooI7E80$lambda$41(color, modifier5, z2, f, j, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float LiveDot_ooI7E80$lambda$37(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveDot_ooI7E80$lambda$40$lambda$39$lambda$38(State $p$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX((LiveDot_ooI7E80$lambda$37($p$delegate) * 1.3f) + 1.0f);
        graphicsLayer.setScaleY((LiveDot_ooI7E80$lambda$37($p$delegate) * 1.3f) + 1.0f);
        graphicsLayer.setAlpha((1.0f - LiveDot_ooI7E80$lambda$37($p$delegate)) * 0.6f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0260  */
    /* JADX WARN: Code duplicated, block: B:102:0x0265  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c5  */
    /* JADX INFO: renamed from: GlassCircleButton-hrj1xCI, reason: not valid java name */
    public static final void m9137GlassCircleButtonhrj1xCI(final ImageVector icon, final String contentDescription, Modifier modifier, float size, Color tint, final Function0<Unit> onClick, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        Color color;
        CompositionLocalMap localMap$iv$iv;
        long jM9384getInk0d7_KjU;
        Color tint2;
        float size2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer2 = $composer.startRestartGroup(347275775);
        ComposerKt.sourceInformation($composer2, "C(GlassCircleButton)P(1!2,4:c#ui.unit.Dp,5:c#ui.graphics.Color)287@15449L7,288@15461L289:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            f = size;
        } else if (($changed & 3072) == 0) {
            f = size;
            $dirty |= $composer2.changed(f) ? 2048 : 1024;
        } else {
            f = size;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            color = tint;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            color = tint;
            $dirty |= $composer2.changed(color) ? 16384 : 8192;
        } else {
            color = tint;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changedInstance(onClick) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            size2 = f;
            tint2 = color;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            float size3 = i3 != 0 ? Dp.m7946constructorimpl(40) : f;
            Color tint3 = i4 != 0 ? null : color;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(347275775, $dirty2, -1, "com.omegabot.ui.GlassCircleButton (OmegaComponents.kt:286)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = OmegaMotionKt.pressable$default(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(modifier4, size3), RoundedCornerShapeKt.getCircleShape()), s.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl((float) 0.8d), s.m9383getGlassEdge0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), false, false, onClick, 3, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -170962711, "C291@15656L92:OmegaComponents.kt#ekthvz");
                if (tint3 != null) {
                    jM9384getInk0d7_KjU = tint3.m5213unboximpl();
                } else {
                    jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
                }
                long j = jM9384getInk0d7_KjU;
                Modifier.Companion companion = Modifier.INSTANCE;
                float other$iv = Dp.m7946constructorimpl(size3 * 0.48f);
                IconKt.m2682Iconww6aTOc(icon, contentDescription, SizeKt.m887size3ABfNKs(companion, other$iv), j, $composer2, ($dirty2 & 14) | ($dirty2 & 112), 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                tint2 = tint3;
                size2 = size3;
                modifier3 = modifier4;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -170962711, "C291@15656L92:OmegaComponents.kt#ekthvz");
            if (tint3 != null) {
                jM9384getInk0d7_KjU = tint3.m5213unboximpl();
            } else {
                jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
            }
            long j2 = jM9384getInk0d7_KjU;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float other$iv2 = Dp.m7946constructorimpl(size3 * 0.48f);
            IconKt.m2682Iconww6aTOc(icon, contentDescription, SizeKt.m887size3ABfNKs(companion2, other$iv2), j2, $composer2, ($dirty2 & 14) | ($dirty2 & 112), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tint2 = tint3;
            size2 = size3;
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f2 = size2;
            final Color color2 = tint2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.GlassCircleButton_hrj1xCI$lambda$43(icon, contentDescription, modifier5, f2, color2, onClick, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void GlassCard(Modifier modifier, RoundedCornerShape shape, Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        RoundedCornerShape roundedCornerShape;
        Function0<Unit> function1;
        Modifier.Companion modifier3;
        RoundedCornerShape shape2;
        long jM5240getWhite0d7_KjU;
        int i2;
        Object obj;
        float f;
        Modifier modifier4;
        Function0<Unit> function2;
        Function0<ComposeUiNode> function3;
        RoundedCornerShape shape3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-43826919);
        ComposerKt.sourceInformation($composer2, "C(GlassCard)P(1,3,2)296@15959L7,297@15971L333:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        int i3 = i & 1;
        if (i3 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 48) == 0) {
            if ((i & 2) == 0) {
                roundedCornerShape = shape;
                int i4 = $composer2.changed(roundedCornerShape) ? 32 : 16;
                $dirty |= i4;
            } else {
                roundedCornerShape = shape;
            }
            $dirty |= i4;
        } else {
            roundedCornerShape = shape;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                modifier3 = i3 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i & 2) != 0) {
                    shape2 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(20));
                    $dirty &= -113;
                } else {
                    shape2 = roundedCornerShape;
                }
                if (i5 != 0) {
                    function1 = null;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty &= -113;
                }
                modifier3 = modifier2;
                shape2 = roundedCornerShape;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-43826919, $dirty, -1, "com.omegabot.ui.GlassCard (OmegaComponents.kt:295)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierClip = ClipKt.clip(modifier3, shape2);
            if (s.getDark()) {
                jM5240getWhite0d7_KjU = s.m9389getSurface0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.86f;
            } else {
                jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.92f;
            }
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), null, 2, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifier$iv = modifierM260backgroundbw27NRU$default.then(function1 != null ? OmegaMotionKt.pressable$default(companion, false, false, function1, 3, null) : companion);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            modifier4 = modifier3;
            RoundedCornerShape shape4 = shape2;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            function2 = function1;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor;
                $composer2.createNode(function3);
            } else {
                function3 = constructor;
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
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i7 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -362553970, "C301@16293L9:OmegaComponents.kt#ekthvz");
            content.invoke($composer2, Integer.valueOf(($dirty >> 9) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            shape3 = shape4;
        } else {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
            shape3 = roundedCornerShape;
            function2 = function1;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier4;
            final RoundedCornerShape roundedCornerShape2 = shape3;
            final Function0<Unit> function4 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return OmegaComponentsKt.GlassCard$lambda$45(modifier5, roundedCornerShape2, function4, content, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void GradientButton(final String text, Modifier modifier, ImageVector icon, boolean enabled, final Function0<Unit> onClick, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        ImageVector imageVector;
        boolean enabled2;
        ImageVector icon2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer2 = $composer.startRestartGroup(794145978);
        ComposerKt.sourceInformation($composer2, "C(GradientButton)P(4,2,1)307@16560L7,307@16532L36,308@16604L7,309@16624L40,310@16684L132,311@16909L38,311@16949L702,311@16821L830:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            imageVector = icon;
        } else if (($changed & 384) == 0) {
            imageVector = icon;
            $dirty |= $composer2.changed(imageVector) ? 256 : 128;
        } else {
            imageVector = icon;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            enabled2 = enabled;
        } else if (($changed & 3072) == 0) {
            enabled2 = enabled;
            $dirty |= $composer2.changed(enabled2) ? 2048 : 1024;
        } else {
            enabled2 = enabled;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(onClick) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            icon2 = imageVector;
        } else {
            if (i2 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            icon2 = i3 != 0 ? null : imageVector;
            final boolean enabled3 = i4 != 0 ? true : enabled2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(794145978, $dirty, -1, "com.omegabot.ui.GradientButton (OmegaComponents.kt:306)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final OmegaSkin s = OmegaMotionKt.animatedSkin((OmegaSkin) objConsume, $composer2, 0);
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean reduce = ((Boolean) objConsume2).booleanValue();
            InfiniteTransition t = InfiniteTransitionKt.rememberInfiniteTransition("gb", $composer2, 6, 0);
            final State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(t, 0.0f, 1.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(reduce ? 1 : 3600, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "shift", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Modifier modifierClip = ClipKt.clip(SizeKt.m873height3ABfNKs(modifier2, Dp.m7946constructorimpl(48)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(24)));
            $composer2.startReplaceGroup(-119905241);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComponents.kt#9igjgp");
            boolean invalid$iv = ($dirty & 7168) == 2048;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaComponentsKt.GradientButton$lambda$48$lambda$47(enabled3, (GraphicsLayerScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierClip, (Function1) it$iv);
            final boolean z = enabled3;
            modifier3 = modifier2;
            final ImageVector imageVector2 = icon2;
            boolean enabled4 = enabled3;
            BoxWithConstraintsKt.BoxWithConstraints(modifierGraphicsLayer, null, false, ComposableLambdaKt.rememberComposableLambda(-22224368, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaComponentsKt.GradientButton.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
                    invoke(boxWithConstraintsScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:50:0x032e  */
                /* JADX WARN: Code duplicated, block: B:51:0x0387  */
                /* JADX WARN: Code duplicated, block: B:54:0x044a  */
                /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
                public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    CompositionLocalMap localMap$iv$iv;
                    MeasurePolicy measurePolicy$iv;
                    Composer $composer4;
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    ComposerKt.sourceInformation($composer3, "C313@17024L621:OmegaComponents.kt#ekthvz");
                    int $dirty2 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty2 |= $composer3.changed(BoxWithConstraints) ? 4 : 2;
                    }
                    if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-22224368, $dirty2, -1, "com.omegabot.ui.GradientButton.<anonymous> (OmegaComponents.kt:312)");
                    }
                    float w = RangesKt.coerceAtLeast(Constraints.m7899getMaxWidthimpl(BoxWithConstraints.mo721getConstraintsmsEJaDk()), 1.0f);
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Brush.Companion companion = Brush.INSTANCE;
                    List listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(s.m9377getAccent0d7_KjU()), Color.m5193boximpl(s.m9378getAccent20d7_KjU()), Color.m5193boximpl(s.m9377getAccent0d7_KjU())});
                    float f = 2;
                    float x$iv = (-w) + (f * w * OmegaComponentsKt.GradientButton$lambda$46(stateAnimateFloat));
                    long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                    long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                    long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                    float x$iv2 = (f * w * OmegaComponentsKt.GradientButton$lambda$46(stateAnimateFloat)) + w;
                    long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
                    long v2$iv$iv2 = Float.floatToRawIntBits(0.0f);
                    Modifier modifier$iv = OmegaMotionKt.pressable$default(BackgroundKt.background$default(modifierFillMaxSize$default, companion.m5164linearGradientmHitzGk((List<Color>) listListOf, (14 & 2) != 0 ? Offset.INSTANCE.m4975getZeroF1C5BW0() : jM4951constructorimpl, (14 & 4) != 0 ? Offset.INSTANCE.m4973getInfiniteF1C5BW0() : Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), (14 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0), null, 0.0f, 6, null), z, false, onClick, 2, null);
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    ImageVector imageVector3 = imageVector2;
                    OmegaSkin omegaSkin = s;
                    String str = text;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor);
                    } else {
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i6 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1461034053, "C318@17338L297:OmegaComponents.kt#ekthvz");
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function0 = constructor2;
                        $composer3.createNode(function0);
                    } else {
                        function0 = constructor2;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        localMap$iv$iv = localMap$iv$iv3;
                        measurePolicy$iv = measurePolicy$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i8 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 611249456, "C320@17545L76:OmegaComponents.kt#ekthvz");
                        $composer3.startReplaceGroup(-1365755690);
                        ComposerKt.sourceInformation($composer3, "319@17428L68,319@17498L28");
                        if (imageVector3 != null) {
                            IconKt.m2682Iconww6aTOc(imageVector3, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin.m9388getOnAccent0d7_KjU(), $composer3, 432, 0);
                            $composer4 = $composer3;
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                        } else {
                            $composer4 = $composer3;
                        }
                        $composer4.endReplaceGroup();
                        long jM9388getOnAccent0d7_KjU = omegaSkin.m9388getOnAccent0d7_KjU();
                        TextStyle row = OmegaType.INSTANCE.getRow();
                        TextKt.m3225Text4IGK_g(str, (Modifier) null, jM9388getOnAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row.m7406copyp1EtxEg((16777183 & 1) != 0 ? row.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row.spanStyle.getFontSize() : TextUnitKt.getSp(15), (16777183 & 4) != 0 ? row.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row.platformStyle : null, (16777183 & 1048576) != 0 ? row.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row.paragraphStyle.getTextMotion() : null), $composer4, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(r12);
                        ComposerKt.sourceInformationMarkerEnd(r12);
                        ComposerKt.sourceInformationMarkerEnd(r12);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    localMap$iv$iv = localMap$iv$iv3;
                    measurePolicy$iv = measurePolicy$iv3;
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i10 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 611249456, "C320@17545L76:OmegaComponents.kt#ekthvz");
                    $composer3.startReplaceGroup(-1365755690);
                    ComposerKt.sourceInformation($composer3, "319@17428L68,319@17498L28");
                    if (imageVector3 != null) {
                        IconKt.m2682Iconww6aTOc(imageVector3, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin.m9388getOnAccent0d7_KjU(), $composer3, 432, 0);
                        $composer4 = $composer3;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                    } else {
                        $composer4 = $composer3;
                    }
                    $composer4.endReplaceGroup();
                    long jM9388getOnAccent0d7_KjU2 = omegaSkin.m9388getOnAccent0d7_KjU();
                    TextStyle row2 = OmegaType.INSTANCE.getRow();
                    TextKt.m3225Text4IGK_g(str, (Modifier) null, jM9388getOnAccent0d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row2.m7406copyp1EtxEg((16777183 & 1) != 0 ? row2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row2.spanStyle.getFontSize() : TextUnitKt.getSp(15), (16777183 & 4) != 0 ? row2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? row2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row2.platformStyle : null, (16777183 & 1048576) != 0 ? row2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row2.paragraphStyle.getTextMotion() : null), $composer4, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r12);
                    ComposerKt.sourceInformationMarkerEnd(r12);
                    ComposerKt.sourceInformationMarkerEnd(r12);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled2 = enabled4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final ImageVector imageVector3 = icon2;
            final boolean z2 = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.GradientButton$lambda$49(text, modifier4, imageVector3, z2, onClick, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float GradientButton$lambda$46(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GradientButton$lambda$48$lambda$47(boolean $enabled, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha($enabled ? 1.0f : 0.45f);
        return Unit.INSTANCE;
    }

    public static final void SectionLabel(final String text, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(1844962215);
        ComposerKt.sourceInformation($composer3, "C(SectionLabel)P(1)328@17808L7,328@17735L157:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1844962215, $dirty2, -1, "com.omegabot.ui.SectionLabel (OmegaComponents.kt:327)");
            }
            String upperCase = text.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextStyle section = OmegaType.INSTANCE.getSection();
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(upperCase, PaddingKt.m839paddingqDBjuR0$default(modifier3, Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(18), 0.0f, Dp.m7946constructorimpl(8), 4, null), ((OmegaSkin) objConsume).m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, section, $composer2, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.SectionLabel$lambda$50(text, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ThoughtStream(final String text, Modifier modifier, boolean active, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        boolean active2;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(-402706115);
        ComposerKt.sourceInformation($composer3, "C(ThoughtStream)P(2,1)334@18094L7,335@18137L7,336@18157L45,337@18218L94,340@18470L218,338@18317L824:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            z = active;
        } else if (($changed & 384) == 0) {
            z = active;
            $dirty |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = active;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            active2 = z;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            final boolean active3 = i3 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-402706115, $dirty2, -1, "com.omegabot.ui.ThoughtStream (OmegaComponents.kt:333)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume;
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final boolean reduce = ((Boolean) objConsume2).booleanValue();
            InfiniteTransition t = InfiniteTransitionKt.rememberInfiniteTransition("shimmer", $composer3, 6, 0);
            final State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(t, -0.4f, 1.4f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1800, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), "x", $composer3, InfiniteTransition.$stable | 24960 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(modifier4, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14))), s.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl((float) 0.8d), s.m9383getGlassEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(14)));
            $composer3.startReplaceGroup(-834855404);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComponents.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(reduce) | (($dirty2 & 896) == 256) | $composer3.changed(s) | $composer3.changed(stateAnimateFloat);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaComponentsKt.ThoughtStream$lambda$53$lambda$52(active3, reduce, s, stateAnimateFloat, (DrawScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(DrawModifierKt.drawBehind(modifierM272borderxT4_qwU, (Function1) it$iv), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
                $composer3.createNode(constructor);
            } else {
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i5 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1388248753, "C346@18820L71,347@18900L28,348@18937L54,349@19000L28,350@19037L98:OmegaComponents.kt#ekthvz");
            int $this$dp$iv = $dirty2 & 896;
            active2 = active3;
            m9138LiveDotooI7E80(active3 ? s.m9378getAccent20d7_KjU() : s.m9385getInk20d7_KjU(), null, active2, Dp.m7946constructorimpl(7), 0L, $composer3, $this$dp$iv | 3072, 18);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
            TextKt.m3225Text4IGK_g("思考流", (Modifier) null, s.m9378getAccent20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer3, 6, 0, 65530);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
            modifier3 = modifier4;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, (Modifier) null, s.m9386getInk30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer3, $dirty2 & 14, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = active2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.ThoughtStream$lambda$55(text, modifier5, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float ThoughtStream$lambda$51(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThoughtStream$lambda$53$lambda$52(boolean $active, boolean $reduce, OmegaSkin $s, State $x$delegate, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        if ($active && !$reduce) {
            Brush.Companion companion = Brush.INSTANCE;
            long jM9378getAccent20d7_KjU = $s.m9378getAccent20d7_KjU();
            List listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(Color.m5201copywmQWz5c(jM9378getAccent20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9378getAccent20d7_KjU) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9378getAccent20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9378getAccent20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9378getAccent20d7_KjU) : 0.0f)), Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU())});
            long arg0$iv = drawBehind.mo5782getSizeNHjbRc();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float fThoughtStream$lambda$51 = (ThoughtStream$lambda$51($x$delegate) - 0.25f) * Float.intBitsToFloat(bits$iv$iv$iv);
            long arg0$iv2 = drawBehind.mo5782getSizeNHjbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
            DrawScope.m5775drawRectAsUm42w$default(drawBehind, Brush.Companion.m5151horizontalGradient8A3gB4$default(companion, listListOf, fThoughtStream$lambda$51, Float.intBitsToFloat(bits$iv$iv$iv2) * (ThoughtStream$lambda$51($x$delegate) + 0.25f), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    public static final void AutonomyDial(final int level, final Function1<? super Integer, Unit> onChange, Modifier modifier, boolean compact, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        Modifier modifier3;
        boolean compact2;
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Composer $composer2 = $composer.startRestartGroup(485060061);
        ComposerKt.sourceInformation($composer2, "C(AutonomyDial)P(1,3,2)357@19376L7,357@19348L36,359@19621L743,359@19433L931:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(level) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onChange) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            z = compact;
        } else if (($changed & 3072) == 0) {
            z = compact;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = compact;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            compact2 = z;
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            boolean compact3 = i3 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(485060061, $dirty, -1, "com.omegabot.ui.AutonomyDial (OmegaComponents.kt:356)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = OmegaMotionKt.animatedSkin((OmegaSkin) objConsume, $composer2, 0);
            List labels = CollectionsKt.listOf((Object[]) new String[]{"建议", "半自动", "全自动"});
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m873height3ABfNKs(modifier4, compact3 ? Dp.m7946constructorimpl(32) : Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(20))), s.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl((float) 0.8d), s.m9383getGlassEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(20))), Dp.m7946constructorimpl(3)), null, false, ComposableLambdaKt.rememberComposableLambda(952979911, true, new AnonymousClass1(level, s, labels, onChange), $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            compact2 = compact3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z2 = compact2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.AutonomyDial$lambda$56(level, onChange, modifier5, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaComponentsKt$AutonomyDial$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaComponents.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ List<String> $labels;
        final /* synthetic */ int $level;
        final /* synthetic */ Function1<Integer, Unit> $onChange;
        final /* synthetic */ OmegaSkin $s;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(int i, OmegaSkin omegaSkin, List<String> list, Function1<? super Integer, Unit> function1) {
            this.$level = i;
            this.$s = omegaSkin;
            this.$labels = list;
            this.$onChange = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C361@19671L115,362@19795L112,363@19916L442:OmegaComponents.kt#ekthvz");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(952979911, $dirty2, -1, "com.omegabot.ui.AutonomyDial.<anonymous> (OmegaComponents.kt:360)");
                }
                float arg0$iv = Dp.m7946constructorimpl(BoxWithConstraints.mo723getMaxWidthD9Ej5fM() / 3);
                int other$iv = this.$level;
                BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, invoke$lambda$0(AnimateAsStateKt.m143animateDpAsStateAjpBEmI(Dp.m7946constructorimpl(other$iv * arg0$iv), AnimationSpecKt.spring$default(0.72f, 400.0f, null, 4, null), "thumb", null, $composer, 432, 8)), 0.0f, 2, null), arg0$iv), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(17))), this.$s.getAccentBrush(), null, 0.0f, 6, null), $composer, 0);
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Iterable iterable = this.$labels;
                int i = this.$level;
                OmegaSkin omegaSkin = this.$s;
                final Function1<Integer, Unit> function2 = this.$onChange;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                int i3 = 0;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((6 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 623683860, "C:OmegaComponents.kt#ekthvz");
                $composer.startReplaceGroup(989950376);
                ComposerKt.sourceInformation($composer, "*365@20017L74,366@20158L15,366@20108L226");
                Iterable $this$forEachIndexed$iv = iterable;
                int $i$f$forEachIndexed = 0;
                final int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String l = (String) item$iv;
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                    State<Color> stateM123animateColorAsStateeuL9pac = SingleValueAnimationKt.m123animateColorAsStateeuL9pac(index$iv == i ? omegaSkin.m9388getOnAccent0d7_KjU() : omegaSkin.m9385getInk20d7_KjU(), null, "c" + index$iv, null, $composer, 0, 10);
                    RowScope $this$invoke_u24lambda_u247 = $this$invoke_u24lambda_u246;
                    int i5 = i;
                    int i6 = i3;
                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$invoke_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    $composer.startReplaceGroup(-1627306793);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaComponents.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function2) | $composer.changed(index$iv);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaComponentsKt$AutonomyDial$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaComponentsKt.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$3$lambda$2(function2, index$iv);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    Modifier modifier$iv2 = OmegaMotionKt.pressable$default(modifierFillMaxHeight$default, false, false, (Function0) it$iv, 3, null);
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    String str3 = str;
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer.useNode();
                    }
                    String str4 = str2;
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i8 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -2136912246, "C367@20234L82:OmegaComponents.kt#ekthvz");
                    long jInvoke$lambda$6$lambda$5$lambda$1 = invoke$lambda$6$lambda$5$lambda$1(stateM123animateColorAsStateeuL9pac);
                    TextStyle caption = OmegaType.INSTANCE.getCaption();
                    TextKt.m3225Text4IGK_g(l, (Modifier) null, jInvoke$lambda$6$lambda$5$lambda$1, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    i = i5;
                    i3 = i6;
                    $this$invoke_u24lambda_u246 = $this$invoke_u24lambda_u247;
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    str = str3;
                    str2 = str4;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        private static final float invoke$lambda$0(State<Dp> state) {
            Object thisObj$iv = state.getValue();
            return ((Dp) thisObj$iv).m7960unboximpl();
        }

        private static final long invoke$lambda$6$lambda$5$lambda$1(State<Color> state) {
            Object thisObj$iv = state.getValue();
            return ((Color) thisObj$iv).m5213unboximpl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$3$lambda$2(Function1 $onChange, int $i) {
            $onChange.invoke(Integer.valueOf($i));
            return Unit.INSTANCE;
        }
    }

    public static final void OmegaTabBar(final List<OmegaTabItem> items, final int selected, final Function1<? super Integer, Unit> onSelect, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        long jM5240getWhite0d7_KjU;
        int i2;
        Object obj;
        float f;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-1537204848);
        ComposerKt.sourceInformation($composer2, "C(OmegaTabBar)P(!1,3,2)383@20862L7,383@20834L36,389@21196L1519,385@20917L1798:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(items) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onSelect) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            Modifier.Companion modifier4 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1537204848, $dirty2, -1, "com.omegabot.ui.OmegaTabBar (OmegaComponents.kt:382)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = OmegaMotionKt.animatedSkin((OmegaSkin) objConsume, $composer2, 0);
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(30));
            Modifier modifierClip = ClipKt.clip(SizeKt.m873height3ABfNKs(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, 2, null), Dp.m7946constructorimpl(62)), shape);
            if (s.getDark()) {
                jM5240getWhite0d7_KjU = s.m9389getSurface0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.82f;
            } else {
                jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.86f;
            }
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl((float) 0.8d), s.m9383getGlassEdge0d7_KjU(), shape), Dp.m7946constructorimpl(5)), null, false, ComposableLambdaKt.rememberComposableLambda(618038906, true, new C13721(items, selected, s, onSelect), $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return OmegaComponentsKt.OmegaTabBar$lambda$57(items, selected, onSelect, modifier5, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaComponentsKt$OmegaTabBar$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaComponents.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C13721 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ List<OmegaTabItem> $items;
        final /* synthetic */ Function1<Integer, Unit> $onSelect;
        final /* synthetic */ OmegaSkin $s;
        final /* synthetic */ int $selected;

        /* JADX WARN: Multi-variable type inference failed */
        C13721(List<OmegaTabItem> list, int i, OmegaSkin omegaSkin, Function1<? super Integer, Unit> function1) {
            this.$items = list;
            this.$selected = i;
            this.$s = omegaSkin;
            this.$onSelect = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C391@21255L116,392@21380L222,393@21611L1098:OmegaComponents.kt#ekthvz");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(618038906, $dirty2, -1, "com.omegabot.ui.OmegaTabBar.<anonymous> (OmegaComponents.kt:390)");
            }
            float arg0$iv = BoxWithConstraints.mo723getMaxWidthD9Ej5fM();
            int other$iv = this.$items.size();
            float arg0$iv2 = Dp.m7946constructorimpl(arg0$iv / other$iv);
            int other$iv2 = this.$selected;
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, invoke$lambda$0(AnimateAsStateKt.m143animateDpAsStateAjpBEmI(Dp.m7946constructorimpl(other$iv2 * arg0$iv2), AnimationSpecKt.spring$default(0.68f, 400.0f, null, 4, null), "ind", null, $composer, 432, 8)), 0.0f, 2, null), arg0$iv2), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(26)));
            long jM9377getAccent0d7_KjU = this.$s.m9377getAccent0d7_KjU();
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU) : this.$s.getDark() ? 0.2f : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU) : 0.0f), null, 2, null);
            float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.8d);
            long jM9377getAccent0d7_KjU2 = this.$s.m9377getAccent0d7_KjU();
            BoxKt.Box(BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU2) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU2) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(26))), $composer, 0);
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
            Iterable iterable = this.$items;
            int i = this.$selected;
            OmegaSkin omegaSkin = this.$s;
            final Function1<Integer, Unit> function2 = this.$onSelect;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changed2 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u249 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1678888704, "C:OmegaComponents.kt#ekthvz");
            $composer.startReplaceGroup(-885441507);
            ComposerKt.sourceInformation($composer, "*396@21801L91,397@21921L123,399@22135L15,398@22061L624");
            Iterable $this$forEachIndexed$iv = iterable;
            int $i$f$forEachIndexed = 0;
            final int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OmegaTabItem it = (OmegaTabItem) item$iv;
                boolean sel = index$iv == i;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                State<Color> stateM123animateColorAsStateeuL9pac = SingleValueAnimationKt.m123animateColorAsStateeuL9pac(sel ? omegaSkin.getDark() ? omegaSkin.m9384getInk0d7_KjU() : omegaSkin.m9377getAccent0d7_KjU() : omegaSkin.m9385getInk20d7_KjU(), null, "tc" + index$iv, null, $composer, 0, 10);
                int $changed3 = $changed2;
                int i3 = i;
                final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(sel ? 1.0f : 0.0f, AnimationSpecKt.spring$default(0.5f, 1500.0f, null, 4, null), 0.0f, "lift" + index$iv, null, $composer, 48, 20);
                RowScope $this$invoke_u24lambda_u2410 = $this$invoke_u24lambda_u249;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$invoke_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                $composer.startReplaceGroup(-1083931988);
                ComposerKt.sourceInformation($composer, "CC(remember):OmegaComponents.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function2) | $composer.changed(index$iv);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaComponentsKt$OmegaTabBar$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaComponentsKt.C13721.invoke$lambda$9$lambda$8$lambda$4$lambda$3(function2, index$iv);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv$iv = OmegaMotionKt.pressable$default(modifierFillMaxHeight$default, false, false, (Function0) it$iv, 3, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                int $dirty3 = $dirty2;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv2 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                String str3 = str;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                String str4 = str2;
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i5 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -426781506, "C402@22462L83,402@22306L240,403@22567L29,404@22617L50:OmegaComponents.kt#ekthvz");
                OmegaGlyphDef glyph = it.getGlyph();
                String label = it.getLabel();
                long jInvoke$lambda$9$lambda$8$lambda$1 = invoke$lambda$9$lambda$8$lambda$1(stateM123animateColorAsStateeuL9pac);
                long jM9389getSurface0d7_KjU = omegaSkin.getDark() ? omegaSkin.m9389getSurface0d7_KjU() : Color.INSTANCE.m5240getWhite0d7_KjU();
                float fM7946constructorimpl2 = Dp.m7946constructorimpl(22);
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer.startReplaceGroup(-1676330417);
                ComposerKt.sourceInformation($composer, "CC(remember):OmegaComponents.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(stateAnimateFloatAsState);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaComponentsKt$OmegaTabBar$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaComponentsKt.C13721.invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(glyph, label, GraphicsLayerModifierKt.graphicsLayer(companion, (Function1) it$iv2), fM7946constructorimpl2, jInvoke$lambda$9$lambda$8$lambda$1, sel, jM9389getSurface0d7_KjU, null, false, $composer, 3072, 384);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer, 6);
                TextKt.m3225Text4IGK_g(it.getLabel(), (Modifier) null, invoke$lambda$9$lambda$8$lambda$1(stateM123animateColorAsStateeuL9pac), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTab(), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                i = i3;
                $this$invoke_u24lambda_u249 = $this$invoke_u24lambda_u2410;
                $dirty2 = $dirty3;
                str = str3;
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $changed2 = $changed3;
                str2 = str4;
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        private static final float invoke$lambda$0(State<Dp> state) {
            Object thisObj$iv = state.getValue();
            return ((Dp) thisObj$iv).m7960unboximpl();
        }

        private static final long invoke$lambda$9$lambda$8$lambda$1(State<Color> state) {
            Object thisObj$iv = state.getValue();
            return ((Color) thisObj$iv).m5213unboximpl();
        }

        private static final float invoke$lambda$9$lambda$8$lambda$2(State<Float> state) {
            Object thisObj$iv = state.getValue();
            return ((Number) thisObj$iv).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$4$lambda$3(Function1 $onSelect, int $i) {
            $onSelect.invoke(Integer.valueOf($i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(State $lift$delegate, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.setTranslationY((-invoke$lambda$9$lambda$8$lambda$2($lift$delegate)) * 2.0f);
            float sc = (invoke$lambda$9$lambda$8$lambda$2($lift$delegate) * 0.08f) + 1.0f;
            graphicsLayer.setScaleX(sc);
            graphicsLayer.setScaleY(sc);
            return Unit.INSTANCE;
        }
    }

    public static final void TelemetryChip(final String text, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(495579117);
        ComposerKt.sourceInformation($composer3, "C(TelemetryChip)P(1)414@22882L7,415@22894L166:OmegaComponents.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(495579117, $dirty2, -1, "com.omegabot.ui.TelemetryChip (OmegaComponents.kt:413)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier4 = modifier3;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), s.m9382getGlass0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(7), Dp.m7946constructorimpl(3)), s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getMono(), $composer2, $dirty2 & 14, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComponentsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComponentsKt.TelemetryChip$lambda$58(text, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
