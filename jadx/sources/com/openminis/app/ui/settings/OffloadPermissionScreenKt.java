package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AccessibilityKt;
import androidx.compose.material.icons.outlined.ShieldKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.tool.LinkPolicy;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaNavKt;
import com.omegabot.ui.OmegaSetupScreensKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.config.MinisConfigPermissionStore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.MinisMenuKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: OffloadPermissionScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001aw\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u001f\u001a\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0002\u001a\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0003¢\u0006\u0002\u0010$\u001a\u0010\u0010%\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001a\u0015\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(H\u0003¢\u0006\u0002\u0010)\u001a\u0015\u0010*\u001a\u00020\n2\u0006\u0010'\u001a\u00020(H\u0003¢\u0006\u0002\u0010+\u001a\u0010\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020.H\u0002\u001a\u0010\u0010/\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.H\u0002\u001a\u0010\u00100\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.H\u0002\u001a\u0010\u00101\u001a\u00020\f2\u0006\u00102\u001a\u000203H\u0002\u001a\u0010\u00104\u001a\u00020\f2\u0006\u00102\u001a\u000203H\u0002\u001a\u0018\u00105\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u0006\u00102\u001a\u000203H\u0002¨\u00066²\u0006\n\u00107\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020>X\u008a\u0084\u0002²\u0006\n\u0010?\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"OffloadPermissionScreen", "", "onBack", "Lkotlin/Function0;", "onOpenPrivilegedBackend", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "IntegrationSection", "iconVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconTint", "Landroidx/compose/ui/graphics/Color;", "sectionHeaderRes", "", "sectionFooterRes", "toolName", "", "descriptionRes", "systemReady", "", "systemStatusTitleRes", "systemActionTitleRes", "onSystemAction", "onStatusRowClick", "IntegrationSection-IStmHkI", "(Landroidx/compose/ui/graphics/vector/ImageVector;JIILjava/lang/String;IZIILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "AgentPolicyRow", "showDivider", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "PermissionRow", "tool", "Lcom/openminis/app/offload/OffloadPermissionManager$ToolPermissionInfo;", "(Lcom/openminis/app/offload/OffloadPermissionManager$ToolPermissionInfo;ZLandroidx/compose/runtime/Composer;I)V", "categoryHeaderRes", "category", "Lcom/openminis/app/offload/OffloadPermissionManager$PermissionCategory;", "toolTitle", "(Lcom/openminis/app/offload/OffloadPermissionManager$ToolPermissionInfo;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "toolTitleRes", "levelDisplayName", "level", "Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;", "(Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "levelColor", "(Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;Landroidx/compose/runtime/Composer;I)J", "isA11yServiceEnabled", "context", "Landroid/content/Context;", "openAccessibilitySettings", "openAppDetailsSettings", "shizukuSubtitleRes", "state", "Lcom/openminis/app/offload/ShizukuManager$State;", "shizukuActionTitleRes", "performShizukuAction", "app_githubDebug", "showResetConfirm", "configEnabled", "a11yEnabled", "a11yRestricted", "unrestricting", "unrestrictFailed", "shizukuSnap", "Lcom/openminis/app/offload/ShizukuManager$Snapshot;", "currentLevel", UiStates.EXPANDED}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OffloadPermissionScreenKt {

    /* JADX INFO: compiled from: OffloadPermissionScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[OffloadPermissionManager.PermissionCategory.values().length];
            try {
                iArr[OffloadPermissionManager.PermissionCategory.PRIVACY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffloadPermissionManager.PermissionCategory.MEDIA.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffloadPermissionManager.PermissionCategory.SYSTEM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OffloadPermissionManager.PermissionCategory.INTEGRATIONS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OffloadPermissionManager.PermissionLevel.values().length];
            try {
                iArr2[OffloadPermissionManager.PermissionLevel.BYPASS.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[OffloadPermissionManager.PermissionLevel.ASK_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[OffloadPermissionManager.PermissionLevel.NOT_ALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ShizukuManager.State.values().length];
            try {
                iArr3[ShizukuManager.State.NOT_INSTALLED.ordinal()] = 1;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[ShizukuManager.State.NOT_RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr3[ShizukuManager.State.NEED_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr3[ShizukuManager.State.READY.ordinal()] = 4;
            } catch (NoSuchFieldError e11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentPolicyRow$lambda$38(String str, boolean z, int i, Composer composer, int i2) {
        AgentPolicyRow(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IntegrationSection_IStmHkI$lambda$26(ImageVector imageVector, long j, int i, int i2, String str, int i3, boolean z, int i4, int i5, Function0 function0, Function0 function1, int i6, int i7, int i8, Composer composer, int i9) {
        m12313IntegrationSectionIStmHkI(imageVector, j, i, i2, str, i3, z, i4, i5, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i6 | 1), RecomposeScopeImplKt.updateChangedFlags(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffloadPermissionScreen$lambda$25(Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        OffloadPermissionScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionRow$lambda$50(OffloadPermissionManager.ToolPermissionInfo toolPermissionInfo, boolean z, int i, Composer composer, int i2) {
        PermissionRow(toolPermissionInfo, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OffloadPermissionScreen(final Function0<Unit> onBack, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        final Function0<Unit> function1;
        Function0<Unit> function2;
        Composer $composer2;
        final MutableState showResetConfirm$delegate;
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-746732977);
        ComposerKt.sourceInformation($composer3, "C(OffloadPermissionScreen)46@2003L2,57@2480L34,59@2601L16,61@2650L7,63@2682L58,67@2985L34,68@3045L34,69@3108L34,70@3159L24,71@3209L538,71@3188L559,82@3795L16,85@3851L35,87@3919L7332,84@3817L7434,231@11333L28,234@11551L511,244@12092L172,230@11289L986:OffloadPermissionScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function1 = function0;
        } else if (($changed & 48) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(1257966571);
                ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function2 = (Function0) it$iv;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-746732977, $dirty2, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen (OffloadPermissionScreen.kt:47)");
            }
            Iterable $this$filter$iv = OffloadPermissionManager.INSTANCE.getToolRegistry();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                OffloadPermissionManager.ToolPermissionInfo it = (OffloadPermissionManager.ToolPermissionInfo) element$iv$iv;
                if (it.getShowInSettings()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$groupBy$iv = (List) destination$iv$iv;
            Map destination$iv$iv2 = new LinkedHashMap();
            for (Object element$iv$iv2 : $this$groupBy$iv) {
                OffloadPermissionManager.ToolPermissionInfo it2 = (OffloadPermissionManager.ToolPermissionInfo) element$iv$iv2;
                OffloadPermissionManager.PermissionCategory category = it2.getCategory();
                Object value$iv$iv$iv = destination$iv$iv2.get(category);
                if (value$iv$iv$iv == null) {
                    Object answer$iv$iv$iv2 = (List) new ArrayList();
                    answer$iv$iv$iv = answer$iv$iv$iv2;
                    destination$iv$iv2.put(category, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv = (List) answer$iv$iv$iv;
                list$iv$iv.add(element$iv$iv2);
            }
            Iterable $this$filter$iv2 = destination$iv$iv2.entrySet();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv2) {
                Map.Entry it3 = (Map.Entry) element$iv$iv3;
                if (it3.getKey() != OffloadPermissionManager.PermissionCategory.INTEGRATIONS) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
            }
            List autoCategories = (List) destination$iv$iv3;
            $composer3.startReplaceGroup(1257981867);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState showResetConfirm$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            State configEnabled$delegate = SnapshotStateKt.collectAsState(MinisConfigPermissionStore.INSTANCE.getEnabled(), null, $composer3, 0, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(1257988355);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(isA11yServiceEnabled(context)), null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            MutableState a11yEnabled$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1257998027);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableState a11yRestricted$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1257999947);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            MutableState unrestricting$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1258001963);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            MutableState unrestrictFailed$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(1258005699);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(context);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new OffloadPermissionScreenKt$OffloadPermissionScreen$2$1(context, a11yEnabled$delegate, a11yRestricted$delegate, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv7, $composer3, 6);
            State shizukuSnap$delegate = SnapshotStateKt.collectAsState(ShizukuManager.INSTANCE.getSnapshot(), null, $composer3, 0, 1);
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.perm_title, $composer3, 0), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-199473615, true, new AnonymousClass3(autoCategories, context, function2, configEnabled$delegate, a11yEnabled$delegate, a11yRestricted$delegate, scope, shizukuSnap$delegate, unrestricting$delegate, unrestrictFailed$delegate, showResetConfirm$delegate2), $composer3, 54), $composer3, (($dirty2 << 3) & 112) | 100663296, 252);
            if (OffloadPermissionScreen$lambda$6(showResetConfirm$delegate2)) {
                $composer3.startReplaceGroup(1258265157);
                ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
                Object it$iv8 = $composer3.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    showResetConfirm$delegate = showResetConfirm$delegate2;
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$24$lambda$23(showResetConfirm$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    it$iv8 = value$iv7;
                } else {
                    showResetConfirm$delegate = showResetConfirm$delegate2;
                }
                $composer2 = $composer3;
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv8, ComposableLambdaKt.rememberComposableLambda(1565645212, true, new AnonymousClass5(showResetConfirm$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-798196450, true, new AnonymousClass6(showResetConfirm$delegate), $composer2, 54), null, ComposableSingletons$OffloadPermissionScreenKt.INSTANCE.m12057getLambda3$app_githubDebug(), ComposableSingletons$OffloadPermissionScreenKt.INSTANCE.m12058getLambda4$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$25(onBack, function1, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean OffloadPermissionScreen$lambda$6(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OffloadPermissionScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OffloadPermissionScreen$lambda$8(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OffloadPermissionScreen$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OffloadPermissionScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OffloadPermissionScreen$lambda$13(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OffloadPermissionScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OffloadPermissionScreen$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OffloadPermissionScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OffloadPermissionScreen$lambda$19(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OffloadPermissionScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShizukuManager.Snapshot OffloadPermissionScreen$lambda$22(State<ShizukuManager.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (ShizukuManager.Snapshot) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadPermissionScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $a11yEnabled$delegate;
        final /* synthetic */ MutableState<Boolean> $a11yRestricted$delegate;
        final /* synthetic */ List<Map.Entry<OffloadPermissionManager.PermissionCategory, List<OffloadPermissionManager.ToolPermissionInfo>>> $autoCategories;
        final /* synthetic */ State<Boolean> $configEnabled$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Unit> $onOpenPrivilegedBackend;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ State<ShizukuManager.Snapshot> $shizukuSnap$delegate;
        final /* synthetic */ MutableState<Boolean> $showResetConfirm$delegate;
        final /* synthetic */ MutableState<Boolean> $unrestrictFailed$delegate;
        final /* synthetic */ MutableState<Boolean> $unrestricting$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(List<? extends Map.Entry<? extends OffloadPermissionManager.PermissionCategory, ? extends List<OffloadPermissionManager.ToolPermissionInfo>>> list, Context context, Function0<Unit> function0, State<Boolean> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, CoroutineScope coroutineScope, State<ShizukuManager.Snapshot> state2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
            this.$autoCategories = list;
            this.$context = context;
            this.$onOpenPrivilegedBackend = function0;
            this.$configEnabled$delegate = state;
            this.$a11yEnabled$delegate = mutableState;
            this.$a11yRestricted$delegate = mutableState2;
            this.$scope = coroutineScope;
            this.$shizukuSnap$delegate = state2;
            this.$unrestricting$delegate = mutableState3;
            this.$unrestrictFailed$delegate = mutableState4;
            this.$showResetConfirm$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C90@4158L7,90@4111L55,93@4282L49,94@4354L47,95@4413L350,92@4244L519,135@6256L38,123@5607L698,196@9701L1157,216@10899L306,216@10868L337,226@11215L30:OffloadPermissionScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-199473615, $changed, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen.<anonymous> (OffloadPermissionScreen.kt:90)");
                }
                ProvidableCompositionLocal<NavHostController> localOmegaNav = OmegaNavKt.getLocalOmegaNav();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(localOmegaNav);
                ComposerKt.sourceInformationMarkerEnd($composer);
                OmegaSetupScreensKt.PhoneControlCard((NavController) objConsume, null, $composer, 0, 2);
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.perm_section_config_tool, $composer, 0), StringResources_androidKt.stringResource(R.string.perm_minis_config_desc, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(909614157, true, new AnonymousClass1(this.$configEnabled$delegate), $composer, 54), $composer, 3072, 4);
                $composer.startReplaceGroup(1634903538);
                ComposerKt.sourceInformation($composer, "*107@4856L43,107@4901L239,107@4831L309");
                Iterable $this$forEach$iv = this.$autoCategories;
                for (Object element$iv : $this$forEach$iv) {
                    Map.Entry entry = (Map.Entry) element$iv;
                    OffloadPermissionManager.PermissionCategory category = (OffloadPermissionManager.PermissionCategory) entry.getKey();
                    final List tools = (List) entry.getValue();
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(OffloadPermissionScreenKt.categoryHeaderRes(category), $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-635644206, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope SettingsSection, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer2, "C*109@4975L133:OffloadPermissionScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-635644206, $changed2, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen.<anonymous>.<anonymous>.<anonymous> (OffloadPermissionScreen.kt:108)");
                                }
                                Iterable $this$forEachIndexed$iv = tools;
                                List<OffloadPermissionManager.ToolPermissionInfo> list = tools;
                                int idx = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv = idx + 1;
                                    if (idx < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    OffloadPermissionManager.ToolPermissionInfo tool = (OffloadPermissionManager.ToolPermissionInfo) item$iv;
                                    boolean z = true;
                                    if (idx >= list.size() - 1) {
                                        z = false;
                                    }
                                    OffloadPermissionScreenKt.PermissionRow(tool, z, $composer2, 0);
                                    idx = index$iv;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 3072, 6);
                }
                $composer.endReplaceGroup();
                ImageVector accessibility = AccessibilityKt.getAccessibility(Icons.Outlined.INSTANCE);
                long jM9415getOk0d7_KjU = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
                int i = R.string.perm_section_a11y;
                int i2 = R.string.perm_a11y_section_footer;
                int i3 = R.string.perm_a11y_cli_description;
                boolean zOffloadPermissionScreen$lambda$10 = OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$10(this.$a11yEnabled$delegate);
                int i4 = OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$10(this.$a11yEnabled$delegate) ? R.string.perm_a11y_system_ready : R.string.perm_a11y_system_disabled;
                int i5 = R.string.perm_a11y_open_settings;
                $composer.startReplaceGroup(1634950190);
                ComposerKt.sourceInformation($composer, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$context);
                final Context context = this.$context;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OffloadPermissionScreenKt.AnonymousClass3.invoke$lambda$2$lambda$1(context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                OffloadPermissionScreenKt.m12313IntegrationSectionIStmHkI(accessibility, jM9415getOk0d7_KjU, i, i2, "a11y_cli", i3, zOffloadPermissionScreen$lambda$10, i4, i5, (Function0) it$iv, null, $composer, CpioConstants.C_ISBLK, 0, 1024);
                $composer.startReplaceGroup(1634992802);
                ComposerKt.sourceInformation($composer, "157@7597L66,158@7690L66,159@7772L1909,156@7555L2126");
                if (OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$13(this.$a11yRestricted$delegate)) {
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_header, $composer, 0), StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(838035858, true, new AnonymousClass4(this.$scope, this.$context, this.$shizukuSnap$delegate, this.$unrestricting$delegate, this.$unrestrictFailed$delegate), $composer, 54), $composer, 3072, 4);
                }
                $composer.endReplaceGroup();
                OffloadPermissionScreenKt.m12313IntegrationSectionIStmHkI(ShieldKt.getShield(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9410getAccent20d7_KjU(), R.string.perm_section_privileged_backend, R.string.perm_shizuku_section_footer, "shizuku_cli", R.string.perm_privileged_cli_description, ShizukuManager.INSTANCE.isReady(), OffloadPermissionScreenKt.shizukuSubtitleRes(OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$22(this.$shizukuSnap$delegate).getState()), OffloadPermissionScreenKt.shizukuActionTitleRes(OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$22(this.$shizukuSnap$delegate).getState()), this.$onOpenPrivilegedBackend, this.$onOpenPrivilegedBackend, $composer, CpioConstants.C_ISBLK, 0, 0);
                SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(90993206, true, new AnonymousClass5(this.$showResetConfirm$delegate), $composer, 54), $composer, 3078, 6);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: OffloadPermissionScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<Boolean> $configEnabled$delegate;

            AnonymousClass1(State<Boolean> state) {
                this.$configEnabled$delegate = state;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C97@4470L48,99@4595L106,96@4427L326:OffloadPermissionScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(909614157, $changed, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen.<anonymous>.<anonymous> (OffloadPermissionScreen.kt:96)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.perm_allow_minis_config, $composer, 0);
                    boolean zOffloadPermissionScreen$lambda$8 = OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$8(this.$configEnabled$delegate);
                    $composer.startReplaceGroup(2137981649);
                    ComposerKt.sourceInformation($composer, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OffloadPermissionScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, zOffloadPermissionScreen$lambda$8, (Function1) it$iv, null, 0L, false, false, $composer, 12585984, 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(boolean it) {
                MinisConfigPermissionStore.INSTANCE.setEnabled(it);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Context $context) {
            OffloadPermissionScreenKt.openAccessibilitySettings($context);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$4, reason: invalid class name */
        /* JADX INFO: compiled from: OffloadPermissionScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ State<ShizukuManager.Snapshot> $shizukuSnap$delegate;
            final /* synthetic */ MutableState<Boolean> $unrestrictFailed$delegate;
            final /* synthetic */ MutableState<Boolean> $unrestricting$delegate;

            AnonymousClass4(CoroutineScope coroutineScope, Context context, State<ShizukuManager.Snapshot> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
                this.$scope = coroutineScope;
                this.$context = context;
                this.$shizukuSnap$delegate = state;
                this.$unrestricting$delegate = mutableState;
                this.$unrestrictFailed$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                String str;
                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C186@9228L66,187@9327L70,190@9572L35,185@9187L480:OffloadPermissionScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(838035858, $changed, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen.<anonymous>.<anonymous> (OffloadPermissionScreen.kt:160)");
                    }
                    $composer.startReplaceGroup(2138085163);
                    ComposerKt.sourceInformation($composer, "162@7910L67,171@8514L615,161@7865L1287");
                    if (OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$22(this.$shizukuSnap$delegate).getState() == ShizukuManager.State.READY) {
                        String strStringResource = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_shizuku, $composer, 0);
                        if (!OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$16(this.$unrestricting$delegate)) {
                            if (OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$19(this.$unrestrictFailed$delegate)) {
                                $composer.startReplaceGroup(2138098441);
                                ComposerKt.sourceInformation($composer, "167@8246L66");
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_failed, $composer, 0);
                                $composer.endReplaceGroup();
                                str = strStringResource2;
                            } else {
                                $composer.startReplaceGroup(2138102766);
                                ComposerKt.sourceInformation($composer, "169@8381L71");
                                String strStringResource3 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_shizuku_sub, $composer, 0);
                                $composer.endReplaceGroup();
                                str = strStringResource3;
                            }
                        } else {
                            $composer.startReplaceGroup(2138093706);
                            ComposerKt.sourceInformation($composer, "165@8098L67");
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_working, $composer, 0);
                            $composer.endReplaceGroup();
                            str = strStringResource4;
                        }
                        $composer.startReplaceGroup(2138107566);
                        ComposerKt.sourceInformation($composer, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$context);
                        final CoroutineScope coroutineScope = this.$scope;
                        final MutableState<Boolean> mutableState = this.$unrestricting$delegate;
                        final MutableState<Boolean> mutableState2 = this.$unrestrictFailed$delegate;
                        final Context context = this.$context;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OffloadPermissionScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, context);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, str, null, 0L, (Function0) it$iv, false, false, 0L, null, 0.0f, null, $composer, 0, 0, 2028);
                    }
                    $composer.endReplaceGroup();
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_manual, r14, 0);
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_manual_sub, r14, 0);
                    r14.startReplaceGroup(2138140842);
                    ComposerKt.sourceInformation(r14, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.$context);
                    final Context context2 = this.$context;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$4$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OffloadPermissionScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(context2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource5, strStringResource6, null, 0L, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 1572864, 0, 1964);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $unrestricting$delegate, MutableState $unrestrictFailed$delegate, Context $context) {
                if (OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$16($unrestricting$delegate)) {
                    return Unit.INSTANCE;
                }
                OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$17($unrestricting$delegate, true);
                OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$20($unrestrictFailed$delegate, false);
                BuildersKt__Builders_commonKt.launch$default($scope, null, null, new OffloadPermissionScreenKt$OffloadPermissionScreen$3$4$1$1$1($context, $unrestricting$delegate, $unrestrictFailed$delegate, null), 3, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(Context $context) {
                OffloadPermissionScreenKt.openAppDetailsSettings($context);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$5, reason: invalid class name */
        /* JADX INFO: compiled from: OffloadPermissionScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $showResetConfirm$delegate;

            AnonymousClass5(MutableState<Boolean> mutableState) {
                this.$showResetConfirm$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C218@10950L39,219@11034L11,220@11079L27,217@10913L282:OffloadPermissionScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(90993206, $changed, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen.<anonymous>.<anonymous> (OffloadPermissionScreen.kt:217)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.perm_reset_all, $composer, 0);
                    long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                    $composer.startReplaceGroup(2138189058);
                    ComposerKt.sourceInformation($composer, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$showResetConfirm$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$3$5$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OffloadPermissionScreenKt.AnonymousClass3.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, null, 0L, (Function0) it$iv, false, false, error, null, 0.0f, null, $composer, 1794048, 0, 1806);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $showResetConfirm$delegate) {
                OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$7($showResetConfirm$delegate, true);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffloadPermissionScreen$lambda$24$lambda$23(MutableState $showResetConfirm$delegate) {
        OffloadPermissionScreen$lambda$7($showResetConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadPermissionScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showResetConfirm$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$showResetConfirm$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C235@11595L362,235@11569L479:OffloadPermissionScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1565645212, $changed, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen.<anonymous> (OffloadPermissionScreen.kt:235)");
            }
            $composer.startReplaceGroup(1635121362);
            ComposerKt.sourceInformation($composer, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showResetConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OffloadPermissionScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$OffloadPermissionScreenKt.INSTANCE.m12055getLambda1$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showResetConfirm$delegate) {
            OffloadPermissionManager.INSTANCE.resetAll();
            MinisConfigPermissionStore.INSTANCE.setEnabled(true);
            AppLogger.INSTANCE.info("PermissionsScreen", "user confirmed Reset All — all tool permissions cleared, minis-config switch reset to default");
            OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$7($showResetConfirm$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadPermissionScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showResetConfirm$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$showResetConfirm$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showResetConfirm$delegate) {
            OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$7($showResetConfirm$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C245@12136L28,245@12110L140:OffloadPermissionScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-798196450, $changed, -1, "com.openminis.app.ui.settings.OffloadPermissionScreen.<anonymous> (OffloadPermissionScreen.kt:245)");
            }
            $composer.startReplaceGroup(1635138340);
            ComposerKt.sourceInformation($composer, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showResetConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OffloadPermissionScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$OffloadPermissionScreenKt.INSTANCE.m12056getLambda2$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: IntegrationSection-IStmHkI, reason: not valid java name */
    public static final void m12313IntegrationSectionIStmHkI(final ImageVector iconVector, final long iconTint, final int sectionHeaderRes, final int sectionFooterRes, final String toolName, final int descriptionRes, final boolean systemReady, final int systemStatusTitleRes, final int systemActionTitleRes, final Function0<Unit> function0, Function0<Unit> function1, Composer $composer, final int $changed, final int $changed1, final int i) {
        Function0<Unit> function2;
        Composer $composer2 = $composer.startRestartGroup(2020495685);
        ComposerKt.sourceInformation($composer2, "C(IntegrationSection)P(2,1:c#ui.graphics.Color,6,5,10!1,8,9,7,4)289@13620L32,290@13671L32,291@13711L1689,288@13586L1814:OffloadPermissionScreen.kt#jsbuih");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(iconVector) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(iconTint) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(sectionHeaderRes) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(sectionFooterRes) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changed(toolName) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changed(descriptionRes) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(systemReady) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changed(systemStatusTitleRes) ? 8388608 : 4194304;
        }
        if ((i & 256) != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changed(systemActionTitleRes) ? 67108864 : 33554432;
        }
        if ((i & 512) != 0) {
            $dirty |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 536870912 : 268435456;
        }
        int i2 = i & 1024;
        if (i2 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if (($dirty & 306783379) == 306783378 && ($dirty1 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function2 = function1;
        } else {
            Function0<Unit> function3 = i2 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020495685, $dirty, $dirty1, "com.openminis.app.ui.settings.IntegrationSection (OffloadPermissionScreen.kt:287)");
            }
            final Function0<Unit> function4 = function3;
            Function0<Unit> function5 = function3;
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(sectionHeaderRes, $composer2, ($dirty >> 6) & 14), StringResources_androidKt.stringResource(sectionFooterRes, $composer2, ($dirty >> 9) & 14), null, ComposableLambdaKt.rememberComposableLambda(2001094753, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$IntegrationSection$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsSection, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer3, "C296@13896L38,297@13959L30,293@13798L235,302@14078L55,307@14336L50,311@14571L330,306@14303L609,326@15254L36,325@15217L167:OffloadPermissionScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2001094753, $changed2, -1, "com.openminis.app.ui.settings.IntegrationSection.<anonymous> (OffloadPermissionScreen.kt:293)");
                        }
                        SettingsComponentsKt.m12361SettingsRowGQfvpZY(StringResources_androidKt.stringResource(OffloadPermissionScreenKt.toolTitleRes(toolName), $composer3, 0), StringResources_androidKt.stringResource(descriptionRes, $composer3, 0), iconVector, iconTint, null, false, false, 0L, null, 0.0f, null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 2000);
                        OffloadPermissionScreenKt.AgentPolicyRow(toolName, true, $composer3, 48);
                        String strStringResource = StringResources_androidKt.stringResource(R.string.perm_system_authorization, $composer3, 0);
                        Function0<Unit> function6 = function4;
                        boolean z = function4 != null;
                        boolean z2 = function4 == null && !systemReady;
                        final int i3 = systemStatusTitleRes;
                        final boolean z3 = systemReady;
                        SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, null, 0L, function6, z, z2, 0L, ComposableLambdaKt.rememberComposableLambda(228399068, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$IntegrationSection$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                long j;
                                ComposerKt.sourceInformation($composer4, "C313@14622L36,314@14702L10,312@14589L298:OffloadPermissionScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(228399068, $changed3, -1, "com.openminis.app.ui.settings.IntegrationSection.<anonymous>.<anonymous> (OffloadPermissionScreen.kt:312)");
                                    }
                                    String strStringResource2 = StringResources_androidKt.stringResource(i3, $composer4, 0);
                                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelLarge();
                                    if (z3) {
                                        $composer4.startReplaceGroup(974969885);
                                        ComposerKt.sourceInformation($composer4, "315@14784L11");
                                        long primary = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary();
                                        $composer4.endReplaceGroup();
                                        j = primary;
                                    } else {
                                        $composer4.startReplaceGroup(974972027);
                                        ComposerKt.sourceInformation($composer4, "316@14851L11");
                                        long error = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError();
                                        $composer4.endReplaceGroup();
                                        j = error;
                                    }
                                    TextKt.m3225Text4IGK_g(strStringResource2, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelLarge, $composer4, 0, 0, 65530);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), 0.0f, null, $composer3, 100663296, 0, 1678);
                        if (function4 == null && !systemReady) {
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(StringResources_androidKt.stringResource(systemActionTitleRes, $composer3, 0), null, null, 0L, function0, false, false, 0L, null, 0.0f, null, $composer3, 1572864, 0, 1966);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function6 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OffloadPermissionScreenKt.IntegrationSection_IStmHkI$lambda$26(iconVector, iconTint, sectionHeaderRes, sectionFooterRes, toolName, descriptionRes, systemReady, systemStatusTitleRes, systemActionTitleRes, function0, function6, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentPolicyRow(final String toolName, final boolean showDivider, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState expanded$delegate;
        Composer $composer3 = $composer.startRestartGroup(-1062265559);
        ComposerKt.sourceInformation($composer3, "C(AgentPolicyRow)P(1)344@15698L72,345@15791L34,347@15831L1961:OffloadPermissionScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(toolName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(showDivider) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1062265559, $dirty2, -1, "com.openminis.app.ui.settings.AgentPolicyRow (OffloadPermissionScreen.kt:343)");
            }
            $composer3.startReplaceGroup(-2043669006);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(OffloadPermissionManager.INSTANCE.getLevel(toolName), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState currentLevel$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2043666068);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState expanded$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1277341989, "C349@15878L42,350@15944L19,360@16587L233,348@15845L986,372@17160L20,372@17199L587,372@17110L676:OffloadPermissionScreen.kt#jsbuih");
            String strStringResource = StringResources_androidKt.stringResource(R.string.perm_agent_policy, $composer3, 0);
            $composer3.startReplaceGroup(1980868476);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OffloadPermissionScreenKt.AgentPolicyRow$lambda$37$lambda$34$lambda$33(expanded$delegate2);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, null, 0L, (Function0) value$iv3, true, showDivider, 0L, ComposableLambdaKt.rememberComposableLambda(-1556245409, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$AgentPolicyRow$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C362@16638L30,363@16712L10,364@16763L24,361@16605L201:OffloadPermissionScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1556245409, $changed2, -1, "com.openminis.app.ui.settings.AgentPolicyRow.<anonymous>.<anonymous> (OffloadPermissionScreen.kt:361)");
                        }
                        TextKt.m3225Text4IGK_g(OffloadPermissionScreenKt.levelDisplayName(OffloadPermissionScreenKt.AgentPolicyRow$lambda$28(currentLevel$delegate), $composer4, 0), (Modifier) null, OffloadPermissionScreenKt.levelColor(OffloadPermissionScreenKt.AgentPolicyRow$lambda$28(currentLevel$delegate), $composer4, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelLarge(), $composer4, 0, 0, 65530);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), 0.0f, null, $composer3, (($dirty2 << 15) & 3670016) | 100884480, 0, 1678);
            boolean zAgentPolicyRow$lambda$31 = AgentPolicyRow$lambda$31(expanded$delegate2);
            $composer3.startReplaceGroup(1980907389);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                expanded$delegate = expanded$delegate2;
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OffloadPermissionScreenKt.AgentPolicyRow$lambda$37$lambda$36$lambda$35(expanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            } else {
                expanded$delegate = expanded$delegate2;
            }
            $composer3.endReplaceGroup();
            MinisMenuKt.m11118MinisMenuPrWQFw(zAgentPolicyRow$lambda$31, (Function0) it$iv3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, true, ComposableLambdaKt.rememberComposableLambda(1046830685, true, new OffloadPermissionScreenKt$AgentPolicyRow$1$4(toolName, currentLevel$delegate, expanded$delegate), $composer3, 54), $composer3, 48, 3456, 4092);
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
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OffloadPermissionScreenKt.AgentPolicyRow$lambda$38(toolName, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OffloadPermissionManager.PermissionLevel AgentPolicyRow$lambda$28(MutableState<OffloadPermissionManager.PermissionLevel> mutableState) {
        MutableState<OffloadPermissionManager.PermissionLevel> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean AgentPolicyRow$lambda$31(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentPolicyRow$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentPolicyRow$lambda$37$lambda$34$lambda$33(MutableState $expanded$delegate) {
        AgentPolicyRow$lambda$32($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentPolicyRow$lambda$37$lambda$36$lambda$35(MutableState $expanded$delegate) {
        AgentPolicyRow$lambda$32($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PermissionRow(final OffloadPermissionManager.ToolPermissionInfo tool, final boolean showDivider, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState expanded$delegate;
        Composer $composer3 = $composer.startRestartGroup(-1288846575);
        ComposerKt.sourceInformation($composer3, "C(PermissionRow)P(1)397@17944L77,398@18042L34,400@18082L1703:OffloadPermissionScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(tool) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(showDivider) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1288846575, $dirty2, -1, "com.openminis.app.ui.settings.PermissionRow (OffloadPermissionScreen.kt:396)");
            }
            $composer3.startReplaceGroup(-811797807);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(OffloadPermissionManager.INSTANCE.getLevel(tool.getToolName()), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState currentLevel$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-811794714);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState expanded$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1482827091, "C402@18129L15,403@18168L19,410@18575L233,401@18096L723,422@19148L20,422@19187L592,422@19098L681:OffloadPermissionScreen.kt#jsbuih");
            String str = toolTitle(tool, $composer3, $dirty2 & 14);
            $composer3.startReplaceGroup(-2126042474);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OffloadPermissionScreenKt.PermissionRow$lambda$49$lambda$46$lambda$45(expanded$delegate2);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            SettingsComponentsKt.m12361SettingsRowGQfvpZY(str, null, null, 0L, (Function0) value$iv3, true, showDivider, 0L, ComposableLambdaKt.rememberComposableLambda(2134363675, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$PermissionRow$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C412@18626L30,413@18700L10,414@18751L24,411@18593L201:OffloadPermissionScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2134363675, $changed2, -1, "com.openminis.app.ui.settings.PermissionRow.<anonymous>.<anonymous> (OffloadPermissionScreen.kt:411)");
                        }
                        TextKt.m3225Text4IGK_g(OffloadPermissionScreenKt.levelDisplayName(OffloadPermissionScreenKt.PermissionRow$lambda$40(currentLevel$delegate), $composer4, 0), (Modifier) null, OffloadPermissionScreenKt.levelColor(OffloadPermissionScreenKt.PermissionRow$lambda$40(currentLevel$delegate), $composer4, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelLarge(), $composer4, 0, 0, 65530);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), 0.0f, null, $composer3, (($dirty2 << 15) & 3670016) | 100884480, 0, 1678);
            boolean zPermissionRow$lambda$43 = PermissionRow$lambda$43(expanded$delegate2);
            $composer3.startReplaceGroup(-2126011113);
            ComposerKt.sourceInformation($composer3, "CC(remember):OffloadPermissionScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                expanded$delegate = expanded$delegate2;
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OffloadPermissionScreenKt.PermissionRow$lambda$49$lambda$48$lambda$47(expanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            } else {
                expanded$delegate = expanded$delegate2;
            }
            $composer3.endReplaceGroup();
            MinisMenuKt.m11118MinisMenuPrWQFw(zPermissionRow$lambda$43, (Function0) it$iv3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, true, ComposableLambdaKt.rememberComposableLambda(1389001053, true, new OffloadPermissionScreenKt$PermissionRow$1$4(tool, currentLevel$delegate, expanded$delegate), $composer3, 54), $composer3, 48, 3456, 4092);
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
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.OffloadPermissionScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OffloadPermissionScreenKt.PermissionRow$lambda$50(tool, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OffloadPermissionManager.PermissionLevel PermissionRow$lambda$40(MutableState<OffloadPermissionManager.PermissionLevel> mutableState) {
        MutableState<OffloadPermissionManager.PermissionLevel> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean PermissionRow$lambda$43(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PermissionRow$lambda$44(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionRow$lambda$49$lambda$46$lambda$45(MutableState $expanded$delegate) {
        PermissionRow$lambda$44($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionRow$lambda$49$lambda$48$lambda$47(MutableState $expanded$delegate) {
        PermissionRow$lambda$44($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int categoryHeaderRes(OffloadPermissionManager.PermissionCategory category) {
        switch (WhenMappings.$EnumSwitchMapping$0[category.ordinal()]) {
            case 1:
                return R.string.perm_section_privacy;
            case 2:
                return R.string.perm_section_media;
            case 3:
                return R.string.perm_section_system;
            case 4:
                return R.string.perm_section_a11y;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final String toolTitle(OffloadPermissionManager.ToolPermissionInfo tool, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-539764817);
        ComposerKt.sourceInformation($composer, "C(toolTitle)456@20661L19:OffloadPermissionScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-539764817, $changed, -1, "com.openminis.app.ui.settings.toolTitle (OffloadPermissionScreen.kt:453)");
        }
        int res = toolTitleRes(tool.getToolName());
        if (res == 0) {
            String displayName = tool.getDisplayName();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return displayName;
        }
        String strStringResource = StringResources_androidKt.stringResource(res, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int toolTitleRes(String toolName) {
        switch (toolName.hashCode()) {
            case -1600397930:
                if (toolName.equals("clipboard")) {
                    return R.string.perm_tool_clipboard;
                }
                return 0;
            case -989034367:
                if (toolName.equals("photos")) {
                    return R.string.perm_tool_photos;
                }
                return 0;
            case -690578759:
                if (toolName.equals("a11y_cli")) {
                    return R.string.perm_tool_a11y_cli;
                }
                return 0;
            case -567451565:
                if (toolName.equals("contacts")) {
                    return R.string.perm_tool_contacts;
                }
                return 0;
            case -178324674:
                if (toolName.equals("calendar")) {
                    return R.string.perm_tool_calendar;
                }
                return 0;
            case 1549809786:
                if (toolName.equals("shizuku_cli")) {
                    return R.string.perm_tool_shizuku_cli;
                }
                return 0;
            case 1901043637:
                if (toolName.equals("location")) {
                    return R.string.perm_tool_location;
                }
                return 0;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String levelDisplayName(OffloadPermissionManager.PermissionLevel level, Composer $composer, int $changed) {
        int i;
        $composer.startReplaceGroup(1591674966);
        ComposerKt.sourceInformation($composer, "C(levelDisplayName)471@21195L315:OffloadPermissionScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1591674966, $changed, -1, "com.openminis.app.ui.settings.levelDisplayName (OffloadPermissionScreen.kt:471)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[level.ordinal()]) {
            case 1:
                i = R.string.perm_level_bypass;
                break;
            case 2:
                i = R.string.perm_level_ask_once;
                break;
            case 3:
                i = R.string.perm_level_not_allowed;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long levelColor(OffloadPermissionManager.PermissionLevel level, Composer $composer, int $changed) {
        long primary;
        $composer.startReplaceGroup(-469323148);
        ComposerKt.sourceInformation($composer, "C(levelColor):OffloadPermissionScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-469323148, $changed, -1, "com.openminis.app.ui.settings.levelColor (OffloadPermissionScreen.kt:480)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[level.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(1426675949);
                ComposerKt.sourceInformation($composer, "481@21689L11");
                primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(1426678862);
                ComposerKt.sourceInformation($composer, "482@21780L11");
                primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getTertiary();
                $composer.endReplaceGroup();
                break;
            case 3:
                $composer.startReplaceGroup(1426681899);
                ComposerKt.sourceInformation($composer, "483@21875L11");
                primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(1426673159);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return primary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isA11yServiceEnabled(Context context) {
        String expected = context.getPackageName() + "/" + MinisAccessibilityService.class.getName();
        String enabled = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (enabled == null) {
            return false;
        }
        Iterable $this$any$iv = StringsKt.split$default((CharSequence) enabled, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.equals(it, expected, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAccessibilitySettings(Context context) {
        try {
            Intent $this$openAccessibilitySettings_u24lambda_u2452 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            $this$openAccessibilitySettings_u24lambda_u2452.addFlags(268435456);
            context.startActivity($this$openAccessibilitySettings_u24lambda_u2452);
        } catch (Throwable th) {
            try {
                Intent $this$openAccessibilitySettings_u24lambda_u2453 = new Intent("android.settings.SETTINGS");
                $this$openAccessibilitySettings_u24lambda_u2453.addFlags(268435456);
                context.startActivity($this$openAccessibilitySettings_u24lambda_u2453);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAppDetailsSettings(Context context) {
        try {
            Intent $this$openAppDetailsSettings_u24lambda_u2454 = new Intent(LinkPolicy.APP_DETAILS);
            $this$openAppDetailsSettings_u24lambda_u2454.setData(Uri.fromParts(MainScreenWatch.KEY_PACKAGE, context.getPackageName(), null));
            $this$openAppDetailsSettings_u24lambda_u2454.addFlags(268435456);
            context.startActivity($this$openAppDetailsSettings_u24lambda_u2454);
        } catch (Throwable th) {
            try {
                Intent $this$openAppDetailsSettings_u24lambda_u2455 = new Intent("android.settings.SETTINGS");
                $this$openAppDetailsSettings_u24lambda_u2455.addFlags(268435456);
                context.startActivity($this$openAppDetailsSettings_u24lambda_u2455);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int shizukuSubtitleRes(ShizukuManager.State state) {
        switch (WhenMappings.$EnumSwitchMapping$2[state.ordinal()]) {
            case 1:
                return R.string.shizuku_state_not_installed;
            case 2:
                return R.string.shizuku_state_not_running;
            case 3:
                return R.string.shizuku_state_need_permission;
            case 4:
                return R.string.shizuku_state_ready;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int shizukuActionTitleRes(ShizukuManager.State state) {
        switch (WhenMappings.$EnumSwitchMapping$2[state.ordinal()]) {
            case 1:
                return R.string.shizuku_install_btn;
            case 2:
                return R.string.shizuku_open_btn;
            case 3:
                return R.string.shizuku_grant_btn;
            case 4:
                return 0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final void performShizukuAction(Context context, ShizukuManager.State state) {
        switch (WhenMappings.$EnumSwitchMapping$2[state.ordinal()]) {
            case 1:
                ShizukuManager.INSTANCE.openInstallPage(context);
                return;
            case 2:
                ShizukuManager.INSTANCE.openShizukuApp(context);
                return;
            case 3:
                ShizukuManager.INSTANCE.requestPermission();
                return;
            case 4:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
