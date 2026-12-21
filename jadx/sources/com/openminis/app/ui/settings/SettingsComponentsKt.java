package com.openminis.app.ui.settings;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.mibot.design.LineGlyph;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotRadius;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SettingsComponents.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\u001aµ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010\f\u001a\u00020\n2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0007¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001aK\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\n2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0002\u0010\u001b\u001aM\u0010\u001c\u001a\u00020\u00012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0007¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u001f\u001a\u009c\u0001\u0010 \u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010'\u001a\u00020\n2\b\b\u0002\u0010(\u001a\u00020\n2\b\b\u0002\u0010)\u001a\u00020%2\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010+\u001a\u00020,2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0004\b.\u0010/\u001ai\u00100\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010(\u001a\u00020\nH\u0007¢\u0006\u0004\b1\u00102\u001ag\u00103\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u00105\u001a\u00020%2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010(\u001a\u00020\nH\u0007¢\u0006\u0004\b6\u00107\u001aL\u00108\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00109\u001a\u00020\n2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010(\u001a\u00020\nH\u0007¢\u0006\u0002\u0010<\u001a5\u0010=\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0007¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010>¨\u0006?"}, d2 = {"SettingsScaffold", "", ChatSearchUnits.TITLE, "", "onBack", "Lkotlin/Function0;", "actions", "Landroidx/compose/runtime/Composable;", NotificationCompat.CATEGORY_NAVIGATION, "centerTitle", "", "floatingActionButton", "scrollable", "bottomBar", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SettingsSwitch", UiStates.CHECKED, "onCheckedChange", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "colors", "Landroidx/compose/material3/SwitchColors;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SwitchColors;Landroidx/compose/runtime/Composer;II)V", "SettingsSection", "header", "footer", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SettingsRow", "subtitle", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconColor", "Landroidx/compose/ui/graphics/Color;", "onClick", "showChevron", "showDivider", "titleColor", "trailing", "minHeight", "Landroidx/compose/ui/unit/Dp;", "onLongClick", "SettingsRow-GQfvpZY", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;ZZJLkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "SettingsSwitchRow", "SettingsSwitchRow-1YH7lEI", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/vector/ImageVector;JZZLandroidx/compose/runtime/Composer;II)V", "SettingsValueRow", "value", "valueColor", "SettingsValueRow-bogVsAg", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JJLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "SettingsChoiceRow", UiStates.SELECTED, "onSelect", "leading", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/Composer;II)V", "SettingsCardBlock", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SettingsComponentsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsCardBlock$lambda$16(Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        SettingsCardBlock(modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsChoiceRow$lambda$15(String str, boolean z, Function0 function0, Function2 function2, boolean z2, int i, int i2, Composer composer, int i3) {
        SettingsChoiceRow(str, z, function0, function2, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsRow_GQfvpZY$lambda$8(String str, String str2, ImageVector imageVector, long j, Function0 function0, boolean z, boolean z2, long j2, Function2 function2, float f, Function0 function1, int i, int i2, int i3, Composer composer, int i4) {
        m12361SettingsRowGQfvpZY(str, str2, imageVector, j, function0, z, z2, j2, function2, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScaffold$lambda$0(String str, Function0 function0, Function2 function2, Function2 function3, boolean z, Function2 function4, boolean z2, Function2 function5, Function3 function6, int i, int i2, Composer composer, int i3) {
        SettingsScaffold(str, function0, function2, function3, z, function4, z2, function5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSection$lambda$3(String str, String str2, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        SettingsSection(str, str2, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSwitch$lambda$1(boolean z, Function1 function1, Modifier modifier, boolean z2, SwitchColors switchColors, int i, int i2, Composer composer, int i3) {
        SettingsSwitch(z, function1, modifier, z2, switchColors, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSwitchRow_1YH7lEI$lambda$11(String str, String str2, boolean z, Function1 function1, ImageVector imageVector, long j, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        m12362SettingsSwitchRow1YH7lEI(str, str2, z, function1, imageVector, j, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsValueRow_bogVsAg$lambda$12(String str, String str2, String str3, ImageVector imageVector, long j, long j2, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        m12363SettingsValueRowbogVsAg(str, str2, str3, imageVector, j, j2, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void SettingsScaffold(final String title, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, boolean centerTitle, Function2<? super Composer, ? super Integer, Unit> function4, boolean scrollable, Function2<? super Composer, ? super Integer, Unit> function5, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Function2<? super Composer, ? super Integer, Unit> function6;
        boolean z;
        Function0<Unit> function1;
        Function2<? super Composer, ? super Integer, Unit> function7;
        Function2<? super Composer, ? super Integer, Unit> function8;
        Function2<? super Composer, ? super Integer, Unit> function9;
        boolean centerTitle2;
        Function2<? super Composer, ? super Integer, Unit> function10;
        boolean scrollable2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1263508566);
        ComposerKt.sourceInformation($composer2, "C(SettingsScaffold)P(8,6!1,5,2,4,7)94@4464L7,138@6310L11,96@4503L1654,137@6246L23,136@6190L34,139@6340L717,95@4476L2581:SettingsComponents.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function6 = function3;
        } else if (($changed & 3072) == 0) {
            function6 = function3;
            $dirty |= $composer2.changedInstance(function6) ? 2048 : 1024;
        } else {
            function6 = function3;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            z = centerTitle;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            z = centerTitle;
            $dirty |= $composer2.changed(z) ? 16384 : 8192;
        } else {
            z = centerTitle;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(scrollable) ? 1048576 : 524288;
        }
        int i8 = i & 128;
        if (i8 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changedInstance(function5) ? 8388608 : 4194304;
        }
        if ((i & 256) != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 67108864 : 33554432;
        }
        int $dirty2 = $dirty;
        if ((38347923 & $dirty2) == 38347922 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function1 = function0;
            function8 = function2;
            function10 = function4;
            scrollable2 = scrollable;
            function7 = function5;
            function9 = function6;
            centerTitle2 = z;
        } else {
            Function0<Unit> function11 = i2 != 0 ? null : function0;
            Function2<? super Composer, ? super Integer, Unit> function12 = i3 != 0 ? null : function2;
            Function2<? super Composer, ? super Integer, Unit> function13 = i4 != 0 ? null : function6;
            boolean centerTitle3 = i5 != 0 ? false : z;
            final Function2<? super Composer, ? super Integer, Unit> function14 = i6 != 0 ? null : function4;
            final boolean scrollable3 = i7 != 0 ? true : scrollable;
            final Function2<? super Composer, ? super Integer, Unit> function15 = i8 != 0 ? null : function5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1263508566, $dirty2, -1, "com.openminis.app.ui.settings.SettingsScaffold (SettingsComponents.kt:93)");
            }
            ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMibotActive);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final boolean mibotUi = ((Boolean) objConsume).booleanValue();
            final Function2<? super Composer, ? super Integer, Unit> function16 = function13;
            final Function0<Unit> function17 = function11;
            final boolean z2 = centerTitle3;
            final Function2<? super Composer, ? super Integer, Unit> function18 = function12;
            Function0<Unit> function19 = function11;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(281701230, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsScaffold.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C:SettingsComponents.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(281701230, $changed2, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous> (SettingsComponents.kt:98)");
                        }
                        if (mibotUi && function16 == null) {
                            $composer3.startReplaceGroup(1958717172);
                            ComposerKt.sourceInformation($composer3, "99@4722L21,99@4695L48");
                            String str = title;
                            Function0<Unit> function20 = function17;
                            final Function2<Composer, Integer, Unit> function21 = function18;
                            MibotUiKt.MibotTopBar(str, function20, ComposableLambdaKt.rememberComposableLambda(1834186557, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsScaffold.1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope MibotTopBar, Composer $composer4, int $changed3) {
                                    Intrinsics.checkNotNullParameter(MibotTopBar, "$this$MibotTopBar");
                                    ComposerKt.sourceInformation($composer4, "C99@4733L8:SettingsComponents.kt#jsbuih");
                                    if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                        $composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1834186557, $changed3, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous>.<anonymous> (SettingsComponents.kt:99)");
                                    }
                                    Function2<Composer, Integer, Unit> function22 = function21;
                                    if (function22 != null) {
                                        function22.invoke($composer4, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer3, 54), $composer3, 384, 0);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(1958872699);
                            ComposerKt.sourceInformation($composer3, "101@4817L136,107@5011L295");
                            final String str2 = title;
                            Function2 titleSlot = ComposableLambdaKt.rememberComposableLambda(-288665456, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$SettingsScaffold$1$titleSlot$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed3) {
                                    ComposerKt.sourceInformation($composer4, "C102@4835L104:SettingsComponents.kt#jsbuih");
                                    if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-288665456, $changed3, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous>.<anonymous> (SettingsComponents.kt:102)");
                                        }
                                        TextKt.m3225Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54);
                            final Function2<Composer, Integer, Unit> function22 = function16;
                            final Function0<Unit> function23 = function17;
                            Function2 navigationSlot = ComposableLambdaKt.rememberComposableLambda(311464702, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$SettingsScaffold$1$navigationSlot$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed3) {
                                    ComposerKt.sourceInformation($composer4, "C:SettingsComponents.kt#jsbuih");
                                    if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(311464702, $changed3, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous>.<anonymous> (SettingsComponents.kt:108)");
                                        }
                                        if (function22 != null) {
                                            $composer4.startReplaceGroup(589673450);
                                            ComposerKt.sourceInformation($composer4, "109@5078L12");
                                            function22.invoke($composer4, 0);
                                            $composer4.endReplaceGroup();
                                        } else if (function23 != null) {
                                            $composer4.startReplaceGroup(589675215);
                                            ComposerKt.sourceInformation($composer4, "110@5129L145");
                                            IconButtonKt.IconButton(function23, null, false, null, null, ComposableSingletons$SettingsComponentsKt.INSTANCE.m12091getLambda1$app_githubDebug(), $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                            $composer4.endReplaceGroup();
                                        } else {
                                            $composer4.startReplaceGroup(1100219684);
                                            $composer4.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54);
                            if (z2) {
                                $composer3.startReplaceGroup(1959410673);
                                ComposerKt.sourceInformation($composer3, "119@5505L21,121@5660L11,120@5575L130,116@5370L354");
                                final Function2<Composer, Integer, Unit> function24 = function18;
                                OmegaTokensKt.m9420OmegaAppBarGHTll3U(titleSlot, null, navigationSlot, ComposableLambdaKt.rememberComposableLambda(1382435306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsScaffold.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                        invoke(rowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope OmegaAppBar, Composer $composer4, int $changed3) {
                                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                                        ComposerKt.sourceInformation($composer4, "C119@5516L8:SettingsComponents.kt#jsbuih");
                                        if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                            $composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1382435306, $changed3, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous>.<anonymous> (SettingsComponents.kt:119)");
                                        }
                                        Function2<Composer, Integer, Unit> function25 = function24;
                                        if (function25 != null) {
                                            function25.invoke($composer4, 0);
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer3, 54), 0.0f, null, TopAppBarDefaults.INSTANCE.m3388centerAlignedTopAppBarColorszjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground(), 0L, 0L, 0L, 0L, $composer3, TopAppBarDefaults.$stable << 15, 30), null, $composer3, 3462, 178);
                                $composer3.endReplaceGroup();
                            } else {
                                $composer3.startReplaceGroup(1959815006);
                                ComposerKt.sourceInformation($composer3, "128@5913L21,130@6055L11,129@5983L117,125@5778L341");
                                final Function2<Composer, Integer, Unit> function25 = function18;
                                OmegaTokensKt.m9420OmegaAppBarGHTll3U(titleSlot, null, navigationSlot, ComposableLambdaKt.rememberComposableLambda(1971486323, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsScaffold.1.3
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                        invoke(rowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope OmegaAppBar, Composer $composer4, int $changed3) {
                                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                                        ComposerKt.sourceInformation($composer4, "C128@5924L8:SettingsComponents.kt#jsbuih");
                                        if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                            $composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1971486323, $changed3, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous>.<anonymous> (SettingsComponents.kt:128)");
                                        }
                                        Function2<Composer, Integer, Unit> function26 = function25;
                                        if (function26 != null) {
                                            function26.invoke($composer4, 0);
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer3, 54), 0.0f, null, TopAppBarDefaults.INSTANCE.m3396topAppBarColorszjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground(), 0L, 0L, 0L, 0L, $composer3, TopAppBarDefaults.$stable << 15, 30), null, $composer3, 3462, 178);
                                $composer3.endReplaceGroup();
                            }
                            $composer3.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-276282833, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsScaffold.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C137@6259L8:SettingsComponents.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-276282833, $changed2, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous> (SettingsComponents.kt:137)");
                    }
                    Function2<Composer, Integer, Unit> function20 = function15;
                    if (function20 != null) {
                        function20.invoke($composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1392250959, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsScaffold.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C136@6214L8:SettingsComponents.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1392250959, $changed2, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous> (SettingsComponents.kt:136)");
                    }
                    Function2<Composer, Integer, Unit> function20 = function14;
                    if (function20 != null) {
                        function20.invoke($composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), 0, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getBackground(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-752469383, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsScaffold.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
                    invoke(paddingValues, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(PaddingValues padding, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function20;
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    ComposerKt.sourceInformation($composer3, "C150@6904L147:SettingsComponents.kt#jsbuih");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer3.changed(padding) ? 4 : 2;
                    }
                    if (($dirty3 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-752469383, $dirty3, -1, "com.openminis.app.ui.settings.SettingsScaffold.<anonymous> (SettingsComponents.kt:146)");
                        }
                        Modifier baseMod = WindowInsetsPadding_androidKt.imePadding(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding));
                        $composer3.startReplaceGroup(1310183625);
                        ComposerKt.sourceInformation($composer3, "151@6974L21");
                        Modifier modifier$iv = scrollable3 ? ScrollKt.verticalScroll$default(baseMod, ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null) : baseMod;
                        $composer3.endReplaceGroup();
                        Function3<ColumnScope, Composer, Integer, Unit> function21 = content;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        Modifier modifier$iv$iv = modifier$iv;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function20 = constructor;
                            $composer3.createNode(function20);
                        } else {
                            function20 = constructor;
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
                        int i9 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        function21.invoke(ColumnScopeInstance.INSTANCE, $composer3, Integer.valueOf(((0 >> 6) & 112) | 6));
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 805331376, 425);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function19;
            function7 = function15;
            function8 = function12;
            function9 = function13;
            centerTitle2 = centerTitle3;
            function10 = function14;
            scrollable2 = scrollable3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function20 = function1;
            final Function2<? super Composer, ? super Integer, Unit> function21 = function8;
            final Function2<? super Composer, ? super Integer, Unit> function22 = function9;
            final boolean z3 = centerTitle2;
            final Function2<? super Composer, ? super Integer, Unit> function23 = function10;
            final boolean z4 = scrollable2;
            final Function2<? super Composer, ? super Integer, Unit> function24 = function7;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsScaffold$lambda$0(title, function20, function21, function22, z3, function23, z4, function24, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SettingsSwitch(final boolean checked, final Function1<? super Boolean, Unit> function1, Modifier modifier, boolean enabled, SwitchColors colors, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        SwitchColors colors2;
        Modifier modifier3;
        boolean enabled2;
        final SwitchColors resolved;
        SwitchColors switchColorsColors;
        Composer $composer2 = $composer.startRestartGroup(1867747867);
        ComposerKt.sourceInformation($composer2, "C(SettingsSwitch)P(!1,4,3,2)203@9192L206,201@9090L308:SettingsComponents.kt#jsbuih");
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
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            colors2 = colors;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            colors2 = colors;
            $dirty |= $composer2.changed(colors2) ? 16384 : 8192;
        } else {
            colors2 = colors;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            enabled2 = z;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            enabled2 = i3 != 0 ? true : z;
            SwitchColors colors3 = i4 != 0 ? null : colors2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1867747867, $dirty2, -1, "com.openminis.app.ui.settings.SettingsSwitch (SettingsComponents.kt:198)");
            }
            $composer2.startReplaceGroup(649431768);
            ComposerKt.sourceInformation($composer2, "199@8989L7");
            if (colors3 == null) {
                ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(localMibotActive);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (((Boolean) objConsume).booleanValue()) {
                    $composer2.startReplaceGroup(649435025);
                    ComposerKt.sourceInformation($composer2, "200@9037L19");
                    switchColorsColors = MibotControlsKt.m9769mibotSwitchColors3JVO9M(0L, false, $composer2, 0, 3);
                } else {
                    $composer2.startReplaceGroup(649436294);
                    ComposerKt.sourceInformation($composer2, "200@9077L8");
                    switchColorsColors = SwitchDefaults.INSTANCE.colors($composer2, SwitchDefaults.$stable);
                }
                $composer2.endReplaceGroup();
                resolved = switchColorsColors;
            } else {
                resolved = colors3;
            }
            $composer2.endReplaceGroup();
            final Modifier modifier4 = modifier3;
            final boolean z2 = enabled2;
            CompositionLocalKt.CompositionLocalProvider(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize().provides(Dp.m7944boximpl(Dp.INSTANCE.m7966getUnspecifiedD9Ej5fM())), ComposableLambdaKt.rememberComposableLambda(1258169691, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt.SettingsSwitch.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C204@9202L190:SettingsComponents.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1258169691, $changed2, -1, "com.openminis.app.ui.settings.SettingsSwitch.<anonymous> (SettingsComponents.kt:204)");
                        }
                        SwitchKt.Switch(checked, function1, modifier4, null, z2, resolved, null, $composer3, 0, 72);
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
            colors2 = colors3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z3 = enabled2;
            final SwitchColors switchColors = colors2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsSwitch$lambda$1(checked, function1, modifier5, z3, switchColors, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x052b  */
    /* JADX WARN: Code duplicated, block: B:116:0x05bb  */
    public static final void SettingsSection(String header, String footer, Modifier modifier, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        String str;
        String footer2;
        Modifier modifier2;
        String header2;
        Function0<ComposeUiNode> function0;
        String str2;
        Modifier modifierM260backgroundbw27NRU$default;
        Function0<ComposeUiNode> function1;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(1740177155);
        ComposerKt.sourceInformation($composer2, "C(SettingsSection)P(2,1,3)234@10284L7,231@10145L3360:SettingsComponents.kt#jsbuih");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            str = header;
        } else if (($changed & 6) == 0) {
            str = header;
            $dirty |= $composer2.changed(str) ? 4 : 2;
        } else {
            str = header;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            footer2 = footer;
        } else if (($changed & 48) == 0) {
            footer2 = footer;
            $dirty |= $composer2.changed(footer2) ? 32 : 16;
        } else {
            footer2 = footer;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            header2 = str;
        } else {
            header2 = i2 != 0 ? null : str;
            if (i3 != 0) {
                footer2 = null;
            }
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1740177155, $dirty2, -1, "com.openminis.app.ui.settings.SettingsSection (SettingsComponents.kt:226)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
            ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMibotActive);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(modifierFillMaxWidth$default, 0.0f, ((Boolean) objConsume).booleanValue() ? Dp.m7946constructorimpl(16) : Dp.m7946constructorimpl(24), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1592971142, "C236@10386L7,269@12236L614:SettingsComponents.kt#jsbuih");
            ProvidableCompositionLocal<Boolean> localMibotActive2 = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localMibotActive2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean mibotUi = ((Boolean) objConsume2).booleanValue();
            if (header2 == null || !mibotUi) {
                str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                if (header2 != null) {
                    $composer2.startReplaceGroup(1593375846);
                    ComposerKt.sourceInformation($composer2, "247@10866L21,248@10927L10,249@10988L11,246@10830L586");
                    TextKt.m3225Text4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(header2, $composer2, $dirty2 & 14), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(32), 0.0f, Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(8), 2, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 12779568, 0, 65368);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1593962056);
                    $composer2.endReplaceGroup();
                }
            } else {
                $composer2.startReplaceGroup(1592988067);
                ComposerKt.sourceInformation($composer2, "242@10649L11,238@10447L333");
                str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                String str3 = header2;
                TextKt.m3225Text4IGK_g(str3, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(28), 0.0f, Dp.m7946constructorimpl(28), Dp.m7946constructorimpl(6), 2, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9833getSectionXSAIIZE(), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 199728, 0, 131024);
                $composer2.endReplaceGroup();
            }
            Modifier modifierM837paddingVpY3zN4$default = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), mibotUi ? MibotSpace.INSTANCE.m9791getScreenD9Ej5fM() : Dp.m7946constructorimpl(16), 0.0f, 2, null);
            if (mibotUi) {
                $composer2.startReplaceGroup(-779831113);
                ComposerKt.sourceInformation($composer2, "275@12510L61");
                modifierM260backgroundbw27NRU$default = FrostKt.m11207frostedvM50KUM(Modifier.INSTANCE, MibotRadius.INSTANCE.getCardShape(), null, false, 0.0f, null, 0L, $composer2, 54, 62);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-779824013);
                ComposerKt.sourceInformation($composer2, "278@12757L11");
                modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow(), null, 2, null);
                $composer2.endReplaceGroup();
            }
            Modifier modifier$iv$iv = modifierM837paddingVpY3zN4$default.then(modifierM260backgroundbw27NRU$default);
            int $changed$iv = $dirty2 & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, str2);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv2 = ($changed$iv << 3) & 112;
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
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                modifier3 = modifier2;
            } else {
                modifier3 = modifier2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                content.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-779819366);
                ComposerKt.sourceInformation($composer2, "285@12968L10,286@13028L11,283@12893L596");
                if (footer2 != null) {
                    String str4 = footer2;
                    TextKt.m3225Text4IGK_g(str4, PaddingKt.m838paddingqDBjuR0(Modifier.INSTANCE, Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(4)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty2 >> 3) & 14, 6, 64504);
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
                modifier2 = modifier3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            content.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-779819366);
            ComposerKt.sourceInformation($composer2, "285@12968L10,286@13028L11,283@12893L596");
            if (footer2 != null) {
                String str5 = footer2;
                TextKt.m3225Text4IGK_g(str5, PaddingKt.m838paddingqDBjuR0(Modifier.INSTANCE, Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(4)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty2 >> 3) & 14, 6, 64504);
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
            modifier2 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str6 = header2;
            final String str7 = footer2;
            final Modifier modifier4 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsSection$lambda$3(str6, str7, modifier4, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:201:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:207:0x0430 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0432  */
    /* JADX WARN: Code duplicated, block: B:209:0x0457  */
    /* JADX WARN: Code duplicated, block: B:212:0x0469  */
    /* JADX WARN: Code duplicated, block: B:213:0x0472  */
    /* JADX WARN: Code duplicated, block: B:216:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:219:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:220:0x0502  */
    /* JADX WARN: Code duplicated, block: B:223:0x0535  */
    /* JADX WARN: Code duplicated, block: B:226:0x0548  */
    /* JADX WARN: Code duplicated, block: B:227:0x054b  */
    /* JADX WARN: Code duplicated, block: B:231:0x0596 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:235:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:237:0x068b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0697  */
    /* JADX WARN: Code duplicated, block: B:241:0x069d  */
    /* JADX WARN: Code duplicated, block: B:244:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:248:0x06e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:251:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:254:0x0843  */
    /* JADX WARN: Code duplicated, block: B:257:0x084f  */
    /* JADX WARN: Code duplicated, block: B:258:0x0853  */
    /* JADX WARN: Code duplicated, block: B:261:0x087f  */
    /* JADX WARN: Code duplicated, block: B:264:0x0892  */
    /* JADX WARN: Code duplicated, block: B:265:0x0895  */
    /* JADX WARN: Code duplicated, block: B:269:0x097c  */
    /* JADX WARN: Code duplicated, block: B:272:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:273:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:276:0x0a19 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x0a81 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x0a83  */
    /* JADX WARN: Code duplicated, block: B:280:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:283:0x0b28 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x0b2a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x0b2c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:288:0x0b38  */
    /* JADX WARN: Code duplicated, block: B:292:0x0bd1  */
    /* JADX INFO: renamed from: SettingsRow-GQfvpZY, reason: not valid java name */
    public static final void m12361SettingsRowGQfvpZY(final String title, String subtitle, ImageVector icon, long iconColor, Function0<Unit> function0, boolean showChevron, boolean showDivider, long titleColor, Function2<? super Composer, ? super Integer, Unit> function2, float minHeight, Function0<Unit> function1, Composer $composer, final int $changed, final int $changed1, final int i) {
        ImageVector imageVector;
        long j;
        long iconColor2;
        boolean showChevron2;
        long titleColor2;
        Function0<Unit> function3;
        float minHeight2;
        int $dirty;
        String subtitle2;
        ImageVector icon2;
        Function0<Unit> function4;
        boolean showChevron3;
        boolean showDivider2;
        long titleColor3;
        Function2<? super Composer, ? super Integer, Unit> function5;
        long iconColor3;
        Function2<? super Composer, ? super Integer, Unit> function6;
        float fM7960unboximpl;
        Modifier.Companion companionM300clickableoSLSa3U;
        float fM7946constructorimpl;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function7;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        CompositionLocalMap localMap$iv$iv3;
        Composer $composer$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function8;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Arrangement.Vertical verticalArrangement$iv;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Arrangement.Vertical verticalArrangement$iv2;
        long iconColor4;
        int $dirty2;
        Composer $composer2;
        Function2<? super Composer, ? super Integer, Unit> function9;
        int i2;
        Function2<? super Composer, ? super Integer, Unit> function10;
        float fM7946constructorimpl2;
        int $this$dp$iv;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer3 = $composer.startRestartGroup(-574159892);
        ComposerKt.sourceInformation($composer3, "C(SettingsRow)P(8,7!1,1:c#ui.graphics.Color,3,5,6,9:c#ui.graphics.Color,10,2:c#ui.unit.Dp)324@14717L7,325@14729L4272:SettingsComponents.kt#jsbuih");
        int $dirty3 = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changed(title) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changed(subtitle) ? 32 : 16;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty3 |= 384;
            imageVector = icon;
        } else if (($changed & 384) == 0) {
            imageVector = icon;
            $dirty3 |= $composer3.changed(imageVector) ? 256 : 128;
        } else {
            imageVector = icon;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                j = iconColor;
                int i5 = $composer3.changed(j) ? 2048 : 1024;
                $dirty3 |= i5;
            } else {
                j = iconColor;
            }
            $dirty3 |= i5;
        } else {
            j = iconColor;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty3 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty3 |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty3 |= ((i & 32) == 0 && $composer3.changed(showChevron)) ? 131072 : 65536;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty3 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty3 |= $composer3.changed(showDivider) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty3 |= ((i & 128) == 0 && $composer3.changed(titleColor)) ? 8388608 : 4194304;
        }
        int i8 = i & 256;
        if (i8 != 0) {
            $dirty3 |= 100663296;
        } else if ((100663296 & $changed) == 0) {
            $dirty3 |= $composer3.changedInstance(function2) ? 67108864 : 33554432;
        }
        int i9 = i & 512;
        if (i9 != 0) {
            $dirty3 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty3 |= $composer3.changed(minHeight) ? 536870912 : 268435456;
        }
        int i10 = i & 1024;
        if (i10 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changedInstance(function1) ? 4 : 2;
        }
        if (($dirty3 & 306783379) == 306783378 && ($dirty1 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            subtitle2 = subtitle;
            function4 = function0;
            showChevron3 = showChevron;
            showDivider2 = showDivider;
            titleColor3 = titleColor;
            function10 = function2;
            minHeight2 = minHeight;
            function3 = function1;
            icon2 = imageVector;
            $composer2 = $composer3;
            iconColor4 = j;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "310@13953L11,314@14124L11");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                String subtitle3 = i3 != 0 ? null : subtitle;
                ImageVector icon3 = i4 != 0 ? null : imageVector;
                if ((i & 8) != 0) {
                    iconColor2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                    $dirty3 &= -7169;
                } else {
                    iconColor2 = iconColor;
                }
                Function0<Unit> function11 = i6 != 0 ? null : function0;
                if ((i & 32) != 0) {
                    showChevron2 = function11 != null;
                    $dirty3 &= -458753;
                } else {
                    showChevron2 = showChevron;
                }
                boolean showDivider3 = i7 != 0 ? true : showDivider;
                if ((i & 128) != 0) {
                    titleColor2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    $dirty3 &= -29360129;
                } else {
                    titleColor2 = titleColor;
                }
                Function2<? super Composer, ? super Integer, Unit> function12 = i8 != 0 ? null : function2;
                float minHeight3 = i9 != 0 ? Dp.m7946constructorimpl(56) : minHeight;
                if (i10 != 0) {
                    minHeight2 = minHeight3;
                    $dirty = $dirty3;
                    subtitle2 = subtitle3;
                    function3 = null;
                    icon2 = icon3;
                    function4 = function11;
                    showChevron3 = showChevron2;
                    showDivider2 = showDivider3;
                    titleColor3 = titleColor2;
                    function5 = function12;
                    iconColor3 = iconColor2;
                } else {
                    function3 = function1;
                    minHeight2 = minHeight3;
                    $dirty = $dirty3;
                    subtitle2 = subtitle3;
                    icon2 = icon3;
                    function4 = function11;
                    showChevron3 = showChevron2;
                    showDivider2 = showDivider3;
                    titleColor3 = titleColor2;
                    function5 = function12;
                    iconColor3 = iconColor2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty3 &= -7169;
                }
                if ((i & 32) != 0) {
                    $dirty3 &= -458753;
                }
                if ((i & 128) != 0) {
                    subtitle2 = subtitle;
                    function4 = function0;
                    showChevron3 = showChevron;
                    showDivider2 = showDivider;
                    titleColor3 = titleColor;
                    function5 = function2;
                    minHeight2 = minHeight;
                    function3 = function1;
                    $dirty = (-29360129) & $dirty3;
                    icon2 = imageVector;
                    iconColor3 = iconColor;
                } else {
                    subtitle2 = subtitle;
                    function4 = function0;
                    showChevron3 = showChevron;
                    showDivider2 = showDivider;
                    titleColor3 = titleColor;
                    function5 = function2;
                    minHeight2 = minHeight;
                    function3 = function1;
                    $dirty = $dirty3;
                    icon2 = imageVector;
                    iconColor3 = iconColor;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-574159892, $dirty, $dirty1, "com.openminis.app.ui.settings.SettingsRow (SettingsComponents.kt:323)");
            }
            ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localMibotActive);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean mibotUi = ((Boolean) objConsume).booleanValue();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor4);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                function6 = function5;
            } else {
                function6 = function5;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i12 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -33705157, "C326@14746L3826:SettingsComponents.kt#jsbuih");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (mibotUi) {
                    fM7960unboximpl = ((Dp) ComparisonsKt.minOf(Dp.m7944boximpl(minHeight2), Dp.m7944boximpl(Dp.m7946constructorimpl(50)))).m7960unboximpl();
                } else {
                    fM7960unboximpl = minHeight2;
                }
                Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(modifierFillMaxWidth$default, fM7960unboximpl, 0.0f, 2, null);
                if (function4 == null && function3 != null) {
                    companionM300clickableoSLSa3U = ClickableKt.m310combinedClickablehoGz1lA(Modifier.INSTANCE, (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function3, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, function4);
                } else if (function4 != null) {
                    companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function4);
                } else {
                    companionM300clickableoSLSa3U = Modifier.INSTANCE;
                }
                Modifier modifierThen = modifierM875heightInVpY3zN4$default.then(companionM300clickableoSLSa3U);
                float fM7946constructorimpl3 = Dp.m7946constructorimpl(14);
                if (mibotUi) {
                    fM7946constructorimpl = Dp.m7946constructorimpl(9);
                } else {
                    fM7946constructorimpl = Dp.m7946constructorimpl(12);
                }
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(modifierThen, fM7946constructorimpl3, fM7946constructorimpl);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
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
                    function7 = constructor;
                    $composer3.createNode(function7);
                } else {
                    function7 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    localMap$iv$iv3 = localMap$iv$iv4;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    localMap$iv$iv3 = localMap$iv$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i14 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 147384051, "C369@16869L804:SettingsComponents.kt#jsbuih");
                    if (icon2 == null && mibotUi) {
                        $composer3.startReplaceGroup(147340526);
                        ComposerKt.sourceInformation($composer3, "350@16174L25,351@16216L29");
                        MibotUiKt.m9840IconChip7njIho0(icon2, iconColor3, 0.0f, false, 0.0f, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112), 28);
                        $composer$iv = $composer3;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer$iv = $composer3;
                        if (icon2 != null) {
                            $composer3.startReplaceGroup(147510840);
                            ComposerKt.sourceInformation($composer3, "353@16301L494,366@16812L29");
                            Modifier modifier$iv3 = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv3 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function8 = constructor2;
                                $composer3.createNode(function8);
                            } else {
                                function8 = constructor2;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i15 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i16 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -257828617, "C359@16554L223:SettingsComponents.kt#jsbuih");
                            IconKt.m2682Iconww6aTOc(icon2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, (($dirty >> 6) & 14) | 3504, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(148060532);
                            $composer3.endReplaceGroup();
                        }
                    }
                    Modifier modifier$iv4 = RowScope.weight$default($this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                    verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(1));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv4 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        verticalArrangement$iv2 = verticalArrangement$iv;
                    } else {
                        verticalArrangement$iv2 = verticalArrangement$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i17 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i18 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
                        iconColor4 = iconColor3;
                        $dirty2 = $dirty;
                        $composer2 = $composer3;
                        function9 = function6;
                        Composer $composer$iv2 = $composer$iv;
                        TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
                        $composer3.startReplaceGroup(268801279);
                        ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
                        if (subtitle2 != null) {
                            TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-133744453);
                        ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
                        if (function9 != null) {
                            i2 = 6;
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
                        } else {
                            i2 = 6;
                        }
                        $composer3.endReplaceGroup();
                        if (!showChevron3 && mibotUi) {
                            $composer3.startReplaceGroup(149045929);
                            ComposerKt.sourceInformation($composer3, "397@17856L28,401@18089L11,398@17932L223");
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                            LineGlyph chevronRight = LineIcons.INSTANCE.getChevronRight();
                            float fM7946constructorimpl4 = Dp.m7946constructorimpl(16);
                            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                            MibotIconsKt.m9782Glyph1WOgKVk(chevronRight, null, fM7946constructorimpl4, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), false, null, $composer3, 384, 50);
                            $composer3.endReplaceGroup();
                        } else if (showChevron3) {
                            $composer3.startReplaceGroup(149398306);
                            ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                            ImageVector keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                            IconKt.m2682Iconww6aTOc(keyboardArrowRight, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), $composer3, 432, 0);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(149753876);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-832252340);
                        ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
                        if (showDivider2) {
                            if (icon2 != null) {
                                if (mibotUi) {
                                    $this$dp$iv = 54;
                                } else {
                                    $this$dp$iv = 58;
                                }
                                fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                            } else {
                                fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                            }
                            float insetStart = fM7946constructorimpl2;
                            Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                            long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f), null, 2, null), $composer3, 0);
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
                        function10 = function9;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i19 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
                    iconColor4 = iconColor3;
                    $dirty2 = $dirty;
                    $composer2 = $composer3;
                    function9 = function6;
                    Composer $composer$iv3 = $composer$iv;
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
                    $composer3.startReplaceGroup(268801279);
                    ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
                    if (subtitle2 != null) {
                        TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-133744453);
                    ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
                    if (function9 != null) {
                        i2 = 6;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
                    } else {
                        i2 = 6;
                    }
                    $composer3.endReplaceGroup();
                    if (!showChevron3) {
                        if (showChevron3) {
                            $composer3.startReplaceGroup(149398306);
                            ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                            ImageVector keyboardArrowRight2 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                            long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                            IconKt.m2682Iconww6aTOc(keyboardArrowRight2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant3) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant3) : 0.0f), $composer3, 432, 0);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(149753876);
                            $composer3.endReplaceGroup();
                        }
                    } else if (showChevron3) {
                        $composer3.startReplaceGroup(149398306);
                        ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                        ImageVector keyboardArrowRight3 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                        long onSurfaceVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        IconKt.m2682Iconww6aTOc(keyboardArrowRight3, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant4) : 0.0f), $composer3, 432, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(149753876);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-832252340);
                    ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
                    if (showDivider2) {
                        if (icon2 != null) {
                            if (mibotUi) {
                                $this$dp$iv = 54;
                            } else {
                                $this$dp$iv = 58;
                            }
                            fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                        } else {
                            fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                        }
                        float insetStart2 = fM7946constructorimpl2;
                        Modifier modifierM873height3ABfNKs2 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart2, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                        long outlineVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs2, Color.m5201copywmQWz5c(outlineVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant2) : 0.0f), null, 2, null), $composer3, 0);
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
                    function10 = function9;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i111 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i112 = ((384 >> 6) & 112) | 6;
                RowScope $this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u247 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 147384051, "C369@16869L804:SettingsComponents.kt#jsbuih");
                if (icon2 == null) {
                    $composer$iv = $composer3;
                    if (icon2 != null) {
                        $composer3.startReplaceGroup(147510840);
                        ComposerKt.sourceInformation($composer3, "353@16301L494,366@16812L29");
                        Modifier modifier$iv5 = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv5 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function8 = constructor2;
                            $composer3.createNode(function8);
                        } else {
                            function8 = constructor2;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i113 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -257828617, "C359@16554L223:SettingsComponents.kt#jsbuih");
                        IconKt.m2682Iconww6aTOc(icon2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, (($dirty >> 6) & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(148060532);
                        $composer3.endReplaceGroup();
                    }
                } else {
                    $composer$iv = $composer3;
                    if (icon2 != null) {
                        $composer3.startReplaceGroup(147510840);
                        ComposerKt.sourceInformation($composer3, "353@16301L494,366@16812L29");
                        Modifier modifier$iv6 = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv6 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function8 = constructor2;
                            $composer3.createNode(function8);
                        } else {
                            function8 = constructor2;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i115 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        int i116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -257828617, "C359@16554L223:SettingsComponents.kt#jsbuih");
                        IconKt.m2682Iconww6aTOc(icon2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, (($dirty >> 6) & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(148060532);
                        $composer3.endReplaceGroup();
                    }
                }
                Modifier modifier$iv7 = RowScope.weight$default($this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
                verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(1));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv3, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv7 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    verticalArrangement$iv2 = verticalArrangement$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i117 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
                    iconColor4 = iconColor3;
                    $dirty2 = $dirty;
                    $composer2 = $composer3;
                    function9 = function6;
                    Composer $composer$iv4 = $composer$iv;
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
                    $composer3.startReplaceGroup(268801279);
                    ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
                    if (subtitle2 != null) {
                        TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-133744453);
                    ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
                    if (function9 != null) {
                        i2 = 6;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
                    } else {
                        i2 = 6;
                    }
                    $composer3.endReplaceGroup();
                    if (!showChevron3) {
                        if (showChevron3) {
                            $composer3.startReplaceGroup(149398306);
                            ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                            ImageVector keyboardArrowRight4 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                            long onSurfaceVariant5 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                            IconKt.m2682Iconww6aTOc(keyboardArrowRight4, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant5) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant5) : 0.0f), $composer3, 432, 0);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(149753876);
                            $composer3.endReplaceGroup();
                        }
                    } else if (showChevron3) {
                        $composer3.startReplaceGroup(149398306);
                        ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                        ImageVector keyboardArrowRight5 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                        long onSurfaceVariant6 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        IconKt.m2682Iconww6aTOc(keyboardArrowRight5, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant6) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant6) : 0.0f), $composer3, 432, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(149753876);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv4);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-832252340);
                    ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
                    if (showDivider2) {
                        if (icon2 != null) {
                            if (mibotUi) {
                                $this$dp$iv = 54;
                            } else {
                                $this$dp$iv = 58;
                            }
                            fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                        } else {
                            fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                        }
                        float insetStart3 = fM7946constructorimpl2;
                        Modifier modifierM873height3ABfNKs3 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart3, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                        long outlineVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs3, Color.m5201copywmQWz5c(outlineVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant3) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant3) : 0.0f), null, 2, null), $composer3, 0);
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
                    function10 = function9;
                } else {
                    verticalArrangement$iv2 = verticalArrangement$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i119 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i1110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
                iconColor4 = iconColor3;
                $dirty2 = $dirty;
                $composer2 = $composer3;
                function9 = function6;
                Composer $composer$iv5 = $composer$iv;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
                $composer3.startReplaceGroup(268801279);
                ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
                if (subtitle2 != null) {
                    TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-133744453);
                ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
                if (function9 != null) {
                    i2 = 6;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
                } else {
                    i2 = 6;
                }
                $composer3.endReplaceGroup();
                if (!showChevron3) {
                    if (showChevron3) {
                        $composer3.startReplaceGroup(149398306);
                        ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                        ImageVector keyboardArrowRight6 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                        long onSurfaceVariant7 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        IconKt.m2682Iconww6aTOc(keyboardArrowRight6, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant7) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant7) : 0.0f), $composer3, 432, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(149753876);
                        $composer3.endReplaceGroup();
                    }
                } else if (showChevron3) {
                    $composer3.startReplaceGroup(149398306);
                    ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                    ImageVector keyboardArrowRight7 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                    long onSurfaceVariant8 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    IconKt.m2682Iconww6aTOc(keyboardArrowRight7, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant8) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant8) : 0.0f), $composer3, 432, 0);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(149753876);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv5);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-832252340);
                ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
                if (showDivider2) {
                    if (icon2 != null) {
                        if (mibotUi) {
                            $this$dp$iv = 54;
                        } else {
                            $this$dp$iv = 58;
                        }
                        fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                    } else {
                        fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                    }
                    float insetStart4 = fM7946constructorimpl2;
                    Modifier modifierM873height3ABfNKs4 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart4, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                    long outlineVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs4, Color.m5201copywmQWz5c(outlineVariant4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant4) : 0.0f), null, 2, null), $composer3, 0);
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
                function10 = function9;
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i120 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i121 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -33705157, "C326@14746L3826:SettingsComponents.kt#jsbuih");
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (mibotUi) {
                fM7960unboximpl = ((Dp) ComparisonsKt.minOf(Dp.m7944boximpl(minHeight2), Dp.m7944boximpl(Dp.m7946constructorimpl(50)))).m7960unboximpl();
            } else {
                fM7960unboximpl = minHeight2;
            }
            Modifier modifierM875heightInVpY3zN4$default2 = SizeKt.m875heightInVpY3zN4$default(modifierFillMaxWidth$default2, fM7960unboximpl, 0.0f, 2, null);
            if (function4 == null) {
                if (function4 != null) {
                    companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function4);
                } else {
                    companionM300clickableoSLSa3U = Modifier.INSTANCE;
                }
            } else if (function4 != null) {
                companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function4);
            } else {
                companionM300clickableoSLSa3U = Modifier.INSTANCE;
            }
            Modifier modifierThen2 = modifierM875heightInVpY3zN4$default2.then(companionM300clickableoSLSa3U);
            float fM7946constructorimpl5 = Dp.m7946constructorimpl(14);
            if (mibotUi) {
                fM7946constructorimpl = Dp.m7946constructorimpl(9);
            } else {
                fM7946constructorimpl = Dp.m7946constructorimpl(12);
            }
            Modifier modifier$iv8 = PaddingKt.m836paddingVpY3zN4(modifierThen2, fM7946constructorimpl5, fM7946constructorimpl);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv8 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function7 = constructor;
                $composer3.createNode(function7);
            } else {
                function7 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                localMap$iv$iv3 = localMap$iv$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1112 = ((384 >> 6) & 112) | 6;
                RowScope $this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 147384051, "C369@16869L804:SettingsComponents.kt#jsbuih");
                if (icon2 == null) {
                    $composer$iv = $composer3;
                    if (icon2 != null) {
                        $composer3.startReplaceGroup(147510840);
                        ComposerKt.sourceInformation($composer3, "353@16301L494,366@16812L29");
                        Modifier modifier$iv9 = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv9 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function8 = constructor2;
                            $composer3.createNode(function8);
                        } else {
                            function8 = constructor2;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash9);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1113 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        int i1114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -257828617, "C359@16554L223:SettingsComponents.kt#jsbuih");
                        IconKt.m2682Iconww6aTOc(icon2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, (($dirty >> 6) & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(148060532);
                        $composer3.endReplaceGroup();
                    }
                } else {
                    $composer$iv = $composer3;
                    if (icon2 != null) {
                        $composer3.startReplaceGroup(147510840);
                        ComposerKt.sourceInformation($composer3, "353@16301L494,366@16812L29");
                        Modifier modifier$iv10 = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int $changed$iv$iv10 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function8 = constructor2;
                            $composer3.createNode(function8);
                        } else {
                            function8 = constructor2;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1115 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        int i1116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -257828617, "C359@16554L223:SettingsComponents.kt#jsbuih");
                        IconKt.m2682Iconww6aTOc(icon2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, (($dirty >> 6) & 14) | 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(148060532);
                        $composer3.endReplaceGroup();
                    }
                }
                Modifier modifier$iv11 = RowScope.weight$default($this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null);
                verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(1));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv4, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv11 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    verticalArrangement$iv2 = verticalArrangement$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1117 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    int i1118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
                    iconColor4 = iconColor3;
                    $dirty2 = $dirty;
                    $composer2 = $composer3;
                    function9 = function6;
                    Composer $composer$iv6 = $composer$iv;
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
                    $composer3.startReplaceGroup(268801279);
                    ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
                    if (subtitle2 != null) {
                        TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-133744453);
                    ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
                    if (function9 != null) {
                        i2 = 6;
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
                    } else {
                        i2 = 6;
                    }
                    $composer3.endReplaceGroup();
                    if (!showChevron3) {
                        if (showChevron3) {
                            $composer3.startReplaceGroup(149398306);
                            ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                            ImageVector keyboardArrowRight8 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                            long onSurfaceVariant9 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                            IconKt.m2682Iconww6aTOc(keyboardArrowRight8, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant9, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant9) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant9) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant9) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant9) : 0.0f), $composer3, 432, 0);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(149753876);
                            $composer3.endReplaceGroup();
                        }
                    } else if (showChevron3) {
                        $composer3.startReplaceGroup(149398306);
                        ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                        ImageVector keyboardArrowRight9 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                        long onSurfaceVariant10 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        IconKt.m2682Iconww6aTOc(keyboardArrowRight9, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant10, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant10) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant10) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant10) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant10) : 0.0f), $composer3, 432, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(149753876);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-832252340);
                    ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
                    if (showDivider2) {
                        if (icon2 != null) {
                            if (mibotUi) {
                                $this$dp$iv = 54;
                            } else {
                                $this$dp$iv = 58;
                            }
                            fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                        } else {
                            fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                        }
                        float insetStart5 = fM7946constructorimpl2;
                        Modifier modifierM873height3ABfNKs5 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart5, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                        long outlineVariant5 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs5, Color.m5201copywmQWz5c(outlineVariant5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant5) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant5) : 0.0f), null, 2, null), $composer3, 0);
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
                    function10 = function9;
                } else {
                    verticalArrangement$iv2 = verticalArrangement$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i1119 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                int i11110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
                iconColor4 = iconColor3;
                $dirty2 = $dirty;
                $composer2 = $composer3;
                function9 = function6;
                Composer $composer$iv7 = $composer$iv;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
                $composer3.startReplaceGroup(268801279);
                ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
                if (subtitle2 != null) {
                    TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-133744453);
                ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
                if (function9 != null) {
                    i2 = 6;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
                } else {
                    i2 = 6;
                }
                $composer3.endReplaceGroup();
                if (!showChevron3) {
                    if (showChevron3) {
                        $composer3.startReplaceGroup(149398306);
                        ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                        ImageVector keyboardArrowRight10 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                        long onSurfaceVariant11 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        IconKt.m2682Iconww6aTOc(keyboardArrowRight10, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant11, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant11) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant11) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant11) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant11) : 0.0f), $composer3, 432, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(149753876);
                        $composer3.endReplaceGroup();
                    }
                } else if (showChevron3) {
                    $composer3.startReplaceGroup(149398306);
                    ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                    ImageVector keyboardArrowRight11 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                    long onSurfaceVariant12 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    IconKt.m2682Iconww6aTOc(keyboardArrowRight11, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant12, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant12) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant12) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant12) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant12) : 0.0f), $composer3, 432, 0);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(149753876);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv7);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-832252340);
                ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
                if (showDivider2) {
                    if (icon2 != null) {
                        if (mibotUi) {
                            $this$dp$iv = 54;
                        } else {
                            $this$dp$iv = 58;
                        }
                        fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                    } else {
                        fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                    }
                    float insetStart6 = fM7946constructorimpl2;
                    Modifier modifierM873height3ABfNKs6 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart6, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                    long outlineVariant6 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs6, Color.m5201copywmQWz5c(outlineVariant6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant6) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant6) : 0.0f), null, 2, null), $composer3, 0);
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
                function10 = function9;
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                localMap$iv$iv3 = localMap$iv$iv4;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash8);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
            int i11111 = ($changed$iv$iv$iv8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i11112 = ((384 >> 6) & 112) | 6;
            RowScope $this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u249 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 147384051, "C369@16869L804:SettingsComponents.kt#jsbuih");
            if (icon2 == null) {
                $composer$iv = $composer3;
                if (icon2 != null) {
                    $composer3.startReplaceGroup(147510840);
                    ComposerKt.sourceInformation($composer3, "353@16301L494,366@16812L29");
                    Modifier modifier$iv12 = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                    Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int $changed$iv$iv12 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function8 = constructor2;
                        $composer3.createNode(function8);
                    } else {
                        function8 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash12);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11113 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    int i11114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -257828617, "C359@16554L223:SettingsComponents.kt#jsbuih");
                    IconKt.m2682Iconww6aTOc(icon2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, (($dirty >> 6) & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(148060532);
                    $composer3.endReplaceGroup();
                }
            } else {
                $composer$iv = $composer3;
                if (icon2 != null) {
                    $composer3.startReplaceGroup(147510840);
                    ComposerKt.sourceInformation($composer3, "353@16301L494,366@16812L29");
                    Modifier modifier$iv13 = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), iconColor3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                    Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                    int $changed$iv$iv13 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function8 = constructor2;
                        $composer3.createNode(function8);
                    } else {
                        function8 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash13);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11115 = ($changed$iv$iv$iv13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    int i11116 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -257828617, "C359@16554L223:SettingsComponents.kt#jsbuih");
                    IconKt.m2682Iconww6aTOc(icon2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, (($dirty >> 6) & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(148060532);
                    $composer3.endReplaceGroup();
                }
            }
            Modifier modifier$iv14 = RowScope.weight$default($this$SettingsRow_GQfvpZY_u24lambda_u247_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null);
            verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(1));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv5, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv14 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                verticalArrangement$iv2 = verticalArrangement$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                int i11117 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                int i11118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
                iconColor4 = iconColor3;
                $dirty2 = $dirty;
                $composer2 = $composer3;
                function9 = function6;
                Composer $composer$iv8 = $composer$iv;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
                $composer3.startReplaceGroup(268801279);
                ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
                if (subtitle2 != null) {
                    TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-133744453);
                ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
                if (function9 != null) {
                    i2 = 6;
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
                } else {
                    i2 = 6;
                }
                $composer3.endReplaceGroup();
                if (!showChevron3) {
                    if (showChevron3) {
                        $composer3.startReplaceGroup(149398306);
                        ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                        ImageVector keyboardArrowRight12 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                        long onSurfaceVariant13 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        IconKt.m2682Iconww6aTOc(keyboardArrowRight12, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant13, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant13) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant13) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant13) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant13) : 0.0f), $composer3, 432, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(149753876);
                        $composer3.endReplaceGroup();
                    }
                } else if (showChevron3) {
                    $composer3.startReplaceGroup(149398306);
                    ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                    ImageVector keyboardArrowRight13 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                    long onSurfaceVariant14 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    IconKt.m2682Iconww6aTOc(keyboardArrowRight13, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant14, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant14) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant14) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant14) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant14) : 0.0f), $composer3, 432, 0);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(149753876);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv8);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-832252340);
                ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
                if (showDivider2) {
                    if (icon2 != null) {
                        if (mibotUi) {
                            $this$dp$iv = 54;
                        } else {
                            $this$dp$iv = 58;
                        }
                        fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                    } else {
                        fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                    }
                    float insetStart7 = fM7946constructorimpl2;
                    Modifier modifierM873height3ABfNKs7 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart7, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                    long outlineVariant7 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs7, Color.m5201copywmQWz5c(outlineVariant7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant7) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant7) : 0.0f), null, 2, null), $composer3, 0);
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
                function10 = function9;
            } else {
                verticalArrangement$iv2 = verticalArrangement$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash14);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
            int i11119 = ($changed$iv$iv$iv14 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
            int i111110 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -257350566, "C375@17105L10,373@17023L249:SettingsComponents.kt#jsbuih");
            iconColor4 = iconColor3;
            $dirty2 = $dirty;
            $composer2 = $composer3;
            function9 = function6;
            Composer $composer$iv9 = $composer$iv;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, titleColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty & 14) | (($dirty >> 15) & 896), 3120, 55290);
            $composer3.startReplaceGroup(268801279);
            ComposerKt.sourceInformation($composer3, "383@17426L10,384@17494L11,381@17333L308");
            if (subtitle2 != null) {
                TextKt.m3225Text4IGK_g(subtitle2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 3120, 55290);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-133744453);
            ComposerKt.sourceInformation($composer3, "392@17727L28,393@17772L10");
            if (function9 != null) {
                i2 = 6;
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                function9.invoke($composer3, Integer.valueOf(($dirty2 >> 24) & 14));
            } else {
                i2 = 6;
            }
            $composer3.endReplaceGroup();
            if (!showChevron3) {
                if (showChevron3) {
                    $composer3.startReplaceGroup(149398306);
                    ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                    ImageVector keyboardArrowRight14 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                    long onSurfaceVariant15 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    IconKt.m2682Iconww6aTOc(keyboardArrowRight14, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant15, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant15) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant15) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant15) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant15) : 0.0f), $composer3, 432, 0);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(149753876);
                    $composer3.endReplaceGroup();
                }
            } else if (showChevron3) {
                $composer3.startReplaceGroup(149398306);
                ComposerKt.sourceInformation($composer3, "404@18210L28,408@18429L11,405@18255L293");
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, i2);
                ImageVector keyboardArrowRight15 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                long onSurfaceVariant16 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                IconKt.m2682Iconww6aTOc(keyboardArrowRight15, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant16, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant16) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant16) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant16) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant16) : 0.0f), $composer3, 432, 0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(149753876);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv9);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-832252340);
            ComposerKt.sourceInformation($composer3, "421@18924L11,416@18703L282");
            if (showDivider2) {
                if (icon2 != null) {
                    if (mibotUi) {
                        $this$dp$iv = 54;
                    } else {
                        $this$dp$iv = 58;
                    }
                    fM7946constructorimpl2 = Dp.m7946constructorimpl($this$dp$iv);
                } else {
                    fM7946constructorimpl2 = Dp.m7946constructorimpl(14);
                }
                float insetStart8 = fM7946constructorimpl2;
                Modifier modifierM873height3ABfNKs8 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), insetStart8, 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                long outlineVariant8 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs8, Color.m5201copywmQWz5c(outlineVariant8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant8) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant8) : 0.0f), null, 2, null), $composer3, 0);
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
            function10 = function9;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str = subtitle2;
            final ImageVector imageVector2 = icon2;
            final long j2 = iconColor4;
            final Function0<Unit> function13 = function4;
            final boolean z = showChevron3;
            final boolean z2 = showDivider2;
            final long j3 = titleColor3;
            final Function2<? super Composer, ? super Integer, Unit> function14 = function10;
            final float f = minHeight2;
            final Function0<Unit> function15 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsRow_GQfvpZY$lambda$8(title, str, imageVector2, j2, function13, z, z2, j3, function14, f, function15, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: SettingsSwitchRow-1YH7lEI, reason: not valid java name */
    public static final void m12362SettingsSwitchRow1YH7lEI(final String title, String subtitle, final boolean checked, final Function1<? super Boolean, Unit> onCheckedChange, ImageVector icon, long iconColor, boolean enabled, boolean showDivider, Composer $composer, final int $changed, final int i) {
        ImageVector imageVector;
        long iconColor2;
        boolean z;
        boolean showDivider2;
        String subtitle2;
        int $dirty;
        ImageVector icon2;
        final boolean enabled2;
        long iconColor3;
        Function0 function0;
        boolean enabled3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        Composer $composer3 = $composer.startRestartGroup(-1071259109);
        ComposerKt.sourceInformation($composer3, "C(SettingsSwitchRow)P(7,6!1,4,2,3:c#ui.graphics.Color)447@19611L174,439@19337L455:SettingsComponents.kt#jsbuih");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(title) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(subtitle) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(checked) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(onCheckedChange) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
            imageVector = icon;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            imageVector = icon;
            $dirty2 |= $composer3.changed(imageVector) ? 16384 : 8192;
        } else {
            imageVector = icon;
        }
        if ((196608 & $changed) == 0) {
            if ((i & 32) == 0) {
                iconColor2 = iconColor;
                int i4 = $composer3.changed(iconColor2) ? 131072 : 65536;
                $dirty2 |= i4;
            } else {
                iconColor2 = iconColor;
            }
            $dirty2 |= i4;
        } else {
            iconColor2 = iconColor;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty2 |= 1572864;
            z = enabled;
        } else if (($changed & 1572864) == 0) {
            z = enabled;
            $dirty2 |= $composer3.changed(z) ? 1048576 : 524288;
        } else {
            z = enabled;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(showDivider) ? 8388608 : 4194304;
        }
        if (($dirty2 & 4793491) == 4793490 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            subtitle2 = subtitle;
            showDivider2 = showDivider;
            $composer2 = $composer3;
            enabled3 = z;
            icon2 = imageVector;
            iconColor3 = iconColor2;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "435@19246L11");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                String subtitle3 = i2 != 0 ? null : subtitle;
                ImageVector icon3 = i3 != 0 ? null : imageVector;
                if ((i & 32) != 0) {
                    iconColor2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                    $dirty2 &= -458753;
                }
                boolean enabled4 = i5 != 0 ? true : z;
                if (i6 != 0) {
                    subtitle2 = subtitle3;
                    $dirty = $dirty2;
                    icon2 = icon3;
                    enabled2 = enabled4;
                    showDivider2 = true;
                    iconColor3 = iconColor2;
                } else {
                    showDivider2 = showDivider;
                    subtitle2 = subtitle3;
                    $dirty = $dirty2;
                    icon2 = icon3;
                    enabled2 = enabled4;
                    iconColor3 = iconColor2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 32) != 0) {
                    $dirty2 &= -458753;
                }
                subtitle2 = subtitle;
                showDivider2 = showDivider;
                $dirty = $dirty2;
                enabled2 = z;
                icon2 = imageVector;
                iconColor3 = iconColor2;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1071259109, $dirty, -1, "com.openminis.app.ui.settings.SettingsSwitchRow (SettingsComponents.kt:438)");
            }
            $composer3.startReplaceGroup(-1454777646);
            ComposerKt.sourceInformation($composer3, "444@19486L29");
            if (enabled2) {
                $composer3.startReplaceGroup(-1454777223);
                ComposerKt.sourceInformation($composer3, "CC(remember):SettingsComponents.kt#9igjgp");
                boolean invalid$iv = (($dirty & 7168) == 2048) | (($dirty & 896) == 256);
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsComponentsKt.SettingsSwitchRow_1YH7lEI$lambda$10$lambda$9(onCheckedChange, checked);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function0 = (Function0) it$iv;
            } else {
                function0 = null;
            }
            $composer3.endReplaceGroup();
            enabled3 = enabled2;
            $composer2 = $composer3;
            m12361SettingsRowGQfvpZY(title, subtitle2, icon2, iconColor3, function0, false, showDivider2, 0L, ComposableLambdaKt.rememberComposableLambda(644943775, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$SettingsSwitchRow$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C448@19625L150:SettingsComponents.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(644943775, $changed2, -1, "com.openminis.app.ui.settings.SettingsSwitchRow.<anonymous> (SettingsComponents.kt:448)");
                        }
                        SettingsComponentsKt.SettingsSwitch(checked, onCheckedChange, null, enabled2, null, $composer4, 0, 20);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), 0.0f, null, $composer2, ($dirty & 14) | 100859904 | ($dirty & 112) | (($dirty >> 6) & 896) | (($dirty >> 6) & 7168) | (($dirty >> 3) & 3670016), 0, 1664);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str = subtitle2;
            final ImageVector imageVector2 = icon2;
            final long j = iconColor3;
            final boolean z2 = enabled3;
            final boolean z3 = showDivider2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsSwitchRow_1YH7lEI$lambda$11(title, str, checked, onCheckedChange, imageVector2, j, z2, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSwitchRow_1YH7lEI$lambda$10$lambda$9(Function1 $onCheckedChange, boolean $checked) {
        $onCheckedChange.invoke(Boolean.valueOf(!$checked));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SettingsValueRow-bogVsAg, reason: not valid java name */
    public static final void m12363SettingsValueRowbogVsAg(final String title, final String value, String subtitle, ImageVector icon, long iconColor, long valueColor, Function0<Unit> function0, boolean showDivider, Composer $composer, final int $changed, final int i) {
        long j;
        long j2;
        long iconColor2;
        long valueColor2;
        boolean showDivider2;
        String subtitle2;
        ImageVector icon2;
        long iconColor3;
        Function0<Unit> function1;
        int $dirty;
        final long valueColor3;
        long valueColor4;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, "value");
        Composer $composer3 = $composer.startRestartGroup(-1491640705);
        ComposerKt.sourceInformation($composer3, "C(SettingsValueRow)P(5,6,4!1,1:c#ui.graphics.Color,7:c#ui.graphics.Color)477@20435L243,469@20198L487:SettingsComponents.kt#jsbuih");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(value) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(subtitle) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(icon) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            if ((i & 16) == 0) {
                j = iconColor;
                int i4 = $composer3.changed(j) ? 16384 : 8192;
                $dirty2 |= i4;
            } else {
                j = iconColor;
            }
            $dirty2 |= i4;
        } else {
            j = iconColor;
        }
        if ((196608 & $changed) == 0) {
            if ((i & 32) == 0) {
                j2 = valueColor;
                int i5 = $composer3.changed(j2) ? 131072 : 65536;
                $dirty2 |= i5;
            } else {
                j2 = valueColor;
            }
            $dirty2 |= i5;
        } else {
            j2 = valueColor;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 1048576 : 524288;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(showDivider) ? 8388608 : 4194304;
        }
        if (($dirty2 & 4793491) == 4793490 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            subtitle2 = subtitle;
            icon2 = icon;
            function1 = function0;
            showDivider2 = showDivider;
            $composer2 = $composer3;
            iconColor3 = j;
            valueColor4 = j2;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "464@20033L11,465@20092L11");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                String subtitle3 = i2 != 0 ? null : subtitle;
                ImageVector icon3 = i3 != 0 ? null : icon;
                if ((i & 16) != 0) {
                    iconColor2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                    $dirty2 &= -57345;
                } else {
                    iconColor2 = j;
                }
                if ((i & 32) != 0) {
                    valueColor2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    $dirty2 &= -458753;
                } else {
                    valueColor2 = j2;
                }
                Function0<Unit> function2 = i6 != 0 ? null : function0;
                if (i7 != 0) {
                    showDivider2 = true;
                    subtitle2 = subtitle3;
                    icon2 = icon3;
                    iconColor3 = iconColor2;
                    function1 = function2;
                    $dirty = $dirty2;
                    valueColor3 = valueColor2;
                } else {
                    showDivider2 = showDivider;
                    subtitle2 = subtitle3;
                    icon2 = icon3;
                    iconColor3 = iconColor2;
                    function1 = function2;
                    $dirty = $dirty2;
                    valueColor3 = valueColor2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 16) != 0) {
                    $dirty2 &= -57345;
                }
                if ((i & 32) != 0) {
                    subtitle2 = subtitle;
                    icon2 = icon;
                    function1 = function0;
                    showDivider2 = showDivider;
                    $dirty = $dirty2 & (-458753);
                    iconColor3 = j;
                    valueColor3 = j2;
                } else {
                    subtitle2 = subtitle;
                    icon2 = icon;
                    function1 = function0;
                    showDivider2 = showDivider;
                    $dirty = $dirty2;
                    iconColor3 = j;
                    valueColor3 = j2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1491640705, $dirty, -1, "com.openminis.app.ui.settings.SettingsValueRow (SettingsComponents.kt:468)");
            }
            valueColor4 = valueColor3;
            $composer2 = $composer3;
            m12361SettingsRowGQfvpZY(title, subtitle2, icon2, iconColor3, function1, function1 != null, showDivider2, 0L, ComposableLambdaKt.rememberComposableLambda(167636483, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$SettingsValueRow$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C480@20516L10,478@20449L219:SettingsComponents.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(167636483, $changed2, -1, "com.openminis.app.ui.settings.SettingsValueRow.<anonymous> (SettingsComponents.kt:478)");
                        }
                        TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium();
                        TextKt.m3225Text4IGK_g(value, (Modifier) null, valueColor3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, $composer4, 0, 3120, 55290);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), 0.0f, null, $composer2, ($dirty & 14) | 100663296 | (($dirty >> 3) & 112) | (($dirty >> 3) & 896) | (($dirty >> 3) & 7168) | (57344 & ($dirty >> 6)) | (3670016 & ($dirty >> 3)), 0, 1664);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str = subtitle2;
            final ImageVector imageVector = icon2;
            final long j3 = iconColor3;
            final long j4 = valueColor4;
            final Function0<Unit> function3 = function1;
            final boolean z = showDivider2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsValueRow_bogVsAg$lambda$12(title, value, str, imageVector, j3, j4, function3, z, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0377  */
    /* JADX WARN: Code duplicated, block: B:105:0x0399  */
    /* JADX WARN: Code duplicated, block: B:108:0x0425  */
    /* JADX WARN: Code duplicated, block: B:110:0x0444  */
    /* JADX WARN: Code duplicated, block: B:111:0x0446  */
    /* JADX WARN: Code duplicated, block: B:114:0x044c  */
    /* JADX WARN: Code duplicated, block: B:115:0x046c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x046e  */
    /* JADX WARN: Code duplicated, block: B:117:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:120:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:123:0x0551  */
    public static final void SettingsChoiceRow(final String title, final boolean selected, final Function0<Unit> onSelect, Function2<? super Composer, ? super Integer, Unit> function2, boolean showDivider, Composer $composer, final int $changed, final int i) {
        Function2<? super Composer, ? super Integer, Unit> function3;
        boolean z;
        boolean showDivider2;
        Composer $composer$iv;
        Function2<? super Composer, ? super Integer, Unit> function4;
        Composer $composer2;
        boolean z2;
        Object objConsume;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer $composer3 = $composer.startRestartGroup(-2071096564);
        ComposerKt.sourceInformation($composer3, "C(SettingsChoiceRow)P(4,2,1)498@20975L1673:SettingsComponents.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(selected) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onSelect) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            function3 = function2;
        } else if (($changed & 3072) == 0) {
            function3 = function2;
            $dirty |= $composer3.changedInstance(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            z = showDivider;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            z = showDivider;
            $dirty |= $composer3.changed(z) ? 16384 : 8192;
        } else {
            z = showDivider;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function4 = function3;
            showDivider2 = z;
            $composer2 = $composer3;
        } else {
            Function2<? super Composer, ? super Integer, Unit> function5 = i2 != 0 ? null : function3;
            showDivider2 = i3 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2071096564, $dirty2, -1, "com.openminis.app.ui.settings.SettingsChoiceRow (SettingsComponents.kt:497)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1304244285, "C504@21307L7,499@20992L1323:SettingsComponents.kt#jsbuih");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localMibotActive);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(SizeKt.m875heightInVpY3zN4$default(modifierFillMaxWidth$default, ((Boolean) objConsume2).booleanValue() ? Dp.m7946constructorimpl(48) : Dp.m7946constructorimpl(56), 0.0f, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, onSelect), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                $composer$iv = $composer3;
            } else {
                $composer$iv = $composer3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i7 = ((384 >> 6) & 112) | 6;
                RowScope $this$SettingsChoiceRow_u24lambda_u2414_u24lambda_u2413 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1915955630, "C515@21717L10,516@21777L11,513@21650L211:SettingsComponents.kt#jsbuih");
                $composer3.startReplaceGroup(893088345);
                ComposerKt.sourceInformation($composer3, "510@21568L9,511@21594L29");
                if (function5 != null) {
                    function5.invoke($composer3, Integer.valueOf(($dirty2 >> 9) & 14));
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                function4 = function5;
                $composer2 = $composer3;
                Composer $composer$iv2 = $composer$iv;
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SettingsChoiceRow_u24lambda_u2414_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty2 & 14, 0, 65528);
                $composer3.startReplaceGroup(893099468);
                ComposerKt.sourceInformation($composer3, "519@21934L7");
                if (selected) {
                    ProvidableCompositionLocal<Boolean> localMibotActive2 = ThemeKt.getLocalMibotActive();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    objConsume = $composer3.consume(localMibotActive2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (((Boolean) objConsume).booleanValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                $composer3.endReplaceGroup();
                if (z2) {
                    $composer3.startReplaceGroup(1916344679);
                    ComposerKt.sourceInformation($composer3, "520@21992L15");
                    MibotControlsKt.m9765CheckMarkvlEVYhg(true, 0.0f, false, 0L, $composer3, 6, 14);
                    $composer3.endReplaceGroup();
                } else if (selected) {
                    $composer3.startReplaceGroup(1916447661);
                    ComposerKt.sourceInformation($composer3, "525@22200L11,522@22059L232");
                    IconKt.m2682Iconww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), "Selected", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary(), $composer3, 432, 0);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(1916701365);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(373610892);
                ComposerKt.sourceInformation($composer3, "536@22571L11,531@22355L277");
                if (showDivider2) {
                    Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                    long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f), null, 2, null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i9 = ((384 >> 6) & 112) | 6;
            RowScope $this$SettingsChoiceRow_u24lambda_u2414_u24lambda_u2414 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1915955630, "C515@21717L10,516@21777L11,513@21650L211:SettingsComponents.kt#jsbuih");
            $composer3.startReplaceGroup(893088345);
            ComposerKt.sourceInformation($composer3, "510@21568L9,511@21594L29");
            if (function5 != null) {
                function5.invoke($composer3, Integer.valueOf(($dirty2 >> 9) & 14));
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            function4 = function5;
            $composer2 = $composer3;
            Composer $composer$iv3 = $composer$iv;
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$SettingsChoiceRow_u24lambda_u2414_u24lambda_u2414, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty2 & 14, 0, 65528);
            $composer3.startReplaceGroup(893099468);
            ComposerKt.sourceInformation($composer3, "519@21934L7");
            if (selected) {
                ProvidableCompositionLocal<Boolean> localMibotActive3 = ThemeKt.getLocalMibotActive();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                objConsume = $composer3.consume(localMibotActive3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (((Boolean) objConsume).booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            $composer3.endReplaceGroup();
            if (z2) {
                $composer3.startReplaceGroup(1916344679);
                ComposerKt.sourceInformation($composer3, "520@21992L15");
                MibotControlsKt.m9765CheckMarkvlEVYhg(true, 0.0f, false, 0L, $composer3, 6, 14);
                $composer3.endReplaceGroup();
            } else if (selected) {
                $composer3.startReplaceGroup(1916447661);
                ComposerKt.sourceInformation($composer3, "525@22200L11,522@22059L232");
                IconKt.m2682Iconww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), "Selected", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary(), $composer3, 432, 0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1916701365);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(373610892);
            ComposerKt.sourceInformation($composer3, "536@22571L11,531@22355L277");
            if (showDivider2) {
                Modifier modifierM873height3ABfNKs2 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
                long outlineVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs2, Color.m5201copywmQWz5c(outlineVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant2) : 0.0f), null, 2, null), $composer3, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv3);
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
            final Function2<? super Composer, ? super Integer, Unit> function6 = function4;
            final boolean z3 = showDivider2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsChoiceRow$lambda$15(title, selected, onSelect, function6, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SettingsCardBlock(Modifier modifier, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(694469291);
        ComposerKt.sourceInformation($composer2, "C(SettingsCardBlock)P(1)551@22918L156:SettingsComponents.kt#jsbuih");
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
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(694469291, $dirty, -1, "com.openminis.app.ui.settings.SettingsCardBlock (SettingsComponents.kt:550)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(modifier3, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12)), 0.0f, 1, null);
            int $changed$iv = ($dirty << 6) & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier4 = modifier3;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            content.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsComponentsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsComponentsKt.SettingsCardBlock$lambda$16(modifier2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
