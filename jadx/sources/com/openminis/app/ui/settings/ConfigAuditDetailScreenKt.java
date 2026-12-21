package com.openminis.app.ui.settings;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.UndoKt;
import androidx.compose.material.icons.filled.HistoryKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import com.openminis.app.config.audit.ConfigAuditActor;
import com.openminis.app.config.audit.ConfigAuditEntry;
import com.openminis.app.config.audit.ConfigAuditLog;
import com.openminis.app.config.audit.ConfigAuditStatus;
import com.openminis.app.config.readable.ReadableSummary;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.MinisButtonKt;
import java.text.DateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u000e\u001a\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\u0018\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001cX\u008a\u008e\u0002"}, d2 = {"ConfigAuditDetailScreen", "", "entryId", "", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RawBlock", ChatSearchUnits.TITLE, "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "detailActorLabel", "actor", "Lcom/openminis/app/config/audit/ConfigAuditActor;", "(Lcom/openminis/app/config/audit/ConfigAuditActor;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "formatDetailTime", "epochMs", "", "app_githubDebug", "revision", "", "entry", "Lcom/openminis/app/config/audit/ConfigAuditEntry;", "loaded", "", "confirmRevert", "reverting", "result", "Lkotlin/Pair;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConfigAuditDetailScreenKt {

    /* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConfigAuditActor.values().length];
            try {
                iArr[ConfigAuditActor.AGENT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ConfigAuditActor.USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ConfigAuditActor.AGENT_REVERT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ConfigAuditActor.USER_REVERT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditDetailScreen$lambda$24(String str, Function0 function0, int i, Composer composer, int i2) {
        ConfigAuditDetailScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RawBlock$lambda$26(String str, String str2, int i, Composer composer, int i2) {
        RawBlock(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ConfigAuditDetailScreen(final String entryId, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        MutableState loaded$delegate;
        Composer $composer2;
        boolean z;
        Composer $composer3;
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer4 = $composer.startRestartGroup(-1366568470);
        ComposerKt.sourceInformation($composer4, "C(ConfigAuditDetailScreen)58@2624L33,59@2691L16,60@2725L52,61@2796L34,62@2869L94,62@2835L128,66@2998L41,66@2968L71,67@3059L27,68@3103L24,69@3153L34,70@3209L34,71@3262L56,73@3349L50,73@3418L4190,73@3324L4284,*214@9765L17,217@9884L169,215@9804L15,216@9840L14,213@9721L343:ConfigAuditDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(entryId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1366568470, $dirty2, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen (ConfigAuditDetailScreen.kt:57)");
            }
            $composer4.startReplaceGroup(-1871246192);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            Object it$iv = $composer4.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = ConfigAuditLog.INSTANCE.get();
                $composer4.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            ConfigAuditLog log = (ConfigAuditLog) it$iv;
            $composer4.endReplaceGroup();
            State revision$delegate = SnapshotStateKt.collectAsState(log.getRevision(), null, $composer4, 0, 1);
            $composer4.startReplaceGroup(-1871242941);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            Object it$iv2 = $composer4.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState entry$delegate = (MutableState) it$iv2;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1871240687);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            Object it$iv3 = $composer4.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState mutableState = (MutableState) it$iv3;
            $composer4.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(ConfigAuditDetailScreen$lambda$1(revision$delegate));
            $composer4.startReplaceGroup(-1871238291);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer4.changedInstance(log) | (($dirty2 & 14) == 4);
            Object value$iv4 = $composer4.rememberedValue();
            if (invalid$iv || value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1(log, entryId, entry$delegate, mutableState, null);
                $composer4.updateRememberedValue(value$iv4);
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(entryId, numValueOf, (Function2) value$iv4, $composer4, $dirty2 & 14);
            Boolean boolValueOf = Boolean.valueOf(ConfigAuditDetailScreen$lambda$6(mutableState));
            ConfigAuditEntry configAuditEntryConfigAuditDetailScreen$lambda$3 = ConfigAuditDetailScreen$lambda$3(entry$delegate);
            $composer4.startReplaceGroup(-1871234216);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 112) == 32;
            Object it$iv4 = $composer4.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                loaded$delegate = mutableState;
                Object value$iv5 = (Function2) new ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$2$1(onBack, loaded$delegate, entry$delegate, 0);
                $composer4.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            } else {
                loaded$delegate = mutableState;
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, configAuditEntryConfigAuditDetailScreen$lambda$3, (Function2) it$iv4, $composer4, 0);
            final Function1<String, String> function1RememberReadableLocalizer = ConfigReadableUiKt.rememberReadableLocalizer($composer4, 0);
            ComposerKt.sourceInformationMarkerStart($composer4, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer4, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer4.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer4);
                $composer4.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(-1871229263);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            Object it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            final MutableState confirmRevert$delegate = (MutableState) it$iv5;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1871227471);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            Object it$iv6 = $composer4.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            final MutableState reverting$delegate = (MutableState) it$iv6;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1871225753);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            Object it$iv7 = $composer4.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            }
            final MutableState result$delegate = (MutableState) it$iv7;
            $composer4.endReplaceGroup();
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.config_audit_detail_title, $composer4, 0), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(718580040, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$3$WhenMappings */
                /* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[ConfigAuditStatus.values().length];
                        try {
                            iArr[ConfigAuditStatus.APPLIED.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[ConfigAuditStatus.REVERTED.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer5, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer5, "C78@3653L819,78@3637L835,106@4822L57,106@4881L1101,106@4797L1185,132@6017L48,132@6067L472,132@5992L547,165@7562L40:ConfigAuditDetailScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer5.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(718580040, $changed2, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous> (ConfigAuditDetailScreen.kt:76)");
                        }
                        final ConfigAuditEntry e = ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$3(entry$delegate);
                        if (e == null) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1919260500, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope SettingsSection, Composer $composer6, int $changed3) {
                                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer6, "C80@3704L51,81@3784L36,79@3667L168,83@3873L55,83@3938L25,83@3848L116,85@4019L54,84@3977L212,*91@4285L53,90@4239L209:ConfigAuditDetailScreen.kt#jsbuih");
                                if (($changed3 & 17) != 16 || !$composer6.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1919260500, $changed3, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:79)");
                                    }
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.config_audit_detail_status, $composer6, 0);
                                    final ConfigAuditEntry configAuditEntry = e;
                                    SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, null, 0L, null, false, false, 0L, ComposableLambdaKt.rememberComposableLambda(-1408518744, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer7, int $changed4) {
                                            ComposerKt.sourceInformation($composer7, "C81@3786L32:ConfigAuditDetailScreen.kt#jsbuih");
                                            if (($changed4 & 3) == 2 && $composer7.getSkipping()) {
                                                $composer7.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1408518744, $changed4, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:81)");
                                            }
                                            ConfigReadableUiKt.ConfigAuditStatusBadge(configAuditEntry.getStatus(), $composer7, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer6, 54), 0.0f, null, $composer6, 100663296, 0, 1790);
                                    SettingsComponentsKt.m12363SettingsValueRowbogVsAg(StringResources_androidKt.stringResource(R.string.config_audit_detail_changed_by, $composer6, 0), ConfigAuditDetailScreenKt.detailActorLabel(e.getActor(), $composer6, 0), null, null, 0L, 0L, null, false, $composer6, 0, 252);
                                    SettingsComponentsKt.m12363SettingsValueRowbogVsAg(StringResources_androidKt.stringResource(R.string.config_audit_detail_requested, $composer6, 0), ConfigAuditDetailScreenKt.formatDetailTime(e.getAt()), null, null, 0L, 0L, null, e.getConfirmedAt() != null, $composer6, 0, ConfigOffloadHandler.EXIT_TIMEOUT);
                                    Long confirmedAt = e.getConfirmedAt();
                                    if (confirmedAt != null) {
                                        long it = confirmedAt.longValue();
                                        SettingsComponentsKt.m12363SettingsValueRowbogVsAg(StringResources_androidKt.stringResource(R.string.config_audit_detail_resolved, $composer6, 0), ConfigAuditDetailScreenKt.formatDetailTime(it), null, null, 0L, 0L, null, false, $composer6, 12582912, ConfigOffloadHandler.EXIT_TIMEOUT);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer6.skipToGroupEnd();
                            }
                        }, $composer5, 54), $composer5, 3072, 7);
                        $composer5.startReplaceGroup(-1431631521);
                        ComposerKt.sourceInformation($composer5, "99@4553L49,99@4604L173,99@4528L249");
                        String caption = e.getCaption();
                        if (!(caption == null || caption.length() == 0)) {
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.config_audit_detail_note, $composer5, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-886429305, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope SettingsSection, Composer $composer6, int $changed3) {
                                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer6, "C100@4640L123,100@4622L141:ConfigAuditDetailScreen.kt#jsbuih");
                                    if (($changed3 & 17) != 16 || !$composer6.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-886429305, $changed3, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:100)");
                                        }
                                        final ConfigAuditEntry configAuditEntry = e;
                                        SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-800799831, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.2.1
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                                invoke(columnScope, composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(ColumnScope SettingsCardBlock, Composer $composer7, int $changed4) {
                                                Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                                                ComposerKt.sourceInformation($composer7, "C101@4681L64,101@4662L83:ConfigAuditDetailScreen.kt#jsbuih");
                                                if (($changed4 & 17) == 16 && $composer7.getSkipping()) {
                                                    $composer7.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-800799831, $changed4, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:101)");
                                                }
                                                final ConfigAuditEntry configAuditEntry2 = configAuditEntry;
                                                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-759804788, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.2.1.1
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                        invoke(composer, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer $composer8, int $changed5) {
                                                        ComposerKt.sourceInformation($composer8, "C101@4721L10,101@4683L60:ConfigAuditDetailScreen.kt#jsbuih");
                                                        if (($changed5 & 3) == 2 && $composer8.getSkipping()) {
                                                            $composer8.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-759804788, $changed5, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:101)");
                                                        }
                                                        TextKt.m3225Text4IGK_g(configAuditEntry2.getCaption(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer8, MaterialTheme.$stable).getBodyMedium(), $composer8, 0, 0, 65534);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }, $composer7, 54), $composer7, 48, 1);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, $composer6, 54), $composer6, 48, 1);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer6.skipToGroupEnd();
                                }
                            }, $composer5, 54), $composer5, 3072, 6);
                        }
                        $composer5.endReplaceGroup();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.config_audit_detail_what_changed, $composer5, 0);
                        final Function1<String, String> function1 = function1RememberReadableLocalizer;
                        SettingsComponentsKt.SettingsSection(strStringResource, null, null, ComposableLambdaKt.rememberComposableLambda(613057379, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope SettingsSection, Composer $composer6, int $changed3) {
                                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer6, "C107@4913L1059,107@4895L1077:ConfigAuditDetailScreen.kt#jsbuih");
                                if (($changed3 & 17) != 16 || !$composer6.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(613057379, $changed3, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:107)");
                                    }
                                    final ConfigAuditEntry configAuditEntry = e;
                                    final Function1<String, String> function2 = function1;
                                    SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-1205182587, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.3.1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                            invoke(columnScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(ColumnScope SettingsCardBlock, Composer $composer7, int $changed4) {
                                            Function0<ComposeUiNode> function0;
                                            Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                                            ComposerKt.sourceInformation($composer7, "C:ConfigAuditDetailScreen.kt#jsbuih");
                                            if (($changed4 & 17) != 16 || !$composer7.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1205182587, $changed4, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:108)");
                                                }
                                                final ReadableSummary readable = configAuditEntry.getReadable();
                                                if (readable != null) {
                                                    $composer7.startReplaceGroup(1066480762);
                                                    ComposerKt.sourceInformation($composer7, "110@5036L129,110@5017L148");
                                                    final Function1<String, String> function3 = function2;
                                                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(1393357891, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.3.1.1
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                            invoke(composer, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Composer $composer8, int $changed5) {
                                                            ComposerKt.sourceInformation($composer8, "C111@5121L10,111@5062L81:ConfigAuditDetailScreen.kt#jsbuih");
                                                            if (($changed5 & 3) == 2 && $composer8.getSkipping()) {
                                                                $composer8.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(1393357891, $changed5, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:111)");
                                                            }
                                                            TextKt.m3225Text4IGK_g(readable.displayText(function3), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer8, MaterialTheme.$stable).getBodyMedium(), $composer8, 0, 0, 65534);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }, $composer7, 54), $composer7, 48, 1);
                                                    $composer7.endReplaceGroup();
                                                } else {
                                                    $composer7.startReplaceGroup(1066691221);
                                                    ComposerKt.sourceInformation($composer7, "114@5211L729");
                                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                                    ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                    Modifier modifier$iv = Modifier.INSTANCE;
                                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                                    int $changed$iv$iv = (384 << 3) & 112;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                                    CompositionLocalMap localMap$iv$iv = $composer7.getCurrentCompositionLocalMap();
                                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer7, modifier$iv);
                                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                    if (!($composer7.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    $composer7.startReusableNode();
                                                    if ($composer7.getInserting()) {
                                                        function0 = constructor;
                                                        $composer7.createNode(function0);
                                                    } else {
                                                        function0 = constructor;
                                                        $composer7.useNode();
                                                    }
                                                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer7);
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                                    }
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                                    int i = ($changed$iv$iv$iv >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                    int i2 = ((384 >> 6) & 112) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer7, 48114742, "C118@5450L11,115@5276L290,121@5591L28,123@5685L53,124@5790L10,125@5863L11,122@5644L274:ConfigAuditDetailScreen.kt#jsbuih");
                                                    IconKt.m2682Iconww6aTOc(HistoryKt.getHistory(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer7, MaterialTheme.$stable).getOnSurfaceVariant(), $composer7, 432, 0);
                                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer7, 6);
                                                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.config_audit_detail_predates, $composer7, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer7, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer7, MaterialTheme.$stable).getBodyMedium(), $composer7, 0, 0, 65530);
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    $composer7.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                                    $composer7.endReplaceGroup();
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer7.skipToGroupEnd();
                                        }
                                    }, $composer6, 54), $composer6, 48, 1);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer6.skipToGroupEnd();
                            }
                        }, $composer5, 54), $composer5, 3072, 6);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.config_audit_detail_raw, $composer5, 0), null, null, ComposableLambdaKt.rememberComposableLambda(205033764, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope SettingsSection, Composer $composer6, int $changed3) {
                                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer6, "C133@6099L430,133@6081L448:ConfigAuditDetailScreen.kt#jsbuih");
                                if (($changed3 & 17) != 16 || !$composer6.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(205033764, $changed3, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:133)");
                                    }
                                    final ConfigAuditEntry configAuditEntry = e;
                                    SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-1613206202, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.3.4.1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                            invoke(columnScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(ColumnScope SettingsCardBlock, Composer $composer7, int $changed4) {
                                            Function0<ComposeUiNode> function0;
                                            Intrinsics.checkNotNullParameter(SettingsCardBlock, "$this$SettingsCardBlock");
                                            ComposerKt.sourceInformation($composer7, "C134@6117L398:ConfigAuditDetailScreen.kt#jsbuih");
                                            if (($changed4 & 17) != 16 || !$composer7.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1613206202, $changed4, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:134)");
                                                }
                                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                                                ConfigAuditEntry configAuditEntry2 = configAuditEntry;
                                                ComposerKt.sourceInformationMarkerStart($composer7, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                                Modifier modifier$iv = Modifier.INSTANCE;
                                                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer7, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                                int $changed$iv$iv = (48 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                                CompositionLocalMap localMap$iv$iv = $composer7.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer7, modifier$iv);
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer7.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer7.startReusableNode();
                                                if ($composer7.getInserting()) {
                                                    function0 = constructor;
                                                    $composer7.createNode(function0);
                                                } else {
                                                    function0 = constructor;
                                                    $composer7.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer7);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer7, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                int i2 = ((48 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer7, 49017772, "C135@6206L52,135@6197L69,136@6296L51,136@6287L95,137@6412L50,137@6403L94:ConfigAuditDetailScreen.kt#jsbuih");
                                                ConfigAuditDetailScreenKt.RawBlock(StringResources_androidKt.stringResource(R.string.config_audit_detail_setting, $composer7, 0), configAuditEntry2.getKey(), $composer7, 0);
                                                ConfigAuditDetailScreenKt.RawBlock(StringResources_androidKt.stringResource(R.string.config_audit_detail_before, $composer7, 0), ConfigReadableUiKt.prettyConfigJSON(configAuditEntry2.getOldValueJSON()), $composer7, 0);
                                                ConfigAuditDetailScreenKt.RawBlock(StringResources_androidKt.stringResource(R.string.config_audit_detail_after, $composer7, 0), ConfigReadableUiKt.prettyConfigJSON(configAuditEntry2.getNewValueJSON()), $composer7, 0);
                                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                                $composer7.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer7.skipToGroupEnd();
                                        }
                                    }, $composer6, 54), $composer6, 48, 1);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer6.skipToGroupEnd();
                            }
                        }, $composer5, 54), $composer5, 3072, 6);
                        switch (WhenMappings.$EnumSwitchMapping$0[e.getStatus().ordinal()]) {
                            case 1:
                                $composer5.startReplaceGroup(-1431563291);
                                ComposerKt.sourceInformation($composer5, "143@6624L487,143@6608L503");
                                SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(87780900, true, new AnonymousClass5(reverting$delegate, confirmRevert$delegate), $composer5, 54), $composer5, 3072, 7);
                                $composer5.endReplaceGroup();
                                break;
                            case 2:
                                $composer5.startReplaceGroup(-1431545958);
                                ComposerKt.sourceInformation($composer5, "154@7154L364");
                                SettingsComponentsKt.SettingsSection(null, null, null, ComposableSingletons$ConfigAuditDetailScreenKt.INSTANCE.m11886getLambda1$app_githubDebug(), $composer5, 3072, 7);
                                $composer5.endReplaceGroup();
                                break;
                            default:
                                $composer5.startReplaceGroup(-1431533998);
                                $composer5.endReplaceGroup();
                                break;
                        }
                        SpacerKt.Spacer(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null), $composer5, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer5.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$3$5, reason: invalid class name */
                /* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $confirmRevert$delegate;
                    final /* synthetic */ MutableState<Boolean> $reverting$delegate;

                    AnonymousClass5(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
                        this.$reverting$delegate = mutableState;
                        this.$confirmRevert$delegate = mutableState2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C145@6683L51,147@6841L11,148@6907L11,149@6956L40,144@6642L455:ConfigAuditDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(87780900, $changed, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:144)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.config_audit_detail_revert, $composer, 0);
                            ImageVector undo = UndoKt.getUndo(Icons.AutoMirrored.Filled.INSTANCE);
                            long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                            long error2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                            $composer.startReplaceGroup(484117141);
                            ComposerKt.sourceInformation($composer, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$reverting$delegate;
                            final MutableState<Boolean> mutableState2 = this.$confirmRevert$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$3$5$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ConfigAuditDetailScreenKt.AnonymousClass3.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, null, undo, error, (Function0) it$iv, false, false, error2, null, 0.0f, null, $composer, 1794048, 0, 1794);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $reverting$delegate, MutableState $confirmRevert$delegate) {
                        if (!ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$14($reverting$delegate)) {
                            ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$12($confirmRevert$delegate, true);
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, $composer4, 54), $composer4, ($dirty2 & 112) | 100663296, 252);
            final ConfigAuditEntry e = ConfigAuditDetailScreen$lambda$3(entry$delegate);
            $composer4.startReplaceGroup(-1871083925);
            ComposerKt.sourceInformation($composer4, "170@7693L57,171@7777L56,172@7860L56,173@7942L57,175@8052L25,178@8258L1190,204@9478L181,177@8186L42,174@8008L1662");
            if (!ConfigAuditDetailScreen$lambda$11(confirmRevert$delegate) || e == null) {
                $composer2 = $composer4;
                z = false;
            } else {
                String successTitle = StringResources_androidKt.stringResource(R.string.logs_config_revert_success_title, $composer4, 0);
                String successBody = StringResources_androidKt.stringResource(R.string.logs_config_revert_success_body, $composer4, 0);
                String failedTitle = StringResources_androidKt.stringResource(R.string.logs_config_revert_failed_title, $composer4, 0);
                String unknownErr = StringResources_androidKt.stringResource(R.string.logs_config_revert_unknown_error, $composer4, 0);
                $composer4.startReplaceGroup(-1871072504);
                ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
                Object it$iv8 = $composer4.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$20$lambda$19(confirmRevert$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv9);
                    it$iv8 = value$iv9;
                }
                $composer4.endReplaceGroup();
                z = false;
                $composer2 = $composer4;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv8, ComposableLambdaKt.rememberComposableLambda(-1538341443, true, new AnonymousClass5(scope, e, successTitle, successBody, failedTitle, unknownErr, confirmRevert$delegate, reverting$delegate, result$delegate), $composer4, 54), null, ComposableLambdaKt.rememberComposableLambda(-1200053893, true, new AnonymousClass6(confirmRevert$delegate), $composer4, 54), null, ComposableSingletons$ConfigAuditDetailScreenKt.INSTANCE.m11889getLambda4$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-692622568, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt.ConfigAuditDetailScreen.7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer5, int $changed2) {
                        ComposerKt.sourceInformation($composer5, "C177@8193L32,177@8188L38:ConfigAuditDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer5.getSkipping()) {
                            $composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-692622568, $changed2, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous> (ConfigAuditDetailScreen.kt:177)");
                        }
                        TextKt.m3225Text4IGK_g(ConfigReadableUiKt.configRevertMessage(e, function1RememberReadableLocalizer, $composer5, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer4, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            $composer2.endReplaceGroup();
            Pair<String, String> pairConfigAuditDetailScreen$lambda$17 = ConfigAuditDetailScreen$lambda$17(result$delegate);
            if (pairConfigAuditDetailScreen$lambda$17 == null) {
                $composer3 = $composer2;
            } else {
                final String title = pairConfigAuditDetailScreen$lambda$17.component1();
                final String body = pairConfigAuditDetailScreen$lambda$17.component2();
                Composer $composer5 = $composer2;
                $composer5.startReplaceGroup(-1431462753);
                ComposerKt.sourceInformation($composer5, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
                Object it$iv9 = $composer5.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$23$lambda$22$lambda$21(result$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv10);
                    it$iv9 = value$iv10;
                }
                $composer5.endReplaceGroup();
                $composer3 = $composer5;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv9, ComposableLambdaKt.rememberComposableLambda(-865767939, true, new ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$8$2(result$delegate), $composer5, 54), null, null, null, ComposableLambdaKt.rememberComposableLambda(-881765887, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$8$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer6, int $changed2) {
                        ComposerKt.sourceInformation($composer6, "C215@9806L11:ConfigAuditDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer6.getSkipping()) {
                            $composer6.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-881765887, $changed2, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:215)");
                        }
                        TextKt.m3225Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer5, 54), ComposableLambdaKt.rememberComposableLambda(1261718274, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$8$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer6, int $changed2) {
                        ComposerKt.sourceInformation($composer6, "C216@9842L10:ConfigAuditDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer6.getSkipping()) {
                            $composer6.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1261718274, $changed2, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:216)");
                        }
                        TextKt.m3225Text4IGK_g(body, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer5, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer3, 1769526, 0, 16284);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$24(entryId, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int ConfigAuditDetailScreen$lambda$1(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigAuditEntry ConfigAuditDetailScreen$lambda$3(MutableState<ConfigAuditEntry> mutableState) {
        MutableState<ConfigAuditEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ConfigAuditDetailScreen$lambda$6(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConfigAuditDetailScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ConfigAuditDetailScreen$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConfigAuditDetailScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ConfigAuditDetailScreen$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConfigAuditDetailScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Pair<String, String> ConfigAuditDetailScreen$lambda$17(MutableState<Pair<String, String>> mutableState) {
        MutableState<Pair<String, String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditDetailScreen$lambda$20$lambda$19(MutableState $confirmRevert$delegate) {
        ConfigAuditDetailScreen$lambda$12($confirmRevert$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRevert$delegate;
        final /* synthetic */ ConfigAuditEntry $e;
        final /* synthetic */ String $failedTitle;
        final /* synthetic */ MutableState<Pair<String, String>> $result$delegate;
        final /* synthetic */ MutableState<Boolean> $reverting$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ String $successBody;
        final /* synthetic */ String $successTitle;
        final /* synthetic */ String $unknownErr;

        AnonymousClass5(CoroutineScope coroutineScope, ConfigAuditEntry configAuditEntry, String str, String str2, String str3, String str4, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Pair<String, String>> mutableState3) {
            this.$scope = coroutineScope;
            this.$e = configAuditEntry;
            this.$successTitle = str;
            this.$successBody = str2;
            this.$failedTitle = str3;
            this.$unknownErr = str4;
            this.$confirmRevert$delegate = mutableState;
            this.$reverting$delegate = mutableState2;
            this.$result$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C179@8302L1000,179@8276L1158:ConfigAuditDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1538341443, $changed, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous> (ConfigAuditDetailScreen.kt:179)");
            }
            $composer.startReplaceGroup(-1431508586);
            ComposerKt.sourceInformation($composer, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$e) | $composer.changed(this.$successTitle) | $composer.changed(this.$successBody) | $composer.changed(this.$failedTitle) | $composer.changed(this.$unknownErr);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$confirmRevert$delegate;
            final MutableState<Boolean> mutableState2 = this.$reverting$delegate;
            final String str = this.$successTitle;
            final String str2 = this.$successBody;
            final String str3 = this.$failedTitle;
            final String str4 = this.$unknownErr;
            final ConfigAuditEntry configAuditEntry = this.$e;
            final MutableState<Pair<String, String>> mutableState3 = this.$result$delegate;
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConfigAuditDetailScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, str, str2, str3, str4, configAuditEntry, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ConfigAuditDetailScreenKt.INSTANCE.m11887getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $confirmRevert$delegate, MutableState $reverting$delegate, String $successTitle, String $successBody, String $failedTitle, String $unknownErr, ConfigAuditEntry $e, MutableState $result$delegate) {
            ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$12($confirmRevert$delegate, false);
            ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$15($reverting$delegate, true);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$1$1$1($successTitle, $successBody, $failedTitle, $unknownErr, $e, $reverting$delegate, $result$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRevert$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$confirmRevert$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmRevert$delegate) {
            ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$12($confirmRevert$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C205@9522L25,205@9496L149:ConfigAuditDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200053893, $changed, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous> (ConfigAuditDetailScreen.kt:205)");
            }
            $composer.startReplaceGroup(-1431470521);
            ComposerKt.sourceInformation($composer, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmRevert$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConfigAuditDetailScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ConfigAuditDetailScreenKt.INSTANCE.m11888getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditDetailScreen$lambda$23$lambda$22$lambda$21(MutableState $result$delegate) {
        $result$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RawBlock(final String title, String value, Composer $composer, final int $changed) {
        Composer $composer2;
        final String str;
        Composer $composer3 = $composer.startRestartGroup(-1674739792);
        ComposerKt.sourceInformation($composer3, "C(RawBlock)228@10143L329:ConfigAuditDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1674739792, $dirty2, -1, "com.openminis.app.ui.settings.RawBlock (ConfigAuditDetailScreen.kt:227)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1102186616, "C229@10244L10,229@10290L11,229@10210L109,230@10347L119,230@10328L138:ConfigAuditDetailScreen.kt#jsbuih");
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium(), $composer3, $dirty2 & 14, 0, 65530);
            str = value;
            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-635038519, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$RawBlock$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C231@10395L10,231@10361L95:ConfigAuditDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-635038519, $changed2, -1, "com.openminis.app.ui.settings.RawBlock.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:231)");
                    }
                    String str2 = str;
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall();
                    TextKt.m3225Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null), $composer4, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, 48, 1);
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
            str = value;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigAuditDetailScreenKt.RawBlock$lambda$26(title, str, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String detailActorLabel(ConfigAuditActor actor, Composer $composer, int $changed) {
        String strStringResource;
        $composer.startReplaceGroup(1649400558);
        ComposerKt.sourceInformation($composer, "C(detailActorLabel):ConfigAuditDetailScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1649400558, $changed, -1, "com.openminis.app.ui.settings.detailActorLabel (ConfigAuditDetailScreen.kt:238)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[actor.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(-1936691156);
                ComposerKt.sourceInformation($composer, "239@10674L53");
                strStringResource = StringResources_androidKt.stringResource(R.string.config_audit_actor_assistant, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(-1936688506);
                ComposerKt.sourceInformation($composer, "240@10757L47");
                strStringResource = StringResources_androidKt.stringResource(R.string.config_audit_actor_you, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 3:
                $composer.startReplaceGroup(-1936685773);
                ComposerKt.sourceInformation($composer, "241@10842L60");
                strStringResource = StringResources_androidKt.stringResource(R.string.config_audit_actor_assistant_revert, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 4:
                $composer.startReplaceGroup(-1936682675);
                ComposerKt.sourceInformation($composer, "242@10939L54");
                strStringResource = StringResources_androidKt.stringResource(R.string.config_audit_actor_you_revert, $composer, 0);
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-1936692283);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatDetailTime(long epochMs) {
        String str = DateFormat.getDateTimeInstance(2, 2).format(new Date(epochMs));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
