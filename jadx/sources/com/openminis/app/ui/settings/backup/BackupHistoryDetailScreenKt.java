package com.openminis.app.ui.settings.backup;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.outlined.CheckCircleKt;
import androidx.compose.material.icons.outlined.ErrorOutlineKt;
import androidx.compose.material.icons.outlined.WarningKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.backup.BackupCategory;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.backup.BackupLogRules;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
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
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052 \b\u0002\u0010\u0007\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\u0010\u001aT\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a\u0015\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cH\u0003¢\u0006\u0002\u0010\u001d\u001a/\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00162\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003¢\u0006\u0002\u0010!\u001a\u001d\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010'\u001a\u0017\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020*H\u0003¢\u0006\u0004\b+\u0010,\u001a\u0012\u0010-\u001a\u0004\u0018\u00010\u000f2\u0006\u0010.\u001a\u00020 H\u0002\u001a\u0010\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u000201H\u0000\u001a\u0010\u00102\u001a\u00020\u000f2\u0006\u00100\u001a\u000201H\u0000\"\u000e\u0010\"\u001a\u00020#X\u0080T¢\u0006\u0002\n\u0000¨\u00063²\u0006\n\u00104\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0012\u00108\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u000109X\u008a\u008e\u0002"}, d2 = {"BackupHistoryDetailScreen", "", "record", "Lcom/openminis/app/backup/BackupHistory$Record;", "onBack", "Lkotlin/Function0;", "onRemove", "onRemoveWithFiles", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult;", "", "onRemoved", "onOpenSkipped", "onOpenDestination", "", "(Lcom/openminis/app/backup/BackupHistory$Record;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "DetailRow", "label", "value", "onClick", "showDivider", "", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "StatusValue", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/backup/BackupHistory$Status;", "(Lcom/openminis/app/backup/BackupHistory$Status;Landroidx/compose/runtime/Composer;I)V", "DestinationOutcomeRow", "outcome", "Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "(Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "LOG_COLLAPSED_COUNT", "", "LogRow", "entry", "Lcom/openminis/app/backup/BackupHistory$LogEntry;", "(Lcom/openminis/app/backup/BackupHistory$LogEntry;ZLandroidx/compose/runtime/Composer;I)V", "RowDivider", "inset", "Landroidx/compose/ui/unit/Dp;", "RowDivider-8Feqmps", "(FLandroidx/compose/runtime/Composer;I)V", "destinationSubtitle", "d", "durationText", "millis", "", "formatTimeOnly", "app_githubDebug", "confirmRemove", "showAllLog", "confirmDeleteFiles", "deletingFiles", "deleteFailure", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackupHistoryDetailScreenKt {
    public static final int LOG_COLLAPSED_COUNT = 100;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupHistoryDetailScreen$lambda$30(BackupHistory.Record record, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function0 function4, Function1 function5, int i, int i2, Composer composer, int i3) {
        BackupHistoryDetailScreen(record, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationOutcomeRow$lambda$42(BackupHistory.DestinationOutcome destinationOutcome, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        DestinationOutcomeRow(destinationOutcome, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRow$lambda$34(String str, String str2, Function0 function0, boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        DetailRow(str, str2, function0, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogRow$lambda$46(BackupHistory.LogEntry logEntry, boolean z, int i, Composer composer, int i2) {
        LogRow(logEntry, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RowDivider_8Feqmps$lambda$47(float f, int i, Composer composer, int i2) {
        m12539RowDivider8Feqmps(f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusValue$lambda$36(BackupHistory.Status status, int i, Composer composer, int i2) {
        StatusValue(status, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0379  */
    public static final void BackupHistoryDetailScreen(final BackupHistory.Record record, final Function0<Unit> onBack, final Function0<Unit> onRemove, Function1<? super Continuation<? super BackupViewModel.DeleteWithFilesResult>, ? extends Object> function1, Function0<Unit> function0, Function0<Unit> function2, Function1<? super String, Unit> function3, Composer $composer, final int $changed, final int i) {
        Function1<? super Continuation<? super BackupViewModel.DeleteWithFilesResult>, ? extends Object> function4;
        Function0<Unit> function5;
        Function0<Unit> function6;
        Function1<? super String, Unit> function7;
        Function1<? super Continuation<? super BackupViewModel.DeleteWithFilesResult>, ? extends Object> function8;
        Function0<Unit> function9;
        final Function0<Unit> function10;
        final Function1<? super String, Unit> function11;
        boolean z;
        final MutableState deleteFailure$delegate;
        int count$iv;
        boolean z2;
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onRemove, "onRemove");
        Composer $composer2 = $composer.startRestartGroup(379409619);
        ComposerKt.sourceInformation($composer2, "C(BackupHistoryDetailScreen)P(6!1,3,4,5,2)78@3674L2,79@3710L2,82@3794L34,83@3851L45,89@4266L34,90@4326L34,91@4386L48,92@4451L24,93@4507L7,104@4953L318,113@5279L5836,101@4841L6274,*368@16869L24,378@17266L157,370@17003L233,367@16825L609:BackupHistoryDetailScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(record) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onRemove) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            function4 = function1;
        } else if (($changed & 3072) == 0) {
            function4 = function1;
            $dirty |= $composer2.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function1;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function5 = function0;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function5 = function0;
            $dirty |= $composer2.changedInstance(function5) ? 16384 : 8192;
        } else {
            function5 = function0;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function6 = function2;
        } else if ((196608 & $changed) == 0) {
            function6 = function2;
            $dirty |= $composer2.changedInstance(function6) ? 131072 : 65536;
        } else {
            function6 = function2;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
            function7 = function3;
        } else if ((1572864 & $changed) == 0) {
            function7 = function3;
            $dirty |= $composer2.changedInstance(function7) ? 1048576 : 524288;
        } else {
            function7 = function3;
        }
        if (($dirty & 599187) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function8 = function4;
            function11 = function7;
        } else {
            function8 = i2 != 0 ? null : function4;
            if (i3 != 0) {
                $composer2.startReplaceGroup(1938495852);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function9 = (Function0) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function9 = function5;
            }
            if (i4 != 0) {
                $composer2.startReplaceGroup(1938497004);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                function10 = (Function0) it$iv2;
                $composer2.endReplaceGroup();
            } else {
                function10 = function6;
            }
            function11 = i5 != 0 ? null : function7;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(379409619, $dirty, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen (BackupHistoryDetailScreen.kt:81)");
            }
            $composer2.startReplaceGroup(1938499724);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState confirmRemove$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            String id = record.getId();
            $composer2.startReplaceGroup(1938501559);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(id);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState showAllLog$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1938514828);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableState confirmDeleteFiles$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1938516748);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState deletingFiles$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1938518682);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            MutableState deleteFailure$delegate2 = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer2.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
            }
            CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            if (function8 == null) {
                z = false;
            } else {
                String packageName = record.getPackageName();
                if (packageName == null || packageName.length() == 0) {
                    z = false;
                } else {
                    Iterable $this$any$iv = record.getDestinations();
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it = $this$any$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv = it.next();
                            BackupHistory.DestinationOutcome it2 = (BackupHistory.DestinationOutcome) element$iv;
                            if (it2.getSucceeded()) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            final boolean canDeleteFiles = z;
            Function0<Unit> function12 = function10;
            SettingsComponentsKt.SettingsScaffold(BackupAndRestoreScreenKt.formatTimestamp(record.getStartedAt()), onBack, ComposableLambdaKt.rememberComposableLambda(-1170863077, true, new AnonymousClass3(confirmRemove$delegate), $composer2, 54), null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(173890865, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt.BackupHistoryDetailScreen.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer3, int $changed2) {
                    ArrayList arrayList;
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer3, "C116@5352L47,130@6156L2352,115@5314L3194,200@9294L43,200@9339L1730,200@9269L1800,235@11079L30:BackupHistoryDetailScreen.kt#dyv0on");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(173890865, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:115)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.backup_history_summary, $composer3, 0);
                    Iterable categories = record.getCategories();
                    if (((Collection) categories).isEmpty()) {
                        categories = null;
                    }
                    $composer3.startReplaceGroup(-512785902);
                    ComposerKt.sourceInformation($composer3, "");
                    if (categories == null) {
                        arrayList = null;
                    } else {
                        Iterable $this$mapNotNull$iv = categories;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                            String key = (String) element$iv$iv$iv;
                            BackupCategory it3 = BackupCategory.INSTANCE.fromKey(key);
                            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                            $composer3.startReplaceGroup(-512783788);
                            ComposerKt.sourceInformation($composer3, "*126@5966L35");
                            String key2 = it3 == null ? null : StringResources_androidKt.stringResource(BackupAndRestoreScreenKt.categoryNameRes(it3), $composer3, 0);
                            $composer3.endReplaceGroup();
                            if (key2 == null) {
                            }
                            if (key2 != null) {
                                key2 = key;
                                destination$iv$iv.add(key2);
                            } else {
                                key2 = key;
                            }
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        }
                        arrayList = (List) destination$iv$iv;
                    }
                    $composer3.endReplaceGroup();
                    String it4 = arrayList != null ? CollectionsKt.joinToString$default(arrayList, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) : null;
                    $composer3.startReplaceGroup(-512779803);
                    ComposerKt.sourceInformation($composer3, "*129@6090L52");
                    String it5 = it4 == null ? null : StringResources_androidKt.stringResource(R.string.backup_history_included, new Object[]{it4}, $composer3, 0);
                    $composer3.endReplaceGroup();
                    final BackupHistory.Record record2 = record;
                    final Function0<Unit> function13 = function10;
                    SettingsComponentsKt.SettingsSection(strStringResource, it5, null, ComposableLambdaKt.rememberComposableLambda(-124802411, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt.BackupHistoryDetailScreen.4.4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope SettingsSection, Composer $composer4, int $changed3) {
                            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer4, "C131@6188L46,131@6236L58,131@6170L124,135@6342L47,134@6307L156,151@6968L49,152@7043L120,150@6933L245,*176@8297L10,177@8365L11,174@8217L263:BackupHistoryDetailScreen.kt#dyv0on");
                            if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-124802411, $changed3, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous>.<anonymous> (BackupHistoryDetailScreen.kt:131)");
                            }
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_history_status, $composer4, 0);
                            final BackupHistory.Record record3 = record2;
                            BackupHistoryDetailScreenKt.DetailRow(strStringResource2, null, null, false, ComposableLambdaKt.rememberComposableLambda(-1428057797, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt.BackupHistoryDetailScreen.4.4.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer5, int $changed4) {
                                    ComposerKt.sourceInformation($composer5, "C132@6254L26:BackupHistoryDetailScreen.kt#dyv0on");
                                    if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1428057797, $changed4, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous>.<anonymous>.<anonymous> (BackupHistoryDetailScreen.kt:132)");
                                        }
                                        BackupHistoryDetailScreenKt.StatusValue(record3.getStatus(), $composer5, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, CpioConstants.C_ISBLK, 14);
                            BackupHistoryDetailScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.backup_history_started, $composer4, 0), BackupAndRestoreScreenKt.formatTimestamp(record2.getStartedAt()), null, false, null, $composer4, 0, 28);
                            Long durationMillis = record2.getDurationMillis();
                            $composer4.startReplaceGroup(527145668);
                            ComposerKt.sourceInformation($composer4, "*140@6560L48,139@6521L152");
                            if (durationMillis != null) {
                                BackupHistoryDetailScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.backup_history_duration, $composer4, 0), BackupHistoryDetailScreenKt.durationText(durationMillis.longValue()), null, false, null, $composer4, 0, 28);
                                Unit unit = Unit.INSTANCE;
                            }
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(527152132);
                            ComposerKt.sourceInformation($composer4, "146@6784L44,145@6745L161");
                            if (record2.getTotalBytes() > 0) {
                                BackupHistoryDetailScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.backup_history_size, $composer4, 0), BackupAndRestoreScreenKt.humanBytes(record2.getTotalBytes()), null, false, null, $composer4, 0, 28);
                            }
                            $composer4.endReplaceGroup();
                            BackupHistoryDetailScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.backup_history_encrypted, $composer4, 0), StringResources_androidKt.stringResource(record2.getEncrypted() ? R.string.common_yes : R.string.common_no, $composer4, 0), null, false, null, $composer4, 0, 28);
                            String it6 = record2.getPackageName();
                            $composer4.startReplaceGroup(527168375);
                            ComposerKt.sourceInformation($composer4, "*157@7251L44,157@7233L75");
                            if (it6 != null) {
                                BackupHistoryDetailScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.backup_history_file, $composer4, 0), it6, null, false, null, $composer4, 0, 28);
                                Unit unit2 = Unit.INSTANCE;
                            }
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(527172888);
                            ComposerKt.sourceInformation($composer4, "164@7651L48,165@7729L71,163@7612L365");
                            if (record2.getSkippedFiles() > 0) {
                                BackupHistoryDetailScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.backup_history_excluded, $composer4, 0), StringResources_androidKt.stringResource(R.string.backup_history_file_count, new Object[]{Integer.valueOf(record2.getSkippedFiles())}, $composer4, 0), !record2.getSkippedEntries().isEmpty() ? function13 : null, record2.getErrorMessage() != null, null, $composer4, 0, 16);
                            }
                            $composer4.endReplaceGroup();
                            String it7 = record2.getErrorMessage();
                            if (it7 == null || Intrinsics.areEqual(it7, BackupHistory.INTERRUPTED_MARKER)) {
                                it7 = null;
                            }
                            if (it7 != null) {
                                TextKt.m3225Text4IGK_g(it7, PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 48, 0, 65528);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer3, 54), $composer3, 3072, 4);
                    $composer3.startReplaceGroup(-512700325);
                    ComposerKt.sourceInformation($composer3, "185@8625L52,185@8679L549,185@8600L628");
                    if (!record.getDestinations().isEmpty()) {
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_history_destinations, $composer3, 0), null, null, ComposableLambdaKt.rememberComposableLambda(2063937008, true, new AnonymousClass5(record, function11), $composer3, 54), $composer3, 3072, 6);
                    }
                    $composer3.endReplaceGroup();
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_history_log, $composer3, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-513779252, true, new AnonymousClass6(record, showAllLog$delegate), $composer3, 54), $composer3, 3072, 6);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer3, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$4$5, reason: invalid class name */
                /* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<String, Unit> $onOpenDestination;
                    final /* synthetic */ BackupHistory.Record $record;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass5(BackupHistory.Record record, Function1<? super String, Unit> function1) {
                        this.$record = record;
                        this.$onOpenDestination = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Function0 function0;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*187@8762L434:BackupHistoryDetailScreen.kt#dyv0on");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2063937008, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous>.<anonymous> (BackupHistoryDetailScreen.kt:186)");
                        }
                        Iterable $this$forEachIndexed$iv = this.$record.getDestinations();
                        BackupHistory.Record record = this.$record;
                        final Function1<String, Unit> function1 = this.$onOpenDestination;
                        int index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final BackupHistory.DestinationOutcome d = (BackupHistory.DestinationOutcome) item$iv;
                            int i = index$iv;
                            boolean z = i < CollectionsKt.getLastIndex(record.getDestinations());
                            $composer.startReplaceGroup(527230056);
                            ComposerKt.sourceInformation($composer, "*193@9155L16");
                            if (function1 == null) {
                                function0 = null;
                            } else {
                                $composer.startReplaceGroup(-949687402);
                                ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(function1) | $composer.changed(d);
                                Object value$iv = $composer.rememberedValue();
                                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$4$5$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BackupHistoryDetailScreenKt.AnonymousClass4.AnonymousClass5.invoke$lambda$3$lambda$2$lambda$1$lambda$0(function1, d);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                }
                                $composer.endReplaceGroup();
                                function0 = (Function0) value$iv;
                            }
                            $composer.endReplaceGroup();
                            BackupHistoryDetailScreenKt.DestinationOutcomeRow(d, z, function0, $composer, 0, 0);
                            index$iv = index$iv2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(Function1 $open, BackupHistory.DestinationOutcome $d) {
                        $open.invoke($d.getName());
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$4$6, reason: invalid class name */
                /* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ BackupHistory.Record $record;
                    final /* synthetic */ MutableState<Boolean> $showAllLog$delegate;

                    AnonymousClass6(BackupHistory.Record record, MutableState<Boolean> mutableState) {
                        this.$record = record;
                        this.$showAllLog$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C:BackupHistoryDetailScreen.kt#dyv0on");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-513779252, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous>.<anonymous> (BackupHistoryDetailScreen.kt:201)");
                        }
                        if (this.$record.getLog().isEmpty()) {
                            $composer.startReplaceGroup(-835492112);
                            ComposerKt.sourceInformation($composer, "203@9423L46,204@9513L10,205@9577L11,202@9397L298");
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_history_no_log, $composer, 0), PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(-835127366);
                            ComposerKt.sourceInformation($composer, "223@10577L66,224@10691L10,225@10760L11,228@10908L21,222@10547L480");
                            List entries = CollectionsKt.asReversed(this.$record.getLog());
                            List shown = BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$8(this.$showAllLog$delegate) ? entries : CollectionsKt.take(entries, 100);
                            int folded = entries.size() - shown.size();
                            $composer.startReplaceGroup(527269257);
                            ComposerKt.sourceInformation($composer, "*219@10408L66");
                            List $this$forEachIndexed$iv = shown;
                            int i = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv = i + 1;
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                BackupHistory.LogEntry e = (BackupHistory.LogEntry) item$iv;
                                BackupHistoryDetailScreenKt.LogRow(e, i < CollectionsKt.getLastIndex(shown) || folded > 0, $composer, 0);
                                i = index$iv;
                            }
                            $composer.endReplaceGroup();
                            if (folded > 0) {
                                String strStringResource = StringResources_androidKt.stringResource(R.string.backup_history_log_show_all, new Object[]{Integer.valueOf(entries.size())}, $composer, 0);
                                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                                long primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                $composer.startReplaceGroup(527286589);
                                ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(this.$showAllLog$delegate);
                                final MutableState<Boolean> mutableState = this.$showAllLog$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$4$6$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BackupHistoryDetailScreenKt.AnonymousClass4.AnonymousClass6.invoke$lambda$2$lambda$1(mutableState);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                TextKt.m3225Text4IGK_g(strStringResource, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12)), primary, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, $composer, 0, 0, 65528);
                            }
                            $composer.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(MutableState $showAllLog$delegate) {
                        BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$9($showAllLog$delegate, true);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, ($dirty & 112) | 100663680, 248);
            $composer2.startReplaceGroup(1938736105);
            ComposerKt.sourceInformation($composer2, "240@11194L25,253@11841L1010,276@12881L174,245@11544L267,239@11150L1916");
            if (BackupHistoryDetailScreen$lambda$5(confirmRemove$delegate)) {
                $composer2.startReplaceGroup(1938736515);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                Object it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$21$lambda$20(confirmRemove$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv8, ComposableLambdaKt.rememberComposableLambda(-1664086234, true, new AnonymousClass6(onRemove, canDeleteFiles, confirmRemove$delegate, confirmDeleteFiles$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1933251612, true, new AnonymousClass7(confirmRemove$delegate), $composer2, 54), null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12581getLambda4$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1957967617, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt.BackupHistoryDetailScreen.8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C247@11588L190,246@11562L235:BackupHistoryDetailScreen.kt#dyv0on");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1957967617, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:246)");
                            }
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(canDeleteFiles ? R.string.backup_history_remove_choice_note : R.string.backup_history_remove_note, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1938803779);
            ComposerKt.sourceInformation($composer2, "289@13353L30,300@13794L2029,340@15853L179,291@13494L270,288@13309L2734");
            if (BackupHistoryDetailScreen$lambda$11(confirmDeleteFiles$delegate)) {
                Iterable $this$count$iv = record.getDestinations();
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    count$iv = 0;
                } else {
                    count$iv = 0;
                    for (Object element$iv2 : $this$count$iv) {
                        BackupHistory.DestinationOutcome it3 = (BackupHistory.DestinationOutcome) element$iv2;
                        if (it3.getSucceeded() && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                final int destCount = count$iv;
                $composer2.startReplaceGroup(1938805608);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                Object it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$24$lambda$23(confirmDeleteFiles$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv9, ComposableLambdaKt.rememberComposableLambda(-731167523, true, new AnonymousClass10(function8, scope, context, function9, confirmDeleteFiles$delegate, deletingFiles$delegate, deleteFailure$delegate2), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1701058021, true, new AnonymousClass11(confirmDeleteFiles$delegate), $composer2, 54), null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12584getLambda7$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1139073528, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt.BackupHistoryDetailScreen.12
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C293@13538L193,292@13512L238:BackupHistoryDetailScreen.kt#dyv0on");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1139073528, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:292)");
                            }
                            int i6 = R.string.backup_delete_files_confirm_body;
                            String packageName2 = record.getPackageName();
                            if (packageName2 == null) {
                                packageName2 = "";
                            }
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i6, new Object[]{packageName2, Integer.valueOf(destCount)}, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1938896453);
            ComposerKt.sourceInformation($composer2, "352@16249L3,354@16358L307,351@16205L504");
            if (BackupHistoryDetailScreen$lambda$14(deletingFiles$delegate)) {
                $composer2.startReplaceGroup(1938898253);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                Object it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv10 = value$iv10;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv10, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12585getLambda8$app_githubDebug(), null, null, null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12586getLambda9$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1012409607, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt.BackupHistoryDetailScreen.14
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        Function0<ComposeUiNode> function13;
                        ComposerKt.sourceInformation($composer3, "C355@16376L275:BackupHistoryDetailScreen.kt#dyv0on");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1012409607, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:355)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        BackupHistory.Record record2 = record;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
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
                            function13 = constructor;
                            $composer3.createNode(function13);
                        } else {
                            function13 = constructor;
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
                        int i6 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i7 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -828482236, "C356@16450L78,357@16549L29,358@16599L34:BackupHistoryDetailScreen.kt#dyv0on");
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer3, 390, 26);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                        String packageName2 = record2.getPackageName();
                        if (packageName2 == null) {
                            packageName2 = "";
                        }
                        TextKt.m3225Text4IGK_g(packageName2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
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
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16284);
            }
            $composer2.endReplaceGroup();
            final List<String> listBackupHistoryDetailScreen$lambda$17 = BackupHistoryDetailScreen$lambda$17(deleteFailure$delegate2);
            if (listBackupHistoryDetailScreen$lambda$17 != null) {
                $composer2.startReplaceGroup(-512434719);
                ComposerKt.sourceInformation($composer2, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                Object it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    deleteFailure$delegate = deleteFailure$delegate2;
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$29$lambda$28$lambda$27(deleteFailure$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv11 = value$iv11;
                } else {
                    deleteFailure$delegate = deleteFailure$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv11, ComposableLambdaKt.rememberComposableLambda(-1315038678, true, new BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$15$2(deleteFailure$delegate), $composer2, 54), null, null, null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12578getLambda11$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-924433233, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$15$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C372@17047L156,371@17021L201:BackupHistoryDetailScreen.kt#dyv0on");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-924433233, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous>.<anonymous> (BackupHistoryDetailScreen.kt:371)");
                            }
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_delete_files_failed_body, new Object[]{CollectionsKt.joinToString$default(listBackupHistoryDetailScreen$lambda$17, StringUtils.LF, null, null, 0, null, null, 62, null)}, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16284);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function12;
            function5 = function9;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super Continuation<? super BackupViewModel.DeleteWithFilesResult>, ? extends Object> function13 = function8;
            final Function0<Unit> function14 = function5;
            final Function0<Unit> function15 = function6;
            final Function1<? super String, Unit> function16 = function11;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$30(record, onBack, onRemove, function13, function14, function15, function16, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean BackupHistoryDetailScreen$lambda$5(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupHistoryDetailScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackupHistoryDetailScreen$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupHistoryDetailScreen$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean BackupHistoryDetailScreen$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupHistoryDetailScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean BackupHistoryDetailScreen$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupHistoryDetailScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<String> BackupHistoryDetailScreen$lambda$17(MutableState<List<String>> mutableState) {
        MutableState<List<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRemove$delegate;

        AnonymousClass3(MutableState<Boolean> mutableState) {
            this.$confirmRemove$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmRemove$delegate) {
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$6($confirmRemove$delegate, true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C105@4988L24,105@4967L294:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1170863077, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:105)");
            }
            $composer.startReplaceGroup(-512814911);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmRemove$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackupHistoryDetailScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12576getLambda1$app_githubDebug(), $composer, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupHistoryDetailScreen$lambda$21$lambda$20(MutableState $confirmRemove$delegate) {
        BackupHistoryDetailScreen$lambda$6($confirmRemove$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $canDeleteFiles;
        final /* synthetic */ MutableState<Boolean> $confirmDeleteFiles$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmRemove$delegate;
        final /* synthetic */ Function0<Unit> $onRemove;

        AnonymousClass6(Function0<Unit> function0, boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$onRemove = function0;
            this.$canDeleteFiles = z;
            this.$confirmRemove$delegate = mutableState;
            this.$confirmDeleteFiles$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C254@11859L978:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1664086234, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:254)");
            }
            final Function0<Unit> function1 = this.$onRemove;
            final boolean z = this.$canDeleteFiles;
            final MutableState<Boolean> mutableState = this.$confirmRemove$delegate;
            final MutableState<Boolean> mutableState2 = this.$confirmDeleteFiles$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -832984552, "C255@11914L37,255@11953L387,255@11888L452:BackupHistoryDetailScreen.kt#dyv0on");
            $composer.startReplaceGroup(527318797);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(function1);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackupHistoryDetailScreenKt.AnonymousClass6.invoke$lambda$4$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-396571023, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$6$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                    ComposerKt.sourceInformation($composer2, "C257@12013L209,261@12274L11,256@11979L339:BackupHistoryDetailScreen.kt#dyv0on");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-396571023, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous>.<anonymous>.<anonymous> (BackupHistoryDetailScreen.kt:256)");
                        }
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(z ? R.string.backup_history_remove_record_only : R.string.backup_history_remove, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            $composer.startReplaceGroup(527333522);
            ComposerKt.sourceInformation($composer, "266@12462L52,265@12407L390");
            if (z) {
                $composer.startReplaceGroup(527336348);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackupHistoryDetailScreenKt.AnonymousClass6.invoke$lambda$4$lambda$3$lambda$2(mutableState, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv2, null, false, null, null, null, null, null, null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12579getLambda2$app_githubDebug(), $composer, 805306374, 510);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function0 $onRemove, MutableState $confirmRemove$delegate) {
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$6($confirmRemove$delegate, false);
            $onRemove.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $confirmRemove$delegate, MutableState $confirmDeleteFiles$delegate) {
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$6($confirmRemove$delegate, false);
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$12($confirmDeleteFiles$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRemove$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$confirmRemove$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmRemove$delegate) {
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$6($confirmRemove$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C277@12925L25,277@12899L142:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1933251612, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:277)");
            }
            $composer.startReplaceGroup(-512560926);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmRemove$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackupHistoryDetailScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12580getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupHistoryDetailScreen$lambda$24$lambda$23(MutableState $confirmDeleteFiles$delegate) {
        BackupHistoryDetailScreen$lambda$12($confirmDeleteFiles$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDeleteFiles$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<List<String>> $deleteFailure$delegate;
        final /* synthetic */ MutableState<Boolean> $deletingFiles$delegate;
        final /* synthetic */ Function1<Continuation<? super BackupViewModel.DeleteWithFilesResult>, Object> $onRemoveWithFiles;
        final /* synthetic */ Function0<Unit> $onRemoved;
        final /* synthetic */ CoroutineScope $scope;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass10(Function1<? super Continuation<? super BackupViewModel.DeleteWithFilesResult>, ? extends Object> function1, CoroutineScope coroutineScope, Context context, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<List<String>> mutableState3) {
            this.$onRemoveWithFiles = function1;
            this.$scope = coroutineScope;
            this.$context = context;
            this.$onRemoved = function0;
            this.$confirmDeleteFiles$delegate = mutableState;
            this.$deletingFiles$delegate = mutableState2;
            this.$deleteFailure$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C302@13859L1713,301@13812L1997:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-731167523, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:301)");
                }
                $composer.startReplaceGroup(-512529350);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$onRemoveWithFiles) | $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$context) | $composer.changed(this.$onRemoved);
                final Function1<Continuation<? super BackupViewModel.DeleteWithFilesResult>, Object> function1 = this.$onRemoveWithFiles;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$confirmDeleteFiles$delegate;
                final MutableState<Boolean> mutableState2 = this.$deletingFiles$delegate;
                final Context context = this.$context;
                final Function0<Unit> function0 = this.$onRemoved;
                final MutableState<List<String>> mutableState3 = this.$deleteFailure$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackupHistoryDetailScreenKt.AnonymousClass10.invoke$lambda$1$lambda$0(function1, coroutineScope, mutableState, mutableState2, context, function0, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12582getLambda5$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 $onRemoveWithFiles, CoroutineScope $scope, MutableState $confirmDeleteFiles$delegate, MutableState $deletingFiles$delegate, Context $context, Function0 $onRemoved, MutableState $deleteFailure$delegate) {
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$12($confirmDeleteFiles$delegate, false);
            if ($onRemoveWithFiles == null) {
                return Unit.INSTANCE;
            }
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$15($deletingFiles$delegate, true);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$1$1$1($onRemoveWithFiles, $context, $onRemoved, $deletingFiles$delegate, $deleteFailure$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$11, reason: invalid class name */
    /* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDeleteFiles$delegate;

        AnonymousClass11(MutableState<Boolean> mutableState) {
            this.$confirmDeleteFiles$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmDeleteFiles$delegate) {
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$12($confirmDeleteFiles$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C341@15897L30,341@15871L147:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1701058021, $changed, -1, "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreen.<anonymous> (BackupHistoryDetailScreen.kt:341)");
            }
            $composer.startReplaceGroup(-512465817);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupHistoryDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmDeleteFiles$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackupHistoryDetailScreenKt.AnonymousClass11.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$BackupHistoryDetailScreenKt.INSTANCE.m12583getLambda6$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupHistoryDetailScreen$lambda$29$lambda$28$lambda$27(MutableState $deleteFailure$delegate) {
        $deleteFailure$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:106:0x030a  */
    /* JADX WARN: Code duplicated, block: B:109:0x031d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0320  */
    /* JADX WARN: Code duplicated, block: B:114:0x0458  */
    /* JADX WARN: Code duplicated, block: B:117:0x0464  */
    /* JADX WARN: Code duplicated, block: B:118:0x046a  */
    /* JADX WARN: Code duplicated, block: B:121:0x049b  */
    /* JADX WARN: Code duplicated, block: B:124:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:125:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:129:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:130:0x0526 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0528  */
    /* JADX WARN: Code duplicated, block: B:132:0x0596  */
    /* JADX WARN: Code duplicated, block: B:135:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:138:0x063e  */
    /* JADX WARN: Code duplicated, block: B:141:0x066a  */
    /* JADX WARN: Code duplicated, block: B:95:0x020d  */
    /* JADX WARN: Code duplicated, block: B:96:0x022d  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c5  */
    public static final void DetailRow(final String label, String value, Function0<Unit> function0, boolean showDivider, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        String str;
        Function0<Unit> function1;
        boolean showDivider2;
        Function2<? super Composer, ? super Integer, Unit> function3;
        Arrangement.Vertical verticalArrangement$iv;
        Modifier.Companion companionM300clickableoSLSa3U;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String str2;
        MeasurePolicy measurePolicy$iv2;
        MeasurePolicy measurePolicy$iv3;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MeasurePolicy measurePolicy$iv4;
        Composer $composer2;
        String value2;
        Function0<Unit> function6;
        Composer $composer3 = $composer.startRestartGroup(2078946140);
        ComposerKt.sourceInformation($composer3, "C(DetailRow)P(1,4,2,3)396@17729L1578:BackupHistoryDetailScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            str = value;
        } else if (($changed & 48) == 0) {
            str = value;
            $dirty |= $composer3.changed(str) ? 32 : 16;
        } else {
            str = value;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            showDivider2 = showDivider;
        } else if (($changed & 3072) == 0) {
            showDivider2 = showDivider;
            $dirty |= $composer3.changed(showDivider2) ? 2048 : 1024;
        } else {
            showDivider2 = showDivider;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function3 = function2;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function3 = function2;
            $dirty |= $composer3.changedInstance(function3) ? 16384 : 8192;
        } else {
            function3 = function2;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            value2 = str;
            function6 = function1;
        } else {
            String value3 = i2 != 0 ? null : str;
            Function0<Unit> function7 = i3 != 0 ? null : function1;
            boolean showDivider3 = i4 != 0 ? true : showDivider2;
            Function2<? super Composer, ? super Integer, Unit> function8 = i5 != 0 ? null : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2078946140, $dirty, -1, "com.openminis.app.ui.settings.backup.DetailRow (BackupHistoryDetailScreen.kt:395)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                verticalArrangement$iv = verticalArrangement$iv2;
            } else {
                verticalArrangement$iv = verticalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i7 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1848526163, "C397@17746L1504:BackupHistoryDetailScreen.kt#dyv0on");
                Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 2, null);
                if (function7 != null) {
                    companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function7);
                } else {
                    companionM300clickableoSLSa3U = Modifier.INSTANCE;
                }
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(modifierM875heightInVpY3zN4$default.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i9 = ((384 >> 6) & 112) | 6;
                    RowScope $this$DetailRow_u24lambda_u2433_u24lambda_u2432 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1273026315, "C405@18132L10,405@18098L55,406@18166L29,407@18208L661:BackupHistoryDetailScreen.kt#dyv0on");
                    TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty & 14, 0, 65534);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                    Modifier modifier$iv3 = RowScope.weight$default($this$DetailRow_u24lambda_u2433_u24lambda_u2432, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenterEnd();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str2);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function5 = constructor2;
                        $composer3.createNode(function5);
                    } else {
                        function5 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv4 = measurePolicy$iv3;
                    } else {
                        measurePolicy$iv4 = measurePolicy$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i11 = ((48 >> 6) & 112) | 6;
                        $composer2 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
                        if (function8 != null) {
                            $composer2.startReplaceGroup(80326762);
                            ComposerKt.sourceInformation($composer2, "409@18337L9");
                            function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                            $composer2.endReplaceGroup();
                        } else if (value3 != null) {
                            $composer2.startReplaceGroup(-1804586045);
                            ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                            TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                            $composer2.endReplaceGroup();
                            $composer2 = $composer2;
                        } else {
                            $composer2.startReplaceGroup(-1804324095);
                            $composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-928741656);
                        ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
                        if (function7 != null) {
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                            IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1860698291);
                        ComposerKt.sourceInformation($composer3, "431@19276L25");
                        if (showDivider3) {
                            m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        value2 = value3;
                        function6 = function7;
                        showDivider2 = showDivider3;
                        function3 = function8;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i13 = ((48 >> 6) & 112) | 6;
                    $composer2 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
                    if (function8 != null) {
                        $composer2.startReplaceGroup(80326762);
                        ComposerKt.sourceInformation($composer2, "409@18337L9");
                        function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                        $composer2.endReplaceGroup();
                    } else if (value3 != null) {
                        $composer2.startReplaceGroup(-1804586045);
                        ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                        TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                        $composer2.endReplaceGroup();
                        $composer2 = $composer2;
                    } else {
                        $composer2.startReplaceGroup(-1804324095);
                        $composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-928741656);
                    ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
                    if (function7 != null) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                        IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1860698291);
                    ComposerKt.sourceInformation($composer3, "431@19276L25");
                    if (showDivider3) {
                        m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    value2 = value3;
                    function6 = function7;
                    showDivider2 = showDivider3;
                    function3 = function8;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i15 = ((384 >> 6) & 112) | 6;
                RowScope $this$DetailRow_u24lambda_u2433_u24lambda_u2433 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1273026315, "C405@18132L10,405@18098L55,406@18166L29,407@18208L661:BackupHistoryDetailScreen.kt#dyv0on");
                TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty & 14, 0, 65534);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv4 = RowScope.weight$default($this$DetailRow_u24lambda_u2433_u24lambda_u2433, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenterEnd();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv4 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function5 = constructor2;
                    $composer3.createNode(function5);
                } else {
                    function5 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i16 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i17 = ((48 >> 6) & 112) | 6;
                    $composer2 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
                    if (function8 != null) {
                        $composer2.startReplaceGroup(80326762);
                        ComposerKt.sourceInformation($composer2, "409@18337L9");
                        function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                        $composer2.endReplaceGroup();
                    } else if (value3 != null) {
                        $composer2.startReplaceGroup(-1804586045);
                        ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                        TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                        $composer2.endReplaceGroup();
                        $composer2 = $composer2;
                    } else {
                        $composer2.startReplaceGroup(-1804324095);
                        $composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-928741656);
                    ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
                    if (function7 != null) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                        IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1860698291);
                    ComposerKt.sourceInformation($composer3, "431@19276L25");
                    if (showDivider3) {
                        m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    value2 = value3;
                    function6 = function7;
                    showDivider2 = showDivider3;
                    function3 = function8;
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i19 = ((48 >> 6) & 112) | 6;
                $composer2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
                if (function8 != null) {
                    $composer2.startReplaceGroup(80326762);
                    ComposerKt.sourceInformation($composer2, "409@18337L9");
                    function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                    $composer2.endReplaceGroup();
                } else if (value3 != null) {
                    $composer2.startReplaceGroup(-1804586045);
                    ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                    TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                    $composer2.endReplaceGroup();
                    $composer2 = $composer2;
                } else {
                    $composer2.startReplaceGroup(-1804324095);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-928741656);
                ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
                if (function7 != null) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                    IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1860698291);
                ComposerKt.sourceInformation($composer3, "431@19276L25");
                if (showDivider3) {
                    m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                value2 = value3;
                function6 = function7;
                showDivider2 = showDivider3;
                function3 = function8;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i21 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1848526163, "C397@17746L1504:BackupHistoryDetailScreen.kt#dyv0on");
            Modifier modifierM875heightInVpY3zN4$default2 = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 2, null);
            if (function7 != null) {
                companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function7);
            } else {
                companionM300clickableoSLSa3U = Modifier.INSTANCE;
            }
            Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(modifierM875heightInVpY3zN4$default2.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv5 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function4 = constructor;
                $composer3.createNode(function4);
            } else {
                function4 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111 = ((384 >> 6) & 112) | 6;
                RowScope $this$DetailRow_u24lambda_u2433_u24lambda_u2434 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1273026315, "C405@18132L10,405@18098L55,406@18166L29,407@18208L661:BackupHistoryDetailScreen.kt#dyv0on");
                TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty & 14, 0, 65534);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv6 = RowScope.weight$default($this$DetailRow_u24lambda_u2433_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenterEnd();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv6 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function5 = constructor2;
                    $composer3.createNode(function5);
                } else {
                    function5 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i112 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i113 = ((48 >> 6) & 112) | 6;
                    $composer2 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
                    if (function8 != null) {
                        $composer2.startReplaceGroup(80326762);
                        ComposerKt.sourceInformation($composer2, "409@18337L9");
                        function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                        $composer2.endReplaceGroup();
                    } else if (value3 != null) {
                        $composer2.startReplaceGroup(-1804586045);
                        ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                        TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                        $composer2.endReplaceGroup();
                        $composer2 = $composer2;
                    } else {
                        $composer2.startReplaceGroup(-1804324095);
                        $composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-928741656);
                    ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
                    if (function7 != null) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                        IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1860698291);
                    ComposerKt.sourceInformation($composer3, "431@19276L25");
                    if (showDivider3) {
                        m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    value2 = value3;
                    function6 = function7;
                    showDivider2 = showDivider3;
                    function3 = function8;
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                int i115 = ((48 >> 6) & 112) | 6;
                $composer2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
                if (function8 != null) {
                    $composer2.startReplaceGroup(80326762);
                    ComposerKt.sourceInformation($composer2, "409@18337L9");
                    function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                    $composer2.endReplaceGroup();
                } else if (value3 != null) {
                    $composer2.startReplaceGroup(-1804586045);
                    ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                    TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                    $composer2.endReplaceGroup();
                    $composer2 = $composer2;
                } else {
                    $composer2.startReplaceGroup(-1804324095);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-928741656);
                ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
                if (function7 != null) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                    IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1860698291);
                ComposerKt.sourceInformation($composer3, "431@19276L25");
                if (showDivider3) {
                    m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                value2 = value3;
                function6 = function7;
                showDivider2 = showDivider3;
                function3 = function8;
            } else {
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i116 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i117 = ((384 >> 6) & 112) | 6;
            RowScope $this$DetailRow_u24lambda_u2433_u24lambda_u2435 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1273026315, "C405@18132L10,405@18098L55,406@18166L29,407@18208L661:BackupHistoryDetailScreen.kt#dyv0on");
            TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty & 14, 0, 65534);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv7 = RowScope.weight$default($this$DetailRow_u24lambda_u2433_u24lambda_u2435, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenterEnd();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv7 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str2);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function5 = constructor2;
                $composer3.createNode(function5);
            } else {
                function5 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv4 = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i118 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                int i119 = ((48 >> 6) & 112) | 6;
                $composer2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
                if (function8 != null) {
                    $composer2.startReplaceGroup(80326762);
                    ComposerKt.sourceInformation($composer2, "409@18337L9");
                    function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                    $composer2.endReplaceGroup();
                } else if (value3 != null) {
                    $composer2.startReplaceGroup(-1804586045);
                    ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                    TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                    $composer2.endReplaceGroup();
                    $composer2 = $composer2;
                } else {
                    $composer2.startReplaceGroup(-1804324095);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-928741656);
                ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
                if (function7 != null) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                    IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1860698291);
                ComposerKt.sourceInformation($composer3, "431@19276L25");
                if (showDivider3) {
                    m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                value2 = value3;
                function6 = function7;
                showDivider2 = showDivider3;
                function3 = function8;
            } else {
                measurePolicy$iv4 = measurePolicy$iv3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i1110 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            int i1111 = ((48 >> 6) & 112) | 6;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer2, -1804866098, "C:BackupHistoryDetailScreen.kt#dyv0on");
            if (function8 != null) {
                $composer2.startReplaceGroup(80326762);
                ComposerKt.sourceInformation($composer2, "409@18337L9");
                function8.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                $composer2.endReplaceGroup();
            } else if (value3 != null) {
                $composer2.startReplaceGroup(-1804586045);
                ComposerKt.sourceInformation($composer2, "415@18666L10,416@18735L11,413@18583L254");
                TextKt.m3225Text4IGK_g(value3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 3) & 14, 0, 65018);
                $composer2.endReplaceGroup();
                $composer2 = $composer2;
            } else {
                $composer2.startReplaceGroup(-1804324095);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-928741656);
            ComposerKt.sourceInformation($composer3, "422@18921L28,426@19126L11,423@18966L260");
            if (function7 != null) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1860698291);
            ComposerKt.sourceInformation($composer3, "431@19276L25");
            if (showDivider3) {
                m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            value2 = value3;
            function6 = function7;
            showDivider2 = showDivider3;
            function3 = function8;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str3 = value2;
            final Function0<Unit> function9 = function6;
            final boolean z = showDivider2;
            final Function2<? super Composer, ? super Integer, Unit> function10 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackupHistoryDetailScreenKt.DetailRow$lambda$34(label, str3, function9, z, function10, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0239  */
    /* JADX WARN: Code duplicated, block: B:51:0x02eb  */
    public static final void StatusValue(final BackupHistory.Status status, Composer $composer, final int $changed) {
        Triple triple;
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1776595999);
        ComposerKt.sourceInformation($composer3, "C(StatusValue)448@20094L435:BackupHistoryDetailScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(status) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1776595999, $dirty, -1, "com.openminis.app.ui.settings.backup.StatusValue (BackupHistoryDetailScreen.kt:437)");
            }
            $composer3.startReplaceGroup(1204083473);
            ComposerKt.sourceInformation($composer3, "440@19553L11");
            if (status != BackupHistory.Status.RUNNING) {
                if (status != BackupHistory.Status.SUCCEEDED) {
                    if (status != BackupHistory.Status.COMPLETED_WITH_ISSUES) {
                        if (status != BackupHistory.Status.FAILED) {
                            throw new NoWhenBranchMatchedException();
                        }
                        triple = new Triple(ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE), Color.m5193boximpl(OmegaTokens.INSTANCE.m9411getBad0d7_KjU()), Integer.valueOf(R.string.backup_status_failed));
                    } else {
                        triple = new Triple(WarningKt.getWarning(Icons.Outlined.INSTANCE), Color.m5193boximpl(OmegaTokens.INSTANCE.m9419getWarn0d7_KjU()), Integer.valueOf(R.string.backup_status_issues));
                    }
                } else {
                    triple = new Triple(CheckCircleKt.getCheckCircle(Icons.Outlined.INSTANCE), Color.m5193boximpl(OmegaTokens.INSTANCE.m9415getOk0d7_KjU()), Integer.valueOf(R.string.backup_status_succeeded));
                }
            } else {
                triple = new Triple(null, Color.m5193boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant()), Integer.valueOf(R.string.backup_history_running));
            }
            $composer3.endReplaceGroup();
            ImageVector icon = (ImageVector) triple.component1();
            long tint = ((Color) triple.component2()).m5213unboximpl();
            int textRes = ((Number) triple.component3()).intValue();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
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
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                function0 = constructor;
            } else {
                function0 = constructor;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1574751419, "C454@20398L28,455@20440L23,455@20487L10,455@20435L88:BackupHistoryDetailScreen.kt#dyv0on");
                if (icon != null) {
                    $composer3.startReplaceGroup(1574761214);
                    ComposerKt.sourceInformation($composer3, "450@20188L83");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), tint, $composer3, 432, 0);
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                } else {
                    $composer2 = $composer3;
                    $composer2.startReplaceGroup(1574873155);
                    ComposerKt.sourceInformation($composer2, "452@20301L78");
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                    $composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                Composer $composer4 = $composer2;
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(textRes, $composer2, 0), (Modifier) null, tint, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1574751419, "C454@20398L28,455@20440L23,455@20487L10,455@20435L88:BackupHistoryDetailScreen.kt#dyv0on");
            if (icon != null) {
                $composer3.startReplaceGroup(1574761214);
                ComposerKt.sourceInformation($composer3, "450@20188L83");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), tint, $composer3, 432, 0);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(1574873155);
                ComposerKt.sourceInformation($composer2, "452@20301L78");
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            Composer $composer5 = $composer2;
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(textRes, $composer2, 0), (Modifier) null, tint, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer5, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackupHistoryDetailScreenKt.StatusValue$lambda$36(status, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DestinationOutcomeRow(final BackupHistory.DestinationOutcome outcome, final boolean showDivider, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        Function0<ComposeUiNode> function2;
        Composer $composer2;
        Modifier.Companion companionM300clickableoSLSa3U;
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        Function0<Unit> function5;
        long j;
        Composer $composer3 = $composer.startRestartGroup(-935583774);
        ComposerKt.sourceInformation($composer3, "C(DestinationOutcomeRow)P(1,2)466@20775L2239:BackupHistoryDetailScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(outcome) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(showDivider) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function5 = function1;
        } else {
            Function0<Unit> function6 = i2 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-935583774, $dirty2, -1, "com.openminis.app.ui.settings.backup.DestinationOutcomeRow (BackupHistoryDetailScreen.kt:465)");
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
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -81555765, "C467@20792L2165:BackupHistoryDetailScreen.kt#dyv0on");
            Modifier modifierM875heightInVpY3zN4$default = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 2, null);
            if (function6 != null) {
                $composer2 = $composer3;
                companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function6);
            } else {
                $composer2 = $composer3;
                companionM300clickableoSLSa3U = Modifier.INSTANCE;
            }
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(modifierM875heightInVpY3zN4$default.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            Composer $composer4 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function3 = constructor2;
                $composer4.createNode(function3);
            } else {
                function3 = constructor2;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$DestinationOutcomeRow_u24lambda_u2441_u24lambda_u2440 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -380303703, "C475@21144L326,481@21483L29,482@21525L1096:BackupHistoryDetailScreen.kt#dyv0on");
            IconKt.m2682Iconww6aTOc(outcome.getSucceeded() ? CheckCircleKt.getCheckCircle(Icons.Outlined.INSTANCE) : ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), outcome.getSucceeded() ? OmegaTokens.INSTANCE.m9415getOk0d7_KjU() : OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), $composer4, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer4, 6);
            Modifier modifier$iv3 = RowScope.weight$default($this$DestinationOutcomeRow_u24lambda_u2441_u24lambda_u2440, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function4 = constructor3;
                $composer4.createNode(function4);
            } else {
                function4 = constructor3;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 400075977, "C483@21612L10,483@21571L62:BackupHistoryDetailScreen.kt#dyv0on");
            TextKt.m3225Text4IGK_g(outcome.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyLarge(), $composer4, 0, 0, 65534);
            String it = destinationSubtitle(outcome);
            $composer4.startReplaceGroup(1536936231);
            ComposerKt.sourceInformation($composer4, "*490@22008L10,491@22076L11,488@21928L301");
            if (it != null) {
                TextKt.m3225Text4IGK_g(it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3120, 55290);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer4.endReplaceGroup();
            String it2 = outcome.getDetail();
            $composer4.startReplaceGroup(1536948309);
            ComposerKt.sourceInformation($composer4, "*499@22386L10,497@22306L283");
            if (it2 != null) {
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall();
                if (outcome.getSucceeded()) {
                    $composer4.startReplaceGroup(1035906621);
                    ComposerKt.sourceInformation($composer4, "500@22477L11");
                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant();
                    $composer4.endReplaceGroup();
                    j = onSurfaceVariant;
                } else {
                    $composer4.startReplaceGroup(1035908914);
                    ComposerKt.sourceInformation($composer4, "501@22549L11");
                    long error = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError();
                    $composer4.endReplaceGroup();
                    j = error;
                }
                TextKt.m3225Text4IGK_g(it2, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer4, 0, 0, 65530);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(-566411000);
            ComposerKt.sourceInformation($composer4, "509@22833L11,506@22673L260");
            if (function6 != null) {
                IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), $composer4, 432, 0);
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(-833847430);
            ComposerKt.sourceInformation($composer4, "514@22983L25");
            if (showDivider) {
                m12539RowDivider8Feqmps(Dp.m7946constructorimpl(48), $composer4, 6);
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function7 = function5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackupHistoryDetailScreenKt.DestinationOutcomeRow$lambda$42(outcome, showDivider, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LogRow(final BackupHistory.LogEntry entry, final boolean showDivider, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        String strStringResource;
        long onSurface;
        Composer $composer2 = $composer.startRestartGroup(-448069948);
        ComposerKt.sourceInformation($composer2, "C(LogRow)524@23317L1094:BackupHistoryDetailScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(showDivider) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-448069948, $dirty, -1, "com.openminis.app.ui.settings.backup.LogRow (BackupHistoryDetailScreen.kt:523)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 800374938, "C525@23334L1020:BackupHistoryDetailScreen.kt#dyv0on");
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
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
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((54 >> 6) & 112) | 6;
            RowScope $this$LogRow_u24lambda_u2445_u24lambda_u2444 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -323735596, "C531@23608L10,532@23668L11,529@23522L189,540@24126L10,534@23724L620:BackupHistoryDetailScreen.kt#dyv0on");
            TextKt.m3225Text4IGK_g(formatTimeOnly(entry.getAt()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            Integer numOmittedCount = BackupLogRules.INSTANCE.omittedCount(entry);
            $composer2.startReplaceGroup(-1257354984);
            ComposerKt.sourceInformation($composer2, "*538@23992L55");
            if (numOmittedCount == null) {
                strStringResource = null;
            } else {
                int it = numOmittedCount.intValue();
                strStringResource = StringResources_androidKt.stringResource(R.string.backup_history_log_omitted, new Object[]{Integer.valueOf(it)}, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            if (strStringResource == null) {
                strStringResource = entry.getMessage();
            }
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
            if (entry.isProblem()) {
                $composer2.startReplaceGroup(-1257347586);
                ComposerKt.sourceInformation($composer2, "541@24207L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1257345886);
                ComposerKt.sourceInformation($composer2, "542@24260L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface();
                $composer2.endReplaceGroup();
            }
            TextKt.m3225Text4IGK_g(strStringResource, RowScope.weight$default($this$LogRow_u24lambda_u2445_u24lambda_u2444, Modifier.INSTANCE, 1.0f, false, 2, null), onSurface, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer2, 0, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-1359622876);
            ComposerKt.sourceInformation($composer2, "546@24380L25");
            if (showDivider) {
                m12539RowDivider8Feqmps(Dp.m7946constructorimpl(14), $composer2, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackupHistoryDetailScreenKt.LogRow$lambda$46(entry, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: RowDivider-8Feqmps, reason: not valid java name */
    private static final void m12539RowDivider8Feqmps(final float inset, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-982595875);
        ComposerKt.sourceInformation($composer2, "C(RowDivider)P(0:c#ui.unit.Dp)554@24605L11,552@24492L147:BackupHistoryDetailScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(inset) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-982595875, $dirty, -1, "com.openminis.app.ui.settings.backup.RowDivider (BackupHistoryDetailScreen.kt:551)");
            }
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), inset, 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant(), null, 2, null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackupHistoryDetailScreenKt.RowDivider_8Feqmps$lambda$47(inset, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    private static final String destinationSubtitle(BackupHistory.DestinationOutcome d) {
        String it;
        String it2;
        String string;
        String kind = d.getKind();
        String str = null;
        if (kind == null || (string = StringsKt.trim((CharSequence) kind).toString()) == null) {
            it = null;
        } else {
            it = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(it, "toUpperCase(...)");
            if (it == null) {
                it = null;
            } else {
                if (!(it.length() > 0)) {
                    it = null;
                }
            }
        }
        String path = d.getPath();
        if (path != null && (it2 = StringsKt.trim((CharSequence) path).toString()) != null) {
            if (it2.length() > 0) {
                str = it2;
            }
        }
        String path2 = str;
        if (it != null && path2 != null) {
            return it + " · /" + path2;
        }
        if (it != null) {
            return it;
        }
        return path2;
    }

    public static final String durationText(long millis) {
        StringBuilder sbAppend;
        long total = millis / ((long) 1000);
        if (total < 60) {
            sbAppend = new StringBuilder().append(total);
        } else {
            long j = 60;
            sbAppend = new StringBuilder().append(total / j).append("m ").append(total % j);
        }
        return sbAppend.append("s").toString();
    }

    public static final String formatTimeOnly(long millis) {
        String str = DateFormat.getTimeInstance(2).format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
