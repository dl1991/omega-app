package com.openminis.app.mibot.sandbox;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.DnsKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.FolderSharedKt;
import androidx.compose.material.icons.outlined.LanKt;
import androidx.compose.material.icons.outlined.RestartAltKt;
import androidx.compose.material.icons.outlined.StorageKt;
import androidx.compose.material.icons.outlined.TerminalKt;
import androidx.compose.material.icons.outlined.TuneKt;
import androidx.compose.material.icons.outlined.ViewInArKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.core.SandboxDoctor;
import com.omegabot.ui.OmegaSandboxInstallKt;
import com.omegabot.ui.OmegaToast;
import com.omegabot.ui.OmegaToastData;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotGridItem;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.network.TailscaleLoginFlow;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsInstallState;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SandboxScreen.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a¿\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0011\u001a\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u0010X\u008a\u0084\u0002"}, d2 = {"SandboxScreen", "", "onBack", "Lkotlin/Function0;", "onTerminal", "onFiles", "onDns", "onNetwork", "onEnvVars", "onMounts", "onShared", "onStorage", "onManage", "onMirrors", "onOpenTerminalCommand", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "formatSize", "b", "", "app_githubDebug", "state", "Lcom/openminis/app/sandbox/RootfsInstallState;", "size", "version", "report", "Lcom/omegabot/core/SandboxDoctor$Report;", "busy"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SandboxScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SandboxScreen$lambda$11(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, Function0 function10, Function1 function11, int i, int i2, int i3, Composer composer, int i4) {
        SandboxScreen(function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SandboxScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:101:0x014d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0154  */
    /* JADX WARN: Code duplicated, block: B:106:0x0158  */
    /* JADX WARN: Code duplicated, block: B:109:0x0161 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x0168  */
    /* JADX WARN: Code duplicated, block: B:115:0x0174  */
    /* JADX WARN: Code duplicated, block: B:121:0x018f  */
    /* JADX WARN: Code duplicated, block: B:123:0x019d  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:141:0x0208  */
    /* JADX WARN: Code duplicated, block: B:144:0x0217  */
    /* JADX WARN: Code duplicated, block: B:147:0x025d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0277  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:155:0x02da  */
    /* JADX WARN: Code duplicated, block: B:156:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:159:0x0310  */
    /* JADX WARN: Code duplicated, block: B:163:0x031c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x0344  */
    /* JADX WARN: Code duplicated, block: B:169:0x0357  */
    /* JADX WARN: Code duplicated, block: B:170:0x0367  */
    /* JADX WARN: Code duplicated, block: B:172:0x0388  */
    /* JADX WARN: Code duplicated, block: B:174:0x038c  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:177:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:179:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:182:0x0431  */
    /* JADX WARN: Code duplicated, block: B:184:0x0435  */
    /* JADX WARN: Code duplicated, block: B:195:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:198:0x053e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0547  */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    /* JADX WARN: Code duplicated, block: B:96:0x013f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0144  */
    public static final void SandboxScreen(final Function0<Unit> onBack, final Function0<Unit> onTerminal, final Function0<Unit> onFiles, final Function0<Unit> onDns, final Function0<Unit> onNetwork, final Function0<Unit> onEnvVars, final Function0<Unit> onMounts, final Function0<Unit> onShared, final Function0<Unit> onStorage, final Function0<Unit> onManage, Function0<Unit> function0, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int $changed1, final int i) {
        int i2;
        int i3;
        Function0<Unit> function2;
        Function0<Unit> function3;
        Function0<Unit> function4;
        Function1<? super String, Unit> function5;
        Object it$iv;
        Object value$iv;
        Context ctx;
        Object value$iv2;
        RootfsManager mgr;
        Object it$iv2;
        Object value$iv3;
        boolean invalid$iv;
        Object it$iv3;
        RootfsInstallState s;
        Pair pair;
        int i4;
        String str;
        String str2;
        String str3;
        Composer $composer2;
        String str4;
        String str5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onTerminal, "onTerminal");
        Intrinsics.checkNotNullParameter(onFiles, "onFiles");
        Intrinsics.checkNotNullParameter(onDns, "onDns");
        Intrinsics.checkNotNullParameter(onNetwork, "onNetwork");
        Intrinsics.checkNotNullParameter(onEnvVars, "onEnvVars");
        Intrinsics.checkNotNullParameter(onMounts, "onMounts");
        Intrinsics.checkNotNullParameter(onShared, "onShared");
        Intrinsics.checkNotNullParameter(onStorage, "onStorage");
        Intrinsics.checkNotNullParameter(onManage, "onManage");
        Composer $composer3 = $composer.startRestartGroup(-720534601);
        ComposerKt.sourceInformation($composer3, "C(SandboxScreen)P(!1,11,3!1,7!1,6,9,10)76@3181L7,77@3203L62,78@3300L16,79@3333L36,80@3389L42,81@3458L234,81@3436L256,96@4489L35,96@4543L8443,96@4467L8519:SandboxScreen.kt#ksvb7y");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onTerminal) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onFiles) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onDns) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(onNetwork) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changedInstance(onEnvVars) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(onMounts) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changedInstance(onShared) ? 8388608 : 4194304;
        }
        if ((i & 256) == 0) {
            if ((100663296 & $changed) == 0) {
                i2 = $composer3.changedInstance(onStorage) ? 67108864 : 33554432;
            }
            if ((i & 512) != 0) {
                if ((805306368 & $changed) == 0) {
                    if ($composer3.changedInstance(onManage)) {
                        i3 = 536870912;
                    } else {
                        i3 = 268435456;
                    }
                }
                if (($changed1 & 6) != 0) {
                    $dirty1 |= ((i & 1024) == 0 || !$composer3.changedInstance(function0)) ? 2 : 4;
                }
                if (($dirty & 306783379) != 306783378 && ($dirty1 & 3) == 2 && $composer3.getSkipping()) {
                    $composer3.skipToGroupEnd();
                    function4 = function0;
                    function5 = function1;
                    $composer2 = $composer3;
                } else {
                    $composer3.startDefaults();
                    ComposerKt.sourceInformation($composer3, "74@3146L2");
                    if (($changed & 1) != 0 || $composer3.getDefaultsInvalid()) {
                        if ((i & 1024) != 0) {
                            function2 = onManage;
                            $dirty1 &= -15;
                        } else {
                            function2 = function0;
                        }
                        function3 = function2;
                        if ((i & 2048) != 0) {
                            $composer3.startReplaceGroup(-253379819);
                            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                            it$iv = $composer3.rememberedValue();
                            int $dirty2 = $dirty1;
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer3.endReplaceGroup();
                            function4 = function3;
                            function5 = (Function1) value$iv;
                            $dirty1 = $dirty2;
                        } else {
                            function4 = function3;
                            function5 = function1;
                        }
                    } else {
                        $composer3.skipToGroupEnd();
                        if ((i & 1024) != 0) {
                            $dirty1 &= -15;
                        }
                        function4 = function0;
                        function5 = function1;
                    }
                    $composer3.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-720534601, $dirty, $dirty1, "com.openminis.app.mibot.sandbox.SandboxScreen (SandboxScreen.kt:75)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer3.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ctx = (Context) objConsume;
                    $composer3.startReplaceGroup(-253377935);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    value$iv2 = $composer3.rememberedValue();
                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                        RootfsManager.Companion companion = RootfsManager.INSTANCE;
                        Context applicationContext = ctx.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        value$iv2 = companion.getInstance(applicationContext);
                        $composer3.updateRememberedValue(value$iv2);
                    }
                    mgr = (RootfsManager) value$iv2;
                    $composer3.endReplaceGroup();
                    State state$delegate = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer3, 0, 1);
                    $composer3.startReplaceGroup(-253373801);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv4 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                        $composer3.updateRememberedValue(value$iv4);
                        it$iv2 = value$iv4;
                    }
                    MutableLongState size$delegate = (MutableLongState) it$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-253372003);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    value$iv3 = $composer3.rememberedValue();
                    if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    MutableState version$delegate = (MutableState) value$iv3;
                    $composer3.endReplaceGroup();
                    RootfsInstallState rootfsInstallStateSandboxScreen$lambda$3 = SandboxScreen$lambda$3(state$delegate);
                    $composer3.startReplaceGroup(-253369603);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    invalid$iv = $composer3.changedInstance(mgr);
                    it$iv3 = $composer3.rememberedValue();
                    if (!invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv5 = (Function2) new SandboxScreenKt$SandboxScreen$2$1(mgr, size$delegate, version$delegate, null);
                        $composer3.updateRememberedValue(value$iv5);
                        it$iv3 = value$iv5;
                    }
                    $composer3.endReplaceGroup();
                    EffectsKt.LaunchedEffect(rootfsInstallStateSandboxScreen$lambda$3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
                    s = SandboxScreen$lambda$3(state$delegate);
                    if (s instanceof RootfsInstallState.Installed) {
                        $composer3.startReplaceGroup(-253359188);
                        ComposerKt.sourceInformation($composer3, "");
                        if (PRootKernel.INSTANCE.isBooted()) {
                            $composer3.startReplaceGroup(-253358394);
                            ComposerKt.sourceInformation($composer3, "88@3815L19");
                            str4 = "运行中";
                            str5 = "Running";
                        } else {
                            $composer3.startReplaceGroup(-253357592);
                            ComposerKt.sourceInformation($composer3, "88@3840L21");
                            str4 = "已安装";
                            str5 = "Installed";
                        }
                        String strT = LangKt.t(str4, str5, $composer3, 54);
                        $composer3.endReplaceGroup();
                        pair = TuplesKt.to(strT, ChipKind.OK);
                        $composer3.endReplaceGroup();
                    } else if (s instanceof RootfsInstallState.Downloading) {
                        $composer3.startReplaceGroup(-253354847);
                        ComposerKt.sourceInformation($composer3, "89@3924L25");
                        String strT2 = LangKt.t("下载中 ", "Downloading ", $composer3, 54);
                        if (((RootfsInstallState.Downloading) s).getProgress() >= 0.0f) {
                            str3 = ((int) (((RootfsInstallState.Downloading) s).getProgress() * 100)) + "%";
                        } else {
                            str3 = ToolTextTail.ELLIPSIS;
                        }
                        pair = TuplesKt.to(strT2 + str3, ChipKind.WARN);
                        $composer3.endReplaceGroup();
                    } else if (s instanceof RootfsInstallState.Extracting) {
                        $composer3.startReplaceGroup(-253349919);
                        ComposerKt.sourceInformation($composer3, "90@4079L24");
                        pair = TuplesKt.to(LangKt.t("安装中 ", "Installing ", $composer3, 54) + ((int) (((RootfsInstallState.Extracting) s).getProgress() * 100)) + "%", ChipKind.WARN);
                        $composer3.endReplaceGroup();
                    } else if (!(s instanceof RootfsInstallState.Preparing) || (s instanceof RootfsInstallState.Finalizing)) {
                        $composer3.startReplaceGroup(-253344969);
                        ComposerKt.sourceInformation($composer3, "91@4234L19");
                        pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                        $composer3.endReplaceGroup();
                    } else if (s instanceof RootfsInstallState.Failed) {
                        $composer3.startReplaceGroup(-253342509);
                        ComposerKt.sourceInformation($composer3, "92@4311L16");
                        pair = TuplesKt.to(LangKt.t("出错", "Error", $composer3, 54), ChipKind.ERR);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-253340878);
                        ComposerKt.sourceInformation($composer3, "");
                        if (mgr.isInstalled()) {
                            $composer3.startReplaceGroup(-253340248);
                            ComposerKt.sourceInformation($composer3, "93@4382L21");
                            str = "已安装";
                            str2 = "Installed";
                            i4 = 54;
                        } else {
                            i4 = 54;
                            $composer3.startReplaceGroup(-253339380);
                            ComposerKt.sourceInformation($composer3, "93@4409L25");
                            str = "未安装";
                            str2 = "Not installed";
                        }
                        String strT3 = LangKt.t(str, str2, $composer3, i4);
                        $composer3.endReplaceGroup();
                        pair = TuplesKt.to(strT3, ChipKind.NEUTRAL);
                        $composer3.endReplaceGroup();
                    }
                    String statusText = (String) pair.component1();
                    ChipKind kind = (ChipKind) pair.component2();
                    $composer2 = $composer3;
                    MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1361177846, true, new AnonymousClass3(mgr, ctx, onTerminal, onFiles, onNetwork, onManage, statusText, kind, version$delegate, size$delegate, state$delegate, onDns, onEnvVars, onMounts, onShared, function4, onStorage), $composer3, 54), $composer2, (($dirty << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0<Unit> function6 = function4;
                    final Function1<? super String, Unit> function7 = function5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SandboxScreenKt.SandboxScreen$lambda$11(onBack, onTerminal, onFiles, onDns, onNetwork, onEnvVars, onMounts, onShared, onStorage, onManage, function6, function7, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 = LZMA2Options.DICT_SIZE_MAX;
            $dirty |= i3;
            if (($changed1 & 6) != 0) {
                $dirty1 |= ((i & 1024) == 0 || !$composer3.changedInstance(function0)) ? 2 : 4;
            }
            if (($dirty & 306783379) != 306783378) {
                $composer3.startDefaults();
                ComposerKt.sourceInformation($composer3, "74@3146L2");
                if (($changed & 1) != 0) {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty3 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty3;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                } else {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty4 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty4;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                }
                $composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-720534601, $dirty, $dirty1, "com.openminis.app.mibot.sandbox.SandboxScreen (SandboxScreen.kt:75)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer3.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ctx = (Context) objConsume2;
                $composer3.startReplaceGroup(-253377935);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    RootfsManager.Companion companion2 = RootfsManager.INSTANCE;
                    Context applicationContext2 = ctx.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    value$iv2 = companion2.getInstance(applicationContext2);
                    $composer3.updateRememberedValue(value$iv2);
                }
                mgr = (RootfsManager) value$iv2;
                $composer3.endReplaceGroup();
                State state$delegate2 = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer3, 0, 1);
                $composer3.startReplaceGroup(-253373801);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv6 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv2 = value$iv6;
                }
                MutableLongState size$delegate2 = (MutableLongState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-253372003);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv3 = $composer3.rememberedValue();
                if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv3);
                }
                MutableState version$delegate2 = (MutableState) value$iv3;
                $composer3.endReplaceGroup();
                RootfsInstallState rootfsInstallStateSandboxScreen$lambda$4 = SandboxScreen$lambda$3(state$delegate2);
                $composer3.startReplaceGroup(-253369603);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(mgr);
                it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv7 = (Function2) new SandboxScreenKt$SandboxScreen$2$1(mgr, size$delegate2, version$delegate2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv3 = value$iv7;
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(rootfsInstallStateSandboxScreen$lambda$4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
                s = SandboxScreen$lambda$3(state$delegate2);
                if (s instanceof RootfsInstallState.Installed) {
                    $composer3.startReplaceGroup(-253359188);
                    ComposerKt.sourceInformation($composer3, "");
                    if (PRootKernel.INSTANCE.isBooted()) {
                        $composer3.startReplaceGroup(-253358394);
                        ComposerKt.sourceInformation($composer3, "88@3815L19");
                        str4 = "运行中";
                        str5 = "Running";
                    } else {
                        $composer3.startReplaceGroup(-253357592);
                        ComposerKt.sourceInformation($composer3, "88@3840L21");
                        str4 = "已安装";
                        str5 = "Installed";
                    }
                    String strT4 = LangKt.t(str4, str5, $composer3, 54);
                    $composer3.endReplaceGroup();
                    pair = TuplesKt.to(strT4, ChipKind.OK);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Downloading) {
                    $composer3.startReplaceGroup(-253354847);
                    ComposerKt.sourceInformation($composer3, "89@3924L25");
                    String strT5 = LangKt.t("下载中 ", "Downloading ", $composer3, 54);
                    if (((RootfsInstallState.Downloading) s).getProgress() >= 0.0f) {
                        str3 = ((int) (((RootfsInstallState.Downloading) s).getProgress() * 100)) + "%";
                    } else {
                        str3 = ToolTextTail.ELLIPSIS;
                    }
                    pair = TuplesKt.to(strT5 + str3, ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Extracting) {
                    $composer3.startReplaceGroup(-253349919);
                    ComposerKt.sourceInformation($composer3, "90@4079L24");
                    pair = TuplesKt.to(LangKt.t("安装中 ", "Installing ", $composer3, 54) + ((int) (((RootfsInstallState.Extracting) s).getProgress() * 100)) + "%", ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Preparing) {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                }
                String statusText2 = (String) pair.component1();
                ChipKind kind2 = (ChipKind) pair.component2();
                $composer2 = $composer3;
                MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1361177846, true, new AnonymousClass3(mgr, ctx, onTerminal, onFiles, onNetwork, onManage, statusText2, kind2, version$delegate2, size$delegate2, state$delegate2, onDns, onEnvVars, onMounts, onShared, function4, onStorage), $composer3, 54), $composer2, (($dirty << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer3.startDefaults();
                ComposerKt.sourceInformation($composer3, "74@3146L2");
                if (($changed & 1) != 0) {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty5 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty5;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                } else {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty6 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty6;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                }
                $composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-720534601, $dirty, $dirty1, "com.openminis.app.mibot.sandbox.SandboxScreen (SandboxScreen.kt:75)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = $composer3.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ctx = (Context) objConsume3;
                $composer3.startReplaceGroup(-253377935);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    RootfsManager.Companion companion3 = RootfsManager.INSTANCE;
                    Context applicationContext3 = ctx.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                    value$iv2 = companion3.getInstance(applicationContext3);
                    $composer3.updateRememberedValue(value$iv2);
                }
                mgr = (RootfsManager) value$iv2;
                $composer3.endReplaceGroup();
                State state$delegate3 = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer3, 0, 1);
                $composer3.startReplaceGroup(-253373801);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                    $composer3.updateRememberedValue(value$iv8);
                    it$iv2 = value$iv8;
                }
                MutableLongState size$delegate3 = (MutableLongState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-253372003);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv3 = $composer3.rememberedValue();
                if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv3);
                }
                MutableState version$delegate3 = (MutableState) value$iv3;
                $composer3.endReplaceGroup();
                RootfsInstallState rootfsInstallStateSandboxScreen$lambda$5 = SandboxScreen$lambda$3(state$delegate3);
                $composer3.startReplaceGroup(-253369603);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(mgr);
                it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv9 = (Function2) new SandboxScreenKt$SandboxScreen$2$1(mgr, size$delegate3, version$delegate3, null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv3 = value$iv9;
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(rootfsInstallStateSandboxScreen$lambda$5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
                s = SandboxScreen$lambda$3(state$delegate3);
                if (s instanceof RootfsInstallState.Installed) {
                    $composer3.startReplaceGroup(-253359188);
                    ComposerKt.sourceInformation($composer3, "");
                    if (PRootKernel.INSTANCE.isBooted()) {
                        $composer3.startReplaceGroup(-253358394);
                        ComposerKt.sourceInformation($composer3, "88@3815L19");
                        str4 = "运行中";
                        str5 = "Running";
                    } else {
                        $composer3.startReplaceGroup(-253357592);
                        ComposerKt.sourceInformation($composer3, "88@3840L21");
                        str4 = "已安装";
                        str5 = "Installed";
                    }
                    String strT6 = LangKt.t(str4, str5, $composer3, 54);
                    $composer3.endReplaceGroup();
                    pair = TuplesKt.to(strT6, ChipKind.OK);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Downloading) {
                    $composer3.startReplaceGroup(-253354847);
                    ComposerKt.sourceInformation($composer3, "89@3924L25");
                    String strT7 = LangKt.t("下载中 ", "Downloading ", $composer3, 54);
                    if (((RootfsInstallState.Downloading) s).getProgress() >= 0.0f) {
                        str3 = ((int) (((RootfsInstallState.Downloading) s).getProgress() * 100)) + "%";
                    } else {
                        str3 = ToolTextTail.ELLIPSIS;
                    }
                    pair = TuplesKt.to(strT7 + str3, ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Extracting) {
                    $composer3.startReplaceGroup(-253349919);
                    ComposerKt.sourceInformation($composer3, "90@4079L24");
                    pair = TuplesKt.to(LangKt.t("安装中 ", "Installing ", $composer3, 54) + ((int) (((RootfsInstallState.Extracting) s).getProgress() * 100)) + "%", ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Preparing) {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                }
                String statusText3 = (String) pair.component1();
                ChipKind kind3 = (ChipKind) pair.component2();
                $composer2 = $composer3;
                MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1361177846, true, new AnonymousClass3(mgr, ctx, onTerminal, onFiles, onNetwork, onManage, statusText3, kind3, version$delegate3, size$delegate3, state$delegate3, onDns, onEnvVars, onMounts, onShared, function4, onStorage), $composer3, 54), $composer2, (($dirty << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function8 = function4;
                final Function1 function9 = function5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SandboxScreenKt.SandboxScreen$lambda$11(onBack, onTerminal, onFiles, onDns, onNetwork, onEnvVars, onMounts, onShared, onStorage, onManage, function8, function9, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i2 = 100663296;
        $dirty |= i2;
        if ((i & 512) != 0) {
            if ((805306368 & $changed) == 0) {
                if ($composer3.changedInstance(onManage)) {
                    i3 = 536870912;
                } else {
                    i3 = 268435456;
                }
            }
            if (($changed1 & 6) != 0) {
                $dirty1 |= ((i & 1024) == 0 || !$composer3.changedInstance(function0)) ? 2 : 4;
            }
            if (($dirty & 306783379) != 306783378) {
                $composer3.startDefaults();
                ComposerKt.sourceInformation($composer3, "74@3146L2");
                if (($changed & 1) != 0) {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty7 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty7;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                } else {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty8 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty8;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                }
                $composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-720534601, $dirty, $dirty1, "com.openminis.app.mibot.sandbox.SandboxScreen (SandboxScreen.kt:75)");
                }
                ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = $composer3.consume(localContext4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ctx = (Context) objConsume4;
                $composer3.startReplaceGroup(-253377935);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    RootfsManager.Companion companion4 = RootfsManager.INSTANCE;
                    Context applicationContext4 = ctx.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                    value$iv2 = companion4.getInstance(applicationContext4);
                    $composer3.updateRememberedValue(value$iv2);
                }
                mgr = (RootfsManager) value$iv2;
                $composer3.endReplaceGroup();
                State state$delegate4 = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer3, 0, 1);
                $composer3.startReplaceGroup(-253373801);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                    $composer3.updateRememberedValue(value$iv10);
                    it$iv2 = value$iv10;
                }
                MutableLongState size$delegate4 = (MutableLongState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-253372003);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv3 = $composer3.rememberedValue();
                if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv3);
                }
                MutableState version$delegate4 = (MutableState) value$iv3;
                $composer3.endReplaceGroup();
                RootfsInstallState rootfsInstallStateSandboxScreen$lambda$6 = SandboxScreen$lambda$3(state$delegate4);
                $composer3.startReplaceGroup(-253369603);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(mgr);
                it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv11 = (Function2) new SandboxScreenKt$SandboxScreen$2$1(mgr, size$delegate4, version$delegate4, null);
                $composer3.updateRememberedValue(value$iv11);
                it$iv3 = value$iv11;
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(rootfsInstallStateSandboxScreen$lambda$6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
                s = SandboxScreen$lambda$3(state$delegate4);
                if (s instanceof RootfsInstallState.Installed) {
                    $composer3.startReplaceGroup(-253359188);
                    ComposerKt.sourceInformation($composer3, "");
                    if (PRootKernel.INSTANCE.isBooted()) {
                        $composer3.startReplaceGroup(-253358394);
                        ComposerKt.sourceInformation($composer3, "88@3815L19");
                        str4 = "运行中";
                        str5 = "Running";
                    } else {
                        $composer3.startReplaceGroup(-253357592);
                        ComposerKt.sourceInformation($composer3, "88@3840L21");
                        str4 = "已安装";
                        str5 = "Installed";
                    }
                    String strT8 = LangKt.t(str4, str5, $composer3, 54);
                    $composer3.endReplaceGroup();
                    pair = TuplesKt.to(strT8, ChipKind.OK);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Downloading) {
                    $composer3.startReplaceGroup(-253354847);
                    ComposerKt.sourceInformation($composer3, "89@3924L25");
                    String strT9 = LangKt.t("下载中 ", "Downloading ", $composer3, 54);
                    if (((RootfsInstallState.Downloading) s).getProgress() >= 0.0f) {
                        str3 = ((int) (((RootfsInstallState.Downloading) s).getProgress() * 100)) + "%";
                    } else {
                        str3 = ToolTextTail.ELLIPSIS;
                    }
                    pair = TuplesKt.to(strT9 + str3, ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Extracting) {
                    $composer3.startReplaceGroup(-253349919);
                    ComposerKt.sourceInformation($composer3, "90@4079L24");
                    pair = TuplesKt.to(LangKt.t("安装中 ", "Installing ", $composer3, 54) + ((int) (((RootfsInstallState.Extracting) s).getProgress() * 100)) + "%", ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Preparing) {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                }
                String statusText4 = (String) pair.component1();
                ChipKind kind4 = (ChipKind) pair.component2();
                $composer2 = $composer3;
                MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1361177846, true, new AnonymousClass3(mgr, ctx, onTerminal, onFiles, onNetwork, onManage, statusText4, kind4, version$delegate4, size$delegate4, state$delegate4, onDns, onEnvVars, onMounts, onShared, function4, onStorage), $composer3, 54), $composer2, (($dirty << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer3.startDefaults();
                ComposerKt.sourceInformation($composer3, "74@3146L2");
                if (($changed & 1) != 0) {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty9 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty9;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                } else {
                    if ((i & 1024) != 0) {
                        function2 = onManage;
                        $dirty1 &= -15;
                    } else {
                        function2 = function0;
                    }
                    function3 = function2;
                    if ((i & 2048) != 0) {
                        $composer3.startReplaceGroup(-253379819);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        int $dirty10 = $dirty1;
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        function4 = function3;
                        function5 = (Function1) value$iv;
                        $dirty1 = $dirty10;
                    } else {
                        function4 = function3;
                        function5 = function1;
                    }
                }
                $composer3.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-720534601, $dirty, $dirty1, "com.openminis.app.mibot.sandbox.SandboxScreen (SandboxScreen.kt:75)");
                }
                ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume5 = $composer3.consume(localContext5);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ctx = (Context) objConsume5;
                $composer3.startReplaceGroup(-253377935);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    RootfsManager.Companion companion5 = RootfsManager.INSTANCE;
                    Context applicationContext5 = ctx.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
                    value$iv2 = companion5.getInstance(applicationContext5);
                    $composer3.updateRememberedValue(value$iv2);
                }
                mgr = (RootfsManager) value$iv2;
                $composer3.endReplaceGroup();
                State state$delegate5 = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer3, 0, 1);
                $composer3.startReplaceGroup(-253373801);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv2 = value$iv12;
                }
                MutableLongState size$delegate5 = (MutableLongState) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-253372003);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                value$iv3 = $composer3.rememberedValue();
                if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv3);
                }
                MutableState version$delegate5 = (MutableState) value$iv3;
                $composer3.endReplaceGroup();
                RootfsInstallState rootfsInstallStateSandboxScreen$lambda$7 = SandboxScreen$lambda$3(state$delegate5);
                $composer3.startReplaceGroup(-253369603);
                ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(mgr);
                it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv13 = (Function2) new SandboxScreenKt$SandboxScreen$2$1(mgr, size$delegate5, version$delegate5, null);
                $composer3.updateRememberedValue(value$iv13);
                it$iv3 = value$iv13;
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(rootfsInstallStateSandboxScreen$lambda$7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
                s = SandboxScreen$lambda$3(state$delegate5);
                if (s instanceof RootfsInstallState.Installed) {
                    $composer3.startReplaceGroup(-253359188);
                    ComposerKt.sourceInformation($composer3, "");
                    if (PRootKernel.INSTANCE.isBooted()) {
                        $composer3.startReplaceGroup(-253358394);
                        ComposerKt.sourceInformation($composer3, "88@3815L19");
                        str4 = "运行中";
                        str5 = "Running";
                    } else {
                        $composer3.startReplaceGroup(-253357592);
                        ComposerKt.sourceInformation($composer3, "88@3840L21");
                        str4 = "已安装";
                        str5 = "Installed";
                    }
                    String strT10 = LangKt.t(str4, str5, $composer3, 54);
                    $composer3.endReplaceGroup();
                    pair = TuplesKt.to(strT10, ChipKind.OK);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Downloading) {
                    $composer3.startReplaceGroup(-253354847);
                    ComposerKt.sourceInformation($composer3, "89@3924L25");
                    String strT11 = LangKt.t("下载中 ", "Downloading ", $composer3, 54);
                    if (((RootfsInstallState.Downloading) s).getProgress() >= 0.0f) {
                        str3 = ((int) (((RootfsInstallState.Downloading) s).getProgress() * 100)) + "%";
                    } else {
                        str3 = ToolTextTail.ELLIPSIS;
                    }
                    pair = TuplesKt.to(strT11 + str3, ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Extracting) {
                    $composer3.startReplaceGroup(-253349919);
                    ComposerKt.sourceInformation($composer3, "90@4079L24");
                    pair = TuplesKt.to(LangKt.t("安装中 ", "Installing ", $composer3, 54) + ((int) (((RootfsInstallState.Extracting) s).getProgress() * 100)) + "%", ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else if (s instanceof RootfsInstallState.Preparing) {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-253344969);
                    ComposerKt.sourceInformation($composer3, "91@4234L19");
                    pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                    $composer3.endReplaceGroup();
                }
                String statusText5 = (String) pair.component1();
                ChipKind kind5 = (ChipKind) pair.component2();
                $composer2 = $composer3;
                MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1361177846, true, new AnonymousClass3(mgr, ctx, onTerminal, onFiles, onNetwork, onManage, statusText5, kind5, version$delegate5, size$delegate5, state$delegate5, onDns, onEnvVars, onMounts, onShared, function4, onStorage), $composer3, 54), $composer2, (($dirty << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function10 = function4;
                final Function1 function11 = function5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SandboxScreenKt.SandboxScreen$lambda$11(onBack, onTerminal, onFiles, onDns, onNetwork, onEnvVars, onMounts, onShared, onStorage, onManage, function10, function11, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 = LZMA2Options.DICT_SIZE_MAX;
        $dirty |= i3;
        if (($changed1 & 6) != 0) {
            $dirty1 |= ((i & 1024) == 0 || !$composer3.changedInstance(function0)) ? 2 : 4;
        }
        if (($dirty & 306783379) != 306783378) {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "74@3146L2");
            if (($changed & 1) != 0) {
                if ((i & 1024) != 0) {
                    function2 = onManage;
                    $dirty1 &= -15;
                } else {
                    function2 = function0;
                }
                function3 = function2;
                if ((i & 2048) != 0) {
                    $composer3.startReplaceGroup(-253379819);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    int $dirty11 = $dirty1;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function4 = function3;
                    function5 = (Function1) value$iv;
                    $dirty1 = $dirty11;
                } else {
                    function4 = function3;
                    function5 = function1;
                }
            } else {
                if ((i & 1024) != 0) {
                    function2 = onManage;
                    $dirty1 &= -15;
                } else {
                    function2 = function0;
                }
                function3 = function2;
                if ((i & 2048) != 0) {
                    $composer3.startReplaceGroup(-253379819);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    int $dirty12 = $dirty1;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function4 = function3;
                    function5 = (Function1) value$iv;
                    $dirty1 = $dirty12;
                } else {
                    function4 = function3;
                    function5 = function1;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-720534601, $dirty, $dirty1, "com.openminis.app.mibot.sandbox.SandboxScreen (SandboxScreen.kt:75)");
            }
            ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume6 = $composer3.consume(localContext6);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ctx = (Context) objConsume6;
            $composer3.startReplaceGroup(-253377935);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                RootfsManager.Companion companion6 = RootfsManager.INSTANCE;
                Context applicationContext6 = ctx.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext6, "getApplicationContext(...)");
                value$iv2 = companion6.getInstance(applicationContext6);
                $composer3.updateRememberedValue(value$iv2);
            }
            mgr = (RootfsManager) value$iv2;
            $composer3.endReplaceGroup();
            State state$delegate6 = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-253373801);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv14 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                $composer3.updateRememberedValue(value$iv14);
                it$iv2 = value$iv14;
            }
            MutableLongState size$delegate6 = (MutableLongState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-253372003);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            }
            MutableState version$delegate6 = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            RootfsInstallState rootfsInstallStateSandboxScreen$lambda$8 = SandboxScreen$lambda$3(state$delegate6);
            $composer3.startReplaceGroup(-253369603);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(mgr);
            it$iv3 = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv15 = (Function2) new SandboxScreenKt$SandboxScreen$2$1(mgr, size$delegate6, version$delegate6, null);
            $composer3.updateRememberedValue(value$iv15);
            it$iv3 = value$iv15;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(rootfsInstallStateSandboxScreen$lambda$8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
            s = SandboxScreen$lambda$3(state$delegate6);
            if (s instanceof RootfsInstallState.Installed) {
                $composer3.startReplaceGroup(-253359188);
                ComposerKt.sourceInformation($composer3, "");
                if (PRootKernel.INSTANCE.isBooted()) {
                    $composer3.startReplaceGroup(-253358394);
                    ComposerKt.sourceInformation($composer3, "88@3815L19");
                    str4 = "运行中";
                    str5 = "Running";
                } else {
                    $composer3.startReplaceGroup(-253357592);
                    ComposerKt.sourceInformation($composer3, "88@3840L21");
                    str4 = "已安装";
                    str5 = "Installed";
                }
                String strT12 = LangKt.t(str4, str5, $composer3, 54);
                $composer3.endReplaceGroup();
                pair = TuplesKt.to(strT12, ChipKind.OK);
                $composer3.endReplaceGroup();
            } else if (s instanceof RootfsInstallState.Downloading) {
                $composer3.startReplaceGroup(-253354847);
                ComposerKt.sourceInformation($composer3, "89@3924L25");
                String strT13 = LangKt.t("下载中 ", "Downloading ", $composer3, 54);
                if (((RootfsInstallState.Downloading) s).getProgress() >= 0.0f) {
                    str3 = ((int) (((RootfsInstallState.Downloading) s).getProgress() * 100)) + "%";
                } else {
                    str3 = ToolTextTail.ELLIPSIS;
                }
                pair = TuplesKt.to(strT13 + str3, ChipKind.WARN);
                $composer3.endReplaceGroup();
            } else if (s instanceof RootfsInstallState.Extracting) {
                $composer3.startReplaceGroup(-253349919);
                ComposerKt.sourceInformation($composer3, "90@4079L24");
                pair = TuplesKt.to(LangKt.t("安装中 ", "Installing ", $composer3, 54) + ((int) (((RootfsInstallState.Extracting) s).getProgress() * 100)) + "%", ChipKind.WARN);
                $composer3.endReplaceGroup();
            } else if (s instanceof RootfsInstallState.Preparing) {
                $composer3.startReplaceGroup(-253344969);
                ComposerKt.sourceInformation($composer3, "91@4234L19");
                pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-253344969);
                ComposerKt.sourceInformation($composer3, "91@4234L19");
                pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                $composer3.endReplaceGroup();
            }
            String statusText6 = (String) pair.component1();
            ChipKind kind6 = (ChipKind) pair.component2();
            $composer2 = $composer3;
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1361177846, true, new AnonymousClass3(mgr, ctx, onTerminal, onFiles, onNetwork, onManage, statusText6, kind6, version$delegate6, size$delegate6, state$delegate6, onDns, onEnvVars, onMounts, onShared, function4, onStorage), $composer3, 54), $composer2, (($dirty << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "74@3146L2");
            if (($changed & 1) != 0) {
                if ((i & 1024) != 0) {
                    function2 = onManage;
                    $dirty1 &= -15;
                } else {
                    function2 = function0;
                }
                function3 = function2;
                if ((i & 2048) != 0) {
                    $composer3.startReplaceGroup(-253379819);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    int $dirty13 = $dirty1;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function4 = function3;
                    function5 = (Function1) value$iv;
                    $dirty1 = $dirty13;
                } else {
                    function4 = function3;
                    function5 = function1;
                }
            } else {
                if ((i & 1024) != 0) {
                    function2 = onManage;
                    $dirty1 &= -15;
                } else {
                    function2 = function0;
                }
                function3 = function2;
                if ((i & 2048) != 0) {
                    $composer3.startReplaceGroup(-253379819);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    int $dirty14 = $dirty1;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SandboxScreenKt.SandboxScreen$lambda$1$lambda$0((String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    function4 = function3;
                    function5 = (Function1) value$iv;
                    $dirty1 = $dirty14;
                } else {
                    function4 = function3;
                    function5 = function1;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-720534601, $dirty, $dirty1, "com.openminis.app.mibot.sandbox.SandboxScreen (SandboxScreen.kt:75)");
            }
            ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume7 = $composer3.consume(localContext7);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ctx = (Context) objConsume7;
            $composer3.startReplaceGroup(-253377935);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                RootfsManager.Companion companion7 = RootfsManager.INSTANCE;
                Context applicationContext7 = ctx.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext7, "getApplicationContext(...)");
                value$iv2 = companion7.getInstance(applicationContext7);
                $composer3.updateRememberedValue(value$iv2);
            }
            mgr = (RootfsManager) value$iv2;
            $composer3.endReplaceGroup();
            State state$delegate7 = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-253373801);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv16 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                $composer3.updateRememberedValue(value$iv16);
                it$iv2 = value$iv16;
            }
            MutableLongState size$delegate7 = (MutableLongState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-253372003);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            }
            MutableState version$delegate7 = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            RootfsInstallState rootfsInstallStateSandboxScreen$lambda$9 = SandboxScreen$lambda$3(state$delegate7);
            $composer3.startReplaceGroup(-253369603);
            ComposerKt.sourceInformation($composer3, "CC(remember):SandboxScreen.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(mgr);
            it$iv3 = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv17 = (Function2) new SandboxScreenKt$SandboxScreen$2$1(mgr, size$delegate7, version$delegate7, null);
            $composer3.updateRememberedValue(value$iv17);
            it$iv3 = value$iv17;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(rootfsInstallStateSandboxScreen$lambda$9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
            s = SandboxScreen$lambda$3(state$delegate7);
            if (s instanceof RootfsInstallState.Installed) {
                $composer3.startReplaceGroup(-253359188);
                ComposerKt.sourceInformation($composer3, "");
                if (PRootKernel.INSTANCE.isBooted()) {
                    $composer3.startReplaceGroup(-253358394);
                    ComposerKt.sourceInformation($composer3, "88@3815L19");
                    str4 = "运行中";
                    str5 = "Running";
                } else {
                    $composer3.startReplaceGroup(-253357592);
                    ComposerKt.sourceInformation($composer3, "88@3840L21");
                    str4 = "已安装";
                    str5 = "Installed";
                }
                String strT14 = LangKt.t(str4, str5, $composer3, 54);
                $composer3.endReplaceGroup();
                pair = TuplesKt.to(strT14, ChipKind.OK);
                $composer3.endReplaceGroup();
            } else if (s instanceof RootfsInstallState.Downloading) {
                $composer3.startReplaceGroup(-253354847);
                ComposerKt.sourceInformation($composer3, "89@3924L25");
                String strT15 = LangKt.t("下载中 ", "Downloading ", $composer3, 54);
                if (((RootfsInstallState.Downloading) s).getProgress() >= 0.0f) {
                    str3 = ((int) (((RootfsInstallState.Downloading) s).getProgress() * 100)) + "%";
                } else {
                    str3 = ToolTextTail.ELLIPSIS;
                }
                pair = TuplesKt.to(strT15 + str3, ChipKind.WARN);
                $composer3.endReplaceGroup();
            } else if (s instanceof RootfsInstallState.Extracting) {
                $composer3.startReplaceGroup(-253349919);
                ComposerKt.sourceInformation($composer3, "90@4079L24");
                pair = TuplesKt.to(LangKt.t("安装中 ", "Installing ", $composer3, 54) + ((int) (((RootfsInstallState.Extracting) s).getProgress() * 100)) + "%", ChipKind.WARN);
                $composer3.endReplaceGroup();
            } else if (s instanceof RootfsInstallState.Preparing) {
                $composer3.startReplaceGroup(-253344969);
                ComposerKt.sourceInformation($composer3, "91@4234L19");
                pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-253344969);
                ComposerKt.sourceInformation($composer3, "91@4234L19");
                pair = TuplesKt.to(LangKt.t("启动中", "Booting", $composer3, 54), ChipKind.WARN);
                $composer3.endReplaceGroup();
            }
            String statusText7 = (String) pair.component1();
            ChipKind kind7 = (ChipKind) pair.component2();
            $composer2 = $composer3;
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1361177846, true, new AnonymousClass3(mgr, ctx, onTerminal, onFiles, onNetwork, onManage, statusText7, kind7, version$delegate7, size$delegate7, state$delegate7, onDns, onEnvVars, onMounts, onShared, function4, onStorage), $composer3, 54), $composer2, (($dirty << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0 function12 = function4;
            final Function1 function13 = function5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SandboxScreenKt.SandboxScreen$lambda$11(onBack, onTerminal, onFiles, onDns, onNetwork, onEnvVars, onMounts, onShared, onStorage, onManage, function12, function13, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RootfsInstallState SandboxScreen$lambda$3(State<? extends RootfsInstallState> state) {
        Object thisObj$iv = state.getValue();
        return (RootfsInstallState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long SandboxScreen$lambda$5(MutableLongState $size$delegate) {
        MutableLongState $this$getValue$iv = $size$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SandboxScreen$lambda$8(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ ChipKind $kind;
        final /* synthetic */ RootfsManager $mgr;
        final /* synthetic */ Function0<Unit> $onDns;
        final /* synthetic */ Function0<Unit> $onEnvVars;
        final /* synthetic */ Function0<Unit> $onFiles;
        final /* synthetic */ Function0<Unit> $onManage;
        final /* synthetic */ Function0<Unit> $onMirrors;
        final /* synthetic */ Function0<Unit> $onMounts;
        final /* synthetic */ Function0<Unit> $onNetwork;
        final /* synthetic */ Function0<Unit> $onShared;
        final /* synthetic */ Function0<Unit> $onStorage;
        final /* synthetic */ Function0<Unit> $onTerminal;
        final /* synthetic */ MutableLongState $size$delegate;
        final /* synthetic */ State<RootfsInstallState> $state$delegate;
        final /* synthetic */ String $statusText;
        final /* synthetic */ MutableState<String> $version$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(RootfsManager rootfsManager, Context context, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, String str, ChipKind chipKind, MutableState<String> mutableState, MutableLongState mutableLongState, State<? extends RootfsInstallState> state, Function0<Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function0<Unit> function7, Function0<Unit> function8, Function0<Unit> function9) {
            this.$mgr = rootfsManager;
            this.$ctx = context;
            this.$onTerminal = function0;
            this.$onFiles = function1;
            this.$onNetwork = function2;
            this.$onManage = function3;
            this.$statusText = str;
            this.$kind = chipKind;
            this.$version$delegate = mutableState;
            this.$size$delegate = mutableLongState;
            this.$state$delegate = state;
            this.$onDns = function4;
            this.$onEnvVars = function5;
            this.$onMounts = function6;
            this.$onShared = function7;
            this.$onMirrors = function8;
            this.$onStorage = function9;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C97@4553L27,98@4631L1660,98@4589L1702,125@6413L16,126@6487L16,127@6533L101,127@6512L122,128@6662L19,128@6643L39,129@6733L2476,129@6691L2518,163@9238L16,163@9219L36,166@9325L19,167@9432L16,168@9532L18,169@9631L16,164@9264L465,173@9758L19,173@9739L39,174@9797L1127,174@9787L1137,183@10953L24,183@10934L44,184@10997L1688,184@10987L1698,214@12708L271,214@12694L286:SandboxScreen.kt#ksvb7y");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1361177846, $changed, -1, "com.openminis.app.mibot.sandbox.SandboxScreen.<anonymous> (SandboxScreen.kt:97)");
            }
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            PaddingValues paddingValuesM828PaddingValues0680j_4 = PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(18));
            final RootfsManager rootfsManager = this.$mgr;
            final String str = this.$statusText;
            final ChipKind chipKind = this.$kind;
            final MutableState<String> mutableState = this.$version$delegate;
            final MutableLongState mutableLongState = this.$size$delegate;
            final State<RootfsInstallState> state = this.$state$delegate;
            MibotUiKt.MibotCard(null, null, paddingValuesM828PaddingValues0680j_4, ComposableLambdaKt.rememberComposableLambda(1898389171, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt.SandboxScreen.3.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    String it;
                    Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer2, "C99@4645L907,111@5565L28,113@5628L28,114@5797L11,112@5606L227,116@5962L11,116@5846L145,119@6177L28,120@6238L29:SandboxScreen.kt#ksvb7y");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1898389171, $changed2, -1, "com.openminis.app.mibot.sandbox.SandboxScreen.<anonymous>.<anonymous> (SandboxScreen.kt:99)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        String str2 = str;
                        ChipKind chipKind2 = chipKind;
                        MutableState<String> mutableState2 = mutableState;
                        ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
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
                        int i2 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1557407100, "C100@4715L127,101@4859L29,102@4940L553,109@5510L28:SandboxScreen.kt#ksvb7y");
                        MibotUiKt.m9840IconChip7njIho0(ViewInArKt.getViewInAr(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9815getTeal0d7_KjU(), Dp.m7946constructorimpl(40), false, MibotIcon.INSTANCE.m9779getStandardD9Ej5fM(), $composer2, 25008, 8);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer2, 6);
                        Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv2 = (0 << 3) & 112;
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
                            function0 = constructor2;
                            $composer2.createNode(function0);
                        } else {
                            function0 = constructor2;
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
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i4 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1507075057, "C103@5165L11,103@4990L197,105@5238L75,106@5424L11,104@5208L267:SandboxScreen.kt#ksvb7y");
                        String it2 = SandboxScreenKt.SandboxScreen$lambda$8(mutableState2);
                        if (it2 == null || (it = StringUtils.SPACE + it2) == null) {
                            it = "";
                        }
                        TextKt.m3225Text4IGK_g("Alpine Linux" + it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9835getTitleSmallXSAIIZE(), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                        TextKt.m3225Text4IGK_g(LangKt.t("PRoot 容器 · 开机自动安装", "PRoot container · installed automatically at boot", $composer2, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        MibotUiKt.StatusChip(str2, chipKind2, $composer2, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                        TextKt.m3225Text4IGK_g(LangKt.t("占用空间：", "Size on disk: ", $composer2, 54) + (SandboxScreenKt.SandboxScreen$lambda$5(mutableLongState) >= 0 ? SandboxScreenKt.formatSize(SandboxScreenKt.SandboxScreen$lambda$5(mutableLongState)) : ToolTextTail.ELLIPSIS), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                        String absolutePath = rootfsManager.getRootfsDir().getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        TextKt.m3225Text4IGK_g(absolutePath, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                        if (!(SandboxScreenKt.SandboxScreen$lambda$3(state) instanceof RootfsInstallState.Installed) && !(SandboxScreenKt.SandboxScreen$lambda$3(state) instanceof RootfsInstallState.Idle)) {
                            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer2, 6);
                            OmegaSandboxInstallKt.SandboxInstallProgress(SandboxScreenKt.SandboxScreen$lambda$3(state), null, null, $composer2, 0, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 3456, 3);
            State report$delegate = SnapshotStateKt.collectAsState(SandboxDoctor.INSTANCE.getReport(), null, $composer, 0, 1);
            State busy$delegate = SnapshotStateKt.collectAsState(SandboxDoctor.INSTANCE.getBusy(), null, $composer, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer.startReplaceGroup(-888307625);
            ComposerKt.sourceInformation($composer, "CC(remember):SandboxScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(report$delegate) | $composer.changedInstance(this.$mgr) | $composer.changedInstance(this.$ctx);
            RootfsManager rootfsManager2 = this.$mgr;
            Context context = this.$ctx;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new SandboxScreenKt$SandboxScreen$3$2$1(rootfsManager2, report$delegate, context, null);
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer, 6);
            MibotUiKt.MibotSectionHeader(LangKt.t("健康检查", "Health", $composer, 54), null, null, $composer, 0, 6);
            MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(16)), ComposableLambdaKt.rememberComposableLambda(1883369322, true, new C01933(report$delegate, busy$delegate, this.$ctx), $composer, 54), $composer, 3456, 3);
            MibotUiKt.MibotSectionHeader(LangKt.t("常用", "Tools", $composer, 54), null, null, $composer, 0, 6);
            MibotUiKt.MibotGrid(CollectionsKt.listOf((Object[]) new MibotGridItem[]{new MibotGridItem(LangKt.t("终端", "Terminal", $composer, 54), TerminalKt.getTerminal(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9804getNavy0d7_KjU(), this.$onTerminal, null), new MibotGridItem(LangKt.t("文件", "Files", $composer, 54), FolderKt.getFolder(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9799getAmber0d7_KjU(), this.$onFiles, null), new MibotGridItem(LangKt.t("网络", TailscaleLoginFlow.TAG, $composer, 54), LanKt.getLan(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9811getSky0d7_KjU(), this.$onNetwork, null), new MibotGridItem(LangKt.t("重置", "Reset", $composer, 54), RestartAltKt.getRestartAlt(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9808getRose0d7_KjU(), this.$onManage, null)}), 0, $composer, 0, 2);
            MibotUiKt.MibotSectionHeader(LangKt.t("设置", "Settings", $composer, 54), null, null, $composer, 0, 6);
            final Function0<Unit> function0 = this.$onDns;
            final Function0<Unit> function1 = this.$onEnvVars;
            final Function0<Unit> function2 = this.$onMounts;
            final Function0<Unit> function3 = this.$onShared;
            final Function0<Unit> function4 = this.$onMirrors;
            final Function0<Unit> function5 = this.$onStorage;
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(652076779, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt.SandboxScreen.3.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer2, "C175@9820L28,175@9850L52,175@9811L166,176@9999L34,176@10035L43,176@9990L171,177@10183L31,177@10216L55,177@10174L180,178@10376L28,178@10406L45,178@10367L173,179@10562L34,179@10598L69,179@10553L201,180@10776L30,180@10808L41,180@10767L147:SandboxScreen.kt#ksvb7y");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(652076779, $changed2, -1, "com.openminis.app.mibot.sandbox.SandboxScreen.<anonymous>.<anonymous> (SandboxScreen.kt:175)");
                        }
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("容器 DNS", "Container DNS", $composer2, 54), LangKt.t("resolv.conf 与解析服务器", "resolv.conf and resolvers", $composer2, 54), DnsKt.getDns(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9811getSky0d7_KjU(), function0, true, null, false, $composer2, 199680, 192);
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("环境变量", "Environment variables", $composer2, 54), LangKt.t("注入到每条命令", "Injected into every command", $composer2, 54), TuneKt.getTune(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9806getPurple0d7_KjU(), function1, true, null, false, $composer2, 199680, 192);
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("挂载外部文件夹", "Mounted folders", $composer2, 54), LangKt.t("把手机文件夹挂进沙箱", "Mount phone folders into the sandbox", $composer2, 54), FolderKt.getFolder(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9799getAmber0d7_KjU(), function2, true, null, false, $composer2, 199680, 192);
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("共享文件夹", "Shared folders", $composer2, 54), LangKt.t("共享 / 技能 / 记忆", "Shared / skills / memory", $composer2, 54), FolderSharedKt.getFolderShared(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9803getGreen0d7_KjU(), function3, true, null, false, $composer2, 199680, 192);
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("镜像源与重装", "Mirrors & reinstall", $composer2, 54), LangKt.t("软件源、重置（可保留用户数据）", "Package mirrors, reset (optionally keep data)", $composer2, 54), RestartAltKt.getRestartAlt(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9808getRose0d7_KjU(), function4, true, null, false, $composer2, 199680, 192);
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("存储与备份", "Storage & backup", $composer2, 54), LangKt.t("空间占用与会话文件", "Usage and session files", $composer2, 54), StorageKt.getStorage(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9813getSteel0d7_KjU(), function5, false, null, false, $composer2, 3072, 224);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 3072, 7);
            MibotUiKt.MibotSectionHeader(LangKt.t("发行版", "Distribution", $composer, 54), null, null, $composer, 0, 6);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-579215764, true, new AnonymousClass5(this.$ctx), $composer, 54), $composer, 3072, 7);
            MibotUiKt.MibotFootnote(LangKt.t("AI 的 shell 命令都在这个沙箱里运行。点击发行版即可一键安装（Debian 约 90 MB、Ubuntu 约 30 MB、Alpine 约 4 MB，无需 root）。", "The AI's shell commands run in this sandbox. Tap a distro to install it with one tap (Debian ~90 MB, Ubuntu ~30 MB, Alpine ~4 MB, no root).", $composer, 54), $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SandboxDoctor.Report invoke$lambda$0(State<SandboxDoctor.Report> state) {
            Object thisObj$iv = state.getValue();
            return (SandboxDoctor.Report) thisObj$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$1(State<String> state) {
            Object thisObj$iv = state.getValue();
            return (String) thisObj$iv;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$3, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SandboxScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C01933 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<String> $busy$delegate;
            final /* synthetic */ Context $ctx;
            final /* synthetic */ State<SandboxDoctor.Report> $report$delegate;

            C01933(State<SandboxDoctor.Report> state, State<String> state2, Context context) {
                this.$report$delegate = state;
                this.$busy$delegate = state2;
                this.$ctx = context;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Composer composer;
                String str;
                String str2;
                String str3;
                String str4;
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                long error;
                Function0<ComposeUiNode> function2;
                Object value$iv;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C147@8018L28,148@8059L905,159@8991L207,159@8977L222:SandboxScreen.kt#ksvb7y");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1883369322, $changed, -1, "com.openminis.app.mibot.sandbox.SandboxScreen.<anonymous>.<anonymous> (SandboxScreen.kt:130)");
                }
                SandboxDoctor.Report rep = AnonymousClass3.invoke$lambda$0(this.$report$delegate);
                if (AnonymousClass3.invoke$lambda$1(this.$busy$delegate) != null) {
                    $composer.startReplaceGroup(387877982);
                    ComposerKt.sourceInformation($composer, "132@6905L11,132@6812L115");
                    String strInvoke$lambda$1 = AnonymousClass3.invoke$lambda$1(this.$busy$delegate);
                    Intrinsics.checkNotNull(strInvoke$lambda$1);
                    TextKt.m3225Text4IGK_g(strInvoke$lambda$1, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                    $composer.endReplaceGroup();
                    composer = $composer;
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    str4 = "C101@5233L9:Row.kt#2w3rfo";
                } else {
                    String str5 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    String str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    String str7 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    String str8 = "C101@5233L9:Row.kt#2w3rfo";
                    if (rep == null) {
                        $composer.startReplaceGroup(388047552);
                        ComposerKt.sourceInformation($composer, "134@6987L29,134@7098L11,134@6982L145");
                        TextKt.m3225Text4IGK_g(LangKt.t("还没检查过", "Not checked yet", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                        $composer.endReplaceGroup();
                        composer = $composer;
                        str = str5;
                        str2 = str6;
                        str3 = str7;
                        str4 = str8;
                    } else {
                        composer = $composer;
                        composer.startReplaceGroup(388250199);
                        ComposerKt.sourceInformation(composer, "*137@7211L762");
                        Iterable $this$forEach$iv = rep.getSteps();
                        int $i$f$forEach = 0;
                        Iterator it = $this$forEach$iv.iterator();
                        while (it.hasNext()) {
                            Object element$iv = it.next();
                            SandboxDoctor.Step st = (SandboxDoctor.Step) element$iv;
                            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(3), 1, null);
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            String str9 = str7;
                            ComposerKt.sourceInformationMarkerStart(composer, 844473419, str9);
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
                            Iterable $this$forEach$iv2 = $this$forEach$iv;
                            String str10 = str5;
                            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str10);
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            int $i$f$forEach2 = $i$f$forEach;
                            Iterator it2 = it;
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            String str11 = str6;
                            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str11);
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                composer.createNode(function0);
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
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            String str12 = str8;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str12);
                            int i2 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u242_u24lambda_u241 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1504755327, "C138@7324L79,139@7428L29,140@7517L434:SandboxScreen.kt#ksvb7y");
                            MibotUiKt.StatusChip(st.getOk() ? "正常" : "异常", st.getOk() ? ChipKind.OK : ChipKind.ERR, $composer, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                            Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u242_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            int $i$f$Row = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Row);
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str10);
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str11);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i4 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -806889225, "C141@7670L11,141@7575L117:SandboxScreen.kt#ksvb7y");
                            TextKt.m3225Text4IGK_g(st.getLabel(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            $composer.startReplaceGroup(805259834);
                            ComposerKt.sourceInformation($composer, "142@7749L176");
                            if (!StringsKt.isBlank(st.getDetail())) {
                                String detail = st.getDetail();
                                long jM9827getCaptionXSAIIZE = MibotType.INSTANCE.m9827getCaptionXSAIIZE();
                                if (st.getOk()) {
                                    $composer.startReplaceGroup(805264446);
                                    ComposerKt.sourceInformation($composer, "142@7859L11");
                                    error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                } else {
                                    $composer.startReplaceGroup(805265971);
                                    ComposerKt.sourceInformation($composer, "142@7907L11");
                                    error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                                }
                                $composer.endReplaceGroup();
                                TextKt.m3225Text4IGK_g(detail, (Modifier) null, error, jM9827getCaptionXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            str6 = str11;
                            str7 = str9;
                            str5 = str10;
                            it = it2;
                            $this$forEach$iv = $this$forEach$iv2;
                            $i$f$forEach = $i$f$forEach2;
                            str8 = str12;
                        }
                        str = str5;
                        str2 = str6;
                        str3 = str7;
                        str4 = str8;
                        $composer.endReplaceGroup();
                    }
                }
                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), composer, 6);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                final Context context = this.$ctx;
                State<String> state = this.$busy$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, str3);
                Modifier modifier$iv3 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier(composer, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str2);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor3;
                    composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str4);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1560831205, "C149@8211L22,149@8245L150,149@8199L251,152@8510L36,152@8558L351,152@8498L452:SandboxScreen.kt#ksvb7y");
                String strT = LangKt.t("重新连接", "Reconnect", $composer, 54);
                $composer.startReplaceGroup(465993222);
                ComposerKt.sourceInformation($composer, "CC(remember):SandboxScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(context);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SandboxScreenKt.AnonymousClass3.C01933.invoke$lambda$9$lambda$5$lambda$4(context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function3 = (Function0) value$iv;
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT, function3, null, AnonymousClass3.invoke$lambda$1(state) == null, true, true, $composer, 221184, 4);
                String strT2 = LangKt.t("重新安装/修复沙箱", "Reinstall / repair", $composer, 54);
                $composer.startReplaceGroup(466003439);
                ComposerKt.sourceInformation($composer, "CC(remember):SandboxScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(context);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SandboxScreenKt.AnonymousClass3.C01933.invoke$lambda$9$lambda$8$lambda$7(context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                Function0 function4 = (Function0) it$iv2;
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT2, function4, null, AnonymousClass3.invoke$lambda$1(state) == null, false, true, $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 20);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                MibotUiKt.MibotFootnote(LangKt.t("“检测”会重连沙箱；“修复”会重新安装系统镜像（保留 /root 下的文件），没有内置镜像时自动从镜像站下载。", "Check reconnects the sandbox; Repair reinstalls the system image (keeps /root) and downloads it when the app has none built in.", composer, 54), composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$9$lambda$5$lambda$4(Context $ctx) {
                SandboxDoctor.INSTANCE.repair($ctx, false, new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxScreenKt.AnonymousClass3.C01933.invoke$lambda$9$lambda$5$lambda$4$lambda$3((SandboxDoctor.Report) obj);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$9$lambda$5$lambda$4$lambda$3(SandboxDoctor.Report it) {
                Intrinsics.checkNotNullParameter(it, "it");
                OmegaToast.show$default(OmegaToast.INSTANCE, it.getSummary(), null, 2, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$9$lambda$8$lambda$7(Context $ctx) {
                SandboxDoctor.INSTANCE.repair($ctx, true, new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$3$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxScreenKt.AnonymousClass3.C01933.invoke$lambda$9$lambda$8$lambda$7$lambda$6((SandboxDoctor.Report) obj);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(SandboxDoctor.Report it) {
                Intrinsics.checkNotNullParameter(it, "it");
                OmegaToast.INSTANCE.show(it.getHealthy() ? "沙箱已修复" : it.getSummary(), it.getHealthy() ? OmegaToastData.Tone.OK : OmegaToastData.Tone.BAD);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$5, reason: invalid class name */
        /* JADX INFO: compiled from: SandboxScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;

            AnonymousClass5(Context context) {
                this.$ctx = context;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:29:0x0116  */
            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                String str;
                final ChipKind kind;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C185@11030L48,187@11223L21,187@11257L25,187@11296L17,*190@11448L24,201@12129L370,210@12614L28,199@11978L683:SandboxScreen.kt#ksvb7y");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-579215764, $changed, -1, "com.openminis.app.mibot.sandbox.SandboxScreen.<anonymous>.<anonymous> (SandboxScreen.kt:185)");
                }
                $composer.startReplaceGroup(-957183679);
                ComposerKt.sourceInformation($composer, "CC(remember):SandboxScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateMapOf();
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                final SnapshotStateMap distroStatus = (SnapshotStateMap) it$iv;
                $composer.endReplaceGroup();
                boolean z = false;
                Map tint = MapsKt.mapOf(TuplesKt.to("debian", Color.m5193boximpl(MibotTokens.INSTANCE.m9808getRose0d7_KjU())), TuplesKt.to("ubuntu", Color.m5193boximpl(MibotTokens.INSTANCE.m9800getBrick0d7_KjU())), TuplesKt.to("alpine", Color.m5193boximpl(MibotTokens.INSTANCE.m9815getTeal0d7_KjU())));
                int i = 54;
                String instT = LangKt.t("已安装", "Installed", $composer, 54);
                String notT = LangKt.t("未安装", "Not installed", $composer, 54);
                String failT = LangKt.t("失败", "Failed", $composer, 54);
                Iterable $this$forEachIndexed$iv = LinuxDistros.INSTANCE.getALL();
                final Context context = this.$ctx;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final LinuxDistros.Distro d = (LinuxDistros.Distro) item$iv;
                    String live = (String) distroStatus.get(d.getId());
                    final String installingT = LangKt.t("安装中…", "Installing…", $composer, i);
                    if (live == null) {
                        if (LinuxDistros.INSTANCE.installed(context, d.getId())) {
                            str = instT;
                        } else {
                            str = notT;
                        }
                    } else if (StringsKt.isBlank(live)) {
                        str = instT;
                    } else {
                        str = live;
                    }
                    final String status = str;
                    if (live != null && !StringsKt.isBlank(live) && !Intrinsics.areEqual(status, instT) && !StringsKt.startsWith$default(status, failT, z, 2, (Object) null)) {
                        kind = ChipKind.WARN;
                    } else if (Intrinsics.areEqual(status, instT)) {
                        kind = ChipKind.OK;
                    } else {
                        kind = StringsKt.startsWith$default(status, failT, z, 2, (Object) null) ? ChipKind.ERR : ChipKind.NEUTRAL;
                    }
                    String name = d.getName();
                    String failT2 = failT;
                    String str2 = d.getDesc() + ScheduledTaskDetailModel.CARD_SEPARATOR + d.getSize();
                    ImageVector viewInAr = ViewInArKt.getViewInAr(Icons.Outlined.INSTANCE);
                    Color color = (Color) tint.get(d.getId());
                    long jM5213unboximpl = color != null ? color.m5213unboximpl() : MibotTokens.INSTANCE.m9813getSteel0d7_KjU();
                    boolean z2 = index$iv < LinuxDistros.INSTANCE.getALL().size() + (-1);
                    $composer.startReplaceGroup(466117730);
                    ComposerKt.sourceInformation($composer, "CC(remember):SandboxScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(d) | $composer.changed(installingT);
                    String instT2 = instT;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$5$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SandboxScreenKt.AnonymousClass3.AnonymousClass5.invoke$lambda$4$lambda$3$lambda$2(context, d, distroStatus, installingT);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.m9841MibotRow8r3B23s(name, str2, viewInAr, jM5213unboximpl, (Function0) it$iv2, z2, ComposableLambdaKt.rememberComposableLambda(-48506858, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$5$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C210@12616L24:SandboxScreen.kt#ksvb7y");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-48506858, $changed2, -1, "com.openminis.app.mibot.sandbox.SandboxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SandboxScreen.kt:210)");
                            }
                            MibotUiKt.StatusChip(status, kind, $composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), false, $composer, 14155776, 0);
                    index$iv = index$iv2;
                    failT = failT2;
                    z = false;
                    instT = instT2;
                    i = 54;
                    tint = tint;
                    distroStatus = distroStatus;
                    context = context;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3$lambda$2(Context $ctx, final LinuxDistros.Distro $d, final SnapshotStateMap $distroStatus, String $installingT) {
                if (!LinuxDistros.INSTANCE.installed($ctx, $d.getId())) {
                    $distroStatus.put($d.getId(), $installingT);
                    LinuxDistros.INSTANCE.installWithMessage($ctx, $d.getId(), new Function1() { // from class: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$5$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SandboxScreenKt.AnonymousClass3.AnonymousClass5.invoke$lambda$4$lambda$3$lambda$2$lambda$1($distroStatus, $d, (String) obj);
                        }
                    });
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1(SnapshotStateMap $distroStatus, LinuxDistros.Distro $d, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                $distroStatus.put($d.getId(), StringsKt.isBlank(msg) ? "" : msg);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatSize(long b) {
        if (b >= FileUtils.ONE_GB) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f GB", Arrays.copyOf(new Object[]{Double.valueOf(b / 1.073741824E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (b >= 1048576) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(b / 1048576.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (b < 1024) {
            return b + " B";
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format("%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf(b / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }
}
