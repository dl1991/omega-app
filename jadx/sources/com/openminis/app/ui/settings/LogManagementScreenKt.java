package com.openminis.app.ui.settings;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.format.Formatter;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.FileProvider;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.deeplink.DeepLinkCoordinator;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: LogManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001ae\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\f\u001aª\u0001\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u001f\u001a\u0018\u0010 \u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0002¨\u0006#²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010'X\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"LogManagementScreen", "", "onBack", "Lkotlin/Function0;", "onLogFileClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "fileName", "onConfigAuditEntryClick", "auditId", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LogsBody", "context", "Landroid/content/Context;", "dailyLogs", "", "Lcom/openminis/app/logging/AppLogger$LogFileMeta;", "crashLogs", "totalSize", "", "loading", "", "loggingEnabled", "onToggleLogging", "loggingVerbose", "onSetVerbose", "onDeleteAll", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;JZZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "LogDetailScreen", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "shareLogFile", "file", "Ljava/io/File;", "app_githubDebug", "showDeleteAllConfirm", "tab", "lazyLog", "Lcom/openminis/app/ui/settings/LazyLogFile;", "loadError"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LogManagementScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogDetailScreen$lambda$47(String str, Function0 function0, int i, Composer composer, int i2) {
        LogDetailScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogManagementScreen$lambda$30(Function0 function0, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        LogManagementScreen(function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogsBody$lambda$33(Context context, List list, List list2, long j, boolean z, boolean z2, Function1 function1, boolean z3, Function1 function2, Function1 function3, Function0 function0, int i, int i2, Composer composer, int i3) {
        LogsBody(context, list, list2, j, z, z2, function1, z3, function2, function3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogManagementScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogManagementScreen$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void LogManagementScreen(final Function0<Unit> onBack, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function3;
        Function1<? super String, Unit> function4;
        Function1<? super String, Unit> function5;
        Function1<? super String, Unit> function6;
        Composer $composer2;
        final MutableState showDeleteAllConfirm$delegate;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(11919995);
        ComposerKt.sourceInformation($composer3, "C(LogManagementScreen)P(!1,2)71@3037L2,73@3174L2,75@3213L7,84@3792L56,85@3869L56,86@3947L31,87@3998L33,88@4064L34,89@4125L57,90@4209L57,95@4489L105,100@4795L30,100@4778L47,102@4852L30,103@4924L1440,103@4887L1477,131@6449L34,134@6544L1948,130@6415L2077,184@8578L32,189@8874L330,198@9234L176,186@8712L132,183@8534L887:LogManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function3 = function1;
        } else if (($changed & 48) == 0) {
            function3 = function1;
            $dirty |= $composer3.changedInstance(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function4 = function2;
        } else if (($changed & 384) == 0) {
            function4 = function2;
            $dirty |= $composer3.changedInstance(function4) ? 256 : 128;
        } else {
            function4 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function5 = function3;
            function6 = function4;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(-1180691762);
                ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LogManagementScreenKt.LogManagementScreen$lambda$1$lambda$0((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function5 = (Function1) it$iv;
            } else {
                function5 = function3;
            }
            if (i3 != 0) {
                $composer3.startReplaceGroup(-1180687378);
                ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LogManagementScreenKt.LogManagementScreen$lambda$3$lambda$2((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer3.endReplaceGroup();
                function6 = (Function1) it$iv2;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(11919995, $dirty2, -1, "com.openminis.app.ui.settings.LogManagementScreen (LogManagementScreen.kt:74)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-1180667548);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateListOf();
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            SnapshotStateList dailyLogs = (SnapshotStateList) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1180665084);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateListOf();
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            SnapshotStateList crashLogs = (SnapshotStateList) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1180662613);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableState totalSize$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1180660979);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState loading$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1180658866);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            MutableState showDeleteAllConfirm$delegate2 = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1180656891);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(AppLogger.INSTANCE.isEnabled(context)), null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            MutableState loggingEnabled$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1180654203);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(AppLogger.INSTANCE.isVerbose(context)), null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv9 = mutableStateMutableStateOf$default;
            }
            MutableState loggingVerbose$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1180645195);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object objConsumePendingLogsTab = DeepLinkCoordinator.INSTANCE.consumePendingLogsTab();
                if (objConsumePendingLogsTab == null) {
                    objConsumePendingLogsTab = Routes.LOGS;
                }
                Object value$iv9 = objConsumePendingLogsTab;
                $composer3.updateRememberedValue(value$iv9);
                it$iv10 = value$iv9;
            }
            final String initialTab = (String) it$iv10;
            $composer3.endReplaceGroup();
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(-1180635478);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogManagementScreenKt.LogManagementScreen$lambda$23$lambda$22(initialTab);
                    }
                };
                $composer3.updateRememberedValue(value$iv10);
                it$iv11 = value$iv10;
            }
            $composer3.endReplaceGroup();
            MutableState tab$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv11, $composer3, 48);
            $composer3.startReplaceGroup(-1180633654);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv12 = $composer3.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer3.updateRememberedValue(value$iv11);
                it$iv12 = value$iv11;
            }
            MutableState refreshTrigger = (MutableState) it$iv12;
            $composer3.endReplaceGroup();
            Object value = refreshTrigger.getValue();
            $composer3.startReplaceGroup(-1180629940);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            Object it$iv13 = $composer3.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = (Function2) new LogManagementScreenKt$LogManagementScreen$3$1(dailyLogs, crashLogs, loading$delegate, totalSize$delegate, null);
                $composer3.updateRememberedValue(value$iv12);
                it$iv13 = value$iv12;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(value, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv13, $composer3, 0);
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.log_title, $composer3, 0), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(1942156765, true, new C19484(function6, context, dailyLogs, crashLogs, function5, tab$delegate, totalSize$delegate, loading$delegate, loggingEnabled$delegate, loggingVerbose$delegate, showDeleteAllConfirm$delegate2), $composer3, 54), $composer3, (($dirty2 << 3) & 112) | 102236160, 188);
            if (LogManagementScreen$lambda$13(showDeleteAllConfirm$delegate2)) {
                $composer3.startReplaceGroup(-1180514420);
                ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
                Object it$iv14 = $composer3.rememberedValue();
                if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                    showDeleteAllConfirm$delegate = showDeleteAllConfirm$delegate2;
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LogManagementScreenKt.LogManagementScreen$lambda$29$lambda$28(showDeleteAllConfirm$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv13);
                    it$iv14 = value$iv13;
                } else {
                    showDeleteAllConfirm$delegate = showDeleteAllConfirm$delegate2;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv14, ComposableLambdaKt.rememberComposableLambda(1709267592, true, new AnonymousClass6(refreshTrigger, showDeleteAllConfirm$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(2095129994, true, new AnonymousClass7(showDeleteAllConfirm$delegate), $composer2, 54), null, ComposableSingletons$LogManagementScreenKt.INSTANCE.m11916getLambda5$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1621043699, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt.LogManagementScreen.8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C187@8735L94,187@8730L100:LogManagementScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1621043699, $changed2, -1, "com.openminis.app.ui.settings.LogManagementScreen.<anonymous> (LogManagementScreen.kt:187)");
                            }
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.log_delete_confirm_text, new Object[]{Formatter.formatFileSize(context, LogManagementScreenKt.LogManagementScreen$lambda$7(totalSize$delegate))}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function7 = function5;
            final Function1<? super String, Unit> function8 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogManagementScreenKt.LogManagementScreen$lambda$30(onBack, function7, function8, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long LogManagementScreen$lambda$7(MutableState<Long> mutableState) {
        MutableState<Long> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogManagementScreen$lambda$8(MutableState<Long> mutableState, long j) {
        mutableState.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LogManagementScreen$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogManagementScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean LogManagementScreen$lambda$13(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogManagementScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LogManagementScreen$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogManagementScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LogManagementScreen$lambda$19(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogManagementScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState LogManagementScreen$lambda$23$lambda$22(String $initialTab) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default($initialTab, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LogManagementScreen$lambda$24(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogManagementScreen$lambda$25(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogManagementScreen$refresh(MutableState<Integer> mutableState) {
        mutableState.setValue(Integer.valueOf(mutableState.getValue().intValue() + 1));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LogManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19484 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SnapshotStateList<AppLogger.LogFileMeta> $crashLogs;
        final /* synthetic */ SnapshotStateList<AppLogger.LogFileMeta> $dailyLogs;
        final /* synthetic */ MutableState<Boolean> $loading$delegate;
        final /* synthetic */ MutableState<Boolean> $loggingEnabled$delegate;
        final /* synthetic */ MutableState<Boolean> $loggingVerbose$delegate;
        final /* synthetic */ Function1<String, Unit> $onConfigAuditEntryClick;
        final /* synthetic */ Function1<String, Unit> $onLogFileClick;
        final /* synthetic */ MutableState<Boolean> $showDeleteAllConfirm$delegate;
        final /* synthetic */ MutableState<String> $tab$delegate;
        final /* synthetic */ MutableState<Long> $totalSize$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C19484(Function1<? super String, Unit> function1, Context context, SnapshotStateList<AppLogger.LogFileMeta> snapshotStateList, SnapshotStateList<AppLogger.LogFileMeta> snapshotStateList2, Function1<? super String, Unit> function2, MutableState<String> mutableState, MutableState<Long> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6) {
            this.$onConfigAuditEntryClick = function1;
            this.$context = context;
            this.$dailyLogs = snapshotStateList;
            this.$crashLogs = snapshotStateList2;
            this.$onLogFileClick = function2;
            this.$tab$delegate = mutableState;
            this.$totalSize$delegate = mutableState2;
            this.$loading$delegate = mutableState3;
            this.$loggingEnabled$delegate = mutableState4;
            this.$loggingVerbose$delegate = mutableState5;
            this.$showDeleteAllConfirm$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C141@6846L551,137@6677L720:LogManagementScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1942156765, $changed, -1, "com.openminis.app.ui.settings.LogManagementScreen.<anonymous> (LogManagementScreen.kt:137)");
                }
                SegmentedButtonKt.m2988SingleChoiceSegmentedButtonRowuFdPcIQ(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), 0.0f, ComposableLambdaKt.rememberComposableLambda(662381224, true, new AnonymousClass1(this.$tab$delegate), $composer, 54), $composer, 390, 2);
                if (Intrinsics.areEqual(LogManagementScreenKt.LogManagementScreen$lambda$24(this.$tab$delegate), "config-audit")) {
                    $composer.startReplaceGroup(1390217489);
                    ComposerKt.sourceInformation($composer, "156@7499L91");
                    ConfigAuditScreenKt.ConfigAuditScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), this.$onConfigAuditEntryClick, $composer, 6, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1390410247);
                    ComposerKt.sourceInformation($composer, "167@8041L113,172@8236L113,177@8430L31,160@7761L715");
                    Context context = this.$context;
                    SnapshotStateList<AppLogger.LogFileMeta> snapshotStateList = this.$dailyLogs;
                    SnapshotStateList<AppLogger.LogFileMeta> snapshotStateList2 = this.$crashLogs;
                    long jLogManagementScreen$lambda$7 = LogManagementScreenKt.LogManagementScreen$lambda$7(this.$totalSize$delegate);
                    boolean zLogManagementScreen$lambda$10 = LogManagementScreenKt.LogManagementScreen$lambda$10(this.$loading$delegate);
                    boolean zLogManagementScreen$lambda$16 = LogManagementScreenKt.LogManagementScreen$lambda$16(this.$loggingEnabled$delegate);
                    $composer.startReplaceGroup(-370776900);
                    ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$context);
                    final Context context2 = this.$context;
                    final MutableState<Boolean> mutableState = this.$loggingEnabled$delegate;
                    Object value$iv = $composer.rememberedValue();
                    if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LogManagementScreenKt.C19484.invoke$lambda$1$lambda$0(context2, mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function1 function1 = (Function1) value$iv;
                    $composer.endReplaceGroup();
                    boolean zLogManagementScreen$lambda$19 = LogManagementScreenKt.LogManagementScreen$lambda$19(this.$loggingVerbose$delegate);
                    $composer.startReplaceGroup(-370770660);
                    ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.$context);
                    final Context context3 = this.$context;
                    final MutableState<Boolean> mutableState2 = this.$loggingVerbose$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$4$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LogManagementScreenKt.C19484.invoke$lambda$3$lambda$2(context3, mutableState2, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    }
                    Function1 function2 = (Function1) it$iv;
                    $composer.endReplaceGroup();
                    Function1<String, Unit> function3 = this.$onLogFileClick;
                    $composer.startReplaceGroup(-370764534);
                    ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState3 = this.$showDeleteAllConfirm$delegate;
                    Object value$iv3 = $composer.rememberedValue();
                    if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$4$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LogManagementScreenKt.C19484.invoke$lambda$5$lambda$4(mutableState3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                    }
                    $composer.endReplaceGroup();
                    LogManagementScreenKt.LogsBody(context, snapshotStateList, snapshotStateList2, jLogManagementScreen$lambda$7, zLogManagementScreen$lambda$10, zLogManagementScreen$lambda$16, function1, zLogManagementScreen$lambda$19, function2, function3, (Function0) value$iv3, $composer, 432, 6);
                    $composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: LogManagementScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $tab$delegate;

            AnonymousClass1(MutableState<String> mutableState) {
                this.$tab$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceSegmentedButtonRowScope singleChoiceSegmentedButtonRowScope, Composer composer, Integer num) {
                invoke(singleChoiceSegmentedButtonRowScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(SingleChoiceSegmentedButtonRowScope SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
                ComposerKt.sourceInformation($composer, "C144@6945L16,145@7011L31,142@6860L242,149@7208L24,150@7282L31,147@7115L272:LogManagementScreen.kt#jsbuih");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed(SingleChoiceSegmentedButtonRow) ? 4 : 2;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(662381224, $dirty2, -1, "com.openminis.app.ui.settings.LogManagementScreen.<anonymous>.<anonymous> (LogManagementScreen.kt:142)");
                    }
                    boolean zAreEqual = Intrinsics.areEqual(LogManagementScreenKt.LogManagementScreen$lambda$24(this.$tab$delegate), Routes.LOGS);
                    $composer.startReplaceGroup(-2066303782);
                    ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$tab$delegate);
                    final MutableState<String> mutableState = this.$tab$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$4$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LogManagementScreenKt.C19484.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SegmentedButtonKt.SegmentedButton(SingleChoiceSegmentedButtonRow, zAreEqual, (Function0<Unit>) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(0, 2, null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LogManagementScreenKt.INSTANCE.m11912getLambda1$app_githubDebug(), $composer, $dirty2 & 14, 6, TarConstants.SPARSELEN_GNU_SPARSE);
                    boolean zAreEqual2 = Intrinsics.areEqual(LogManagementScreenKt.LogManagementScreen$lambda$24(this.$tab$delegate), "config-audit");
                    $composer.startReplaceGroup(-2066295358);
                    ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(this.$tab$delegate);
                    final MutableState<String> mutableState2 = this.$tab$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$4$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LogManagementScreenKt.C19484.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    SegmentedButtonKt.SegmentedButton(SingleChoiceSegmentedButtonRow, zAreEqual2, (Function0<Unit>) it$iv2, SegmentedButtonDefaults.INSTANCE.itemShape(1, 2, null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LogManagementScreenKt.INSTANCE.m11913getLambda2$app_githubDebug(), $composer, $dirty2 & 14, 6, TarConstants.SPARSELEN_GNU_SPARSE);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $tab$delegate) {
                LogManagementScreenKt.LogManagementScreen$lambda$25($tab$delegate, Routes.LOGS);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState $tab$delegate) {
                LogManagementScreenKt.LogManagementScreen$lambda$25($tab$delegate, "config-audit");
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $loggingEnabled$delegate, boolean it) {
            LogManagementScreenKt.LogManagementScreen$lambda$17($loggingEnabled$delegate, it);
            AppLogger.INSTANCE.setEnabled($context, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Context $context, MutableState $loggingVerbose$delegate, boolean it) {
            LogManagementScreenKt.LogManagementScreen$lambda$20($loggingVerbose$delegate, it);
            AppLogger.INSTANCE.setVerbose($context, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState $showDeleteAllConfirm$delegate) {
            LogManagementScreenKt.LogManagementScreen$lambda$14($showDeleteAllConfirm$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogManagementScreen$lambda$29$lambda$28(MutableState $showDeleteAllConfirm$delegate) {
        LogManagementScreen$lambda$14($showDeleteAllConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: LogManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Integer> $refreshTrigger;
        final /* synthetic */ MutableState<Boolean> $showDeleteAllConfirm$delegate;

        AnonymousClass6(MutableState<Integer> mutableState, MutableState<Boolean> mutableState2) {
            this.$refreshTrigger = mutableState;
            this.$showDeleteAllConfirm$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C190@8918L140,190@8892L298:LogManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1709267592, $changed, -1, "com.openminis.app.ui.settings.LogManagementScreen.<anonymous> (LogManagementScreen.kt:190)");
            }
            $composer.startReplaceGroup(-370748809);
            ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
            final MutableState<Integer> mutableState = this.$refreshTrigger;
            final MutableState<Boolean> mutableState2 = this.$showDeleteAllConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogManagementScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$LogManagementScreenKt.INSTANCE.m11914getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $refreshTrigger, MutableState $showDeleteAllConfirm$delegate) {
            AppLogger.INSTANCE.clearLogs();
            LogManagementScreenKt.LogManagementScreen$refresh($refreshTrigger);
            LogManagementScreenKt.LogManagementScreen$lambda$14($showDeleteAllConfirm$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: LogManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDeleteAllConfirm$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$showDeleteAllConfirm$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showDeleteAllConfirm$delegate) {
            LogManagementScreenKt.LogManagementScreen$lambda$14($showDeleteAllConfirm$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C199@9278L32,199@9252L144:LogManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2095129994, $changed, -1, "com.openminis.app.ui.settings.LogManagementScreen.<anonymous> (LogManagementScreen.kt:199)");
            }
            $composer.startReplaceGroup(-370737397);
            ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDeleteAllConfirm$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogManagementScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogManagementScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$LogManagementScreenKt.INSTANCE.m11915getLambda4$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogsBody(final Context context, final List<AppLogger.LogFileMeta> list, final List<AppLogger.LogFileMeta> list2, final long totalSize, final boolean loading, final boolean loggingEnabled, final Function1<? super Boolean, Unit> function1, final boolean loggingVerbose, final Function1<? super Boolean, Unit> function2, final Function1<? super String, Unit> function3, final Function0<Unit> function0, Composer $composer, final int $changed, final int $changed1) {
        int $dirty;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        Composer $composer2 = $composer.startRestartGroup(491181409);
        ComposerKt.sourceInformation($composer2, "C(LogsBody)P(!1,2!1,10!2,9!1,8,7)226@10097L21,223@10005L4850:LogManagementScreen.kt#jsbuih");
        int $dirty2 = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(context) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(list2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(totalSize) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer2.changed(loading) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changed(loggingEnabled) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty2 |= $composer2.changed(loggingVerbose) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function2) ? 67108864 : 33554432;
        }
        if ((805306368 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function3) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty3 = $dirty1;
        if (($dirty2 & 306783379) != 306783378 || ($dirty3 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(491181409, $dirty2, $dirty3, "com.openminis.app.ui.settings.LogsBody (LogManagementScreen.kt:221)");
            }
            boolean anyFiles = (list.isEmpty() && list2.isEmpty()) ? false : true;
            $dirty = $dirty2;
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, $i$f$Column);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            boolean anyFiles2 = anyFiles;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor;
                $composer2.createNode(function4);
            } else {
                function4 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            $composer2.startReplaceGroup(1425369680);
            ComposerKt.sourceInformation($composer2, "C230@10251L44,231@10318L51,232@10381L254,229@10213L422,279@12206L42,280@12271L49,281@12332L747,278@12168L911,341@14819L30:LogManagementScreen.kt#jsbuih");
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.log_section_logging, $composer2, 0), StringResources_androidKt.stringResource(R.string.log_section_logging_footer, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(-2016842553, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogsBody$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsSection, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer3, "C234@10438L42,233@10395L230:LogManagementScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2016842553, $changed2, -1, "com.openminis.app.ui.settings.LogsBody.<anonymous>.<anonymous> (LogManagementScreen.kt:233)");
                        }
                        SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(StringResources_androidKt.stringResource(R.string.log_enable_switch, $composer3, 0), null, loggingEnabled, function1, null, 0L, false, false, $composer3, 12582912, 114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 3072, 4);
            $composer2.startReplaceGroup(45991844);
            ComposerKt.sourceInformation($composer2, "244@10791L49,245@10867L48,246@10931L523,243@10749L705");
            if (loggingEnabled) {
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.log_section_detail_level, $composer2, 0), StringResources_androidKt.stringResource(R.string.log_detail_level_footer, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(-762962356, true, new LogManagementScreenKt$LogsBody$1$2(loggingVerbose, function2), $composer2, 54), $composer2, 3072, 4);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(46025105);
            ComposerKt.sourceInformation($composer2, "266@11795L251");
            if (loading) {
                Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function5 = constructor2;
                    $composer2.createNode(function5);
                } else {
                    function5 = constructor2;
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
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -209562478, "C272@12005L27:LogManagementScreen.kt#jsbuih");
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, $composer2, 0, 31);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
                $composer2.endReplaceGroup();
            } else {
                $composer2.endReplaceGroup();
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.log_section_files, $composer2, 0), StringResources_androidKt.stringResource(R.string.log_section_files_footer, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(261590000, true, new LogManagementScreenKt$LogsBody$1$4(list, context, function3), $composer2, 54), $composer2, 3072, 4);
                $composer2.startReplaceGroup(46070123);
                ComposerKt.sourceInformation($composer2, "306@13375L408,303@13207L576");
                if (!list2.isEmpty()) {
                    SettingsComponentsKt.SettingsSection("Crash Logs", "Most recent " + list2.size() + " crash report(s) (Java/Kotlin + native).", null, ComposableLambdaKt.rememberComposableLambda(1761578900, true, new LogManagementScreenKt$LogsBody$1$5(list2, context, function3), $composer2, 54), $composer2, 3078, 4);
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(46093242);
                ComposerKt.sourceInformation($composer2, "321@13948L44,322@14019L97,323@14132L667,320@13906L893");
                if (anyFiles2) {
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.log_section_storage, $composer2, 0), StringResources_androidKt.stringResource(R.string.log_section_storage_footer, new Object[]{Formatter.formatFileSize(context, totalSize)}, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(873541363, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogsBody$1$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope SettingsSection, Composer $composer3, int $changed2) {
                            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer3, "C325@14191L45,326@14285L11,330@14460L306,324@14150L635:LogManagementScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(873541363, $changed2, -1, "com.openminis.app.ui.settings.LogsBody.<anonymous>.<anonymous> (LogManagementScreen.kt:324)");
                                }
                                String strStringResource = StringResources_androidKt.stringResource(R.string.log_delete_all_title, $composer3, 0);
                                long error = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError();
                                Function0<Unit> function6 = function0;
                                final Context context2 = context;
                                final long j = totalSize;
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, null, 0L, function6, false, false, error, ComposableLambdaKt.rememberComposableLambda(-1763178633, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogsBody$1$6.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer4, int $changed3) {
                                        ComposerKt.sourceInformation($composer4, "C333@14616L10,334@14689L11,331@14486L258:LogManagementScreen.kt#jsbuih");
                                        if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1763178633, $changed3, -1, "com.openminis.app.ui.settings.LogsBody.<anonymous>.<anonymous>.<anonymous> (LogManagementScreen.kt:331)");
                                            }
                                            String fileSize = Formatter.formatFileSize(context2, j);
                                            Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                                            TextKt.m3225Text4IGK_g(fileSize, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 0, 65530);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer4.skipToGroupEnd();
                                    }
                                }, $composer3, 54), 0.0f, null, $composer3, 102432768, 0, 1550);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }, $composer2, 54), $composer2, 3072, 4);
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer2, 6);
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
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogManagementScreenKt.LogsBody$lambda$33(context, list, list2, totalSize, loading, loggingEnabled, function1, loggingVerbose, function2, function3, function0, $changed, $changed1, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void LogDetailScreen(final String fileName, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1112835928);
        ComposerKt.sourceInformation($composer3, "C(LogDetailScreen)448@18896L7,449@18923L57,450@19002L52,451@19074L43,453@19148L615,453@19123L640,473@19796L46,473@19769L73,478@19875L762,496@20645L1960,477@19848L2757:LogManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(fileName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1112835928, $dirty2, -1, "com.openminis.app.ui.settings.LogDetailScreen (LogManagementScreen.kt:447)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(1795571027);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState lazyLog$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1795573550);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState loadError$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1795575845);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            boolean invalid$iv3 = ($dirty2 & 14) == 4;
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState loading$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1795578785);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(loading$delegate) | $composer3.changed(loadError$delegate) | $composer3.changed(lazyLog$delegate) | $composer3.changedInstance(context) | (($dirty2 & 14) == 4);
            Object value$iv4 = $composer3.rememberedValue();
            if (invalid$iv4 || value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new LogManagementScreenKt$LogDetailScreen$1$1(loading$delegate, loadError$delegate, context, fileName, lazyLog$delegate, null);
                $composer3.updateRememberedValue(value$iv4);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(fileName, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv4, $composer3, $dirty2 & 14);
            $composer3.startReplaceGroup(1795598952);
            ComposerKt.sourceInformation($composer3, "CC(remember):LogManagementScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changed(lazyLog$delegate);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LogManagementScreenKt.LogDetailScreen$lambda$46$lambda$45(lazyLog$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(fileName, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv4, $composer3, $dirty2 & 14);
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1479718628, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt.LogDetailScreen.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C480@19942L18,481@19995L217,486@20240L372,479@19905L722:LogManagementScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1479718628, $changed2, -1, "com.openminis.app.ui.settings.LogDetailScreen.<anonymous> (LogManagementScreen.kt:479)");
                        }
                        final String str = fileName;
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2144690404, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt.LogDetailScreen.3.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C480@19944L14:LogManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2144690404, $changed3, -1, "com.openminis.app.ui.settings.LogDetailScreen.<anonymous>.<anonymous> (LogManagementScreen.kt:480)");
                                }
                                TextKt.m3225Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function0 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(420082082, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt.LogDetailScreen.3.2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C482@20017L177:LogManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(420082082, $changed3, -1, "com.openminis.app.ui.settings.LogDetailScreen.<anonymous>.<anonymous> (LogManagementScreen.kt:482)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$LogManagementScreenKt.INSTANCE.m11917getLambda6$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(-1183736487, true, new C02973(context, fileName), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: LogManagementScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02973 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ String $fileName;

                    C02973(Context context, String str) {
                        this.$context = context;
                        this.$fileName = str;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C487@20283L176,487@20262L332:LogManagementScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1183736487, $changed, -1, "com.openminis.app.ui.settings.LogDetailScreen.<anonymous>.<anonymous> (LogManagementScreen.kt:487)");
                        }
                        $composer.startReplaceGroup(1850627912);
                        ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changed(this.$fileName);
                        final Context context = this.$context;
                        final String str = this.$fileName;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$3$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LogManagementScreenKt.AnonymousClass3.C02973.invoke$lambda$1$lambda$0(context, str);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$LogManagementScreenKt.INSTANCE.m11918getLambda7$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Context $context, String $fileName) {
                        File file = new File(new File($context.getFilesDir(), Routes.LOGS), $fileName);
                        if (file.exists()) {
                            LogManagementScreenKt.shareLogFile($context, file);
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(759140263, true, new AnonymousClass4(loading$delegate, loadError$delegate, lazyLog$delegate), $composer3, 54), $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogManagementScreenKt.LogDetailScreen$lambda$47(fileName, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyLogFile LogDetailScreen$lambda$35(MutableState<LazyLogFile> mutableState) {
        MutableState<LazyLogFile> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LogDetailScreen$lambda$38(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LogDetailScreen$lambda$41(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogDetailScreen$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult LogDetailScreen$lambda$46$lambda$45(final MutableState $lazyLog$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$lambda$46$lambda$45$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                LazyLogFile lazyLogFileLogDetailScreen$lambda$35 = LogManagementScreenKt.LogDetailScreen$lambda$35($lazyLog$delegate);
                if (lazyLogFileLogDetailScreen$lambda$35 != null) {
                    lazyLogFileLogDetailScreen$lambda$35.close();
                }
            }
        };
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: LogManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<LazyLogFile> $lazyLog$delegate;
        final /* synthetic */ MutableState<String> $loadError$delegate;
        final /* synthetic */ MutableState<Boolean> $loading$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<LazyLogFile> mutableState3) {
            this.$loading$delegate = mutableState;
            this.$loadError$delegate = mutableState2;
            this.$lazyLog$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C:LogManagementScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(759140263, $dirty2, -1, "com.openminis.app.ui.settings.LogDetailScreen.<anonymous> (LogManagementScreen.kt:497)");
            }
            if (LogManagementScreenKt.LogDetailScreen$lambda$41(this.$loading$delegate)) {
                $composer.startReplaceGroup(-1376369188);
                ComposerKt.sourceInformation($composer, "499@20714L269");
                Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1535535568, "C505@20938L27:LogManagementScreen.kt#jsbuih");
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, $composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else if (LogManagementScreenKt.LogDetailScreen$lambda$38(this.$loadError$delegate) != null) {
                $composer.startReplaceGroup(-1376026049);
                ComposerKt.sourceInformation($composer, "509@21049L618");
                Modifier modifier$iv2 = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                MutableState<String> mutableState = this.$loadError$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor2;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor2;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1535878707, "C520@21522L11,515@21273L376:LogManagementScreen.kt#jsbuih");
                String strLogDetailScreen$lambda$38 = LogManagementScreenKt.LogDetailScreen$lambda$38(mutableState);
                if (strLogDetailScreen$lambda$38 == null) {
                    strLogDetailScreen$lambda$38 = "";
                }
                TextKt.m3225Text4IGK_g(strLogDetailScreen$lambda$38, PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), $composer, 48, 0, 65532);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else if (LogManagementScreenKt.LogDetailScreen$lambda$35(this.$lazyLog$delegate) != null) {
                $composer.startReplaceGroup(-1375342499);
                ComposerKt.sourceInformation($composer, "533@21990L585,528@21767L808");
                final LazyLogFile log = LogManagementScreenKt.LogDetailScreen$lambda$35(this.$lazyLog$delegate);
                Intrinsics.checkNotNull(log);
                Modifier modifierM836paddingVpY3zN4 = PaddingKt.m836paddingVpY3zN4(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                $composer.startReplaceGroup(94190018);
                ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(log);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LogManagementScreenKt.AnonymousClass4.invoke$lambda$3$lambda$2(log, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierM836paddingVpY3zN4, null, null, false, null, null, null, false, null, (Function1) it$iv, $composer, 0, 510);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1374490743);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(final LazyLogFile $log, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.items$default(LazyColumn, $log.getLineCount(), null, null, ComposableLambdaKt.composableLambdaInstance(564792329, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$4$3$1$1
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope items, int i, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter(items, "$this$items");
                    ComposerKt.sourceInformation($composer, "C541@22392L11,535@22064L471:LogManagementScreen.kt#jsbuih");
                    int $dirty = $changed;
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(i) ? 32 : 16;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 145) == 144 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(564792329, $dirty2, -1, "com.openminis.app.ui.settings.LogDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LogManagementScreen.kt:535)");
                    }
                    TextKt.m3225Text4IGK_g($log.readLine(i), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646108, (DefaultConstructorMarker) null), $composer, 48, 0, 65532);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 6, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shareLogFile(Context context, File file) {
        try {
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.setClipData(ClipData.newRawUri(file.getName(), uri));
            intent.addFlags(1);
            Intent chooser = Intent.createChooser(intent, context.getString(R.string.log_share_chooser));
            chooser.addFlags(1);
            context.startActivity(chooser);
        } catch (Exception e) {
            AppLogger.INSTANCE.warning("LogShare", "FileProvider share failed for " + file.getName() + ": " + e.getMessage() + " — falling back to EXTRA_TEXT");
            try {
                String text = StringsKt.take(FilesKt.readText$default(file, null, 1, null), 100000);
                Intent $this$shareLogFile_u24lambda_u2449 = new Intent("android.intent.action.SEND");
                $this$shareLogFile_u24lambda_u2449.setType("text/plain");
                $this$shareLogFile_u24lambda_u2449.putExtra("android.intent.extra.TEXT", text);
                context.startActivity(Intent.createChooser($this$shareLogFile_u24lambda_u2449, context.getString(R.string.log_share_chooser)));
            } catch (Exception e2) {
            }
        }
    }
}
