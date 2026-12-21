package com.openminis.app.mibot.design;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.autofill.ContentType;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.theme.ThemeKt;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MibotControls.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a5\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0016\u001a\u0019\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00032\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010 \u001a#\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\f2\b\b\u0002\u0010$\u001a\u00020\u0003H\u0007¢\u0006\u0004\b%\u0010&\u001ae\u0010'\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010/\u001a\u001d\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0002\u00104\u001a}\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u00112\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u001e2\u0006\u00108\u001a\u00020\u00112\b\b\u0002\u00109\u001a\u00020:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010<\u001a\u00020\u00032\b\b\u0002\u0010=\u001a\u00020\u00032\b\b\u0002\u0010>\u001a\u0002022\b\b\u0002\u0010?\u001a\u00020@2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\bB\u0010C\u001a\u0012\u0010D\u001a\u00020:2\b\u0010E\u001a\u0004\u0018\u00010\u0011H\u0002\u001a\u001a\u0010J\u001a\u0004\u0018\u00010H2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u0011H\u0002\u001a7\u0010N\u001a\u00020\u00012\b\u0010O\u001a\u0004\u0018\u00010\u00112\u0006\u0010P\u001a\u00020\u00112\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0004\bQ\u0010R\u001a#\u0010S\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010T\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010U\u001a\r\u0010V\u001a\u00020WH\u0007¢\u0006\u0002\u0010X\u001a \u0010Y\u001a\u00020\u00012\u0011\u0010Z\u001a\r\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b[H\u0007¢\u0006\u0002\u0010\\\".\u0010F\u001a\"\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010H0Gj\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010H`IX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]²\u0006\n\u0010^\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010_\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"RadioMark", "", UiStates.SELECTED, "", "size", "Landroidx/compose/ui/unit/Dp;", "RadioMark-rAjV9yQ", "(ZFLandroidx/compose/runtime/Composer;II)V", "CheckMark", "on", "ringWhenOff", "color", "Landroidx/compose/ui/graphics/Color;", "CheckMark-vlEVYhg", "(ZFZJLandroidx/compose/runtime/Composer;II)V", "MibotRadioRow", ChatSearchUnits.TITLE, "", "subtitle", "onClick", "Lkotlin/Function0;", "showDivider", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "MibotDivider", "inset", "MibotDivider-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)V", "MibotSwitch", UiStates.CHECKED, "onCheckedChange", "Lkotlin/Function1;", "enabled", "(ZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)V", "mibotSwitchColors", "Landroidx/compose/material3/SwitchColors;", "accent", "dark", "mibotSwitchColors-3J-VO9M", "(JZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SwitchColors;", "PermissionRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "state", "Lcom/openminis/app/mibot/design/PermState;", "stateText", "actionLabel", "onAction", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lcom/openminis/app/mibot/design/PermState;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "PermissionSummary", "granted", "", "total", "(IILandroidx/compose/runtime/Composer;I)V", "GlassField", "value", "onValueChange", "label", "modifier", "Landroidx/compose/ui/Modifier;", "placeholder", "secret", "singleLine", "minLines", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "autofill", "GlassField-llUQ5bY", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZIILjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "autofillModifier", "kind", "logoCache", "Ljava/util/HashMap;", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "loadLogo", "ctx", "Landroid/content/Context;", "path", "BrandLogo", "logoAsset", HintConstants.AUTOFILL_HINT_NAME, "BrandLogo--jt2gSs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "PlusButton", "contentDescription", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "MibotPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/PaddingValues;", "Hstack", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "focused", "reveal"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MibotControlsKt {
    private static final HashMap<String, Bitmap> logoCache = new HashMap<>();

    /* JADX INFO: compiled from: MibotControls.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermState.values().length];
            try {
                iArr[PermState.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PermState.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PermState.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[PermState.UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrandLogo__jt2gSs$lambda$42(String str, String str2, String str3, float f, int i, int i2, Composer composer, int i3) {
        m9764BrandLogojt2gSs(str, str2, str3, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckMark_vlEVYhg$lambda$2(boolean z, float f, boolean z2, long j, int i, int i2, Composer composer, int i3) {
        m9765CheckMarkvlEVYhg(z, f, z2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckMark_vlEVYhg$lambda$4(boolean z, float f, boolean z2, long j, int i, int i2, Composer composer, int i3) {
        m9765CheckMarkvlEVYhg(z, f, z2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassField_llUQ5bY$lambda$30(String str, Function1 function1, String str2, Modifier modifier, String str3, boolean z, boolean z2, int i, int i2, String str4, int i3, int i4, Composer composer, int i5) {
        m9766GlassFieldllUQ5bY(str, function1, str2, modifier, str3, z, z2, i, i2, str4, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Hstack$lambda$48(Function2 function2, int i, Composer composer, int i2) {
        Hstack(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotDivider_kHDZbjc$lambda$9(float f, int i, int i2, Composer composer, int i3) {
        m9767MibotDividerkHDZbjc(f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotRadioRow$lambda$8(String str, String str2, boolean z, Function0 function0, boolean z2, int i, int i2, Composer composer, int i3) {
        MibotRadioRow(str, str2, z, function0, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotSwitch$lambda$10(boolean z, Function1 function1, boolean z2, int i, int i2, Composer composer, int i3) {
        MibotSwitch(z, function1, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionRow$lambda$16(String str, String str2, ImageVector imageVector, PermState permState, String str3, String str4, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        PermissionRow(str, str2, imageVector, permState, str3, str4, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionSummary$lambda$18(int i, int i2, int i3, Composer composer, int i4) {
        PermissionSummary(i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlusButton$lambda$46(Function0 function0, String str, int i, Composer composer, int i2) {
        PlusButton(function0, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioMark_rAjV9yQ$lambda$1(boolean z, float f, int i, int i2, Composer composer, int i3) {
        m9768RadioMarkrAjV9yQ(z, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: RadioMark-rAjV9yQ, reason: not valid java name */
    public static final void m9768RadioMarkrAjV9yQ(final boolean selected, float size, Composer $composer, final int $changed, final int i) {
        float f;
        final float size2;
        long ring;
        Modifier modifierM272borderxT4_qwU;
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(1963490544);
        ComposerKt.sourceInformation($composer2, "C(RadioMark)P(!,1:c#ui.unit.Dp)68@3101L8,69@3139L11,70@3192L342:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(selected) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            f = size;
        } else if (($changed & 48) == 0) {
            f = size;
            $dirty |= $composer2.changed(f) ? 32 : 16;
        } else {
            f = size;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            size2 = f;
        } else {
            size2 = i2 != 0 ? Dp.m7946constructorimpl(20) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1963490544, $dirty, -1, "com.openminis.app.mibot.design.RadioMark (MibotControls.kt:67)");
            }
            long accent = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6);
            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            long ring2 = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, size2), RoundedCornerShapeKt.getCircleShape());
            if (selected) {
                modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, accent, null, 2, null);
                ring = ring2;
            } else {
                ring = ring2;
                modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(Modifier.INSTANCE, Dp.m7946constructorimpl((float) 1.6d), ring, RoundedCornerShapeKt.getCircleShape());
            }
            Modifier modifier$iv = modifierClip.then(modifierM272borderxT4_qwU);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1660886725, "C:MibotControls.kt#42qne1");
            $composer2.startReplaceGroup(-884860984);
            ComposerKt.sourceInformation($composer2, "77@3454L74");
            if (selected) {
                Modifier.Companion companion = Modifier.INSTANCE;
                float other$iv = Dp.m7946constructorimpl(size2 * 0.38f);
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(companion, other$iv), RoundedCornerShapeKt.getCircleShape()), Color.INSTANCE.m5240getWhite0d7_KjU(), null, 2, null), $composer2, 0);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.RadioMark_rAjV9yQ$lambda$1(selected, size2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: CheckMark-vlEVYhg, reason: not valid java name */
    public static final void m9765CheckMarkvlEVYhg(final boolean on, float size, boolean ringWhenOff, long color, Composer $composer, final int $changed, final int i) {
        float f;
        boolean z;
        long j;
        float size2;
        boolean ringWhenOff2;
        long color2;
        int $dirty;
        Modifier modifierM272borderxT4_qwU;
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(691156982);
        ComposerKt.sourceInformation($composer2, "C(CheckMark)P(1,3:c#ui.unit.Dp,2,0:c#ui.graphics.Color)85@3818L439:MibotControls.kt#42qne1");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(on) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
            f = size;
        } else if (($changed & 48) == 0) {
            f = size;
            $dirty2 |= $composer2.changed(f) ? 32 : 16;
        } else {
            f = size;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty2 |= 384;
            z = ringWhenOff;
        } else if (($changed & 384) == 0) {
            z = ringWhenOff;
            $dirty2 |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = ringWhenOff;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                j = color;
                int i4 = $composer2.changed(j) ? 2048 : 1024;
                $dirty2 |= i4;
            } else {
                j = color;
            }
            $dirty2 |= i4;
        } else {
            j = color;
        }
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            size2 = f;
            ringWhenOff2 = z;
            color2 = j;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "83@3766L8");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                float size3 = i2 != 0 ? Dp.m7946constructorimpl(20) : f;
                boolean ringWhenOff3 = i3 != 0 ? false : z;
                if ((i & 8) != 0) {
                    $dirty = $dirty2 & (-7169);
                    size2 = size3;
                    ringWhenOff2 = ringWhenOff3;
                    color2 = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6);
                } else {
                    size2 = size3;
                    ringWhenOff2 = ringWhenOff3;
                    color2 = j;
                    $dirty = $dirty2;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    size2 = f;
                    ringWhenOff2 = z;
                    color2 = j;
                    $dirty = $dirty2 & (-7169);
                } else {
                    size2 = f;
                    ringWhenOff2 = z;
                    color2 = j;
                    $dirty = $dirty2;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(691156982, $dirty, -1, "com.openminis.app.mibot.design.CheckMark (MibotControls.kt:83)");
            }
            if (!on && !ringWhenOff2) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final float f2 = size2;
                    final boolean z2 = ringWhenOff2;
                    final long j2 = color2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MibotControlsKt.CheckMark_vlEVYhg$lambda$2(on, f2, z2, j2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, size2), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(-389281766);
            ComposerKt.sourceInformation($composer2, "91@4024L11");
            if (on) {
                modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, color2, null, 2, null);
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                float fM7946constructorimpl = Dp.m7946constructorimpl((float) 1.6d);
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, fM7946constructorimpl, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), RoundedCornerShapeKt.getCircleShape());
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = modifierClip.then(modifierM272borderxT4_qwU);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Box = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Box & 896) | 6;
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2092451951, "C:MibotControls.kt#42qne1");
            $composer2.startReplaceGroup(-2010711532);
            ComposerKt.sourceInformation($composer2, "95@4172L79");
            if (on) {
                MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getCheck(), null, Dp.m7946constructorimpl(size2 * 0.7f), Color.INSTANCE.m5240getWhite0d7_KjU(), false, null, $composer2, 27648, 34);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final float f3 = size2;
            final boolean z3 = ringWhenOff2;
            final long j3 = color2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.CheckMark_vlEVYhg$lambda$4(on, f3, z3, j3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x034e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0351  */
    /* JADX WARN: Code duplicated, block: B:105:0x0437  */
    /* JADX WARN: Code duplicated, block: B:108:0x0443  */
    /* JADX WARN: Code duplicated, block: B:109:0x0447  */
    /* JADX WARN: Code duplicated, block: B:112:0x0475  */
    /* JADX WARN: Code duplicated, block: B:116:0x048b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:121:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:124:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:125:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:128:0x058b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0594  */
    /* JADX WARN: Code duplicated, block: B:134:0x0598  */
    /* JADX WARN: Code duplicated, block: B:135:0x05db  */
    /* JADX WARN: Code duplicated, block: B:138:0x061d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0660  */
    /* JADX WARN: Code duplicated, block: B:82:0x0205  */
    /* JADX WARN: Code duplicated, block: B:84:0x0224  */
    /* JADX WARN: Code duplicated, block: B:85:0x0228  */
    /* JADX WARN: Code duplicated, block: B:87:0x0243  */
    /* JADX WARN: Code duplicated, block: B:90:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0308  */
    /* JADX WARN: Code duplicated, block: B:94:0x030c  */
    /* JADX WARN: Code duplicated, block: B:97:0x033b  */
    public static final void MibotRadioRow(final String title, final String subtitle, final boolean selected, final Function0<Unit> onClick, boolean showDivider, Composer $composer, final int $changed, final int i) {
        boolean showDivider2;
        Modifier modifier$iv$iv;
        Composer $composer2;
        int i2;
        long jM5238getTransparent0d7_KjU;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MibotType mibotType;
        FontWeight medium;
        long onSurface;
        String str;
        boolean z;
        Composer $composer3;
        Object objConsume;
        float f;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer4 = $composer.startRestartGroup(-1273839082);
        ComposerKt.sourceInformation($composer4, "C(MibotRadioRow)P(4,3,1)102@4504L8,103@4517L1212:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(subtitle) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(selected) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(onClick) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            showDivider2 = showDivider;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            showDivider2 = showDivider;
            $dirty |= $composer4.changed(showDivider2) ? 16384 : 8192;
        } else {
            showDivider2 = showDivider;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer2 = $composer4;
        } else {
            boolean showDivider3 = i3 != 0 ? false : showDivider2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1273839082, $dirty2, -1, "com.openminis.app.mibot.design.MibotRadioRow (MibotControls.kt:101)");
            }
            long accent = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer4, 6);
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor3);
            } else {
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                modifier$iv$iv = modifier$iv;
            } else {
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 28472268, "C104@4534L1117:MibotControls.kt#42qne1");
                $composer2 = $composer4;
                Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9789getRowMinD9Ej5fM(), 0.0f, 2, null);
                $composer4.startReplaceGroup(-1246004232);
                ComposerKt.sourceInformation($composer4, "108@4724L7");
                if (selected) {
                    ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    objConsume = $composer4.consume(localMibotDark);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (((Boolean) objConsume).booleanValue()) {
                        f = 0.16f;
                    } else {
                        f = 0.09f;
                    }
                    i2 = -1159599143;
                    jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(accent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(accent) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(accent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(accent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(accent) : 0.0f);
                } else {
                    i2 = -1159599143;
                    jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                }
                $composer4.endReplaceGroup();
                Modifier modifierM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierM875heightInVpY3zN4$default, jM5238getTransparent0d7_KjU, null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, onClick);
                float arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                float other$iv = Dp.m7946constructorimpl(2);
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(modifierM300clickableoSLSa3U, Dp.m7946constructorimpl(arg0$iv + other$iv), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, i2, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    $composer$iv = $composer4;
                } else {
                    $composer$iv = $composer4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i7 = ((384 >> 6) & 112) | 6;
                    RowScope $this$MibotRadioRow_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1311591801, "C113@4990L19,114@5022L36,115@5071L570:MibotControls.kt#42qne1");
                    m9768RadioMarkrAjV9yQ(selected, 0.0f, $composer4, ($dirty2 >> 6) & 14, 2);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer4, 6);
                    Modifier modifier$iv3 = RowScope.weight$default($this$MibotRadioRow_u24lambda_u247_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor2);
                    } else {
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i9 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1903353077, "C116@5117L286:MibotControls.kt#42qne1");
                    long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                    long jM9825getBodyLineXSAIIZE = MibotType.INSTANCE.m9825getBodyLineXSAIIZE();
                    mibotType = MibotType.INSTANCE;
                    if (selected) {
                        medium = mibotType.getSemi();
                    } else {
                        medium = mibotType.getMedium();
                    }
                    FontWeight fontWeight = medium;
                    $composer4.startReplaceGroup(-215690035);
                    ComposerKt.sourceInformation($composer4, "119@5363L11");
                    if (selected) {
                        onSurface = accent;
                    } else {
                        onSurface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface();
                    }
                    $composer4.endReplaceGroup();
                    Composer $composer$iv2 = $composer$iv;
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, onSurface, jM9824getBodyXSAIIZE, (FontStyle) null, fontWeight, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM9825getBodyLineXSAIIZE, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ($dirty2 & 14) | 3072, 6, 130002);
                    $composer4.startReplaceGroup(-215686785);
                    ComposerKt.sourceInformation($composer4, "122@5580L11,122@5473L136");
                    str = subtitle;
                    if (str != null || str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        $composer3 = $composer4;
                    } else {
                        $composer3 = $composer4;
                        TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 6, 130034);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.startReplaceGroup(-1245972623);
                    ComposerKt.sourceInformation($composer4, "126@5677L46");
                    if (showDivider3) {
                        float arg0$iv2 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                        float arg0$iv3 = Dp.m7946constructorimpl(2 * arg0$iv2);
                        float other$iv2 = Dp.m7946constructorimpl(22);
                        m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(arg0$iv3 + other$iv2), $composer4, 6, 0);
                    }
                    $composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    showDivider2 = showDivider3;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11 = ((384 >> 6) & 112) | 6;
                RowScope $this$MibotRadioRow_u24lambda_u247_u24lambda_u247 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, -1311591801, "C113@4990L19,114@5022L36,115@5071L570:MibotControls.kt#42qne1");
                m9768RadioMarkrAjV9yQ(selected, 0.0f, $composer4, ($dirty2 >> 6) & 14, 2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer4, 6);
                Modifier modifier$iv4 = RowScope.weight$default($this$MibotRadioRow_u24lambda_u247_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor2);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i13 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1903353077, "C116@5117L286:MibotControls.kt#42qne1");
                long jM9824getBodyXSAIIZE2 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                long jM9825getBodyLineXSAIIZE2 = MibotType.INSTANCE.m9825getBodyLineXSAIIZE();
                mibotType = MibotType.INSTANCE;
                if (selected) {
                    medium = mibotType.getSemi();
                } else {
                    medium = mibotType.getMedium();
                }
                FontWeight fontWeight2 = medium;
                $composer4.startReplaceGroup(-215690035);
                ComposerKt.sourceInformation($composer4, "119@5363L11");
                if (selected) {
                    onSurface = accent;
                } else {
                    onSurface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface();
                }
                $composer4.endReplaceGroup();
                Composer $composer$iv3 = $composer$iv;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, onSurface, jM9824getBodyXSAIIZE2, (FontStyle) null, fontWeight2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM9825getBodyLineXSAIIZE2, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ($dirty2 & 14) | 3072, 6, 130002);
                $composer4.startReplaceGroup(-215686785);
                ComposerKt.sourceInformation($composer4, "122@5580L11,122@5473L136");
                str = subtitle;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    $composer3 = $composer4;
                    TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 6, 130034);
                } else {
                    $composer3 = $composer4;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.startReplaceGroup(-1245972623);
                ComposerKt.sourceInformation($composer4, "126@5677L46");
                if (showDivider3) {
                    float arg0$iv4 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                    float arg0$iv5 = Dp.m7946constructorimpl(2 * arg0$iv4);
                    float other$iv3 = Dp.m7946constructorimpl(22);
                    m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(arg0$iv5 + other$iv3), $composer4, 6, 0);
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                showDivider2 = showDivider3;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 28472268, "C104@4534L1117:MibotControls.kt#42qne1");
            $composer2 = $composer4;
            Modifier modifierM875heightInVpY3zN4$default2 = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9789getRowMinD9Ej5fM(), 0.0f, 2, null);
            $composer4.startReplaceGroup(-1246004232);
            ComposerKt.sourceInformation($composer4, "108@4724L7");
            if (selected) {
                ProvidableCompositionLocal<Boolean> localMibotDark2 = ThemeKt.getLocalMibotDark();
                ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                objConsume = $composer4.consume(localMibotDark2);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (((Boolean) objConsume).booleanValue()) {
                    f = 0.16f;
                } else {
                    f = 0.09f;
                }
                i2 = -1159599143;
                jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(accent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(accent) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(accent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(accent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(accent) : 0.0f);
            } else {
                i2 = -1159599143;
                jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
            }
            $composer4.endReplaceGroup();
            Modifier modifierM300clickableoSLSa3U2 = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierM875heightInVpY3zN4$default2, jM5238getTransparent0d7_KjU, null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, onClick);
            float arg0$iv6 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
            float other$iv4 = Dp.m7946constructorimpl(2);
            Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(modifierM300clickableoSLSa3U2, Dp.m7946constructorimpl(arg0$iv6 + other$iv4), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv5 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, i2, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor);
            } else {
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                $composer$iv = $composer4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i16 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i17 = ((384 >> 6) & 112) | 6;
                RowScope $this$MibotRadioRow_u24lambda_u247_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, -1311591801, "C113@4990L19,114@5022L36,115@5071L570:MibotControls.kt#42qne1");
                m9768RadioMarkrAjV9yQ(selected, 0.0f, $composer4, ($dirty2 >> 6) & 14, 2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer4, 6);
                Modifier modifier$iv6 = RowScope.weight$default($this$MibotRadioRow_u24lambda_u247_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer4, modifier$iv6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor2);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i19 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1903353077, "C116@5117L286:MibotControls.kt#42qne1");
                long jM9824getBodyXSAIIZE3 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                long jM9825getBodyLineXSAIIZE3 = MibotType.INSTANCE.m9825getBodyLineXSAIIZE();
                mibotType = MibotType.INSTANCE;
                if (selected) {
                    medium = mibotType.getSemi();
                } else {
                    medium = mibotType.getMedium();
                }
                FontWeight fontWeight3 = medium;
                $composer4.startReplaceGroup(-215690035);
                ComposerKt.sourceInformation($composer4, "119@5363L11");
                if (selected) {
                    onSurface = accent;
                } else {
                    onSurface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface();
                }
                $composer4.endReplaceGroup();
                Composer $composer$iv4 = $composer$iv;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, onSurface, jM9824getBodyXSAIIZE3, (FontStyle) null, fontWeight3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM9825getBodyLineXSAIIZE3, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ($dirty2 & 14) | 3072, 6, 130002);
                $composer4.startReplaceGroup(-215686785);
                ComposerKt.sourceInformation($composer4, "122@5580L11,122@5473L136");
                str = subtitle;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    $composer3 = $composer4;
                    TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 6, 130034);
                } else {
                    $composer3 = $composer4;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.startReplaceGroup(-1245972623);
                ComposerKt.sourceInformation($composer4, "126@5677L46");
                if (showDivider3) {
                    float arg0$iv7 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                    float arg0$iv8 = Dp.m7946constructorimpl(2 * arg0$iv7);
                    float other$iv5 = Dp.m7946constructorimpl(22);
                    m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(arg0$iv8 + other$iv5), $composer4, 6, 0);
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv4);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                showDivider2 = showDivider3;
            } else {
                $composer$iv = $composer4;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i110 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i111 = ((384 >> 6) & 112) | 6;
            RowScope $this$MibotRadioRow_u24lambda_u247_u24lambda_u249 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -1311591801, "C113@4990L19,114@5022L36,115@5071L570:MibotControls.kt#42qne1");
            m9768RadioMarkrAjV9yQ(selected, 0.0f, $composer4, ($dirty2 >> 6) & 14, 2);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer4, 6);
            Modifier modifier$iv7 = RowScope.weight$default($this$MibotRadioRow_u24lambda_u247_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv7 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer4, modifier$iv7);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor2);
            } else {
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i112 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 1903353077, "C116@5117L286:MibotControls.kt#42qne1");
            long jM9824getBodyXSAIIZE4 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
            long jM9825getBodyLineXSAIIZE4 = MibotType.INSTANCE.m9825getBodyLineXSAIIZE();
            mibotType = MibotType.INSTANCE;
            if (selected) {
                medium = mibotType.getSemi();
            } else {
                medium = mibotType.getMedium();
            }
            FontWeight fontWeight4 = medium;
            $composer4.startReplaceGroup(-215690035);
            ComposerKt.sourceInformation($composer4, "119@5363L11");
            if (selected) {
                onSurface = accent;
            } else {
                onSurface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface();
            }
            $composer4.endReplaceGroup();
            Composer $composer$iv5 = $composer$iv;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, onSurface, jM9824getBodyXSAIIZE4, (FontStyle) null, fontWeight4, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM9825getBodyLineXSAIIZE4, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ($dirty2 & 14) | 3072, 6, 130002);
            $composer4.startReplaceGroup(-215686785);
            ComposerKt.sourceInformation($composer4, "122@5580L11,122@5473L136");
            str = subtitle;
            if (str != null) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                $composer3 = $composer4;
                TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 6, 130034);
            } else {
                $composer3 = $composer4;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(-1245972623);
            ComposerKt.sourceInformation($composer4, "126@5677L46");
            if (showDivider3) {
                float arg0$iv9 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                float arg0$iv10 = Dp.m7946constructorimpl(2 * arg0$iv9);
                float other$iv6 = Dp.m7946constructorimpl(22);
                m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(arg0$iv10 + other$iv6), $composer4, 6, 0);
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer$iv5);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            showDivider2 = showDivider3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = showDivider2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.MibotRadioRow$lambda$8(title, subtitle, selected, onClick, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: MibotDivider-kHDZbjc, reason: not valid java name */
    public static final void m9767MibotDividerkHDZbjc(final float inset, Composer $composer, final int $changed, final int i) {
        Composer $composer2 = $composer.startRestartGroup(714898666);
        ComposerKt.sourceInformation($composer2, "C(MibotDivider)P(0:c#ui.unit.Dp)137@6000L10,132@5801L217:MibotControls.kt#42qne1");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(inset) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (i2 != 0) {
                float arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                float other$iv = Dp.m7946constructorimpl(2);
                inset = Dp.m7946constructorimpl(arg0$iv + other$iv);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(714898666, $dirty, -1, "com.openminis.app.mibot.design.MibotDivider (MibotControls.kt:131)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            float arg0$iv2 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
            float other$iv2 = Dp.m7946constructorimpl(2);
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m874heightInVpY3zN4(PaddingKt.m839paddingqDBjuR0$default(modifierFillMaxWidth$default, inset, 0.0f, Dp.m7946constructorimpl(arg0$iv2 + other$iv2), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d), Dp.m7946constructorimpl((float) 0.5d)), MibotTokens.INSTANCE.m9817hairlineWaAFU9c($composer2, 6), null, 2, null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.MibotDivider_kHDZbjc$lambda$9(inset, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MibotSwitch(final boolean checked, final Function1<? super Boolean, Unit> function1, boolean enabled, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean enabled2;
        Composer $composer2 = $composer.startRestartGroup(1983865740);
        ComposerKt.sourceInformation($composer2, "C(MibotSwitch)P(!1,2)144@6253L8,145@6292L7,146@6391L196,146@6304L283:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(checked) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = enabled;
        } else if (($changed & 384) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = enabled;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            boolean enabled3 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1983865740, $dirty2, -1, "com.openminis.app.mibot.design.MibotSwitch (MibotControls.kt:143)");
            }
            final long accent = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6);
            ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMibotDark);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final boolean dark = ((Boolean) objConsume).booleanValue();
            final boolean z2 = enabled3;
            boolean enabled4 = enabled3;
            CompositionLocalKt.CompositionLocalProvider(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize().provides(Dp.m7944boximpl(Dp.INSTANCE.m7966getUnspecifiedD9Ej5fM())), ComposableLambdaKt.rememberComposableLambda(-821557172, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.design.MibotControlsKt.MibotSwitch.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C151@6539L31,147@6401L180:MibotControls.kt#42qne1");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-821557172, $changed2, -1, "com.openminis.app.mibot.design.MibotSwitch.<anonymous> (MibotControls.kt:147)");
                        }
                        SwitchKt.Switch(checked, function1, null, null, z2, MibotControlsKt.m9769mibotSwitchColors3JVO9M(accent, dark, $composer3, 0, 0), null, $composer3, 0, 76);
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
            enabled2 = enabled4;
        } else {
            $composer2.skipToGroupEnd();
            enabled2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z3 = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.MibotSwitch$lambda$10(checked, function1, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: mibotSwitchColors-3J-VO9M, reason: not valid java name */
    public static final SwitchColors m9769mibotSwitchColors3JVO9M(long accent, boolean dark, Composer $composer, int $changed, int i) {
        boolean dark2;
        long jM5229getBlack0d7_KjU;
        int i2;
        Object obj;
        float f;
        $composer.startReplaceGroup(-1086753558);
        ComposerKt.sourceInformation($composer, "C(mibotSwitchColors)P(0:c#ui.graphics.Color)157@6653L8,157@6694L7,157@6720L405:MibotControls.kt#42qne1");
        long accent2 = (i & 1) != 0 ? MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6) : accent;
        if ((i & 2) != 0) {
            ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localMibotDark);
            ComposerKt.sourceInformationMarkerEnd($composer);
            dark2 = ((Boolean) objConsume).booleanValue();
        } else {
            dark2 = dark;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1086753558, $changed, -1, "com.openminis.app.mibot.design.mibotSwitchColors (MibotControls.kt:157)");
        }
        SwitchDefaults switchDefaults = SwitchDefaults.INSTANCE;
        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
        long jColor = ColorKt.Color(dark2 ? 4290034114L : 4286481293L);
        Color.Companion companion = Color.INSTANCE;
        if (dark2) {
            jM5229getBlack0d7_KjU = companion.m5240getWhite0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.1f;
        } else {
            jM5229getBlack0d7_KjU = companion.m5229getBlack0d7_KjU();
            i2 = 14;
            obj = null;
            f = 0.06f;
        }
        SwitchColors switchColorsM3107colorsV1nXRL4 = switchDefaults.m3107colorsV1nXRL4(jM5240getWhite0d7_KjU, accent2, accent2, accent2, jColor, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), ColorKt.Color(dark2 ? 4287533981L : 4288586152L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, (($changed << 3) & 112) | 6 | (($changed << 6) & 896) | (($changed << 9) & 7168), SwitchDefaults.$stable << 18, 65408);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return switchColorsM3107colorsV1nXRL4;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0297  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:128:0x0344  */
    /* JADX WARN: Code duplicated, block: B:131:0x0350  */
    /* JADX WARN: Code duplicated, block: B:132:0x0356  */
    /* JADX WARN: Code duplicated, block: B:135:0x0389  */
    /* JADX WARN: Code duplicated, block: B:138:0x039c  */
    /* JADX WARN: Code duplicated, block: B:139:0x039f  */
    /* JADX WARN: Code duplicated, block: B:143:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:144:0x0459  */
    /* JADX WARN: Code duplicated, block: B:147:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:150:0x0502  */
    /* JADX WARN: Code duplicated, block: B:151:0x0506  */
    /* JADX WARN: Code duplicated, block: B:154:0x0533  */
    /* JADX WARN: Code duplicated, block: B:158:0x0545  */
    /* JADX WARN: Code duplicated, block: B:161:0x062a  */
    /* JADX WARN: Code duplicated, block: B:165:0x0633  */
    /* JADX WARN: Code duplicated, block: B:167:0x0637  */
    /* JADX WARN: Code duplicated, block: B:168:0x066f  */
    /* JADX WARN: Code duplicated, block: B:171:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:173:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:175:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:176:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:178:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:180:0x0768  */
    /* JADX WARN: Code duplicated, block: B:183:0x0774  */
    /* JADX WARN: Code duplicated, block: B:184:0x0778  */
    /* JADX WARN: Code duplicated, block: B:187:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:191:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:194:0x080a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0817  */
    /* JADX WARN: Code duplicated, block: B:198:0x0832 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:202:0x0918  */
    /* JADX WARN: Code duplicated, block: B:204:0x098f  */
    /* JADX WARN: Code duplicated, block: B:207:0x099b  */
    /* JADX WARN: Code duplicated, block: B:208:0x099f  */
    /* JADX WARN: Code duplicated, block: B:211:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:215:0x09e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:220:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:224:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:226:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:227:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:231:0x0b55  */
    public static final void PermissionRow(final String title, final String subtitle, final ImageVector icon, final PermState state, String stateText, String actionLabel, Function0<Unit> function0, boolean showDivider, Composer $composer, final int $changed, final int i) {
        String str;
        String str2;
        Function0<Unit> function1;
        String stateText2;
        String actionLabel2;
        Function0<Unit> function2;
        boolean showDivider2;
        Function0<ComposeUiNode> function3;
        Modifier modifier$iv$iv;
        Modifier.Companion companion;
        Modifier.Companion companionM300clickableoSLSa3U;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Alignment.Horizontal horizontalAlignment$iv;
        Composer $composer2;
        int i2;
        Composer $composer3;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer $composer$iv;
        Composer $composer4;
        Composer $composer5;
        String str3;
        boolean z;
        Composer $composer6;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String strT;
        int compositeKeyHash$iv$iv4;
        Function0<ComposeUiNode> constructor4;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        String strT2;
        Composer $composer7;
        Composer $composer8;
        float arg0$iv;
        float arg0$iv2;
        String strT3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        Composer $composer9 = $composer.startRestartGroup(-1471559326);
        ComposerKt.sourceInformation($composer9, "C(PermissionRow)P(7,6,1,4,5)185@7708L9,186@7745L11,187@7786L11,188@7819L2425:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer9.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer9.changed(subtitle) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer9.changed(icon) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer9.changed(state) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            str = stateText;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            str = stateText;
            $dirty |= $composer9.changed(str) ? 16384 : 8192;
        } else {
            str = stateText;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            str2 = actionLabel;
        } else if ((196608 & $changed) == 0) {
            str2 = actionLabel;
            $dirty |= $composer9.changed(str2) ? 131072 : 65536;
        } else {
            str2 = actionLabel;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
            function1 = function0;
        } else if ((1572864 & $changed) == 0) {
            function1 = function0;
            $dirty |= $composer9.changedInstance(function1) ? 1048576 : 524288;
        } else {
            function1 = function0;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer9.changed(showDivider) ? 8388608 : 4194304;
        }
        if (($dirty & 4793491) == 4793490 && $composer9.getSkipping()) {
            $composer9.skipToGroupEnd();
            showDivider2 = showDivider;
            stateText2 = str;
            actionLabel2 = str2;
            function2 = function1;
            $composer4 = $composer9;
        } else {
            stateText2 = i3 != 0 ? null : str;
            actionLabel2 = i4 != 0 ? null : str2;
            function2 = i5 != 0 ? null : function1;
            showDivider2 = i6 != 0 ? false : showDivider;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1471559326, $dirty, -1, "com.openminis.app.mibot.design.PermissionRow (MibotControls.kt:184)");
            }
            long ok = MibotTokens.INSTANCE.m9819okColorWaAFU9c($composer9, 6);
            MibotTokens.INSTANCE.m9823warnColorWaAFU9c($composer9, 6);
            long grey = MaterialTheme.INSTANCE.getColorScheme($composer9, MaterialTheme.$stable).getOnSurfaceVariant();
            ComposerKt.sourceInformationMarkerStart($composer9, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer9, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer9, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer9, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer9.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer9, modifier$iv);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer9, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer9.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer9.startReusableNode();
            if ($composer9.getInserting()) {
                function3 = constructor5;
                $composer9.createNode(function3);
            } else {
                function3 = constructor5;
                $composer9.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer9);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                modifier$iv$iv = modifier$iv;
            } else {
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer9, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer9, 354458094, "C189@7836L2287:MibotControls.kt#42qne1");
                Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9789getRowMinD9Ej5fM(), 0.0f, 2, null);
                companion = Modifier.INSTANCE;
                if (function2 != null) {
                    companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function2);
                } else {
                    companionM300clickableoSLSa3U = companion;
                }
                Modifier modifierThen = modifierM875heightInVpY3zN4$default.then(companionM300clickableoSLSa3U);
                float arg0$iv3 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                float other$iv = Dp.m7946constructorimpl(2);
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(modifierThen, Dp.m7946constructorimpl(arg0$iv3 + other$iv), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer9, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer9, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer9, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer9, 0));
                localMap$iv$iv = $composer9.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer9, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer9, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer9.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer9.startReusableNode();
                if ($composer9.getInserting()) {
                    function4 = constructor;
                    $composer9.createNode(function4);
                } else {
                    function4 = constructor;
                    $composer9.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer9);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    horizontalAlignment$iv = horizontalAlignment$iv2;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    horizontalAlignment$iv = horizontalAlignment$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer9, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i10 = ((384 >> 6) & 112) | 6;
                    RowScope $this$PermissionRow_u24lambda_u2415_u24lambda_u2414 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer9, -1575444316, "C201@8361L353,205@8727L36:MibotControls.kt#42qne1");
                    $composer9.startReplaceGroup(-605011878);
                    ComposerKt.sourceInformation($composer9, "198@8248L33,199@8298L36");
                    if (icon != null) {
                        $composer2 = $composer9;
                        i2 = 6;
                        MibotUiKt.m9840IconChip7njIho0(icon, Color.INSTANCE.m5239getUnspecified0d7_KjU(), 0.0f, false, 0.0f, $composer9, (($dirty >> 6) & 14) | 48, 28);
                        $composer3 = $composer9;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                    } else {
                        $composer2 = $composer9;
                        i2 = 6;
                        $composer3 = $composer9;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv3 = RowScope.weight$default($this$PermissionRow_u24lambda_u2415_u24lambda_u2414, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, r7);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | i2;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, r6);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor2);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                    $composer$iv = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, r30);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i12 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1835522669, "C202@8532L11,202@8407L147:MibotControls.kt#42qne1");
                    $composer4 = $composer9;
                    $composer5 = $composer3;
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, ($dirty & 14) | 199680, 6, 130002);
                    $composer$iv.startReplaceGroup(1583236146);
                    ComposerKt.sourceInformation($composer$iv, "203@8602L98");
                    str3 = subtitle;
                    if (str3 != null || str3.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        $composer6 = $composer$iv;
                    } else {
                        $composer6 = $composer$iv;
                        TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, grey, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, (($dirty >> 3) & 14) | 3072, 6, 130034);
                    }
                    $composer6.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer5, 6);
                    switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                        case 1:
                            $composer5.startReplaceGroup(-604991993);
                            ComposerKt.sourceInformation($composer5, "207@8828L309");
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv4 = Modifier.INSTANCE;
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv4 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer5.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer5, modifier$iv4);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer5.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer5.startReusableNode();
                            if ($composer5.getInserting()) {
                                $composer5.createNode(constructor3);
                            } else {
                                $composer5.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                            int i13 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i14 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer5, 1836011353, "C208@8902L41,209@8964L28,210@9013L106:MibotControls.kt#42qne1");
                            m9765CheckMarkvlEVYhg(true, Dp.m7946constructorimpl(18), false, ok, $composer5, 54, 4);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer5, 6);
                            $composer5.startReplaceGroup(1583250348);
                            ComposerKt.sourceInformation($composer5, "210@9031L14");
                            if (stateText2 == null) {
                                strT = LangKt.t("已开启", "On", $composer5, 54);
                            } else {
                                strT = stateText2;
                            }
                            $composer5.endReplaceGroup();
                            TextKt.m3225Text4IGK_g(strT, (Modifier) null, ok, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            $composer5.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            $composer5.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                            break;
                        case 2:
                        case 3:
                            $composer5.startReplaceGroup(-604979793);
                            ComposerKt.sourceInformation($composer5, "212@9194L797");
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getEnd();
                            ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier$iv5 = Modifier.INSTANCE;
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv5 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                            CompositionLocalMap localMap$iv$iv6 = $composer5.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer5, modifier$iv5);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer5.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer5.startReusableNode();
                            if ($composer5.getInserting()) {
                                $composer5.createNode(constructor4);
                            } else {
                                $composer5.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer5);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i16 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer5, 1836381865, "C213@9260L55:MibotControls.kt#42qne1");
                            $composer5.startReplaceGroup(1583258445);
                            ComposerKt.sourceInformation($composer5, "213@9284L15");
                            if (stateText2 == null) {
                                strT2 = LangKt.t("未开启", "Off", $composer5, 54);
                            } else {
                                strT2 = stateText2;
                            }
                            $composer5.endReplaceGroup();
                            MibotUiKt.StatusChip(strT2, ChipKind.WARN, $composer5, 48);
                            $composer5.startReplaceGroup(1583261134);
                            ComposerKt.sourceInformation($composer5, "215@9407L27,220@9666L8,216@9459L492");
                            if (actionLabel2 != null || function2 == null) {
                                $composer7 = $composer5;
                            } else {
                                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer5, 6);
                                $composer7 = $composer5;
                                TextKt.m3225Text4IGK_g(actionLabel2, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, MibotRadius.INSTANCE.getPill()), MibotTokens.INSTANCE.m9795accentWaAFU9c($composer5, 6), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), Color.INSTANCE.m5240getWhite0d7_KjU(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer7, (($dirty >> 15) & 14) | 200064, 0, 131024);
                            }
                            $composer7.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer7);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            $composer5.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            $composer5.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                            break;
                        case 4:
                            $composer5.startReplaceGroup(-604953676);
                            ComposerKt.sourceInformation($composer5, "227@10033L66");
                            $composer5.startReplaceGroup(-604953354);
                            ComposerKt.sourceInformation($composer5, "227@10057L23");
                            if (stateText2 == null) {
                                strT3 = LangKt.t("不可用", "Unavailable", $composer5, 54);
                            } else {
                                strT3 = stateText2;
                            }
                            $composer5.endReplaceGroup();
                            MibotUiKt.StatusChip(strT3, ChipKind.NEUTRAL, $composer5, 48);
                            $composer5.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                            break;
                        default:
                            $composer5.startReplaceGroup(-604992629);
                            $composer5.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer8 = $composer2;
                    $composer8.startReplaceGroup(1119883965);
                    ComposerKt.sourceInformation($composer8, "230@10149L89");
                    if (showDivider2) {
                        arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                        if (icon != null) {
                            float arg0$iv4 = Dp.m7946constructorimpl(2 * arg0$iv);
                            float other$iv2 = Dp.m7946constructorimpl(30);
                            arg0$iv2 = Dp.m7946constructorimpl(arg0$iv4 + other$iv2);
                        } else {
                            float other$iv3 = Dp.m7946constructorimpl(2);
                            arg0$iv2 = Dp.m7946constructorimpl(arg0$iv + other$iv3);
                        }
                        m9767MibotDividerkHDZbjc(arg0$iv2, $composer8, 0, 0);
                    }
                    $composer8.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer8);
                    ComposerKt.sourceInformationMarkerEnd($composer9);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer9, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i18 = ((384 >> 6) & 112) | 6;
                RowScope $this$PermissionRow_u24lambda_u2415_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer9, -1575444316, "C201@8361L353,205@8727L36:MibotControls.kt#42qne1");
                $composer9.startReplaceGroup(-605011878);
                ComposerKt.sourceInformation($composer9, "198@8248L33,199@8298L36");
                if (icon != null) {
                    $composer2 = $composer9;
                    i2 = 6;
                    MibotUiKt.m9840IconChip7njIho0(icon, Color.INSTANCE.m5239getUnspecified0d7_KjU(), 0.0f, false, 0.0f, $composer9, (($dirty >> 6) & 14) | 48, 28);
                    $composer3 = $composer9;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                } else {
                    $composer2 = $composer9;
                    i2 = 6;
                    $composer3 = $composer9;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv6 = RowScope.weight$default($this$PermissionRow_u24lambda_u2415_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, r7);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | i2;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, r6);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                } else {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = ($changed$iv$iv$iv6 >> 6) & 14;
                $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, r30);
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1835522669, "C202@8532L11,202@8407L147:MibotControls.kt#42qne1");
                $composer4 = $composer9;
                $composer5 = $composer3;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, ($dirty & 14) | 199680, 6, 130002);
                $composer$iv.startReplaceGroup(1583236146);
                ComposerKt.sourceInformation($composer$iv, "203@8602L98");
                str3 = subtitle;
                if (str3 != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    $composer6 = $composer$iv;
                    TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, grey, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, (($dirty >> 3) & 14) | 3072, 6, 130034);
                } else {
                    $composer6 = $composer$iv;
                }
                $composer6.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer5, 6);
                switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                    case 1:
                        $composer5.startReplaceGroup(-604991993);
                        ComposerKt.sourceInformation($composer5, "207@8828L309");
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv7 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv7 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer5.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer5, modifier$iv7);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer5.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer5.startReusableNode();
                        if ($composer5.getInserting()) {
                            $composer5.createNode(constructor3);
                        } else {
                            $composer5.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            break;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        int i112 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, 1836011353, "C208@8902L41,209@8964L28,210@9013L106:MibotControls.kt#42qne1");
                        m9765CheckMarkvlEVYhg(true, Dp.m7946constructorimpl(18), false, ok, $composer5, 54, 4);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer5, 6);
                        $composer5.startReplaceGroup(1583250348);
                        ComposerKt.sourceInformation($composer5, "210@9031L14");
                        if (stateText2 == null) {
                            strT = LangKt.t("已开启", "On", $composer5, 54);
                        } else {
                            strT = stateText2;
                        }
                        $composer5.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(strT, (Modifier) null, ok, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    case 2:
                    case 3:
                        $composer5.startReplaceGroup(-604979793);
                        ComposerKt.sourceInformation($composer5, "212@9194L797");
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getEnd();
                        ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv8 = Modifier.INSTANCE;
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv4, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv8 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer5.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer5, modifier$iv8);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer5.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer5.startReusableNode();
                        if ($composer5.getInserting()) {
                            $composer5.createNode(constructor4);
                        } else {
                            $composer5.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                        } else {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i113 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        int i114 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, 1836381865, "C213@9260L55:MibotControls.kt#42qne1");
                        $composer5.startReplaceGroup(1583258445);
                        ComposerKt.sourceInformation($composer5, "213@9284L15");
                        if (stateText2 == null) {
                            strT2 = LangKt.t("未开启", "Off", $composer5, 54);
                        } else {
                            strT2 = stateText2;
                        }
                        $composer5.endReplaceGroup();
                        MibotUiKt.StatusChip(strT2, ChipKind.WARN, $composer5, 48);
                        $composer5.startReplaceGroup(1583261134);
                        ComposerKt.sourceInformation($composer5, "215@9407L27,220@9666L8,216@9459L492");
                        if (actionLabel2 != null) {
                            $composer7 = $composer5;
                        } else {
                            $composer7 = $composer5;
                        }
                        $composer7.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                        break;
                    case 4:
                        $composer5.startReplaceGroup(-604953676);
                        ComposerKt.sourceInformation($composer5, "227@10033L66");
                        $composer5.startReplaceGroup(-604953354);
                        ComposerKt.sourceInformation($composer5, "227@10057L23");
                        if (stateText2 == null) {
                            strT3 = LangKt.t("不可用", "Unavailable", $composer5, 54);
                        } else {
                            strT3 = stateText2;
                        }
                        $composer5.endReplaceGroup();
                        MibotUiKt.StatusChip(strT3, ChipKind.NEUTRAL, $composer5, 48);
                        $composer5.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                        break;
                    default:
                        $composer5.startReplaceGroup(-604992629);
                        $composer5.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer9);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer8 = $composer2;
                $composer8.startReplaceGroup(1119883965);
                ComposerKt.sourceInformation($composer8, "230@10149L89");
                if (showDivider2) {
                    arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                    if (icon != null) {
                        float arg0$iv5 = Dp.m7946constructorimpl(2 * arg0$iv);
                        float other$iv4 = Dp.m7946constructorimpl(30);
                        arg0$iv2 = Dp.m7946constructorimpl(arg0$iv5 + other$iv4);
                    } else {
                        float other$iv5 = Dp.m7946constructorimpl(2);
                        arg0$iv2 = Dp.m7946constructorimpl(arg0$iv + other$iv5);
                    }
                    m9767MibotDividerkHDZbjc(arg0$iv2, $composer8, 0, 0);
                }
                $composer8.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer8);
                ComposerKt.sourceInformationMarkerEnd($composer9);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer9, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i21 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer9, 354458094, "C189@7836L2287:MibotControls.kt#42qne1");
            Modifier modifierM875heightInVpY3zN4$default2 = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9789getRowMinD9Ej5fM(), 0.0f, 2, null);
            companion = Modifier.INSTANCE;
            if (function2 != null) {
                companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function2);
            } else {
                companionM300clickableoSLSa3U = companion;
            }
            Modifier modifierThen2 = modifierM875heightInVpY3zN4$default2.then(companionM300clickableoSLSa3U);
            float arg0$iv6 = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
            float other$iv6 = Dp.m7946constructorimpl(2);
            Modifier modifier$iv9 = PaddingKt.m836paddingVpY3zN4(modifierThen2, Dp.m7946constructorimpl(arg0$iv6 + other$iv6), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer9, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer9, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv9 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer9, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer9, 0));
            localMap$iv$iv = $composer9.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer9, modifier$iv9);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer9, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer9.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer9.startReusableNode();
            if ($composer9.getInserting()) {
                function4 = constructor;
                $composer9.createNode(function4);
            } else {
                function4 = constructor;
                $composer9.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer9);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                horizontalAlignment$iv = horizontalAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i115 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer9, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i116 = ((384 >> 6) & 112) | 6;
                RowScope $this$PermissionRow_u24lambda_u2415_u24lambda_u2416 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer9, -1575444316, "C201@8361L353,205@8727L36:MibotControls.kt#42qne1");
                $composer9.startReplaceGroup(-605011878);
                ComposerKt.sourceInformation($composer9, "198@8248L33,199@8298L36");
                if (icon != null) {
                    $composer2 = $composer9;
                    i2 = 6;
                    MibotUiKt.m9840IconChip7njIho0(icon, Color.INSTANCE.m5239getUnspecified0d7_KjU(), 0.0f, false, 0.0f, $composer9, (($dirty >> 6) & 14) | 48, 28);
                    $composer3 = $composer9;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                } else {
                    $composer2 = $composer9;
                    i2 = 6;
                    $composer3 = $composer9;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv10 = RowScope.weight$default($this$PermissionRow_u24lambda_u2415_u24lambda_u2416, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, r7);
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv10 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | i2;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, r6);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                } else {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                int i117 = ($changed$iv$iv$iv10 >> 6) & 14;
                $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, r30);
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1835522669, "C202@8532L11,202@8407L147:MibotControls.kt#42qne1");
                $composer4 = $composer9;
                $composer5 = $composer3;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, ($dirty & 14) | 199680, 6, 130002);
                $composer$iv.startReplaceGroup(1583236146);
                ComposerKt.sourceInformation($composer$iv, "203@8602L98");
                str3 = subtitle;
                if (str3 != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    $composer6 = $composer$iv;
                    TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, grey, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, (($dirty >> 3) & 14) | 3072, 6, 130034);
                } else {
                    $composer6 = $composer$iv;
                }
                $composer6.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer5, 6);
                switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                    case 1:
                        $composer5.startReplaceGroup(-604991993);
                        ComposerKt.sourceInformation($composer5, "207@8828L309");
                        Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv11 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv11 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer5.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer5, modifier$iv11);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer5.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer5.startReusableNode();
                        if ($composer5.getInserting()) {
                            $composer5.createNode(constructor3);
                        } else {
                            $composer5.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            break;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                        int i119 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i1110 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, 1836011353, "C208@8902L41,209@8964L28,210@9013L106:MibotControls.kt#42qne1");
                        m9765CheckMarkvlEVYhg(true, Dp.m7946constructorimpl(18), false, ok, $composer5, 54, 4);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer5, 6);
                        $composer5.startReplaceGroup(1583250348);
                        ComposerKt.sourceInformation($composer5, "210@9031L14");
                        if (stateText2 == null) {
                            strT = LangKt.t("已开启", "On", $composer5, 54);
                        } else {
                            strT = stateText2;
                        }
                        $composer5.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(strT, (Modifier) null, ok, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endReplaceGroup();
                        Unit unit7 = Unit.INSTANCE;
                        break;
                    case 2:
                    case 3:
                        $composer5.startReplaceGroup(-604979793);
                        ComposerKt.sourceInformation($composer5, "212@9194L797");
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getEnd();
                        ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv12 = Modifier.INSTANCE;
                        Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv5, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv12 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                        CompositionLocalMap localMap$iv$iv12 = $composer5.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer5, modifier$iv12);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer5.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer5.startReusableNode();
                        if ($composer5.getInserting()) {
                            $composer5.createNode(constructor4);
                        } else {
                            $composer5.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                        } else {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111 = ($changed$iv$iv$iv12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        int i1112 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, 1836381865, "C213@9260L55:MibotControls.kt#42qne1");
                        $composer5.startReplaceGroup(1583258445);
                        ComposerKt.sourceInformation($composer5, "213@9284L15");
                        if (stateText2 == null) {
                            strT2 = LangKt.t("未开启", "Off", $composer5, 54);
                        } else {
                            strT2 = stateText2;
                        }
                        $composer5.endReplaceGroup();
                        MibotUiKt.StatusChip(strT2, ChipKind.WARN, $composer5, 48);
                        $composer5.startReplaceGroup(1583261134);
                        ComposerKt.sourceInformation($composer5, "215@9407L27,220@9666L8,216@9459L492");
                        if (actionLabel2 != null) {
                            $composer7 = $composer5;
                        } else {
                            $composer7 = $composer5;
                        }
                        $composer7.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                        break;
                    case 4:
                        $composer5.startReplaceGroup(-604953676);
                        ComposerKt.sourceInformation($composer5, "227@10033L66");
                        $composer5.startReplaceGroup(-604953354);
                        ComposerKt.sourceInformation($composer5, "227@10057L23");
                        if (stateText2 == null) {
                            strT3 = LangKt.t("不可用", "Unavailable", $composer5, 54);
                        } else {
                            strT3 = stateText2;
                        }
                        $composer5.endReplaceGroup();
                        MibotUiKt.StatusChip(strT3, ChipKind.NEUTRAL, $composer5, 48);
                        $composer5.endReplaceGroup();
                        Unit unit9 = Unit.INSTANCE;
                        break;
                    default:
                        $composer5.startReplaceGroup(-604992629);
                        $composer5.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer9);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer8 = $composer2;
                $composer8.startReplaceGroup(1119883965);
                ComposerKt.sourceInformation($composer8, "230@10149L89");
                if (showDivider2) {
                    arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                    if (icon != null) {
                        float arg0$iv7 = Dp.m7946constructorimpl(2 * arg0$iv);
                        float other$iv7 = Dp.m7946constructorimpl(30);
                        arg0$iv2 = Dp.m7946constructorimpl(arg0$iv7 + other$iv7);
                    } else {
                        float other$iv8 = Dp.m7946constructorimpl(2);
                        arg0$iv2 = Dp.m7946constructorimpl(arg0$iv + other$iv8);
                    }
                    m9767MibotDividerkHDZbjc(arg0$iv2, $composer8, 0, 0);
                }
                $composer8.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer8);
                ComposerKt.sourceInformationMarkerEnd($composer9);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                horizontalAlignment$iv = horizontalAlignment$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
            int i1113 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer9, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i1114 = ((384 >> 6) & 112) | 6;
            RowScope $this$PermissionRow_u24lambda_u2415_u24lambda_u2417 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer9, -1575444316, "C201@8361L353,205@8727L36:MibotControls.kt#42qne1");
            $composer9.startReplaceGroup(-605011878);
            ComposerKt.sourceInformation($composer9, "198@8248L33,199@8298L36");
            if (icon != null) {
                $composer2 = $composer9;
                i2 = 6;
                MibotUiKt.m9840IconChip7njIho0(icon, Color.INSTANCE.m5239getUnspecified0d7_KjU(), 0.0f, false, 0.0f, $composer9, (($dirty >> 6) & 14) | 48, 28);
                $composer3 = $composer9;
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
            } else {
                $composer2 = $composer9;
                i2 = 6;
                $composer3 = $composer9;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv13 = RowScope.weight$default($this$PermissionRow_u24lambda_u2415_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, r7);
            Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv13 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | i2;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, r6);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            } else {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
            int i1115 = ($changed$iv$iv$iv13 >> 6) & 14;
            $composer$iv = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, r30);
            ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
            int i1116 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1835522669, "C202@8532L11,202@8407L147:MibotControls.kt#42qne1");
            $composer4 = $composer9;
            $composer5 = $composer3;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, ($dirty & 14) | 199680, 6, 130002);
            $composer$iv.startReplaceGroup(1583236146);
            ComposerKt.sourceInformation($composer$iv, "203@8602L98");
            str3 = subtitle;
            if (str3 != null) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                $composer6 = $composer$iv;
                TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, grey, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, (($dirty >> 3) & 14) | 3072, 6, 130034);
            } else {
                $composer6 = $composer$iv;
            }
            $composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer6);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer5, 6);
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                    $composer5.startReplaceGroup(-604991993);
                    ComposerKt.sourceInformation($composer5, "207@8828L309");
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv14 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv14 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer5, modifier$iv14);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer5.startReusableNode();
                    if ($composer5.getInserting()) {
                        $composer5.createNode(constructor3);
                    } else {
                        $composer5.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        break;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1117 = ($changed$iv$iv$iv14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    int i1118 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, 1836011353, "C208@8902L41,209@8964L28,210@9013L106:MibotControls.kt#42qne1");
                    m9765CheckMarkvlEVYhg(true, Dp.m7946constructorimpl(18), false, ok, $composer5, 54, 4);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer5, 6);
                    $composer5.startReplaceGroup(1583250348);
                    ComposerKt.sourceInformation($composer5, "210@9031L14");
                    if (stateText2 == null) {
                        strT = LangKt.t("已开启", "On", $composer5, 54);
                    } else {
                        strT = stateText2;
                    }
                    $composer5.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(strT, (Modifier) null, ok, MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                    break;
                case 2:
                case 3:
                    $composer5.startReplaceGroup(-604979793);
                    ComposerKt.sourceInformation($composer5, "212@9194L797");
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv15 = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv6, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv15 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                    CompositionLocalMap localMap$iv$iv15 = $composer5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer5, modifier$iv15);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer5.startReusableNode();
                    if ($composer5.getInserting()) {
                        $composer5.createNode(constructor4);
                    } else {
                        $composer5.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer5);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                    } else {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1119 = ($changed$iv$iv$iv15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                    int i11110 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, 1836381865, "C213@9260L55:MibotControls.kt#42qne1");
                    $composer5.startReplaceGroup(1583258445);
                    ComposerKt.sourceInformation($composer5, "213@9284L15");
                    if (stateText2 == null) {
                        strT2 = LangKt.t("未开启", "Off", $composer5, 54);
                    } else {
                        strT2 = stateText2;
                    }
                    $composer5.endReplaceGroup();
                    MibotUiKt.StatusChip(strT2, ChipKind.WARN, $composer5, 48);
                    $composer5.startReplaceGroup(1583261134);
                    ComposerKt.sourceInformation($composer5, "215@9407L27,220@9666L8,216@9459L492");
                    if (actionLabel2 != null) {
                        $composer7 = $composer5;
                    } else {
                        $composer7 = $composer5;
                    }
                    $composer7.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                    break;
                case 4:
                    $composer5.startReplaceGroup(-604953676);
                    ComposerKt.sourceInformation($composer5, "227@10033L66");
                    $composer5.startReplaceGroup(-604953354);
                    ComposerKt.sourceInformation($composer5, "227@10057L23");
                    if (stateText2 == null) {
                        strT3 = LangKt.t("不可用", "Unavailable", $composer5, 54);
                    } else {
                        strT3 = stateText2;
                    }
                    $composer5.endReplaceGroup();
                    MibotUiKt.StatusChip(strT3, ChipKind.NEUTRAL, $composer5, 48);
                    $composer5.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                    break;
                default:
                    $composer5.startReplaceGroup(-604992629);
                    $composer5.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer9);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer8 = $composer2;
            $composer8.startReplaceGroup(1119883965);
            ComposerKt.sourceInformation($composer8, "230@10149L89");
            if (showDivider2) {
                arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                if (icon != null) {
                    float arg0$iv8 = Dp.m7946constructorimpl(2 * arg0$iv);
                    float other$iv9 = Dp.m7946constructorimpl(30);
                    arg0$iv2 = Dp.m7946constructorimpl(arg0$iv8 + other$iv9);
                } else {
                    float other$iv10 = Dp.m7946constructorimpl(2);
                    arg0$iv2 = Dp.m7946constructorimpl(arg0$iv + other$iv10);
                }
                m9767MibotDividerkHDZbjc(arg0$iv2, $composer8, 0, 0);
            }
            $composer8.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer8);
            ComposerKt.sourceInformationMarkerEnd($composer9);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str4 = stateText2;
            final String str5 = actionLabel2;
            final Function0<Unit> function5 = function2;
            final boolean z2 = showDivider2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.PermissionRow$lambda$16(title, subtitle, icon, state, str4, str5, function5, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void PermissionSummary(final int granted, final int total, Composer $composer, final int $changed) {
        long jM9823warnColorWaAFU9c;
        Composer $composer2 = $composer.startRestartGroup(-1253387739);
        ComposerKt.sourceInformation($composer2, "C(PermissionSummary)238@10400L617:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(granted) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(total) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1253387739, $dirty, -1, "com.openminis.app.mibot.design.PermissionSummary (MibotControls.kt:236)");
            }
            boolean all = granted >= total;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            float arg0$iv = MibotSpace.INSTANCE.m9791getScreenD9Ej5fM();
            float other$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default, Dp.m7946constructorimpl(arg0$iv + other$iv), Dp.m7946constructorimpl(2));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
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
                $composer2.createNode(constructor);
            } else {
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1163581065, "C242@10651L9,242@10582L79,243@10670L28,245@10725L46,244@10707L304:MibotControls.kt#42qne1");
            m9765CheckMarkvlEVYhg(all, Dp.m7946constructorimpl(16), true, MibotTokens.INSTANCE.m9819okColorWaAFU9c($composer2, 6), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            String strT = LangKt.t("已开启 " + granted + "/" + total, granted + "/" + total + " on", $composer2, 0);
            $composer2.startReplaceGroup(1209396891);
            ComposerKt.sourceInformation($composer2, "245@10791L43");
            String strT2 = all ? "" : LangKt.t(" · 点「去开启」逐项补齐", " · tap Turn on to fix", $composer2, 54);
            $composer2.endReplaceGroup();
            String str = strT + strT2;
            long jM9831getSecondaryXSAIIZE = MibotType.INSTANCE.m9831getSecondaryXSAIIZE();
            FontWeight semi = MibotType.INSTANCE.getSemi();
            if (all) {
                $composer2.startReplaceGroup(1209402856);
                ComposerKt.sourceInformation($composer2, "248@10962L9");
                jM9823warnColorWaAFU9c = MibotTokens.INSTANCE.m9819okColorWaAFU9c($composer2, 6);
            } else {
                $composer2.startReplaceGroup(1209403722);
                ComposerKt.sourceInformation($composer2, "248@10989L11");
                jM9823warnColorWaAFU9c = MibotTokens.INSTANCE.m9823warnColorWaAFU9c($composer2, 6);
            }
            $composer2.endReplaceGroup();
            TextKt.m3225Text4IGK_g(str, (Modifier) null, jM9823warnColorWaAFU9c, jM9831getSecondaryXSAIIZE, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.PermissionSummary$lambda$18(granted, total, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:165:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:168:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:169:0x0412  */
    /* JADX WARN: Code duplicated, block: B:172:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:175:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:176:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:179:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:182:0x050a  */
    /* JADX WARN: Code duplicated, block: B:183:0x050d  */
    /* JADX WARN: Code duplicated, block: B:187:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:190:0x05de  */
    /* JADX WARN: Code duplicated, block: B:191:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:194:0x0611  */
    /* JADX WARN: Code duplicated, block: B:197:0x0624  */
    /* JADX WARN: Code duplicated, block: B:198:0x0627  */
    /* JADX WARN: Code duplicated, block: B:202:0x0685  */
    /* JADX WARN: Code duplicated, block: B:203:0x0687  */
    /* JADX WARN: Code duplicated, block: B:205:0x068a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x0749  */
    /* JADX WARN: Code duplicated, block: B:212:0x075b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0768  */
    /* JADX WARN: Code duplicated, block: B:216:0x0771  */
    /* JADX WARN: Code duplicated, block: B:219:0x084d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0889  */
    /* JADX WARN: Code duplicated, block: B:222:0x0897  */
    /* JADX WARN: Code duplicated, block: B:225:0x091c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0928  */
    /* JADX WARN: Code duplicated, block: B:229:0x092c  */
    /* JADX WARN: Code duplicated, block: B:232:0x095a  */
    /* JADX WARN: Code duplicated, block: B:236:0x0970 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:240:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:241:0x09cf  */
    /* JADX WARN: Code duplicated, block: B:243:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0a48  */
    /* JADX INFO: renamed from: GlassField-llUQ5bY, reason: not valid java name */
    public static final void m9766GlassFieldllUQ5bY(final String value, final Function1<? super String, Unit> onValueChange, final String label, Modifier modifier, String placeholder, boolean secret, boolean singleLine, int minLines, int keyboardType, String autofill, Composer $composer, final int $changed, final int i) {
        String str;
        boolean z;
        String placeholder2;
        boolean secret2;
        boolean singleLine2;
        int minLines2;
        int keyboardType2;
        String autofill2;
        Function0<ComposeUiNode> function0;
        String str2;
        MeasurePolicy measurePolicy$iv;
        float fM7946constructorimpl;
        long jM9817hairlineWaAFU9c;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        MeasurePolicy measurePolicy$iv3;
        int compositeKeyHash$iv$iv2;
        CompositionLocalMap localMap$iv$iv3;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        CompositionLocalMap localMap$iv$iv4;
        String str3;
        boolean z2;
        VisualTransformation none;
        int iM7621getPasswordPjHm6EE;
        String str4;
        Composer $composer2;
        String str5;
        Modifier modifier2;
        Object it$iv;
        final MutableState reveal$delegate;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        LineGlyph eye;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(label, "label");
        Composer $composer3 = $composer.startRestartGroup(1126956570);
        ComposerKt.sourceInformation($composer3, "C(GlassField)P(9,5,2,4,6,7,8,3,1:c#ui.text.input.KeyboardType)267@11461L39,268@11532L25,269@11576L34,271@11652L2149:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onValueChange) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(label) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(modifier) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            str = placeholder;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            str = placeholder;
            $dirty |= $composer3.changed(str) ? 16384 : 8192;
        } else {
            str = placeholder;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z = secret;
        } else if ((196608 & $changed) == 0) {
            z = secret;
            $dirty |= $composer3.changed(z) ? 131072 : 65536;
        } else {
            z = secret;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changed(singleLine) ? 1048576 : 524288;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(minLines) ? 8388608 : 4194304;
        }
        int i7 = i & 256;
        if (i7 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changed(keyboardType) ? 67108864 : 33554432;
        }
        int i8 = i & 512;
        if (i8 != 0) {
            $dirty |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty |= $composer3.changed(autofill) ? 536870912 : 268435456;
        }
        if (($dirty & 306783379) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier2 = modifier;
            singleLine2 = singleLine;
            minLines2 = minLines;
            keyboardType2 = keyboardType;
            autofill2 = autofill;
            $composer2 = $composer3;
            placeholder2 = str;
            secret2 = z;
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier;
            placeholder2 = i3 != 0 ? null : str;
            secret2 = i4 != 0 ? false : z;
            singleLine2 = i5 != 0 ? true : singleLine;
            minLines2 = i6 != 0 ? 1 : minLines;
            keyboardType2 = i7 != 0 ? KeyboardType.INSTANCE.m7623getTextPjHm6EE() : keyboardType;
            autofill2 = i8 != 0 ? null : autofill;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1126956570, $dirty, -1, "com.openminis.app.mibot.design.GlassField (MibotControls.kt:266)");
            }
            $composer3.startReplaceGroup(-274147396);
            ComposerKt.sourceInformation($composer3, "CC(remember):MibotControls.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            MutableInteractionSource interaction = (MutableInteractionSource) it$iv2;
            $composer3.endReplaceGroup();
            State<Boolean> stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(interaction, $composer3, 6);
            $composer3.startReplaceGroup(-274143721);
            ComposerKt.sourceInformation($composer3, "CC(remember):MibotControls.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            MutableState reveal$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            RoundedCornerShape shape = MibotRadius.INSTANCE.getRowShape();
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor4;
                $composer3.createNode(function0);
            } else {
                function0 = constructor4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                str2 = "CC(remember):MibotControls.kt#9igjgp";
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                str2 = "CC(remember):MibotControls.kt#9igjgp";
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 155481530, "C272@11789L11,272@11694L182,277@12012L7,273@11885L1910:MibotControls.kt#42qne1");
                TextKt.m3225Text4IGK_g(label, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 0.0f, Dp.m7946constructorimpl(4), 6, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 6) & 14) | 199728, 0, 131024);
                Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), shape), MibotTokens.INSTANCE.m9798fieldWaAFU9c($composer3, 6), null, 2, null);
                if (GlassField_llUQ5bY$lambda$20(stateCollectIsFocusedAsState)) {
                    fM7946constructorimpl = Dp.m7946constructorimpl((float) 1.4d);
                } else {
                    fM7946constructorimpl = Dp.m7946constructorimpl(1);
                }
                if (GlassField_llUQ5bY$lambda$20(stateCollectIsFocusedAsState)) {
                    $composer3.startReplaceGroup(-133520868);
                    ComposerKt.sourceInformation($composer3, "278@12101L8");
                    jM9817hairlineWaAFU9c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6);
                } else {
                    $composer3.startReplaceGroup(-133520034);
                    ComposerKt.sourceInformation($composer3, "278@12127L10");
                    jM9817hairlineWaAFU9c = MibotTokens.INSTANCE.m9817hairlineWaAFU9c($composer3, 6);
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, jM9817hairlineWaAFU9c, shape), MibotSpace.INSTANCE.m9788getMD9Ej5fM(), Dp.m7946constructorimpl(10));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i12 = ((384 >> 6) & 112) | 6;
                    RowScope $this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u2428 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 631842564, "C282@12301L1136:MibotControls.kt#42qne1");
                    Modifier modifier$iv3 = RowScope.weight$default($this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u2428, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor2);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        localMap$iv$iv4 = localMap$iv$iv3;
                        str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    } else {
                        localMap$iv$iv4 = localMap$iv$iv3;
                        str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i13 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i14 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
                        $composer3.startReplaceGroup(151986921);
                        ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
                        if (value.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && placeholder2 != null) {
                            long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                            TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), jM9824getBodyXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
                        }
                        $composer3.endReplaceGroup();
                        TextStyle textStyle = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
                        SolidColor solidColor = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
                        if (secret2 || GlassField_llUQ5bY$lambda$22(reveal$delegate2)) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = new PasswordVisualTransformation((char) 0, 1, null);
                        }
                        if (secret2) {
                            iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
                        } else {
                            iM7621getPasswordPjHm6EE = keyboardType2;
                        }
                        str4 = str3;
                        $composer2 = $composer3;
                        str5 = str2;
                        modifier2 = modifier3;
                        BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(990248962);
                        ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
                        if (secret2) {
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                            $composer3.startReplaceGroup(990252359);
                            ComposerKt.sourceInformation($composer3, str5);
                            it$iv = $composer3.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                reveal$delegate = reveal$delegate2;
                                Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv3);
                                it$iv = value$iv3;
                            } else {
                                reveal$delegate = reveal$delegate2;
                            }
                            $composer3.endReplaceGroup();
                            Modifier modifier$iv4 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                            int $changed$iv$iv4 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                $composer3.createNode(constructor3);
                            } else {
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                            int i15 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            int i16 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                            if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                                eye = LineIcons.INSTANCE.getEyeOff();
                            } else {
                                eye = LineIcons.INSTANCE.getEye();
                            }
                            MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i17 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i18 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
                    $composer3.startReplaceGroup(151986921);
                    ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
                    if (value.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        long jM9824getBodyXSAIIZE2 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                        long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), jM9824getBodyXSAIIZE2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
                    }
                    $composer3.endReplaceGroup();
                    TextStyle textStyle2 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
                    SolidColor solidColor2 = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
                    if (secret2) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = VisualTransformation.INSTANCE.getNone();
                    }
                    if (secret2) {
                        iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
                    } else {
                        iM7621getPasswordPjHm6EE = keyboardType2;
                    }
                    str4 = str3;
                    $composer2 = $composer3;
                    str5 = str2;
                    modifier2 = modifier3;
                    BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle2, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor2, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(990248962);
                    ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
                    if (secret2) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                        Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                        $composer3.startReplaceGroup(990252359);
                        ComposerKt.sourceInformation($composer3, str5);
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            reveal$delegate = reveal$delegate2;
                            Object value$iv4 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                            it$iv = value$iv4;
                        } else {
                            reveal$delegate = reveal$delegate2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv5 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor3);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i19 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        int i110 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                        if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                            eye = LineIcons.INSTANCE.getEyeOff();
                        } else {
                            eye = LineIcons.INSTANCE.getEye();
                        }
                        MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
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
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i111 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i112 = ((384 >> 6) & 112) | 6;
                RowScope $this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u2429 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 631842564, "C282@12301L1136:MibotControls.kt#42qne1");
                Modifier modifier$iv6 = RowScope.weight$default($this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    localMap$iv$iv4 = localMap$iv$iv3;
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i113 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
                    $composer3.startReplaceGroup(151986921);
                    ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
                    if (value.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        long jM9824getBodyXSAIIZE3 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                        long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant3) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant3) : 0.0f), jM9824getBodyXSAIIZE3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
                    }
                    $composer3.endReplaceGroup();
                    TextStyle textStyle3 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
                    SolidColor solidColor3 = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
                    if (secret2) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = VisualTransformation.INSTANCE.getNone();
                    }
                    if (secret2) {
                        iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
                    } else {
                        iM7621getPasswordPjHm6EE = keyboardType2;
                    }
                    str4 = str3;
                    $composer2 = $composer3;
                    str5 = str2;
                    modifier2 = modifier3;
                    BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle3, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(990248962);
                    ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
                    if (secret2) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                        Modifier modifierClip3 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                        $composer3.startReplaceGroup(990252359);
                        ComposerKt.sourceInformation($composer3, str5);
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            reveal$delegate = reveal$delegate2;
                            Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                            it$iv = value$iv5;
                        } else {
                            reveal$delegate = reveal$delegate2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv7 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip3, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int $changed$iv$iv7 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor3);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i115 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                        int i116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                        if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                            eye = LineIcons.INSTANCE.getEyeOff();
                        } else {
                            eye = LineIcons.INSTANCE.getEye();
                        }
                        MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    localMap$iv$iv4 = localMap$iv$iv3;
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i117 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                int i118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
                $composer3.startReplaceGroup(151986921);
                ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
                if (value.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    long jM9824getBodyXSAIIZE4 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                    long onSurfaceVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant4) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant4) : 0.0f), jM9824getBodyXSAIIZE4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
                }
                $composer3.endReplaceGroup();
                TextStyle textStyle4 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
                SolidColor solidColor4 = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
                if (secret2) {
                    none = VisualTransformation.INSTANCE.getNone();
                } else {
                    none = VisualTransformation.INSTANCE.getNone();
                }
                if (secret2) {
                    iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
                } else {
                    iM7621getPasswordPjHm6EE = keyboardType2;
                }
                str4 = str3;
                $composer2 = $composer3;
                str5 = str2;
                modifier2 = modifier3;
                BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle4, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor4, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(990248962);
                ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
                if (secret2) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    Modifier modifierClip4 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                    $composer3.startReplaceGroup(990252359);
                    ComposerKt.sourceInformation($composer3, str5);
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        reveal$delegate = reveal$delegate2;
                        Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv6);
                        it$iv = value$iv6;
                    } else {
                        reveal$delegate = reveal$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv8 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip4, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv6 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int $changed$iv$iv8 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i119 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i1110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                    if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                        eye = LineIcons.INSTANCE.getEyeOff();
                    } else {
                        eye = LineIcons.INSTANCE.getEye();
                    }
                    MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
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
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i120 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 155481530, "C272@11789L11,272@11694L182,277@12012L7,273@11885L1910:MibotControls.kt#42qne1");
            TextKt.m3225Text4IGK_g(label, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 0.0f, Dp.m7946constructorimpl(4), 6, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 6) & 14) | 199728, 0, 131024);
            Modifier modifierM260backgroundbw27NRU$default2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), shape), MibotTokens.INSTANCE.m9798fieldWaAFU9c($composer3, 6), null, 2, null);
            if (GlassField_llUQ5bY$lambda$20(stateCollectIsFocusedAsState)) {
                fM7946constructorimpl = Dp.m7946constructorimpl((float) 1.4d);
            } else {
                fM7946constructorimpl = Dp.m7946constructorimpl(1);
            }
            if (GlassField_llUQ5bY$lambda$20(stateCollectIsFocusedAsState)) {
                $composer3.startReplaceGroup(-133520868);
                ComposerKt.sourceInformation($composer3, "278@12101L8");
                jM9817hairlineWaAFU9c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6);
            } else {
                $composer3.startReplaceGroup(-133520034);
                ComposerKt.sourceInformation($composer3, "278@12127L10");
                jM9817hairlineWaAFU9c = MibotTokens.INSTANCE.m9817hairlineWaAFU9c($composer3, 6);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv9 = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default2, fM7946constructorimpl, jM9817hairlineWaAFU9c, shape), MibotSpace.INSTANCE.m9788getMD9Ej5fM(), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv9 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1112 = ((384 >> 6) & 112) | 6;
                RowScope $this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u24210 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 631842564, "C282@12301L1136:MibotControls.kt#42qne1");
                Modifier modifier$iv10 = RowScope.weight$default($this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u24210, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv7 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv10 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    localMap$iv$iv4 = localMap$iv$iv3;
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1113 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    int i1114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
                    $composer3.startReplaceGroup(151986921);
                    ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
                    if (value.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        long jM9824getBodyXSAIIZE5 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                        long onSurfaceVariant5 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant5) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant5) : 0.0f), jM9824getBodyXSAIIZE5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
                    }
                    $composer3.endReplaceGroup();
                    TextStyle textStyle5 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
                    SolidColor solidColor5 = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
                    if (secret2) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = VisualTransformation.INSTANCE.getNone();
                    }
                    if (secret2) {
                        iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
                    } else {
                        iM7621getPasswordPjHm6EE = keyboardType2;
                    }
                    str4 = str3;
                    $composer2 = $composer3;
                    str5 = str2;
                    modifier2 = modifier3;
                    BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle5, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor5, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(990248962);
                    ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
                    if (secret2) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                        Modifier modifierClip5 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                        $composer3.startReplaceGroup(990252359);
                        ComposerKt.sourceInformation($composer3, str5);
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            reveal$delegate = reveal$delegate2;
                            Object value$iv7 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv7);
                            it$iv = value$iv7;
                        } else {
                            reveal$delegate = reveal$delegate2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv11 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip5, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv8 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                        int $changed$iv$iv11 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor3);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1115 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                        int i1116 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                        if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                            eye = LineIcons.INSTANCE.getEyeOff();
                        } else {
                            eye = LineIcons.INSTANCE.getEye();
                        }
                        MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    localMap$iv$iv4 = localMap$iv$iv3;
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                int i1117 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                int i1118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
                $composer3.startReplaceGroup(151986921);
                ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
                if (value.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    long jM9824getBodyXSAIIZE6 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                    long onSurfaceVariant6 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant6) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant6) : 0.0f), jM9824getBodyXSAIIZE6, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
                }
                $composer3.endReplaceGroup();
                TextStyle textStyle6 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
                SolidColor solidColor6 = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
                if (secret2) {
                    none = VisualTransformation.INSTANCE.getNone();
                } else {
                    none = VisualTransformation.INSTANCE.getNone();
                }
                if (secret2) {
                    iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
                } else {
                    iM7621getPasswordPjHm6EE = keyboardType2;
                }
                str4 = str3;
                $composer2 = $composer3;
                str5 = str2;
                modifier2 = modifier3;
                BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle6, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor6, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(990248962);
                ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
                if (secret2) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    Modifier modifierClip6 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                    $composer3.startReplaceGroup(990252359);
                    ComposerKt.sourceInformation($composer3, str5);
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        reveal$delegate = reveal$delegate2;
                        Object value$iv8 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv8);
                        it$iv = value$iv8;
                    } else {
                        reveal$delegate = reveal$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv12 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip6, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv9 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv12 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1119 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                    int i11110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                    if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                        eye = LineIcons.INSTANCE.getEyeOff();
                    } else {
                        eye = LineIcons.INSTANCE.getEye();
                    }
                    MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
            int i11111 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i11112 = ((384 >> 6) & 112) | 6;
            RowScope $this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u24211 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 631842564, "C282@12301L1136:MibotControls.kt#42qne1");
            Modifier modifier$iv13 = RowScope.weight$default($this$GlassField_llUQ5bY_u24lambda_u2429_u24lambda_u24211, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv10 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
            int $changed$iv$iv13 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv4 = localMap$iv$iv3;
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                int i11113 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                int i11114 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
                $composer3.startReplaceGroup(151986921);
                ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
                if (value.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    long jM9824getBodyXSAIIZE7 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                    long onSurfaceVariant7 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant7) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant7) : 0.0f), jM9824getBodyXSAIIZE7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
                }
                $composer3.endReplaceGroup();
                TextStyle textStyle7 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
                SolidColor solidColor7 = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
                if (secret2) {
                    none = VisualTransformation.INSTANCE.getNone();
                } else {
                    none = VisualTransformation.INSTANCE.getNone();
                }
                if (secret2) {
                    iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
                } else {
                    iM7621getPasswordPjHm6EE = keyboardType2;
                }
                str4 = str3;
                $composer2 = $composer3;
                str5 = str2;
                modifier2 = modifier3;
                BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle7, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor7, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(990248962);
                ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
                if (secret2) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    Modifier modifierClip7 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                    $composer3.startReplaceGroup(990252359);
                    ComposerKt.sourceInformation($composer3, str5);
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        reveal$delegate = reveal$delegate2;
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv9);
                        it$iv = value$iv9;
                    } else {
                        reveal$delegate = reveal$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv14 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip7, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv11 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                    int $changed$iv$iv14 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash14);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11115 = ($changed$iv$iv$iv14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                    int i11116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                    if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                        eye = LineIcons.INSTANCE.getEyeOff();
                    } else {
                        eye = LineIcons.INSTANCE.getEye();
                    }
                    MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv4 = localMap$iv$iv3;
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash13);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
            int i11117 = ($changed$iv$iv$iv13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
            int i11118 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 416653050, "C292@12913L11,293@13054L8,286@12608L815:MibotControls.kt#42qne1");
            $composer3.startReplaceGroup(151986921);
            ComposerKt.sourceInformation($composer3, "284@12477L11,284@12410L163");
            if (value.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long jM9824getBodyXSAIIZE8 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                long onSurfaceVariant8 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                TextKt.m3225Text4IGK_g(placeholder2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant8) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant8) : 0.0f), jM9824getBodyXSAIIZE8, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 12) & 14) | 3072, 3120, 120818);
            }
            $composer3.endReplaceGroup();
            TextStyle textStyle8 = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null);
            SolidColor solidColor8 = new SolidColor(MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null);
            if (secret2) {
                none = VisualTransformation.INSTANCE.getNone();
            } else {
                none = VisualTransformation.INSTANCE.getNone();
            }
            if (secret2) {
                iM7621getPasswordPjHm6EE = KeyboardType.INSTANCE.m7621getPasswordPjHm6EE();
            } else {
                iM7621getPasswordPjHm6EE = keyboardType2;
            }
            str4 = str3;
            $composer2 = $composer3;
            str5 = str2;
            modifier2 = modifier3;
            BasicTextFieldKt.BasicTextField(value, onValueChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(autofillModifier(autofill2)), false, false, textStyle8, new KeyboardOptions(0, (Boolean) null, iM7621getPasswordPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, singleLine2, 0, minLines2, none, (Function1<? super TextLayoutResult, Unit>) null, interaction, (Brush) solidColor8, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer3, ($dirty & 14) | ($dirty & 112) | (($dirty << 6) & 234881024), (($dirty >> 21) & 14) | 3072, 37528);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(990248962);
            ComposerKt.sourceInformation($composer3, "300@13480L28,301@13566L20,301@13525L246");
            if (secret2) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                Modifier modifierClip8 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape());
                $composer3.startReplaceGroup(990252359);
                ComposerKt.sourceInformation($composer3, str5);
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    reveal$delegate = reveal$delegate2;
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MibotControlsKt.GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(reveal$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv10);
                    it$iv = value$iv10;
                } else {
                    reveal$delegate = reveal$delegate2;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv15 = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(modifierClip8, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(2));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv12 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
                int $changed$iv$iv15 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor3);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                int i11119 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                int i111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 417893360, "C302@13724L11,302@13624L129:MibotControls.kt#42qne1");
                if (GlassField_llUQ5bY$lambda$22(reveal$delegate)) {
                    eye = LineIcons.INSTANCE.getEyeOff();
                } else {
                    eye = LineIcons.INSTANCE.getEye();
                }
                MibotIconsKt.m9782Glyph1WOgKVk(eye, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            final Modifier modifier4 = modifier2;
            final String str6 = placeholder2;
            final boolean z3 = secret2;
            final boolean z4 = singleLine2;
            final int i21 = minLines2;
            final int i22 = keyboardType2;
            final String str7 = autofill2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.GlassField_llUQ5bY$lambda$30(value, onValueChange, label, modifier4, str6, z3, z4, i21, i22, str7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean GlassField_llUQ5bY$lambda$20(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final boolean GlassField_llUQ5bY$lambda$22(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void GlassField_llUQ5bY$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassField_llUQ5bY$lambda$29$lambda$28$lambda$26$lambda$25(MutableState $reveal$delegate) {
        GlassField_llUQ5bY$lambda$23($reveal$delegate, !GlassField_llUQ5bY$lambda$22($reveal$delegate));
        return Unit.INSTANCE;
    }

    private static final Modifier autofillModifier(String kind) {
        if (Intrinsics.areEqual(kind, HintConstants.AUTOFILL_HINT_USERNAME)) {
            return SemanticsModifierKt.semantics$default(Modifier.INSTANCE, false, new Function1() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MibotControlsKt.autofillModifier$lambda$31((SemanticsPropertyReceiver) obj);
                }
            }, 1, null);
        }
        return Intrinsics.areEqual(kind, HintConstants.AUTOFILL_HINT_PASSWORD) ? SemanticsModifierKt.semantics$default(Modifier.INSTANCE, false, new Function1() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MibotControlsKt.autofillModifier$lambda$32((SemanticsPropertyReceiver) obj);
            }
        }, 1, null) : Modifier.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit autofillModifier$lambda$31(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentType(semantics, ContentType.INSTANCE.getUsername());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit autofillModifier$lambda$32(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentType(semantics, ContentType.INSTANCE.getPassword());
        return Unit.INSTANCE;
    }

    private static final Bitmap loadLogo(Context ctx, String path) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Object objM13175constructorimpl;
        synchronized (logoCache) {
            Map $this$getOrPut$iv = logoCache;
            Bitmap bitmap3 = $this$getOrPut$iv.get(path);
            if (bitmap3 == null) {
                Object obj = null;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    InputStream inputStreamOpen = ctx.getAssets().open(path);
                    try {
                        InputStream it = inputStreamOpen;
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(it);
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        objM13175constructorimpl = Result.m13175constructorimpl(bitmapDecodeStream);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    obj = objM13175constructorimpl;
                }
                bitmap = (Bitmap) obj;
                $this$getOrPut$iv.put(path, bitmap);
            } else {
                bitmap = bitmap3;
            }
            bitmap2 = bitmap;
        }
        return bitmap2;
    }

    /* JADX INFO: renamed from: BrandLogo--jt2gSs, reason: not valid java name */
    public static final void m9764BrandLogojt2gSs(final String logoAsset, final String name, String color, float size, Composer $composer, final int $changed, final int i) {
        String str;
        float size2;
        Object value$iv;
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        Object objM13175constructorimpl;
        Function0<ComposeUiNode> function1;
        String color2;
        Intrinsics.checkNotNullParameter(name, "name");
        Composer $composer3 = $composer.startRestartGroup(-2085002219);
        ComposerKt.sourceInformation($composer3, "C(BrandLogo)P(1,2!,3:c#ui.unit.Dp)327@14684L7,328@14706L79,330@14839L769:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(logoAsset) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(name) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            str = color;
        } else if (($changed & 384) == 0) {
            str = color;
            $dirty |= $composer3.changed(str) ? 256 : 128;
        } else {
            str = color;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            size2 = size;
        } else if (($changed & 3072) == 0) {
            size2 = size;
            $dirty |= $composer3.changed(size2) ? 2048 : 1024;
        } else {
            size2 = size;
        }
        if (($dirty & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty;
            color2 = str;
        } else {
            String color3 = i2 != 0 ? null : str;
            float size3 = i3 != 0 ? Dp.m7946constructorimpl(36) : size2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2085002219, $dirty, -1, "com.openminis.app.mibot.design.BrandLogo (MibotControls.kt:326)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            $composer3.startReplaceGroup(-1859775126);
            ComposerKt.sourceInformation($composer3, "CC(remember):MibotControls.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                if (logoAsset != null) {
                    Context applicationContext = ctx.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    value$iv = loadLogo(applicationContext, logoAsset);
                } else {
                    value$iv = null;
                }
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Bitmap bmp = (Bitmap) it$iv;
            $composer3.endReplaceGroup();
            float other$iv = Dp.m7946constructorimpl(size3 * 0.28f);
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(other$iv);
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, size3), shape), Color.INSTANCE.m5240getWhite0d7_KjU(), null, 2, null);
            float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.5d);
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifier$iv = BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.08f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), shape);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2086286884, "C:MibotControls.kt#42qne1");
            if (bmp != null) {
                $composer3.startReplaceGroup(-2086282669);
                ComposerKt.sourceInformation($composer3, "339@15108L93");
                ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(bmp);
                Modifier.Companion companion = Modifier.INSTANCE;
                float other$iv2 = Dp.m7946constructorimpl(size3 * 0.62f);
                ImageKt.m326Image5hnEew(imageBitmapAsImageBitmap, name, SizeKt.m887size3ABfNKs(companion, other$iv2), null, null, 0.0f, null, 0, $composer3, $dirty & 112, 248);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(-2086152345);
                ComposerKt.sourceInformation($composer2, "342@15360L232");
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(Color.m5193boximpl(ColorKt.Color(android.graphics.Color.parseColor(color3 == null ? "#7A869A" : color3))));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Color colorM5193boximpl = Color.m5193boximpl(ColorKt.Color(4286219930L));
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = colorM5193boximpl;
                }
                long c = ((Color) objM13175constructorimpl).m5213unboximpl();
                Modifier modifier$iv$iv = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, size3), c, null, 2, null);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor2;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i7 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 53945102, "C343@15454L124:MibotControls.kt#42qne1");
                String upperCase = StringsKt.take(StringsKt.trim((CharSequence) name).toString(), 1).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                TextKt.m3225Text4IGK_g(upperCase, (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(0.42f * size3), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 196992, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            color2 = color3;
            size2 = size3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = color2;
            final float f = size2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.BrandLogo__jt2gSs$lambda$42(logoAsset, name, str2, f, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void PlusButton(final Function0<Unit> onClick, final String contentDescription, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Composer $composer2 = $composer.startRestartGroup(1327340517);
        ComposerKt.sourceInformation($composer2, "C(PlusButton)P(1)352@15754L8,357@15908L7,359@16001L48,353@15767L401:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onClick) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1327340517, $dirty2, -1, "com.openminis.app.mibot.design.PlusButton (MibotControls.kt:351)");
            }
            long accent = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6);
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
            ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMibotDark);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(accent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(accent) : ((Boolean) objConsume).booleanValue() ? 0.24f : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(accent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(accent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(accent) : 0.0f), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, onClick);
            $composer2.startReplaceGroup(845951571);
            ComposerKt.sourceInformation($composer2, "CC(remember):MibotControls.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MibotControlsKt.PlusButton$lambda$44$lambda$43(contentDescription, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifierM300clickableoSLSa3U, false, (Function1) it$iv, 1, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1256775473, "C362@16112L50:MibotControls.kt#42qne1");
            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getPlus(), null, Dp.m7946constructorimpl(18), accent, false, null, $composer2, 384, 50);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.PlusButton$lambda$46(onClick, contentDescription, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlusButton$lambda$44$lambda$43(String $contentDescription, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, $contentDescription);
        return Unit.INSTANCE;
    }

    public static final PaddingValues MibotPadding(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1322821025);
        ComposerKt.sourceInformation($composer, "C(MibotPadding):MibotControls.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1322821025, $changed, -1, "com.openminis.app.mibot.design.MibotPadding (MibotControls.kt:367)");
        }
        float arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
        float other$iv = Dp.m7946constructorimpl(2);
        PaddingValues paddingValuesM829PaddingValuesYgX7TsA = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(arg0$iv + other$iv), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return paddingValuesM829PaddingValuesYgX7TsA;
    }

    public static final void Hstack(final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-828028605);
        ComposerKt.sourceInformation($composer2, "C(Hstack)370@16352L125:MibotControls.kt#42qne1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-828028605, $dirty, -1, "com.openminis.app.mibot.design.Hstack (MibotControls.kt:370)");
            }
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(MibotSpace.INSTANCE.m9790getSD9Ej5fM());
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1369839644, "C370@16466L9:MibotControls.kt#42qne1");
            content.invoke($composer2, Integer.valueOf($dirty & 14));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotControlsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotControlsKt.Hstack$lambda$48(content, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
