package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.HistoryKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AssistChipDefaults;
import androidx.compose.material3.ChipElevation;
import androidx.compose.material3.ChipKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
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
import com.openminis.app.R;
import com.openminis.app.config.audit.ConfigAuditActor;
import com.openminis.app.config.audit.ConfigAuditEntry;
import com.openminis.app.config.audit.ConfigAuditLog;
import com.openminis.app.config.audit.ConfigAuditStatus;
import com.openminis.app.config.readable.ReadableSummary;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: ConfigAuditScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001aG\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002\u001a\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\u0010\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002"}, d2 = {"ConfigAuditScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "onOpenEntry", "Lkotlin/Function1;", "", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "AuditRow", "entry", "Lcom/openminis/app/config/audit/ConfigAuditEntry;", "localize", "onOpen", "Lkotlin/Function0;", "onRevert", "(Lcom/openminis/app/config/audit/ConfigAuditEntry;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "actorLabel", "actor", "Lcom/openminis/app/config/audit/ConfigAuditActor;", "(Lcom/openminis/app/config/audit/ConfigAuditActor;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "coarseRelativeTime", "ctx", "Landroid/content/Context;", "epochMs", "", "displayJSON", "json", "app_githubDebug", "revision", "", "entries", "", "usage", "Lcom/openminis/app/config/audit/ConfigAuditLog$Usage;", "revertCandidate", "revertResult", "Lcom/openminis/app/ui/settings/RevertMessage;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConfigAuditScreenKt {

    /* JADX INFO: compiled from: ConfigAuditScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            int[] iArr2 = new int[ConfigAuditActor.values().length];
            try {
                iArr2[ConfigAuditActor.AGENT.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[ConfigAuditActor.USER.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[ConfigAuditActor.AGENT_REVERT.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ConfigAuditActor.USER_REVERT.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuditRow$lambda$38(ConfigAuditEntry configAuditEntry, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        AuditRow(configAuditEntry, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditScreen$lambda$34(Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        ConfigAuditScreen(modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void ConfigAuditScreen(Modifier modifier, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        final Function1<? super String, Unit> function2;
        Function1<? super String, Unit> function3;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function4;
        final Function1<String, String> function5;
        final MutableState revertCandidate$delegate;
        final Function1<? super String, Unit> function6;
        boolean z;
        String str;
        Composer $composer2;
        Composer $composer3;
        Function0<ComposeUiNode> function7;
        Function0<ComposeUiNode> function8;
        Composer $composer4 = $composer.startRestartGroup(918850531);
        ComposerKt.sourceInformation($composer4, "C(ConfigAuditScreen)68@2997L2,70@3019L33,71@3086L16,72@3122L64,73@3204L58,74@3290L52,75@3367L49,78@3490L187,78@3465L212,87@3695L73,88@3788L27,90@3821L2480,*196@8518L23,199@8651L175,197@8563L19,198@8603L18,195@8474L363:ConfigAuditScreen.kt#jsbuih");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer4.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            function2 = function1;
        } else if (($changed & 48) == 0) {
            function2 = function1;
            $dirty |= $composer4.changedInstance(function2) ? 32 : 16;
        } else {
            function2 = function1;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (i3 != 0) {
                $composer4.startReplaceGroup(1365652768);
                ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
                Object it$iv = $composer4.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ConfigAuditScreenKt.ConfigAuditScreen$lambda$1$lambda$0((String) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer4.endReplaceGroup();
                function3 = (Function1) it$iv;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(918850531, $dirty2, -1, "com.openminis.app.ui.settings.ConfigAuditScreen (ConfigAuditScreen.kt:69)");
            }
            $composer4.startReplaceGroup(1365653503);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
            Object it$iv2 = $composer4.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = ConfigAuditLog.INSTANCE.get();
                $composer4.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            ConfigAuditLog log = (ConfigAuditLog) it$iv2;
            $composer4.endReplaceGroup();
            State revision$delegate = SnapshotStateKt.collectAsState(log.getRevision(), null, $composer4, 0, 1);
            $composer4.startReplaceGroup(1365656830);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
            Object it$iv3 = $composer4.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer4.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState entries$delegate = (MutableState) it$iv3;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1365659448);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
            Object it$iv4 = $composer4.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ConfigAuditLog.Usage(0, 1000), null, 2, null);
                $composer4.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState usage$delegate = (MutableState) it$iv4;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1365662194);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
            Object it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            MutableState revertCandidate$delegate2 = (MutableState) it$iv5;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1365664655);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
            Object it$iv6 = $composer4.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            final MutableState revertResult$delegate = (MutableState) it$iv6;
            $composer4.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(ConfigAuditScreen$lambda$3(revision$delegate));
            $composer4.startReplaceGroup(1365668729);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
            boolean invalid$iv = $composer4.changedInstance(log);
            Object it$iv7 = $composer4.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new ConfigAuditScreenKt$ConfigAuditScreen$2$1(log, entries$delegate, usage$delegate, null);
                $composer4.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv7, $composer4, 0);
            $composer4.startReplaceGroup(1365675175);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
            Object it$iv8 = $composer4.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
                $composer4.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            CoroutineScope scope = (CoroutineScope) it$iv8;
            $composer4.endReplaceGroup();
            Function1<String, String> function1RememberReadableLocalizer = ConfigReadableUiKt.rememberReadableLocalizer($composer4, 0);
            Modifier modifier$iv = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Modifier modifier4 = modifier3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Function1<? super String, Unit> function9 = function3;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function0 = constructor;
                $composer4.createNode(function0);
            } else {
                function0 = constructor;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 795083088, "C91@3873L814:ConfigAuditScreen.kt#jsbuih");
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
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
                function4 = constructor2;
                $composer4.createNode(function4);
            } else {
                function4 = constructor2;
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
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i7 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 1544898971, "C98@4118L76,99@4234L10,100@4294L11,97@4089L248:ConfigAuditScreen.kt#jsbuih");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.logs_config_used_count, new Object[]{Integer.valueOf(ConfigAuditScreen$lambda$8(usage$delegate).getCount()), Integer.valueOf(ConfigAuditScreen$lambda$8(usage$delegate).getCapacity())}, $composer4, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (ConfigAuditScreen$lambda$5(entries$delegate).isEmpty()) {
                $composer4.startReplaceGroup(795875633);
                ComposerKt.sourceInformation($composer4, "110@4734L860");
                Modifier modifier$iv3 = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(24));
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (54 << 3) & 112;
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
                    function7 = constructor3;
                    $composer4.createNode(function7);
                } else {
                    function7 = constructor3;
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
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i9 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 1545737087, "C116@4932L648:ConfigAuditScreen.kt#jsbuih");
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv$iv = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function8 = constructor4;
                    $composer4.createNode(function8);
                } else {
                    function8 = constructor4;
                    $composer4.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i11 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 2083395907, "C120@5175L11,117@5013L281,124@5352L42,125@5442L10,126@5511L11,123@5315L247:ConfigAuditScreen.kt#jsbuih");
                IconKt.m2682Iconww6aTOc(HistoryKt.getHistory(Icons.Filled.INSTANCE), (String) null, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(8), 7, null), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), $composer4, 432, 0);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.logs_config_empty, $composer4, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer4);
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
                $composer4.endReplaceGroup();
                revertCandidate$delegate = revertCandidate$delegate2;
                function6 = function9;
                function5 = function1RememberReadableLocalizer;
            } else {
                $composer4.startReplaceGroup(796752344);
                ComposerKt.sourceInformation($composer4, "137@5933L352,131@5624L661");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default = PaddingKt.m832PaddingValuesa9UjIt4$default(Dp.m7946constructorimpl(16), 0.0f, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(16), 2, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                $composer4.startReplaceGroup(1688279677);
                ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
                function5 = function1RememberReadableLocalizer;
                boolean invalid$iv2 = $composer4.changed(function5) | (($dirty2 & 112) == 32);
                Object it$iv9 = $composer4.rememberedValue();
                if (invalid$iv2 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    revertCandidate$delegate = revertCandidate$delegate2;
                    function6 = function9;
                    Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ConfigAuditScreenKt.ConfigAuditScreen$lambda$27$lambda$26$lambda$25(entries$delegate, function5, function6, revertCandidate$delegate, (LazyListScope) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv8);
                    it$iv9 = value$iv8;
                } else {
                    revertCandidate$delegate = revertCandidate$delegate2;
                    function6 = function9;
                }
                $composer4.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM832PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM694spacedBy0680j_4, null, null, false, null, (Function1) it$iv9, $composer4, 24966, 490);
                $composer4.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final ConfigAuditEntry entry = ConfigAuditScreen$lambda$11(revertCandidate$delegate);
            $composer4.startReplaceGroup(1365762248);
            ComposerKt.sourceInformation($composer4, "*153@6421L26,158@6788L1395,185@8213L182,157@6705L53,152@6377L2029");
            if (entry == null) {
                str = "CC(remember):ConfigAuditScreen.kt#9igjgp";
                $composer2 = $composer4;
                z = false;
            } else {
                $composer4.startReplaceGroup(1688294967);
                ComposerKt.sourceInformation($composer4, "CC(remember):ConfigAuditScreen.kt#9igjgp");
                Object it$iv10 = $composer4.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConfigAuditScreenKt.ConfigAuditScreen$lambda$30$lambda$29$lambda$28(revertCandidate$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv9);
                    it$iv10 = value$iv9;
                }
                $composer4.endReplaceGroup();
                z = false;
                str = "CC(remember):ConfigAuditScreen.kt#9igjgp";
                $composer2 = $composer4;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv10, ComposableLambdaKt.rememberComposableLambda(-1156110443, true, new ConfigAuditScreenKt$ConfigAuditScreen$4$2(entry, scope, revertCandidate$delegate, revertResult$delegate), $composer4, 54), null, ComposableLambdaKt.rememberComposableLambda(-253189865, true, new ConfigAuditScreenKt$ConfigAuditScreen$4$3(revertCandidate$delegate), $composer4, 54), null, ComposableSingletons$ConfigAuditScreenKt.INSTANCE.m11893getLambda3$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1046292646, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$4$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer5, int $changed2) {
                        ComposerKt.sourceInformation($composer5, "C157@6719L36,157@6707L49:ConfigAuditScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer5.getSkipping()) {
                            $composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1046292646, $changed2, -1, "com.openminis.app.ui.settings.ConfigAuditScreen.<anonymous>.<anonymous> (ConfigAuditScreen.kt:157)");
                        }
                        TextKt.m3225Text4IGK_g(ConfigReadableUiKt.configRevertMessage(entry, function5, $composer5, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer4, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            final RevertMessage msg = ConfigAuditScreen$lambda$14(r23);
            if (msg == null) {
                $composer3 = $composer2;
            } else {
                Composer $composer5 = $composer2;
                $composer5.startReplaceGroup(1688362068);
                ComposerKt.sourceInformation($composer5, str);
                Object it$iv11 = $composer5.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConfigAuditScreenKt.ConfigAuditScreen$lambda$33$lambda$32$lambda$31(revertResult$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv10);
                    it$iv11 = value$iv10;
                }
                $composer5.endReplaceGroup();
                $composer3 = $composer5;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv11, ComposableLambdaKt.rememberComposableLambda(1475759344, true, new ConfigAuditScreenKt$ConfigAuditScreen$5$2(r23), $composer5, 54), null, null, null, ComposableLambdaKt.rememberComposableLambda(979822956, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$5$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer6, int $changed2) {
                        ComposerKt.sourceInformation($composer6, "C197@8565L15:ConfigAuditScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer6.getSkipping()) {
                            $composer6.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(979822956, $changed2, -1, "com.openminis.app.ui.settings.ConfigAuditScreen.<anonymous>.<anonymous> (ConfigAuditScreen.kt:197)");
                        }
                        TextKt.m3225Text4IGK_g(msg.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer5, 54), ComposableLambdaKt.rememberComposableLambda(-1291644789, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$5$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer6, int $changed2) {
                        ComposerKt.sourceInformation($composer6, "C198@8605L14:ConfigAuditScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer6.getSkipping()) {
                            $composer6.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1291644789, $changed2, -1, "com.openminis.app.ui.settings.ConfigAuditScreen.<anonymous>.<anonymous> (ConfigAuditScreen.kt:198)");
                        }
                        TextKt.m3225Text4IGK_g(msg.getBody(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer5, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer3, 1769526, 0, 16284);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function6;
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigAuditScreenKt.ConfigAuditScreen$lambda$34(modifier2, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int ConfigAuditScreen$lambda$3(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    private static final List<ConfigAuditEntry> ConfigAuditScreen$lambda$5(MutableState<List<ConfigAuditEntry>> mutableState) {
        MutableState<List<ConfigAuditEntry>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ConfigAuditLog.Usage ConfigAuditScreen$lambda$8(MutableState<ConfigAuditLog.Usage> mutableState) {
        MutableState<ConfigAuditLog.Usage> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ConfigAuditEntry ConfigAuditScreen$lambda$11(MutableState<ConfigAuditEntry> mutableState) {
        MutableState<ConfigAuditEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final RevertMessage ConfigAuditScreen$lambda$14(MutableState<RevertMessage> mutableState) {
        MutableState<RevertMessage> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditScreen$lambda$27$lambda$26$lambda$25(MutableState $entries$delegate, final Function1 $localize, final Function1 $onOpenEntry, final MutableState $revertCandidate$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<ConfigAuditEntry> listConfigAuditScreen$lambda$5 = ConfigAuditScreen$lambda$5($entries$delegate);
        final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConfigAuditScreenKt.ConfigAuditScreen$lambda$27$lambda$26$lambda$25$lambda$21((ConfigAuditEntry) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((ConfigAuditEntry) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ConfigAuditEntry configAuditEntry) {
                return null;
            }
        };
        LazyColumn.items(listConfigAuditScreen$lambda$5.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(listConfigAuditScreen$lambda$5.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(listConfigAuditScreen$lambda$5.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$lambda$27$lambda$26$lambda$25$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int $changed2 = $dirty & 14;
                    final ConfigAuditEntry entry = (ConfigAuditEntry) listConfigAuditScreen$lambda$5.get(it);
                    $composer.startReplaceGroup(-1998182150);
                    ComposerKt.sourceInformation($composer, "C*142@6141L25,143@6203L27,139@6014L239:ConfigAuditScreen.kt#jsbuih");
                    Function1 function1 = $localize;
                    $composer.startReplaceGroup(1875209011);
                    ComposerKt.sourceInformation($composer, "CC(remember):ConfigAuditScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed($onOpenEntry) | $composer.changedInstance(entry);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final Function1 function2 = $onOpenEntry;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$3$3$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function2.invoke(entry.getId());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function0 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1875210997);
                    ComposerKt.sourceInformation($composer, "CC(remember):ConfigAuditScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(entry);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState = $revertCandidate$delegate;
                        Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$3$3$1$2$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableState.setValue(entry);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    ConfigAuditScreenKt.AuditRow(entry, function1, function0, (Function0) it$iv2, $composer, ($changed2 >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ConfigAuditScreen$lambda$27$lambda$26$lambda$25$lambda$21(ConfigAuditEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditScreen$lambda$30$lambda$29$lambda$28(MutableState $revertCandidate$delegate) {
        $revertCandidate$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigAuditScreen$lambda$33$lambda$32$lambda$31(MutableState $revertResult$delegate) {
        $revertResult$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AuditRow(final ConfigAuditEntry entry, final Function1<? super String, String> function1, final Function0<Unit> function0, final Function0<Unit> function2, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        long j;
        Composer $composer2;
        long j2;
        Composer $composer3 = $composer.startRestartGroup(634268863);
        ComposerKt.sourceInformation($composer3, "C(AuditRow)220@9176L11,217@9074L4427:ConfigAuditScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(634268863, $dirty2, -1, "com.openminis.app.ui.settings.AuditRow (ConfigAuditScreen.kt:216)");
            }
            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m259backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(12));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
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
                function3 = constructor;
                $composer3.createNode(function3);
            } else {
                function3 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer3, -1263061304, "C227@9505L691,245@10275L10,243@10205L220:ConfigAuditScreen.kt#jsbuih");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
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
                function4 = constructor2;
                $composer3.createNode(function4);
            } else {
                function4 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$AuditRow_u24lambda_u2437_u24lambda_u2435 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 303487800, "C228@9571L36,229@9620L28,231@9690L23,232@9753L10,233@9813L11,230@9661L195,235@9869L27,236@9961L7,239@10083L10,240@10143L11,237@9981L205:ConfigAuditScreen.kt#jsbuih");
            ConfigReadableUiKt.ConfigAuditStatusBadge(entry.getStatus(), $composer3, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
            TextKt.m3225Text4IGK_g(actorLabel(entry.getActor(), $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
            SpacerKt.Spacer(RowScope.weight$default($this$AuditRow_u24lambda_u2437_u24lambda_u2435, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            TextKt.m3225Text4IGK_g(coarseRelativeTime(ctx, entry.getAt()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String key = entry.getKey();
            TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
            TextKt.m3225Text4IGK_g(key, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyMedium.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodyMedium.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium.paragraphStyle.getTextMotion() : null), $composer3, 0, 3120, 55294);
            ReadableSummary readable = entry.getReadable();
            String readable2 = readable != null ? readable.displayText(function1) : null;
            if (readable2 == null) {
                readable2 = "";
            }
            if (readable2.length() > 0) {
                $composer3.startReplaceGroup(-1262024076);
                ComposerKt.sourceInformation($composer3, "253@10674L23,256@10787L10,254@10710L429");
                ConfigReadableUiKt.ConfigReadableDivider($composer3, 0);
                TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
                int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                if (entry.getStatus() == ConfigAuditStatus.APPLIED) {
                    $composer3.startReplaceGroup(-1261738318);
                    ComposerKt.sourceInformation($composer3, "260@10997L11");
                    long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    $composer3.endReplaceGroup();
                    j2 = onSurface;
                } else {
                    $composer3.startReplaceGroup(-1261657749);
                    ComposerKt.sourceInformation($composer3, "262@11078L11");
                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    $composer3.endReplaceGroup();
                    j2 = onSurfaceVariant;
                }
                TextKt.m3225Text4IGK_g(readable2, (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ8, false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium2, $composer3, 0, 3120, 55290);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(97853557);
                ComposerKt.sourceInformation($composer3, "265@11155L1328");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function5 = constructor3;
                    $composer3.createNode(function5);
                } else {
                    function5 = constructor3;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$AuditRow_u24lambda_u2437_u24lambda_u2436 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 305131854, "C268@11308L10,269@11408L11,266@11208L371,274@11592L28,278@11789L11,275@11633L247,281@11893L28,284@12034L10,282@11934L539:ConfigAuditScreen.kt#jsbuih");
                String strDisplayJSON = displayJSON(entry.getOldValueJSON());
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                TextKt.m3225Text4IGK_g(strDisplayJSON, RowScope.weight$default($this$AuditRow_u24lambda_u2437_u24lambda_u2436, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null), $composer3, 0, 3120, 55288);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                IconKt.m2682Iconww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), (String) null, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(2), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline(), $composer3, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                String strDisplayJSON2 = displayJSON(entry.getNewValueJSON());
                TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                TextStyle textStyleM7406copyp1EtxEg = bodySmall2.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall2.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall2.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall2.paragraphStyle.getTextMotion() : null);
                if (entry.getStatus() == ConfigAuditStatus.APPLIED) {
                    $composer3.startReplaceGroup(306046291);
                    ComposerKt.sourceInformation($composer3, "286@12203L11");
                    long onSurface2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    $composer3.endReplaceGroup();
                    j = onSurface2;
                } else {
                    $composer3.startReplaceGroup(306126860);
                    ComposerKt.sourceInformation($composer3, "288@12284L11");
                    long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    $composer3.endReplaceGroup();
                    j = onSurfaceVariant2;
                }
                TextKt.m3225Text4IGK_g(strDisplayJSON2, RowScope.weight$default($this$AuditRow_u24lambda_u2437_u24lambda_u2436, Modifier.INSTANCE, 1.0f, false, 2, null), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer3, 0, 3120, 55288);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            }
            $composer3.startReplaceGroup(97895266);
            ComposerKt.sourceInformation($composer3, "298@12632L10,299@12692L11,296@12542L193");
            String caption = entry.getCaption();
            if (!(caption == null || caption.length() == 0)) {
                TextKt.m3225Text4IGK_g("📝 " + entry.getCaption(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
            }
            $composer3.endReplaceGroup();
            switch (WhenMappings.$EnumSwitchMapping$0[entry.getStatus().ordinal()]) {
                case 1:
                    $composer3.startReplaceGroup(-1259888517);
                    ComposerKt.sourceInformation($composer3, "308@13096L11,307@13023L115,304@12835L322");
                    ChipKt.AssistChip(function2, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ConfigAuditScreenKt.INSTANCE.m11895getLambda5$app_githubDebug(), (Modifier) null, false, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Shape) null, AssistChipDefaults.INSTANCE.m2315assistChipColorsoq7We08(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer3, AssistChipDefaults.$stable << 24, 254), (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer3, (($dirty2 >> 9) & 14) | 48, 0, 1916);
                    $composer3.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    $composer2 = $composer3;
                    break;
                case 2:
                    $composer3.startReplaceGroup(-1259498041);
                    ComposerKt.sourceInformation($composer3, "314@13265L51,315@13360L10,313@13232L214");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.logs_config_reverted_label, $composer3, 0), (Modifier) null, ColorKt.Color(4287519961L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 384, 0, 65530);
                    $composer3.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    $composer2 = $composer3;
                    break;
                default:
                    $composer2 = $composer3;
                    $composer2.startReplaceGroup(97926665);
                    $composer2.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    break;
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigAuditScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigAuditScreenKt.AuditRow$lambda$38(entry, function1, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String actorLabel(ConfigAuditActor actor, Composer $composer, int $changed) {
        String strStringResource;
        $composer.startReplaceGroup(2074636558);
        ComposerKt.sourceInformation($composer, "C(actorLabel):ConfigAuditScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2074636558, $changed, -1, "com.openminis.app.ui.settings.actorLabel (ConfigAuditScreen.kt:331)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[actor.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(-342018185);
                ComposerKt.sourceInformation($composer, "332@13882L49");
                strStringResource = StringResources_androidKt.stringResource(R.string.logs_config_source_agent, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(-342015658);
                ComposerKt.sourceInformation($composer, "333@13961L48");
                strStringResource = StringResources_androidKt.stringResource(R.string.logs_config_source_user, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 3:
                $composer.startReplaceGroup(-342012898);
                ComposerKt.sourceInformation($composer, "334@14047L56");
                strStringResource = StringResources_androidKt.stringResource(R.string.logs_config_source_agent_revert, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 4:
                $composer.startReplaceGroup(-342009923);
                ComposerKt.sourceInformation($composer, "335@14140L55");
                strStringResource = StringResources_androidKt.stringResource(R.string.logs_config_source_user_revert, $composer, 0);
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-342019314);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    private static final String coarseRelativeTime(Context ctx, long epochMs) {
        long now = System.currentTimeMillis();
        long secs = RangesKt.coerceAtLeast((now - epochMs) / 1000, 0L);
        if (secs < 60) {
            String string = ctx.getString(R.string.logs_config_time_just_now);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (secs < 3600) {
            String string2 = ctx.getString(R.string.logs_config_time_min_ago, Integer.valueOf((int) (secs / ((long) 60))));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (secs < 86400) {
            String string3 = ctx.getString(R.string.logs_config_time_hr_ago, Integer.valueOf((int) (secs / ((long) 3600))));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        boolean sameDay = now - epochMs < 172800000;
        if (sameDay) {
            String string4 = ctx.getString(R.string.logs_config_time_yesterday);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        String str = DateFormat.getDateInstance(3).format(new Date(epochMs));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final String displayJSON(String json) {
        if (json.length() == 0) {
            return "—";
        }
        if (json.length() >= 2 && StringsKt.startsWith$default((CharSequence) json, '\"', false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) json, '\"', false, 2, (Object) null)) {
            String strSubstring = json.substring(1, json.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return json;
    }
}
