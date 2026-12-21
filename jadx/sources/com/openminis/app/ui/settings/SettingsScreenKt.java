package com.openminis.app.ui.settings;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.automirrored.outlined.SendKt;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.BackupKt;
import androidx.compose.material.icons.outlined.BarChartKt;
import androidx.compose.material.icons.outlined.BatteryFullKt;
import androidx.compose.material.icons.outlined.BugReportKt;
import androidx.compose.material.icons.outlined.DashboardKt;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.DnsKt;
import androidx.compose.material.icons.outlined.EmailKt;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.FolderSharedKt;
import androidx.compose.material.icons.outlined.GroupsKt;
import androidx.compose.material.icons.outlined.HandymanKt;
import androidx.compose.material.icons.outlined.Inventory2Kt;
import androidx.compose.material.icons.outlined.LanKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material.icons.outlined.PaletteKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.RouterKt;
import androidx.compose.material.icons.outlined.SettingsKt;
import androidx.compose.material.icons.outlined.ShieldKt;
import androidx.compose.material.icons.outlined.TerminalKt;
import androidx.compose.material.icons.outlined.VpnLockKt;
import androidx.compose.material.icons.outlined.WallpaperKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.HeadlessRenderHost;
import com.openminis.app.diagnostics.LargeAllocProbe;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.ui.chat.HelperUiKt;
import com.openminis.app.ui.components.InAppBrowserLauncherKt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aÅ\u0003\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010 \u001a+\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010'\u001a\b\u0010(\u001a\u00020%H\u0002\u001a\b\u0010)\u001a\u00020%H\u0002\u001a4\u0010*\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010%2\u0011\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b-H\u0003¢\u0006\u0002\u0010.\u001aS\u0010/\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u0010$\u001a\u00020%2\b\u00102\u001a\u0004\u0018\u00010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u00103\u001a\u00020\u001d2\b\b\u0002\u00104\u001a\u00020\u001dH\u0003¢\u0006\u0004\b5\u00106¨\u00067²\u0006\n\u00108\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"SettingsScreen", "", "onBack", "Lkotlin/Function0;", "onProvidersClick", "onModelGroupsClick", "onRootfsClick", "onBackupClick", "onEnvVarsClick", "onNetworkClick", "onTailscaleClick", "onProxiesClick", "onContainerDnsClick", "onSkillsClick", "onTerminalClick", "onMemoryClick", "onAgentsClick", "onAgentToolsClick", "onMcpClick", "onSoulClick", "onPermissionsClick", "onUsageClick", "onAppearanceClick", "onLogsClick", "onMountedFoldersClick", "onSharedFoldersClick", "onBackgroundClick", "onAboutClick", "showBack", "", "onBackdropClick", "onReportBugClick", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIII)V", "FeedbackSheetItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "buildBugReportUrl", "buildFeedbackMailto", "SettingsSection", "footer", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SettingsItem", "iconColor", "Landroidx/compose/ui/graphics/Color;", "subtitle", "showDivider", "badge", "SettingsItem-oC9nPe0", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/Composer;II)V", "app_githubDebug", "showFeedbackSheet", "updateBadge"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class SettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackSheetItem$lambda$51(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        FeedbackSheetItem(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsItem_oC9nPe0$lambda$59(ImageVector imageVector, long j, String str, String str2, Function0 function0, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        m694SettingsItemoC9nPe0(imageVector, j, str, str2, function0, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$49(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, Function0 function10, Function0 function11, Function0 function12, Function0 function13, Function0 function14, Function0 function15, Function0 function16, Function0 function17, Function0 function18, Function0 function19, Function0 function20, Function0 function21, Function0 function22, Function0 function23, Function0 function24, boolean z, Function0 function25, Function0 function26, int i, int i2, int i3, int i4, Composer composer, int i5) {
        SettingsScreen(function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, z, function25, function26, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsSection$lambda$54(String str, String str2, Function2 function2, int i, int i2, Composer composer, int i3) {
        SettingsSection(str, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen(final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function0<Unit> function7, Function0<Unit> function8, Function0<Unit> function9, Function0<Unit> function10, Function0<Unit> function11, Function0<Unit> function12, Function0<Unit> function13, Function0<Unit> function14, Function0<Unit> function15, Function0<Unit> function16, Function0<Unit> function17, Function0<Unit> function18, Function0<Unit> function19, Function0<Unit> function20, Function0<Unit> function21, Function0<Unit> function22, Function0<Unit> function23, Function0<Unit> function24, boolean showBack, Function0<Unit> function25, Function0<Unit> function26, Composer $composer, final int $changed, final int $changed1, final int $changed2, final int i) {
        Function0<Unit> function27;
        Function0<Unit> function28;
        Function0<Unit> function29;
        Function0<Unit> function30;
        Function0<Unit> function31;
        Function0<Unit> function32;
        Function0<Unit> function33;
        Function0<Unit> function34;
        Function0<Unit> function35;
        Function0<Unit> function36;
        Function0<Unit> function37;
        Function0<Unit> function38;
        Function0<Unit> function39;
        Function0<Unit> function40;
        Function0<Unit> function41;
        Function0<Unit> function42;
        Function0<Unit> function43;
        Function0<Unit> function44;
        Function0<Unit> function45;
        Function0<Unit> function46;
        Function0<Unit> function47;
        Function0<Unit> function48;
        Function0<Unit> function49;
        Function0<Unit> function50;
        Function0<Unit> function51;
        Function0<Unit> function52;
        Function0<Unit> function53;
        Function0<Unit> function54;
        Function0<Unit> function55;
        Function0<Unit> function56;
        Function0<Unit> function57;
        Function0<Unit> function58;
        Function0<Unit> function59;
        Function0<Unit> function60;
        Function0<Unit> function61;
        Function0<Unit> function62;
        Function0<Unit> function63;
        boolean showBack2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onProvidersClick");
        Intrinsics.checkNotNullParameter(function2, "onModelGroupsClick");
        Composer $composer2 = $composer.startRestartGroup(1464798723);
        ComposerKt.sourceInformation($composer2, "C(SettingsScreen)P(4,17,13,20,7,9,15,24,18,8,22,25,12,2,1,11,23,16,26,3,10,14,21,6!1,27)86@4154L2,87@4190L2,88@4227L2,90@4336L2,92@4442L2,93@4479L2,94@4521L2,95@4557L2,96@4595L2,97@4631L2,99@4753L2,100@4793L2,103@4981L2,107@5189L2,108@5230L2,109@5265L2,110@5305L2,111@5339L2,114@5497L2,117@5671L2,121@5887L2,125@6116L2,132@6390L7,133@6427L34,135@6493L560,150@7061L14111,134@6466L14706,434@21247L29,434@21278L1196,434@21211L1263:SettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        int $dirty2 = $changed2;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 16384 : 8192;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function5) ? 131072 : 65536;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function6) ? 1048576 : 524288;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changedInstance(function7) ? 8388608 : 4194304;
        }
        int i7 = i & 256;
        if (i7 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function8) ? 67108864 : 33554432;
        }
        int i8 = i & 512;
        if (i8 != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function9) ? 536870912 : 268435456;
        }
        int i9 = i & 1024;
        if (i9 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function10) ? 4 : 2;
        }
        int i10 = i & HeadlessRenderHost.MAX_EDGE_PX;
        if (i10 != 0) {
            $dirty1 |= 384;
        } else if (($changed1 & 384) == 0) {
            $dirty1 |= $composer2.changedInstance(function12) ? 256 : 128;
        }
        int i11 = i & ResourceWatermark.TASK_SCAN_CAP;
        if (i11 != 0) {
            $dirty1 |= 3072;
        } else if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer2.changedInstance(function13) ? 2048 : 1024;
        }
        int i12 = i & 16384;
        if (i12 != 0) {
            $dirty1 |= 24576;
        } else if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer2.changedInstance(function14) ? 16384 : 8192;
        }
        int i13 = i & 32768;
        if (i13 != 0) {
            $dirty1 |= 196608;
        } else if (($changed1 & 196608) == 0) {
            $dirty1 |= $composer2.changedInstance(function15) ? 131072 : 65536;
        }
        int i14 = i & 65536;
        if (i14 != 0) {
            $dirty1 |= 1572864;
        } else if (($changed1 & 1572864) == 0) {
            $dirty1 |= $composer2.changedInstance(function16) ? 1048576 : 524288;
        }
        int i15 = i & 131072;
        if (i15 != 0) {
            $dirty1 |= 12582912;
        } else if (($changed1 & 12582912) == 0) {
            $dirty1 |= $composer2.changedInstance(function17) ? 8388608 : 4194304;
        }
        int i16 = i & 262144;
        if (i16 != 0) {
            $dirty1 |= 100663296;
            function27 = function18;
        } else if (($changed1 & 100663296) == 0) {
            function27 = function18;
            $dirty1 |= $composer2.changedInstance(function27) ? 67108864 : 33554432;
        } else {
            function27 = function18;
        }
        int i17 = i & LargeAllocProbe.NOTABLE_BYTES;
        if (i17 != 0) {
            $dirty1 |= 805306368;
        } else if (($changed1 & 805306368) == 0) {
            $dirty1 |= $composer2.changedInstance(function19) ? 536870912 : 268435456;
        }
        int i18 = i & 1048576;
        if (i18 != 0) {
            $dirty2 |= 6;
        } else if (($changed2 & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(function20) ? 4 : 2;
        }
        int i19 = i & 2097152;
        if (i19 != 0) {
            $dirty2 |= 48;
        } else if (($changed2 & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(function21) ? 32 : 16;
        }
        int i20 = i & 4194304;
        if (i20 != 0) {
            $dirty2 |= 384;
        } else if (($changed2 & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function22) ? 256 : 128;
        }
        int i21 = i & 8388608;
        if (i21 != 0) {
            $dirty2 |= 3072;
        } else if (($changed2 & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function23) ? 2048 : 1024;
        }
        int i22 = i & 16777216;
        if (i22 != 0) {
            $dirty2 |= 24576;
        } else if (($changed2 & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function24) ? 16384 : 8192;
        }
        int i23 = i & 33554432;
        if (i23 != 0) {
            $dirty2 |= 196608;
        } else if (($changed2 & 196608) == 0) {
            $dirty2 |= $composer2.changed(showBack) ? 131072 : 65536;
        }
        int i24 = i & 67108864;
        if (i24 != 0) {
            $dirty2 |= 1572864;
            function28 = function25;
        } else if (($changed2 & 1572864) == 0) {
            function28 = function25;
            $dirty2 |= $composer2.changedInstance(function28) ? 1048576 : 524288;
        } else {
            function28 = function25;
        }
        int i25 = i & 134217728;
        if (i25 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed2 & 12582912) == 0) {
            $dirty2 |= $composer2.changedInstance(function26) ? 8388608 : 4194304;
        }
        int $dirty3 = $dirty2;
        if ((306783379 & $dirty) == 306783378 && (306783363 & $dirty1) == 306783362 && ($dirty3 & 4793491) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function29 = function3;
            function53 = function4;
            function31 = function5;
            function32 = function6;
            function33 = function7;
            function34 = function8;
            function35 = function9;
            function56 = function10;
            function37 = function11;
            function57 = function12;
            function58 = function13;
            function59 = function14;
            function60 = function15;
            function55 = function16;
            function43 = function17;
            function62 = function19;
            function46 = function20;
            function47 = function21;
            function48 = function22;
            function51 = function23;
            function52 = function24;
            showBack2 = showBack;
            function63 = function26;
            function61 = function28;
            function54 = function27;
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(322949208);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function29 = (Function0) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function29 = function3;
            }
            if (i3 != 0) {
                $composer2.startReplaceGroup(322950360);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                function30 = (Function0) it$iv2;
                $composer2.endReplaceGroup();
            } else {
                function30 = function4;
            }
            if (i4 != 0) {
                $composer2.startReplaceGroup(322951544);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda9
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                function31 = (Function0) it$iv3;
                $composer2.endReplaceGroup();
            } else {
                function31 = function5;
            }
            if (i5 != 0) {
                $composer2.startReplaceGroup(322955032);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                function32 = (Function0) it$iv4;
                $composer2.endReplaceGroup();
            } else {
                function32 = function6;
            }
            if (i6 != 0) {
                $composer2.startReplaceGroup(322958424);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                function33 = (Function0) it$iv5;
                $composer2.endReplaceGroup();
            } else {
                function33 = function7;
            }
            if (i7 != 0) {
                $composer2.startReplaceGroup(322959608);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                function34 = (Function0) it$iv6;
                $composer2.endReplaceGroup();
            } else {
                function34 = function8;
            }
            if (i8 != 0) {
                $composer2.startReplaceGroup(322960952);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv7 = value$iv7;
                }
                function35 = (Function0) it$iv7;
                $composer2.endReplaceGroup();
            } else {
                function35 = function9;
            }
            if (i9 != 0) {
                $composer2.startReplaceGroup(322962104);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                function36 = (Function0) it$iv8;
                $composer2.endReplaceGroup();
            } else {
                function36 = function10;
            }
            if ((i & 2048) != 0) {
                $composer2.startReplaceGroup(322963320);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                }
                function37 = (Function0) it$iv9;
                $composer2.endReplaceGroup();
            } else {
                function37 = function11;
            }
            if (i10 != 0) {
                $composer2.startReplaceGroup(322964472);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda17
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv10 = value$iv10;
                }
                function38 = (Function0) it$iv10;
                $composer2.endReplaceGroup();
            } else {
                function38 = function12;
            }
            if (i11 != 0) {
                $composer2.startReplaceGroup(322968376);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda20
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv11 = value$iv11;
                }
                function39 = (Function0) it$iv11;
                $composer2.endReplaceGroup();
            } else {
                function39 = function13;
            }
            if (i12 != 0) {
                $composer2.startReplaceGroup(322969656);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv12 = $composer2.rememberedValue();
                if (it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda21
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    it$iv12 = value$iv12;
                }
                function40 = (Function0) it$iv12;
                $composer2.endReplaceGroup();
            } else {
                function40 = function14;
            }
            if (i13 != 0) {
                $composer2.startReplaceGroup(322975672);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv13 = $composer2.rememberedValue();
                if (it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    it$iv13 = value$iv13;
                }
                function41 = (Function0) it$iv13;
                $composer2.endReplaceGroup();
            } else {
                function41 = function15;
            }
            if (i14 != 0) {
                $composer2.startReplaceGroup(322982328);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv14 = $composer2.rememberedValue();
                if (it$iv14 == Composer.Companion.getEmpty()) {
                    Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv14);
                    it$iv14 = value$iv14;
                }
                function42 = (Function0) it$iv14;
                $composer2.endReplaceGroup();
            } else {
                function42 = function16;
            }
            if (i15 != 0) {
                $composer2.startReplaceGroup(322983640);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv15 = $composer2.rememberedValue();
                if (it$iv15 == Composer.Companion.getEmpty()) {
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv15);
                    it$iv15 = value$iv15;
                }
                function43 = (Function0) it$iv15;
                $composer2.endReplaceGroup();
            } else {
                function43 = function17;
            }
            if (i16 != 0) {
                $composer2.startReplaceGroup(322984760);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv16 = $composer2.rememberedValue();
                if (it$iv16 == Composer.Companion.getEmpty()) {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda25
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    it$iv16 = value$iv16;
                }
                function44 = (Function0) it$iv16;
                $composer2.endReplaceGroup();
            } else {
                function44 = function18;
            }
            if (i17 != 0) {
                $composer2.startReplaceGroup(322986040);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv17 = $composer2.rememberedValue();
                if (it$iv17 == Composer.Companion.getEmpty()) {
                    Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda26
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv17);
                    it$iv17 = value$iv17;
                }
                function45 = (Function0) it$iv17;
                $composer2.endReplaceGroup();
            } else {
                function45 = function19;
            }
            if (i18 != 0) {
                $composer2.startReplaceGroup(322987128);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv18 = $composer2.rememberedValue();
                if (it$iv18 == Composer.Companion.getEmpty()) {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv18);
                    it$iv18 = value$iv18;
                }
                function46 = (Function0) it$iv18;
                $composer2.endReplaceGroup();
            } else {
                function46 = function20;
            }
            if (i19 != 0) {
                $composer2.startReplaceGroup(322992184);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv19 = $composer2.rememberedValue();
                if (it$iv19 == Composer.Companion.getEmpty()) {
                    Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv19);
                    it$iv19 = value$iv19;
                }
                function47 = (Function0) it$iv19;
                $composer2.endReplaceGroup();
            } else {
                function47 = function21;
            }
            if (i20 != 0) {
                $composer2.startReplaceGroup(322997752);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv20 = $composer2.rememberedValue();
                if (it$iv20 == Composer.Companion.getEmpty()) {
                    Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv20);
                    it$iv20 = value$iv20;
                }
                function48 = (Function0) it$iv20;
                $composer2.endReplaceGroup();
            } else {
                function48 = function22;
            }
            if (i21 != 0) {
                $composer2.startReplaceGroup(323004664);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv21 = $composer2.rememberedValue();
                if (it$iv21 == Composer.Companion.getEmpty()) {
                    Object value$iv21 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv21);
                    it$iv21 = value$iv21;
                }
                function49 = (Function0) it$iv21;
                $composer2.endReplaceGroup();
            } else {
                function49 = function23;
            }
            if (i22 != 0) {
                $composer2.startReplaceGroup(323011992);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv22 = $composer2.rememberedValue();
                if (it$iv22 == Composer.Companion.getEmpty()) {
                    Object value$iv22 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv22);
                    it$iv22 = value$iv22;
                }
                function50 = (Function0) it$iv22;
                $composer2.endReplaceGroup();
            } else {
                function50 = function24;
            }
            final boolean showBack3 = i23 != 0 ? true : showBack;
            Function0<Unit> function64 = i24 != 0 ? null : function25;
            Function0<Unit> function65 = i25 != 0 ? null : function26;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1464798723, $dirty, $dirty1, "com.openminis.app.ui.settings.SettingsScreen (SettingsScreen.kt:131)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            $composer2.startReplaceGroup(323021976);
            ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
            Object it$iv23 = $composer2.rememberedValue();
            if (it$iv23 == Composer.Companion.getEmpty()) {
                Object value$iv23 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv23);
                it$iv23 = value$iv23;
            }
            final MutableState showFeedbackSheet$delegate = (MutableState) it$iv23;
            $composer2.endReplaceGroup();
            final Function0<Unit> function66 = function65;
            final Function0<Unit> function67 = function44;
            final Function0<Unit> function68 = function45;
            final Function0<Unit> function69 = function64;
            final Function0<Unit> function70 = function40;
            final Function0<Unit> function71 = function39;
            final Function0<Unit> function72 = function36;
            final Function0<Unit> function73 = function42;
            final Function0<Unit> function74 = function38;
            final Function0<Unit> function75 = function41;
            final Function0 function76 = function31;
            final Function0 function77 = function29;
            final Function0 function78 = function48;
            final Function0 function79 = function47;
            final Function0 function80 = function30;
            final Function0 function81 = function32;
            final Function0 function82 = function33;
            final Function0 function83 = function34;
            final Function0 function84 = function35;
            final Function0 function85 = function43;
            final Function0 function86 = function49;
            final Function0 function87 = function46;
            final Function0 function88 = function50;
            Function0<Unit> function89 = function45;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-295337025, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt.SettingsScreen.23
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed3) {
                    ComposerKt.sourceInformation($composer3, "C138@6644L384,136@6523L520:SettingsScreen.kt#jsbuih");
                    if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-295337025, $changed3, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous> (SettingsScreen.kt:136)");
                        }
                        Function2<Composer, Integer, Unit> function2M396getLambda1$app_githubDebug = ComposableSingletons$SettingsScreenKt.INSTANCE.m396getLambda1$app_githubDebug();
                        final boolean z = showBack3;
                        final Function0<Unit> function90 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M396getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1677947513, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt.SettingsScreen.23.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C140@6706L282:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1677947513, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:139)");
                                    }
                                    if (z) {
                                        IconButtonKt.IconButton(function90, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$SettingsScreenKt.INSTANCE.m397getLambda2$app_githubDebug(), $composer4, 196608, 30);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), (Function3) null, 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer3, 390, 250);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-2106712108, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt.SettingsScreen.24
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(PaddingValues padding, Composer $composer3, int $changed3) {
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    ComposerKt.sourceInformation($composer3, "C155@7219L21,151@7082L14084:SettingsScreen.kt#jsbuih");
                    int $dirty4 = $changed3;
                    if (($changed3 & 6) == 0) {
                        $dirty4 |= $composer3.changed(padding) ? 4 : 2;
                    }
                    if (($dirty4 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2106712108, $dirty4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous> (SettingsScreen.kt:151)");
                        }
                        Modifier modifier$iv = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        final Function0<Unit> function90 = function66;
                        final Function0<Unit> function91 = function1;
                        final Function0<Unit> function92 = function2;
                        final Function0<Unit> function93 = function67;
                        final Function0<Unit> function94 = function68;
                        final Function0<Unit> function95 = function69;
                        final Function0<Unit> function96 = function70;
                        final Function0<Unit> function97 = function71;
                        final Function0<Unit> function98 = function72;
                        final Function0<Unit> function99 = function73;
                        final Function0<Unit> function100 = function74;
                        final Function0<Unit> function101 = function75;
                        final Function0<Unit> function102 = function76;
                        final Function0<Unit> function103 = function77;
                        final Function0<Unit> function104 = function78;
                        final Function0<Unit> function105 = function79;
                        final Function0<Unit> function106 = function80;
                        final Function0<Unit> function107 = function81;
                        final Function0<Unit> function108 = function82;
                        final Function0<Unit> function109 = function83;
                        final Function0<Unit> function110 = function84;
                        final Function0<Unit> function111 = function85;
                        final Function0<Unit> function112 = function86;
                        final Function0<Unit> function113 = function87;
                        Function0<Unit> function114 = function88;
                        Context context2 = context;
                        MutableState<Boolean> mutableState = showFeedbackSheet$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                        int i26 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i27 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -958676271, "C159@7343L55,160@7425L62,161@7503L1196,158@7302L1397,187@8769L52,187@8823L970,187@8745L1048,233@11227L55,233@11284L3129,233@11203L3210,293@14480L49,293@14531L1597,293@14456L1672,328@16389L38,328@16429L1345,328@16365L1409,361@17845L53,361@17900L442,361@17821L521,374@18451L42,375@18520L42,376@18578L423,373@18410L591,388@19065L46,388@19113L426,388@19041L498,400@19604L47,400@19653L1459,400@19580L1532,429@21126L30:SettingsScreen.kt#jsbuih");
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_llm_providers, $composer3, 0), StringResources_androidKt.stringResource(R.string.settings_section_llm_providers_footer, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(1251530335, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C165@7679L50,166@7762L59,162@7521L367,172@8067L46,173@8146L55,169@7905L365,179@8449L45,180@8527L54,176@8287L398:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1251530335, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:162)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(LockKt.getLock(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_manage_providers, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_manage_providers_subtitle, $composer4, 0), function91, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(SettingsKt.getSettings(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_model_groups, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_model_groups_subtitle, $composer4, 0), function92, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(BarChartKt.getBarChart(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_token_usage, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_token_usage_subtitle, $composer4, 0), function93, false, false, $composer4, 196608, 64);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 0);
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_appearance, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(235932886, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C191@9003L52,192@9088L53,188@8841L427,200@9512L45,201@9594L48,197@9336L425:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(235932886, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:188)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(PaletteKt.getPalette(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_section_appearance, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_appearance_subtitle, $composer4, 0), function94, function95 != null, false, $composer4, 0, 64);
                                    if (function95 != null) {
                                        SettingsScreenKt.m694SettingsItemoC9nPe0(WallpaperKt.getWallpaper(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.glass_backdrop_title, $composer4, 0), StringResources_androidKt.stringResource(R.string.glass_backdrop_subtitle, $composer4, 0), function95, false, false, $composer4, 196608, 64);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 2);
                        $composer3.startReplaceGroup(-1000687389);
                        ComposerKt.sourceInformation($composer3, "210@9944L47,210@9993L456,210@9920L529");
                        if (function90 != null) {
                            SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.glass_section_feedback, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(1122411002, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$3
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed4) {
                                    ComposerKt.sourceInformation($composer4, "C214@10187L41,215@10265L46,211@10015L416:SettingsScreen.kt#jsbuih");
                                    if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1122411002, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:211)");
                                        }
                                        SettingsScreenKt.m694SettingsItemoC9nPe0(BugReportKt.getBugReport(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getBad-0d7_KjU(), StringResources_androidKt.stringResource(R.string.glass_report_bug, $composer4, 0), StringResources_androidKt.stringResource(R.string.glass_report_bug_desc, $composer4, 0), function90, false, false, $composer4, 196608, 64);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 384, 2);
                        }
                        $composer3.endReplaceGroup();
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_agent_runtime, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-306923881, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$4
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C238@11552L45,239@11630L54,235@11389L363,245@11939L40,246@12012L49,242@11769L356,252@12305L40,253@12378L49,249@12142L349,260@12740L38,261@12811L47,257@12577L343,267@13102L40,268@13175L49,264@12937L351,278@13815L37,279@13885L46,275@13651L341,285@14167L42,286@14242L51,282@14009L390:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-306923881, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:235)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(HandymanKt.getHandyman(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_agent_tools, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_agent_tools_subtitle, $composer4, 0), function96, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(GroupsKt.getGroups(Icons.Outlined.INSTANCE), HelperUiKt.getHelperAccentStatic(), StringResources_androidKt.stringResource(R.string.settings_agents, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_agents_subtitle, $composer4, 0), function97, false, false, $composer4, 48, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(ExtensionKt.getExtension(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_skills, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_skills_subtitle, $composer4, 0), function98, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getWarn-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_soul, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_soul_subtitle, $composer4, 0), function99, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(PsychologyKt.getPsychology(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_memory, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_memory_subtitle, $composer4, 0), function100, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(DashboardKt.getDashboard(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_mcp, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_mcp_subtitle, $composer4, 0), function101, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(TerminalKt.getTerminal(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getOk-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_env_vars, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_env_vars_subtitle, $composer4, 0), function102, false, false, $composer4, 196608, 64);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 2);
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_storage, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-849780648, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$5
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C297@14713L49,298@14795L50,294@14549L360,304@15082L48,305@15163L57,301@14926L365,311@15472L56,312@15561L65,308@15308L390,318@15871L48,319@15952L57,315@15715L399:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-849780648, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:294)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(Inventory2Kt.getInventory2(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_section_storage, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_storage_subtitle, $composer4, 0), function103, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(FolderKt.getFolder(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getOk-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_shared_folders, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_shared_folders_subtitle, $composer4, 0), function104, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(FolderSharedKt.getFolderShared(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getWarn-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_mount_external_folders, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_mount_external_folders_subtitle, $composer4, 0), function105, false, false, $composer4, 0, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(BackupKt.getBackup(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getOk-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_backup_restore, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_backup_restore_subtitle, $composer4, 0), function106, false, false, $composer4, 196608, 64);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 2);
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.network_title, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1392637415, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$6
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C332@16604L46,329@16447L305,339@16931L42,336@16769L308,346@17252L40,343@17094L300,353@17566L46,350@17411L349:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1392637415, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:329)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(LanKt.getLan(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.network_routing_title, $composer4, 0), null, function107, false, false, $composer4, 3072, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(VpnLockKt.getVpnLock(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.network_tailscale, $composer4, 0), null, function108, false, false, $composer4, 3072, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(RouterKt.getRouter(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getWarn-0d7_KjU(), StringResources_androidKt.stringResource(R.string.network_proxies, $composer4, 0), null, function109, false, false, $composer4, 3072, 96);
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(DnsKt.getDns(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getInk2-0d7_KjU(), StringResources_androidKt.stringResource(R.string.network_container_dns, $composer4, 0), null, function110, false, false, $composer4, 199680, 64);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 2);
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_permissions, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1935494182, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$7
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C365@18078L53,366@18164L54,362@17918L410:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1935494182, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:362)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(ShieldKt.getShield(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_section_permissions, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_permissions_subtitle, $composer4, 0), function111, false, false, $composer4, 196608, 64);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 2);
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.bg_section_header, $composer3, 0), StringResources_androidKt.stringResource(R.string.bg_section_footer, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(1816616347, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$8
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C380@18759L42,381@18834L44,377@18596L391:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1816616347, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:377)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(BatteryFullKt.getBatteryFull(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getWarn-0d7_KjU(), StringResources_androidKt.stringResource(R.string.bg_section_header, $composer4, 0), StringResources_androidKt.stringResource(R.string.bg_section_subtitle, $composer4, 0), function112, false, false, $composer4, 196608, 64);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 0);
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_logs, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(1273759580, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$9
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed4) {
                                ComposerKt.sourceInformation($composer4, "C392@19296L46,393@19375L47,389@19131L394:SettingsScreen.kt#jsbuih");
                                if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1273759580, $changed4, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:389)");
                                    }
                                    SettingsScreenKt.m694SettingsItemoC9nPe0(DescriptionKt.getDescription(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_section_logs, $composer4, 0), StringResources_androidKt.stringResource(R.string.settings_logs_subtitle, $composer4, 0), function113, false, false, $composer4, 196608, 64);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 2);
                        SettingsScreenKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_section_about, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(730902813, true, new SettingsScreenKt$SettingsScreen$24$1$10(function114, context2, mutableState), $composer3, 54), $composer3, 384, 2);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer3, 6);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
            }, $composer2, 54), $composer2, 805306416, 509);
            if (SettingsScreen$lambda$45(showFeedbackSheet$delegate)) {
                $composer2.startReplaceGroup(323496211);
                ComposerKt.sourceInformation($composer2, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv24 = $composer2.rememberedValue();
                if (it$iv24 == Composer.Companion.getEmpty()) {
                    Object value$iv24 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$48$lambda$47(showFeedbackSheet$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv24);
                    it$iv24 = value$iv24;
                }
                $composer2.endReplaceGroup();
                ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) it$iv24, (Modifier) null, (SheetState) null, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-1514667509, true, new AnonymousClass26(context, showFeedbackSheet$delegate), $composer2, 54), $composer2, 6, 384, 4094);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function51 = function49;
            function52 = function50;
            function53 = function30;
            function54 = function44;
            function55 = function42;
            function56 = function36;
            function57 = function38;
            function58 = function39;
            function59 = function40;
            function60 = function41;
            function61 = function64;
            function62 = function89;
            function63 = function65;
            showBack2 = showBack3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function90 = function29;
            final Function0<Unit> function91 = function53;
            final Function0<Unit> function92 = function31;
            final Function0<Unit> function93 = function32;
            final Function0<Unit> function94 = function33;
            final Function0<Unit> function95 = function34;
            final Function0<Unit> function96 = function35;
            final Function0<Unit> function97 = function56;
            final Function0<Unit> function98 = function37;
            final Function0<Unit> function99 = function57;
            final Function0<Unit> function100 = function58;
            final Function0<Unit> function101 = function59;
            final Function0<Unit> function102 = function60;
            final Function0<Unit> function103 = function55;
            final Function0<Unit> function104 = function43;
            final Function0<Unit> function105 = function54;
            final Function0<Unit> function106 = function62;
            final Function0<Unit> function107 = function46;
            final Function0<Unit> function108 = function47;
            final Function0<Unit> function109 = function48;
            final Function0<Unit> function110 = function51;
            final Function0<Unit> function111 = function52;
            final boolean z = showBack2;
            final Function0<Unit> function112 = function61;
            final Function0<Unit> function113 = function63;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$49(function0, function1, function2, function90, function91, function92, function93, function94, function95, function96, function97, function98, function99, function100, function101, function102, function103, function104, function105, function106, function107, function108, function109, function110, function111, z, function112, function113, $changed, $changed1, $changed2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean SettingsScreen$lambda$45(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsScreen$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$26, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass26 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $showFeedbackSheet$delegate;

        AnonymousClass26(Context context, MutableState<Boolean> mutableState) {
            this.$context = context;
            this.$showFeedbackSheet$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C435@21292L1172:SettingsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1514667509, $changed, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous> (SettingsScreen.kt:435)");
                }
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24), 7, (Object) null);
                final Context context = this.$context;
                final MutableState<Boolean> mutableState = this.$showFeedbackSheet$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -945124497, "C438@21462L54,439@21548L143,436@21362L348,446@21835L51,447@21918L156,444@21727L366,454@22206L48,455@22286L145,452@22110L340:SettingsScreen.kt#jsbuih");
                ImageVector bugReport = BugReportKt.getBugReport(Icons.Outlined.INSTANCE);
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_submit_github_issues, $composer, 0);
                $composer.startReplaceGroup(-1000314205);
                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(context);
                Object value$iv = $composer.rememberedValue();
                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$26$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return SettingsScreenKt.AnonymousClass26.invoke$lambda$6$lambda$1$lambda$0(context, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                SettingsScreenKt.FeedbackSheetItem(bugReport, strStringResource, (Function0) value$iv, $composer, 0);
                ImageVector send = SendKt.getSend(Icons.AutoMirrored.Outlined.INSTANCE);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_feedback_telegram, $composer, 0);
                $composer.startReplaceGroup(-1000302352);
                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(context);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$26$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return SettingsScreenKt.AnonymousClass26.invoke$lambda$6$lambda$3$lambda$2(context, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer.endReplaceGroup();
                SettingsScreenKt.FeedbackSheetItem(send, strStringResource2, (Function0) it$iv, $composer, 0);
                ImageVector email = EmailKt.getEmail(Icons.Outlined.INSTANCE);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.settings_feedback_email, $composer, 0);
                $composer.startReplaceGroup(-1000290587);
                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance(context);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$26$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return SettingsScreenKt.AnonymousClass26.invoke$lambda$6$lambda$5$lambda$4(context, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer.endReplaceGroup();
                SettingsScreenKt.FeedbackSheetItem(email, strStringResource3, (Function0) it$iv2, $composer, 0);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(Context $context, MutableState $showFeedbackSheet$delegate) {
            SettingsScreenKt.SettingsScreen$lambda$46($showFeedbackSheet$delegate, false);
            InAppBrowserLauncherKt.openExternalUrl($context, SettingsScreenKt.buildBugReportUrl());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(Context $context, MutableState $showFeedbackSheet$delegate) {
            SettingsScreenKt.SettingsScreen$lambda$46($showFeedbackSheet$delegate, false);
            InAppBrowserLauncherKt.openExternalUrl($context, "https://t.me/+2NzhOJuzRyI1YmM1");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(Context $context, MutableState $showFeedbackSheet$delegate) {
            SettingsScreenKt.SettingsScreen$lambda$46($showFeedbackSheet$delegate, false);
            InAppBrowserLauncherKt.openExternalUrl($context, SettingsScreenKt.buildFeedbackMailto());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$48$lambda$47(MutableState $showFeedbackSheet$delegate) {
        SettingsScreen$lambda$46($showFeedbackSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x0269  */
    public static final void FeedbackSheetItem(final ImageVector icon, String title, Function0<Unit> function0, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        final int i;
        Composer $composer2;
        final Function0<Unit> function1;
        final String str;
        Composer $composer3 = $composer.startRestartGroup(-559680074);
        ComposerKt.sourceInformation($composer3, "C(FeedbackSheetItem)P(!1,2)471@22602L629:SettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-559680074, $dirty2, -1, "com.openminis.app.ui.settings.FeedbackSheetItem (SettingsScreen.kt:470)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(14));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i3 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -709568518, "C481@22947L11,478@22837L187,484@23033L29,487@23137L10,488@23193L11,485@23071L154:SettingsScreen.kt#jsbuih");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), $composer3, ($dirty2 & 14) | 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
                i = $changed;
                $composer2 = $composer3;
                function1 = function0;
                str = title;
                TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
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
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i5 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -709568518, "C481@22947L11,478@22837L187,484@23033L29,487@23137L10,488@23193L11,485@23071L154:SettingsScreen.kt#jsbuih");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), $composer3, ($dirty2 & 14) | 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
            i = $changed;
            $composer2 = $composer3;
            function1 = function0;
            str = title;
            TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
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
            $composer3.skipToGroupEnd();
            str = title;
            i = $changed;
            $composer2 = $composer3;
            function1 = function0;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.FeedbackSheetItem$lambda$51(icon, str, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildBugReportUrl() throws UnsupportedEncodingException {
        String osVersion = Build.VERSION.RELEASE;
        int sdkInt = Build.VERSION.SDK_INT;
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        String body = StringsKt.trimIndent("\n        ## 📝 Problem Summary\n\n        <!-- Briefly describe the issue you encountered -->\n\n\n        ## 📱 Basic Information\n\n        | Field | Value |\n        |-------|-------|\n        | Platform | Android |\n        | OS Version | Android " + osVersion + " (API " + sdkInt + ") |\n        | Minis Version | 1.0.8 (build 11) |\n        | Device Model | " + manufacturer + " " + model + " |\n\n        ## 🔁 Steps to Reproduce\n\n        1.\n        2.\n        3.\n\n        ## ❌ Error Details\n\n        ```\n        paste error here\n        ```\n\n        ## ✅ Expected Behavior\n\n\n\n        ## 🗂️ Additional Information\n\n    ");
        String encodedBody = URLEncoder.encode(body, "UTF-8");
        String title = URLEncoder.encode("[Bug] ", "UTF-8");
        return "https://github.com/OpenMinis/OpenMinis/issues/new?template=bug_report.md&title=" + title + "&body=" + encodedBody;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildFeedbackMailto() throws UnsupportedEncodingException {
        String body = StringsKt.trimIndent("\n        Please describe your feedback:\n\n\n        ---\n        App Version: 1.0.8 (11)\n        Android Version: " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")\n        Device: " + Build.MANUFACTURER + " " + Build.MODEL + "\n\n        Screenshot (optional): Please attach a screenshot if relevant.\n    ");
        String subject = URLEncoder.encode("Omega Feedback", "UTF-8");
        String encodedBody = URLEncoder.encode(body, "UTF-8");
        return "mailto:dev@openminis.app?subject=" + subject + "&body=" + encodedBody;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:77:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:78:0x041f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0447  */
    public static final void SettingsSection(final String title, String footer, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        String str;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $composer2;
        String footer2;
        Composer $composer3 = $composer.startRestartGroup(434875577);
        ComposerKt.sourceInformation($composer3, "C(SettingsSection)P(2,1)600@26824L1220:SettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            str = footer;
        } else if (($changed & 48) == 0) {
            str = footer;
            $dirty |= $composer3.changed(str) ? 32 : 16;
        } else {
            str = footer;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            footer2 = str;
        } else {
            String footer3 = i2 != 0 ? null : str;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(434875577, $dirty2, -1, "com.openminis.app.ui.settings.SettingsSection (SettingsScreen.kt:599)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(20), 0.0f, 0.0f, 13, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1609410008, "C607@26996L21,608@27053L10,609@27110L11,606@26965L342,621@27585L11,616@27341L321:SettingsScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(title, $composer3, $dirty2 & 14), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 12779568, 0, 65368);
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerLow-0d7_KjU(), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv;
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1507537631, "C623@27643L9:SettingsScreen.kt#jsbuih");
                function2.invoke($composer3, Integer.valueOf(($dirty2 >> 6) & 14));
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-779344818);
                ComposerKt.sourceInformation($composer3, "630@27807L10,631@27867L11,628@27732L296");
                if (footer3 != null) {
                    $composer2 = $composer3;
                    TextKt.Text--4IGK_g(footer3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(20), Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, (($dirty2 >> 3) & 14) | 48, 6, 64504);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                footer2 = footer3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1507537631, "C623@27643L9:SettingsScreen.kt#jsbuih");
            function2.invoke($composer3, Integer.valueOf(($dirty2 >> 6) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-779344818);
            ComposerKt.sourceInformation($composer3, "630@27807L10,631@27867L11,628@27732L296");
            if (footer3 != null) {
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(footer3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(20), Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, (($dirty2 >> 3) & 14) | 48, 6, 64504);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            footer2 = footer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = footer2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsSection$lambda$54(title, str2, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:112:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:113:0x0302  */
    /* JADX WARN: Code duplicated, block: B:116:0x0335  */
    /* JADX WARN: Code duplicated, block: B:119:0x0348  */
    /* JADX WARN: Code duplicated, block: B:120:0x034b  */
    /* JADX WARN: Code duplicated, block: B:124:0x041e  */
    /* JADX WARN: Code duplicated, block: B:127:0x042a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0430  */
    /* JADX WARN: Code duplicated, block: B:131:0x0461  */
    /* JADX WARN: Code duplicated, block: B:135:0x0477 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:142:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:143:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:146:0x0602  */
    /* JADX WARN: Code duplicated, block: B:149:0x0615  */
    /* JADX WARN: Code duplicated, block: B:150:0x0618  */
    /* JADX WARN: Code duplicated, block: B:154:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:157:0x072e  */
    /* JADX WARN: Code duplicated, block: B:160:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:163:0x0825  */
    /* JADX INFO: renamed from: SettingsItem-oC9nPe0, reason: not valid java name */
    public static final void m694SettingsItemoC9nPe0(final ImageVector icon, final long iconColor, final String title, final String subtitle, final Function0<Unit> function0, boolean showDivider, boolean badge, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean badge2;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean showDivider2;
        Alignment.Horizontal horizontalAlignment$iv;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Alignment.Horizontal horizontalAlignment$iv2;
        Composer $composer3 = $composer.startRestartGroup(-824357385);
        ComposerKt.sourceInformation($composer3, "C(SettingsItem)P(1,2:c#ui.graphics.Color,6,5,3,4)654@28501L2436:SettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(iconColor) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(title) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(subtitle) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= 196608;
            z = showDivider;
        } else if ((196608 & $changed) == 0) {
            z = showDivider;
            $dirty |= $composer3.changed(z) ? 131072 : 65536;
        } else {
            z = showDivider;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty |= 1572864;
            badge2 = badge;
        } else if ((1572864 & $changed) == 0) {
            badge2 = badge;
            $dirty |= $composer3.changed(badge2) ? 1048576 : LargeAllocProbe.NOTABLE_BYTES;
        } else {
            badge2 = badge;
        }
        if ((599187 & $dirty) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            showDivider2 = z;
            $composer2 = $composer3;
        } else {
            boolean showDivider3 = i2 != 0 ? true : z;
            boolean badge3 = i3 != 0 ? false : badge2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-824357385, $dirty, -1, "com.openminis.app.ui.settings.SettingsItem (SettingsScreen.kt:653)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, Alignment.Companion.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1774708730, "C655@28518L2020:SettingsScreen.kt#jsbuih");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                $composer2 = $composer3;
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i7 = ((384 >> 6) & 112) | 6;
                    RowScope $this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u2457 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1699291562, "C663@28846L520,680@29380L29,683@29455L645,710@30417L11,707@30255L273:SettingsScreen.kt#jsbuih");
                    Modifier modifier$iv3 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i9 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -452767810, "C672@29149L203:SettingsScreen.kt#jsbuih");
                    showDivider2 = showDivider3;
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), Color.Companion.getWhite-0d7_KjU(), $composer3, ($dirty & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
                    Modifier modifier$iv4 = RowScope.weight$default($this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u2457, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv4 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        horizontalAlignment$iv2 = horizontalAlignment$iv;
                    } else {
                        horizontalAlignment$iv2 = horizontalAlignment$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i11 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
                        $composer3.startReplaceGroup(-1815699444);
                        ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
                        if (subtitle != null) {
                            TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(2023433123);
                        ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
                        if (badge3) {
                            CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        }
                        $composer3.endReplaceGroup();
                        IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(472955610);
                        ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
                        if (showDivider2) {
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
                        badge2 = badge3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    int i13 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
                    $composer3.startReplaceGroup(-1815699444);
                    ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
                    if (subtitle != null) {
                        TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(2023433123);
                    ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
                    if (badge3) {
                        CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(472955610);
                    ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
                    if (showDivider2) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
                    badge2 = badge3;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i14 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i15 = ((384 >> 6) & 112) | 6;
                RowScope $this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u2458 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1699291562, "C663@28846L520,680@29380L29,683@29455L645,710@30417L11,707@30255L273:SettingsScreen.kt#jsbuih");
                Modifier modifier$iv5 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i16 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i17 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -452767810, "C672@29149L203:SettingsScreen.kt#jsbuih");
                showDivider2 = showDivider3;
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), Color.Companion.getWhite-0d7_KjU(), $composer3, ($dirty & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
                Modifier modifier$iv6 = RowScope.weight$default($this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u2458, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv6 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    horizontalAlignment$iv2 = horizontalAlignment$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i18 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    int i19 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
                    $composer3.startReplaceGroup(-1815699444);
                    ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
                    if (subtitle != null) {
                        TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(2023433123);
                    ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
                    if (badge3) {
                        CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(472955610);
                    ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
                    if (showDivider2) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
                    badge2 = badge3;
                } else {
                    horizontalAlignment$iv2 = horizontalAlignment$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i110 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                int i111 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
                TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
                $composer3.startReplaceGroup(-1815699444);
                ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
                if (subtitle != null) {
                    TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2023433123);
                ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
                if (badge3) {
                    CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(472955610);
                ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
                if (showDivider2) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
                badge2 = badge3;
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
            int i21 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1774708730, "C655@28518L2020:SettingsScreen.kt#jsbuih");
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer2 = $composer3;
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i112 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i113 = ((384 >> 6) & 112) | 6;
                RowScope $this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u2459 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1699291562, "C663@28846L520,680@29380L29,683@29455L645,710@30417L11,707@30255L273:SettingsScreen.kt#jsbuih");
                Modifier modifier$iv8 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i114 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i115 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -452767810, "C672@29149L203:SettingsScreen.kt#jsbuih");
                showDivider2 = showDivider3;
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), Color.Companion.getWhite-0d7_KjU(), $composer3, ($dirty & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
                Modifier modifier$iv9 = RowScope.weight$default($this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u2459, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv9 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    horizontalAlignment$iv2 = horizontalAlignment$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i116 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                    int i117 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
                    $composer3.startReplaceGroup(-1815699444);
                    ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
                    if (subtitle != null) {
                        TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(2023433123);
                    ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
                    if (badge3) {
                        CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(472955610);
                    ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
                    if (showDivider2) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
                    badge2 = badge3;
                } else {
                    horizontalAlignment$iv2 = horizontalAlignment$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv9);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i118 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                int i119 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
                TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
                $composer3.startReplaceGroup(-1815699444);
                ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
                if (subtitle != null) {
                    TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2023433123);
                ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
                if (badge3) {
                    CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(472955610);
                ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
                if (showDivider2) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
                badge2 = badge3;
            } else {
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i1110 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i1111 = ((384 >> 6) & 112) | 6;
            RowScope $this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u24510 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1699291562, "C663@28846L520,680@29380L29,683@29455L645,710@30417L11,707@30255L273:SettingsScreen.kt#jsbuih");
            Modifier modifier$iv10 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30)), iconColor, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv10 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i1112 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i1113 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -452767810, "C672@29149L203:SettingsScreen.kt#jsbuih");
            showDivider2 = showDivider3;
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), Color.Companion.getWhite-0d7_KjU(), $composer3, ($dirty & 14) | 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer3, 6);
            Modifier modifier$iv11 = RowScope.weight$default($this$SettingsItem_oC9nPe0_u24lambda_u2458_u24lambda_u24510, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv11 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                horizontalAlignment$iv2 = horizontalAlignment$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                int i1114 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                int i1115 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
                TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
                $composer3.startReplaceGroup(-1815699444);
                ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
                if (subtitle != null) {
                    TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2023433123);
                ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
                if (badge3) {
                    CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(472955610);
                ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
                if (showDivider2) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
                badge2 = badge3;
            } else {
                horizontalAlignment$iv2 = horizontalAlignment$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            int i1116 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
            int i1117 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -452302996, "C689@29691L10,690@29755L11,687@29609L186:SettingsScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty >> 6) & 14, 0, 65530);
            $composer3.startReplaceGroup(-1815699444);
            ComposerKt.sourceInformation($composer3, "695@29949L10,696@30017L11,693@29856L212");
            if (subtitle != null) {
                TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty >> 9) & 14, 0, 65530);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(2023433123);
            ComposerKt.sourceInformation($composer3, "702@30143L16,703@30176L28");
            if (badge3) {
                CheckUpdateSectionKt.UpdateBadgeDot($composer3, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(472955610);
            ComposerKt.sourceInformation($composer3, "722@30860L11,717@30644L277");
            if (showDivider2) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(58), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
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
            badge2 = badge3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = showDivider2;
            final boolean z3 = badge2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsItem_oC9nPe0$lambda$59(icon, iconColor, title, subtitle, function0, z2, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
