package com.openminis.app.ui.settings;

import android.content.Context;
import android.text.format.Formatter;
import androidx.activity.compose.BackHandlerKt;
import androidx.autofill.HintConstants;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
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
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.session.OrphanedSessionFiles;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.data.session.SessionTree;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.MinisAlertDialogKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: StorageManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a6\u0010\u0000\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001aV\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r2#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\t0\u0010H\u0001¢\u0006\u0002\u0010\u0015\u001aQ\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u001e\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001f\u001aA\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0002\u0010&\u001a\u009f\u0001\u0010'\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2#\b\u0002\u0010*\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\t0\u00102M\b\u0002\u0010,\u001aG\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\t0-H\u0007¢\u0006\u0002\u00100\u001aA\u00101\u001a\u00020\t2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0006\u0010\u001e\u001a\u00020\u001aH\u0003¢\u0006\u0004\b6\u00107\u001a\u0010\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020:H\u0002¨\u0006;²\u0006\n\u0010<\u001a\u00020=X\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u0004\u0018\u00010?X\u008a\u0084\u0002²\u0006\n\u0010@\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\f\u0010A\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002²\u0006\f\u0010B\u001a\u0004\u0018\u00010CX\u008a\u0084\u0002²\u0006\n\u0010D\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\f\u0010F\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\u0010\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110\u0001X\u008a\u008e\u0002"}, d2 = {"aggregateSessionStorage", "", "Lkotlin/Triple;", "Lcom/openminis/app/data/db/ChatSessionEntity;", "", Routes.SESSION_LIST, Routes.STORAGE, "Lcom/openminis/app/data/session/SessionStorage;", "StorageManagementScreen", "", "vm", "Lcom/openminis/app/ui/settings/StorageUsageViewModel;", "onBack", "Lkotlin/Function0;", "onRootfsClick", "onSessionClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "sessionId", "(Lcom/openminis/app/ui/settings/StorageUsageViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "StorageSessionRow", ChatSearchUnits.TITLE, "size", "selecting", "", UiStates.SELECTED, "onClick", "onLongClick", "showDivider", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "StorageSelectionBar", "busy", "hasSelection", "canClear", "onClear", "onDelete", "(ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SessionStorageDetailScreen", "chatDao", "Lcom/openminis/app/data/db/ChatDao;", "onBrowseFiles", "rootPath", "onMeasured", "Lkotlin/Function3;", "minisSize", "mediaSize", "(Ljava/lang/String;Lcom/openminis/app/data/db/ChatDao;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "StorageOverviewRow", "color", "Landroidx/compose/ui/graphics/Color;", "label", "value", "StorageOverviewRow-yWKOrZg", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "directorySize", "dir", "Ljava/io/File;", "app_githubDebug", "state", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$UiState;", "result", "Lcom/openminis/app/ui/settings/StorageUsageViewModel$BatchResult;", "showClearLogsDialog", "orphanConfirmBytes", "orphanResult", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Result;", "showBatchClearDialog", "showBatchDeleteDialog", "session", "isClearing", "showClearDialog", "memberIds"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StorageManagementScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionStorageDetailScreen$lambda$79(String str, ChatDao chatDao, Function0 function0, Function1 function1, Function3 function3, int i, int i2, Composer composer, int i3) {
        SessionStorageDetailScreen(str, chatDao, function0, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorageManagementScreen$lambda$48(StorageUsageViewModel storageUsageViewModel, Function0 function0, Function0 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        StorageManagementScreen(storageUsageViewModel, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorageOverviewRow_yWKOrZg$lambda$82(long j, String str, String str2, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        m12442StorageOverviewRowyWKOrZg(j, str, str2, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorageSelectionBar$lambda$52(boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        StorageSelectionBar(z, z2, z3, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorageSessionRow$lambda$51(String str, String str2, boolean z, boolean z2, Function0 function0, Function0 function1, boolean z3, int i, Composer composer, int i2) {
        StorageSessionRow(str, str2, z, z2, function0, function1, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<Triple<ChatSessionEntity, Long, Long>> aggregateSessionStorage(List<ChatSessionEntity> sessions, SessionStorage storage) {
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        Intrinsics.checkNotNullParameter(storage, "storage");
        List<ChatSessionEntity> $this$associate$iv = sessions;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (ChatSessionEntity it : $this$associate$iv) {
            Pair pair = TuplesKt.to(it.getId(), it.getParentSessionId());
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        List<ChatSessionEntity> $this$associate$iv2 = sessions;
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        for (ChatSessionEntity it2 : $this$associate$iv2) {
            Pair pair2 = TuplesKt.to(it2.getId(), Long.valueOf(storage.minisSize(it2.getId())));
            destination$iv$iv2.put(pair2.getFirst(), pair2.getSecond());
        }
        List<ChatSessionEntity> $this$map$iv = sessions;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv3.add(((ChatSessionEntity) item$iv$iv).getId());
        }
        Map<String, Long> mapMediaSizesBySession = storage.mediaSizesBySession(CollectionsKt.toSet((List) destination$iv$iv3));
        Map<String, Long> mapAggregateToRoots = SessionTree.INSTANCE.aggregateToRoots(destination$iv$iv, destination$iv$iv2);
        Map<String, Long> mapAggregateToRoots2 = SessionTree.INSTANCE.aggregateToRoots(destination$iv$iv, mapMediaSizesBySession);
        List<ChatSessionEntity> $this$filter$iv = sessions;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ChatSessionEntity it3 = (ChatSessionEntity) element$iv$iv;
            if (Intrinsics.areEqual(SessionTree.INSTANCE.rootOf(it3.getId(), destination$iv$iv), it3.getId())) {
                destination$iv$iv4.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv4;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            ChatSessionEntity it4 = (ChatSessionEntity) item$iv$iv2;
            Iterable $this$map$iv3 = $this$map$iv2;
            Long l = mapAggregateToRoots.get(it4.getId());
            long jLongValue = 0;
            Long lValueOf = Long.valueOf(l != null ? l.longValue() : 0L);
            Long l2 = mapAggregateToRoots2.get(it4.getId());
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
            destination$iv$iv5.add(new Triple(it4, lValueOf, Long.valueOf(jLongValue)));
            $this$map$iv2 = $this$map$iv3;
        }
        return (List) destination$iv$iv5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorageManagementScreen$lambda$6$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x034e  */
    public static final void StorageManagementScreen(final StorageUsageViewModel vm, final Function0<Unit> onBack, final Function0<Unit> onRootfsClick, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function2;
        Function1<? super String, Unit> function3;
        StorageManagementScreenKt$StorageManagementScreen$4$1 value$iv;
        boolean z;
        String str;
        Composer $composer2;
        int i2;
        final MutableState orphanConfirmBytes$delegate;
        MutableState orphanConfirmBytes$delegate2;
        final MutableState orphanConfirmBytes$delegate3;
        final MutableState showBatchDeleteDialog$delegate;
        final MutableState showBatchClearDialog$delegate;
        Object value$iv2;
        final MutableState showClearLogsDialog$delegate;
        int i3;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onRootfsClick, "onRootfsClick");
        Composer $composer3 = $composer.startRestartGroup(-1235680196);
        ComposerKt.sourceInformation($composer3, "C(StorageManagementScreen)P(3)107@5014L2,109@5053L7,110@5087L16,111@5132L16,112@5180L34,114@5334L40,115@5415L16,116@5464L34,117@5532L34,121@5709L20,121@5688L41,124@5837L22,124@5798L61,126@5888L979,126@5865L1002,161@7503L614,194@9052L8561,151@6979L10634,452@21876L54,453@21951L155,457@22134L31,451@21821L33,459@22225L97,450@21772L561:StorageManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(vm) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onRootfsClick) ? 256 : 128;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function2 = function1;
        } else if (($changed & 3072) == 0) {
            function2 = function1;
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function3 = function2;
            $composer2 = $composer3;
        } else {
            if (i4 != 0) {
                $composer3.startReplaceGroup(1502430437);
                ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return StorageManagementScreenKt.StorageManagementScreen$lambda$6$lambda$5((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                }
                $composer3.endReplaceGroup();
                function3 = (Function1) it$iv;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1235680196, $dirty2, -1, "com.openminis.app.ui.settings.StorageManagementScreen (StorageManagementScreen.kt:108)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            State state$delegate = SnapshotStateKt.collectAsState(vm.getState(), null, $composer3, 0, 1);
            State result$delegate = SnapshotStateKt.collectAsState(vm.getResult(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(1502435781);
            ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            MutableState showClearLogsDialog$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1502440715);
            ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            MutableState orphanConfirmBytes$delegate4 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            State orphanResult$delegate = SnapshotStateKt.collectAsState(vm.getOrphanResult(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(1502444869);
            ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            MutableState showBatchClearDialog$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1502447045);
            ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
            Object value$iv6 = $composer3.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
            }
            MutableState showBatchDeleteDialog$delegate2 = (MutableState) value$iv6;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(1502452695);
            ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(vm);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = (Function2) new StorageManagementScreenKt$StorageManagementScreen$2$1(vm, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv5 = value$iv7;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer3, 6);
            boolean selecting = StorageManagementScreen$lambda$7(state$delegate).getSelecting();
            $composer3.startReplaceGroup(1502456793);
            ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(vm);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StorageManagementScreenKt.StorageManagementScreen$lambda$24$lambda$23(vm);
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
                it$iv6 = value$iv8;
            }
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(selecting, (Function0) it$iv6, $composer3, 0, 0);
            StorageUsageViewModel.BatchResult batchResultStorageManagementScreen$lambda$8 = StorageManagementScreen$lambda$8(result$delegate);
            $composer3.startReplaceGroup(1502459382);
            ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(result$delegate) | $composer3.changedInstance(context) | $composer3.changedInstance(vm);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv = new StorageManagementScreenKt$StorageManagementScreen$4$1(context, vm, result$delegate, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv7;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(batchResultStorageManagementScreen$lambda$8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 0);
            if (StorageManagementScreen$lambda$7(state$delegate).getRows().isEmpty()) {
                z = false;
            } else {
                Set<String> selectedIds = StorageManagementScreen$lambda$7(state$delegate).getSelectedIds();
                Iterable $this$map$iv = StorageManagementScreen$lambda$7(state$delegate).getRows();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    SessionStorageInfo it = (SessionStorageInfo) item$iv$iv;
                    destination$iv$iv.add(it.getId());
                    $this$map$iv = $this$map$iv;
                }
                if (selectedIds.containsAll((List) destination$iv$iv)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean allSelected = z;
            if (!StorageManagementScreen$lambda$7(state$delegate).getSelecting()) {
                $composer3.startReplaceGroup(1502495689);
                ComposerKt.sourceInformation($composer3, "153@7052L38");
                String strStringResource = StringResources_androidKt.stringResource(R.string.storage_title, $composer3, 0);
                $composer3.endReplaceGroup();
                str = strStringResource;
            } else if (StorageManagementScreen$lambda$7(state$delegate).getSelectedIds().isEmpty()) {
                $composer3.startReplaceGroup(1502498324);
                ComposerKt.sourceInformation($composer3, "154@7134L49");
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.sessionlist_select_title, $composer3, 0);
                $composer3.endReplaceGroup();
                str = strStringResource2;
            } else {
                $composer3.startReplaceGroup(1502500586);
                ComposerKt.sourceInformation($composer3, "155@7204L71");
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.sessionlist_n_selected, new Object[]{Integer.valueOf(StorageManagementScreen$lambda$7(state$delegate).getSelectedIds().size())}, $composer3, 0);
                $composer3.endReplaceGroup();
                str = strStringResource3;
            }
            $composer3.startReplaceGroup(1502504793);
            ComposerKt.sourceInformation($composer3, "159@7368L95");
            ComposableLambda composableLambdaRememberComposableLambda = StorageManagementScreen$lambda$7(state$delegate).getSelecting() ? ComposableLambdaKt.rememberComposableLambda(288474272, true, new AnonymousClass5(vm), $composer3, 54) : null;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1502530854);
            ComposerKt.sourceInformation($composer3, "177@8174L364");
            ComposableLambda composableLambdaRememberComposableLambda2 = StorageManagementScreen$lambda$7(state$delegate).getSelecting() ? ComposableLambdaKt.rememberComposableLambda(-1933189831, true, new C19716(state$delegate, showBatchClearDialog$delegate2, showBatchDeleteDialog$delegate2), $composer3, 54) : null;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsScaffold(str, onBack, ComposableLambdaKt.rememberComposableLambda(970269684, true, new C19727(vm, state$delegate, allSelected), $composer3, 54), composableLambdaRememberComposableLambda, false, null, false, composableLambdaRememberComposableLambda2, ComposableLambdaKt.rememberComposableLambda(1553956894, true, new C19738(context, state$delegate, vm, onRootfsClick, function3, orphanConfirmBytes$delegate4, showClearLogsDialog$delegate2), $composer3, 54), $composer2, ($dirty2 & 112) | 102236544, 48);
            Long lStorageManagementScreen$lambda$13 = StorageManagementScreen$lambda$13(orphanConfirmBytes$delegate4);
            $composer2.startReplaceGroup(1502840584);
            ComposerKt.sourceInformation($composer2, "");
            if (lStorageManagementScreen$lambda$13 == null) {
                orphanConfirmBytes$delegate2 = orphanConfirmBytes$delegate4;
                i2 = 0;
            } else {
                long bytes = lStorageManagementScreen$lambda$13.longValue();
                if (bytes > 0) {
                    $composer2.startReplaceGroup(532290141);
                    ComposerKt.sourceInformation($composer2, "364@17949L53,365@18027L97,366@18156L54,363@17894L29,368@18278L103,362@17841L555");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.storage_orphan_confirm_title, $composer2, 0);
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.storage_orphan_confirm_message, new Object[]{Formatter.formatFileSize(context, bytes)}, $composer2, 0);
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.storage_orphan_confirm_button, $composer2, 0);
                    $composer2.startReplaceGroup(-675564417);
                    ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                    Object it$iv8 = $composer2.rememberedValue();
                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                        orphanConfirmBytes$delegate3 = orphanConfirmBytes$delegate4;
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return StorageManagementScreenKt.StorageManagementScreen$lambda$33$lambda$28$lambda$27(orphanConfirmBytes$delegate3);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                        it$iv8 = value$iv9;
                    } else {
                        orphanConfirmBytes$delegate3 = orphanConfirmBytes$delegate4;
                    }
                    Function0 function0 = (Function0) it$iv8;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-675552055);
                    ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                    boolean invalid$iv4 = $composer2.changedInstance(vm);
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv4 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return StorageManagementScreenKt.StorageManagementScreen$lambda$33$lambda$30$lambda$29(vm, orphanConfirmBytes$delegate3);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                        it$iv9 = value$iv10;
                    }
                    $composer2.endReplaceGroup();
                    i2 = 0;
                    MinisAlertDialogKt.m11113MinisAlertDialogdbPd8LY(function0, strStringResource4, strStringResource6, (Function0) it$iv9, strStringResource5, null, true, null, null, null, null, $composer2, 1572870, 0, 1952);
                    $composer2.endReplaceGroup();
                    orphanConfirmBytes$delegate2 = orphanConfirmBytes$delegate3;
                } else {
                    i2 = 0;
                    $composer2.startReplaceGroup(532874832);
                    ComposerKt.sourceInformation($composer2, "376@18515L29,384@18973L134,378@18659L280,375@18467L655");
                    final long kept = StorageManagementScreen$lambda$7(state$delegate).getOrphanBytes();
                    $composer2.startReplaceGroup(-675544545);
                    ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                    Object it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                        orphanConfirmBytes$delegate = orphanConfirmBytes$delegate4;
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return StorageManagementScreenKt.StorageManagementScreen$lambda$33$lambda$32$lambda$31(orphanConfirmBytes$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                        it$iv10 = value$iv11;
                    } else {
                        orphanConfirmBytes$delegate = orphanConfirmBytes$delegate4;
                    }
                    $composer2.endReplaceGroup();
                    orphanConfirmBytes$delegate2 = orphanConfirmBytes$delegate;
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv10, ComposableLambdaKt.rememberComposableLambda(-405882997, true, new StorageManagementScreenKt$StorageManagementScreen$9$4(orphanConfirmBytes$delegate), $composer2, 54), null, null, null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12157getLambda5$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1507182950, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$9$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            String str2;
                            ComposerKt.sourceInformation($composer4, "C379@18681L240:StorageManagementScreen.kt#jsbuih");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1507182950, $changed2, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:379)");
                                }
                                if (kept > 0) {
                                    $composer4.startReplaceGroup(-1663763555);
                                    ComposerKt.sourceInformation($composer4, "380@18725L92");
                                    String strStringResource7 = StringResources_androidKt.stringResource(R.string.storage_orphan_result_kept, new Object[]{Formatter.formatFileSize(context, kept)}, $composer4, 0);
                                    $composer4.endReplaceGroup();
                                    str2 = strStringResource7;
                                } else {
                                    $composer4.startReplaceGroup(-1663759692);
                                    ComposerKt.sourceInformation($composer4, "381@18847L51");
                                    String strStringResource8 = StringResources_androidKt.stringResource(R.string.storage_orphan_result_none, $composer4, 0);
                                    $composer4.endReplaceGroup();
                                    str2 = strStringResource8;
                                }
                                TextKt.m3225Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16284);
                    $composer2.endReplaceGroup();
                }
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            final OrphanedSessionFiles.Result r = StorageManagementScreen$lambda$15(orphanResult$delegate);
            $composer2.startReplaceGroup(1502884001);
            ComposerKt.sourceInformation($composer2, "*397@19625L28,406@20005L125,398@19675L246,405@19942L33,396@19581L560");
            if (r != null) {
                $composer2.startReplaceGroup(1502884387);
                ComposerKt.sourceInformation($composer2, "");
                List $this$StorageManagementScreen_u24lambda_u2437_u24lambda_u2434 = CollectionsKt.createListBuilder();
                $composer2.startReplaceGroup(1502884899);
                ComposerKt.sourceInformation($composer2, "392@19238L101");
                if (r.getFreedBytes() > 0) {
                    i3 = i2;
                    $this$StorageManagementScreen_u24lambda_u2437_u24lambda_u2434.add(StringResources_androidKt.stringResource(R.string.storage_orphan_result_freed, new Object[]{Formatter.formatFileSize(context, r.getFreedBytes())}, $composer2, i3));
                } else {
                    i3 = i2;
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1502889408);
                ComposerKt.sourceInformation($composer2, "393@19378L99");
                if (r.getKeptBytes() > 0) {
                    $this$StorageManagementScreen_u24lambda_u2437_u24lambda_u2434.add(StringResources_androidKt.stringResource(R.string.storage_orphan_result_kept, new Object[]{Formatter.formatFileSize(context, r.getKeptBytes())}, $composer2, i3));
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1502893770);
                ComposerKt.sourceInformation($composer2, "394@19510L51");
                if ($this$StorageManagementScreen_u24lambda_u2437_u24lambda_u2434.isEmpty()) {
                    $this$StorageManagementScreen_u24lambda_u2437_u24lambda_u2434.add(StringResources_androidKt.stringResource(R.string.storage_orphan_result_none, $composer2, i3));
                }
                $composer2.endReplaceGroup();
                final List parts = CollectionsKt.build($this$StorageManagementScreen_u24lambda_u2437_u24lambda_u2434);
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-675509026);
                ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                boolean invalid$iv5 = $composer2.changedInstance(vm);
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.StorageManagementScreen$lambda$37$lambda$36$lambda$35(vm);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    it$iv11 = value$iv12;
                }
                $composer2.endReplaceGroup();
                i2 = 0;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv11, ComposableLambdaKt.rememberComposableLambda(-2125739313, true, new StorageManagementScreenKt$StorageManagementScreen$10$2(vm), $composer2, 54), null, null, null, ComposableLambdaKt.rememberComposableLambda(48179787, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$10$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C400@19719L169,399@19693L214:StorageManagementScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(48179787, $changed2, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:399)");
                            }
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(r.getRemovedCount() > 0 ? R.string.storage_orphan_result_cleaned : R.string.storage_orphan_result_nothing, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1555824086, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$10$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C405@19944L29:StorageManagementScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1555824086, $changed2, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:405)");
                        }
                        TextKt.m3225Text4IGK_g(CollectionsKt.joinToString$default(parts, StringUtils.SPACE, null, null, 0, null, null, 62, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1769520, 0, 16284);
                Unit unit4 = Unit.INSTANCE;
                Unit unit5 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1502915757);
            ComposerKt.sourceInformation($composer2, "414@20232L31,417@20486L319,424@20835L175,413@20188L833");
            if (StorageManagementScreen$lambda$10(showClearLogsDialog$delegate2)) {
                $composer2.startReplaceGroup(1502917442);
                ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                Object it$iv12 = $composer2.rememberedValue();
                if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                    showClearLogsDialog$delegate = showClearLogsDialog$delegate2;
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.StorageManagementScreen$lambda$39$lambda$38(showClearLogsDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    it$iv12 = value$iv13;
                } else {
                    showClearLogsDialog$delegate = showClearLogsDialog$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv12, ComposableLambdaKt.rememberComposableLambda(737453961, true, new AnonymousClass12(vm, showClearLogsDialog$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-78593269, true, new AnonymousClass13(showClearLogsDialog$delegate), $composer2, 54), null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12161getLambda9$app_githubDebug(), ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12151getLambda10$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1502943700);
            ComposerKt.sourceInformation($composer2, "437@21284L63,438@21368L58,439@21454L59,436@21230L32,441@21573L100,435@21181L503");
            if (StorageManagementScreen$lambda$17(showBatchClearDialog$delegate2)) {
                int n = StorageManagementScreen$lambda$7(state$delegate).getSelectedIds().size();
                String size = Formatter.formatFileSize(context, StorageManagementScreen$lambda$7(state$delegate).getSelectedSize());
                int i5 = i2;
                String strPluralStringResource = StringResources_androidKt.pluralStringResource(R.plurals.storage_batch_clear_title, n, new Object[]{Integer.valueOf(n)}, $composer2, i5);
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.storage_batch_clear_message, new Object[]{size}, $composer2, i5);
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.storage_clear_confirm_button, new Object[]{size}, $composer2, i5);
                $composer2.startReplaceGroup(1502949379);
                ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                Object it$iv13 = $composer2.rememberedValue();
                if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                    showBatchClearDialog$delegate = showBatchClearDialog$delegate2;
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.StorageManagementScreen$lambda$41$lambda$40(showBatchClearDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                } else {
                    showBatchClearDialog$delegate = showBatchClearDialog$delegate2;
                    value$iv2 = it$iv13;
                }
                Function0 function4 = (Function0) value$iv2;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1502960423);
                ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                boolean invalid$iv6 = $composer2.changedInstance(vm);
                Object it$iv14 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.StorageManagementScreen$lambda$43$lambda$42(vm, showBatchClearDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv14);
                    it$iv14 = value$iv14;
                }
                $composer2.endReplaceGroup();
                MinisAlertDialogKt.m11113MinisAlertDialogdbPd8LY(function4, strPluralStringResource, strStringResource8, (Function0) it$iv14, strStringResource7, null, true, null, null, null, null, $composer2, 1572870, 0, 1952);
            }
            $composer2.endReplaceGroup();
            if (StorageManagementScreen$lambda$20(showBatchDeleteDialog$delegate2)) {
                String strStringResource9 = StringResources_androidKt.stringResource(R.string.sessionlist_delete_n_title, new Object[]{Integer.valueOf(StorageManagementScreen$lambda$7(state$delegate).getSelectedIds().size())}, $composer2, 0);
                String strStringResource10 = StringResources_androidKt.stringResource(R.string.storage_batch_delete_message, new Object[]{Formatter.formatFileSize(context, StorageManagementScreen$lambda$7(state$delegate).getSelectedSize())}, $composer2, 0);
                String strStringResource11 = StringResources_androidKt.stringResource(R.string.delete, $composer2, 0);
                $composer2.startReplaceGroup(1502968292);
                ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                Object it$iv15 = $composer2.rememberedValue();
                if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                    showBatchDeleteDialog$delegate = showBatchDeleteDialog$delegate2;
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.StorageManagementScreen$lambda$45$lambda$44(showBatchDeleteDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv15);
                    it$iv15 = value$iv15;
                } else {
                    showBatchDeleteDialog$delegate = showBatchDeleteDialog$delegate2;
                }
                Function0 function5 = (Function0) it$iv15;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1502981284);
                ComposerKt.sourceInformation($composer2, "CC(remember):StorageManagementScreen.kt#9igjgp");
                boolean invalid$iv7 = $composer2.changedInstance(vm);
                Object it$iv16 = $composer2.rememberedValue();
                if (invalid$iv7 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.StorageManagementScreen$lambda$47$lambda$46(vm, showBatchDeleteDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    it$iv16 = value$iv16;
                }
                $composer2.endReplaceGroup();
                MinisAlertDialogKt.m11113MinisAlertDialogdbPd8LY(function5, strStringResource9, strStringResource11, (Function0) it$iv16, strStringResource10, null, true, null, null, null, null, $composer2, 1572870, 0, 1952);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function6 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StorageManagementScreenKt.StorageManagementScreen$lambda$48(vm, onBack, onRootfsClick, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StorageUsageViewModel.UiState StorageManagementScreen$lambda$7(State<StorageUsageViewModel.UiState> state) {
        Object thisObj$iv = state.getValue();
        return (StorageUsageViewModel.UiState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StorageUsageViewModel.BatchResult StorageManagementScreen$lambda$8(State<? extends StorageUsageViewModel.BatchResult> state) {
        Object thisObj$iv = state.getValue();
        return (StorageUsageViewModel.BatchResult) thisObj$iv;
    }

    private static final boolean StorageManagementScreen$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StorageManagementScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Long StorageManagementScreen$lambda$13(MutableState<Long> mutableState) {
        MutableState<Long> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final OrphanedSessionFiles.Result StorageManagementScreen$lambda$15(State<OrphanedSessionFiles.Result> state) {
        Object thisObj$iv = state.getValue();
        return (OrphanedSessionFiles.Result) thisObj$iv;
    }

    private static final boolean StorageManagementScreen$lambda$17(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StorageManagementScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean StorageManagementScreen$lambda$20(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StorageManagementScreen$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StorageManagementScreen$lambda$24$lambda$23(StorageUsageViewModel $vm) {
        $vm.stopSelecting();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: StorageManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ StorageUsageViewModel $vm;

        AnonymousClass5(StorageUsageViewModel storageUsageViewModel) {
            this.$vm = storageUsageViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(StorageUsageViewModel $vm) {
            $vm.stopSelecting();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C159@7396L22,159@7370L91:StorageManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(288474272, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous> (StorageManagementScreen.kt:159)");
            }
            $composer.startReplaceGroup(-675900360);
            ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm);
            final StorageUsageViewModel storageUsageViewModel = this.$vm;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StorageManagementScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(storageUsageViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12150getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$7, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19727 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $allSelected;
        final /* synthetic */ State<StorageUsageViewModel.UiState> $state$delegate;
        final /* synthetic */ StorageUsageViewModel $vm;

        C19727(StorageUsageViewModel storageUsageViewModel, State<StorageUsageViewModel.UiState> state, boolean z) {
            this.$vm = storageUsageViewModel;
            this.$state$delegate = state;
            this.$allSelected = z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C:StorageManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(970269684, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous> (StorageManagementScreen.kt:162)");
                }
                if (!StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).getSelecting()) {
                    if (!StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).isLoading() && !StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).getRows().isEmpty()) {
                        $composer.startReplaceGroup(522457933);
                        ComposerKt.sourceInformation($composer, "171@7972L23,171@7946L147");
                        $composer.startReplaceGroup(-675881927);
                        ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.$vm);
                        final StorageUsageViewModel storageUsageViewModel = this.$vm;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$7$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return StorageManagementScreenKt.C19727.invoke$lambda$3$lambda$2(storageUsageViewModel);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12154getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(522629952);
                        $composer.endReplaceGroup();
                    }
                } else {
                    $composer.startReplaceGroup(522075889);
                    ComposerKt.sourceInformation($composer, "163@7582L24,163@7608L251,163@7556L303");
                    $composer.startReplaceGroup(-675894406);
                    ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.$vm);
                    final StorageUsageViewModel storageUsageViewModel2 = this.$vm;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$7$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return StorageManagementScreenKt.C19727.invoke$lambda$1$lambda$0(storageUsageViewModel2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    final boolean z = this.$allSelected;
                    MinisButtonKt.MinisTextButton((Function0) it$iv2, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2023162694, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt.StorageManagementScreen.7.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                            ComposerKt.sourceInformation($composer2, "C165@7660L158,164@7630L211:StorageManagementScreen.kt#jsbuih");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2023162694, $changed2, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:164)");
                                }
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(z ? R.string.sessionlist_deselect_all : R.string.sessionlist_select_all, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(StorageUsageViewModel $vm) {
            $vm.toggleSelectAll();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(StorageUsageViewModel $vm) {
            StorageUsageViewModel.startSelecting$default($vm, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$6, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19716 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showBatchClearDialog$delegate;
        final /* synthetic */ MutableState<Boolean> $showBatchDeleteDialog$delegate;
        final /* synthetic */ State<StorageUsageViewModel.UiState> $state$delegate;

        C19716(State<StorageUsageViewModel.UiState> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$state$delegate = state;
            this.$showBatchClearDialog$delegate = mutableState;
            this.$showBatchDeleteDialog$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C182@8409L31,183@8473L32,178@8192L332:StorageManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1933189831, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous> (StorageManagementScreen.kt:178)");
                }
                boolean batchBusy = StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).getBatchBusy();
                boolean z = !StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).getSelectedIds().isEmpty();
                boolean z2 = StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).getSelectedSize() > 0;
                $composer.startReplaceGroup(-675867935);
                ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showBatchClearDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.C19716.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                Function0 function0 = (Function0) it$iv;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-675865886);
                ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState2 = this.$showBatchDeleteDialog$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return StorageManagementScreenKt.C19716.invoke$lambda$3$lambda$2(mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                StorageManagementScreenKt.StorageSelectionBar(batchBusy, z, z2, function0, (Function0) it$iv2, $composer, 27648);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showBatchClearDialog$delegate) {
            StorageManagementScreenKt.StorageManagementScreen$lambda$18($showBatchClearDialog$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $showBatchDeleteDialog$delegate) {
            StorageManagementScreenKt.StorageManagementScreen$lambda$21($showBatchDeleteDialog$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C19738 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Unit> $onRootfsClick;
        final /* synthetic */ Function1<String, Unit> $onSessionClick;
        final /* synthetic */ MutableState<Long> $orphanConfirmBytes$delegate;
        final /* synthetic */ MutableState<Boolean> $showClearLogsDialog$delegate;
        final /* synthetic */ State<StorageUsageViewModel.UiState> $state$delegate;
        final /* synthetic */ StorageUsageViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        C19738(Context context, State<StorageUsageViewModel.UiState> state, StorageUsageViewModel storageUsageViewModel, Function0<Unit> function0, Function1<? super String, Unit> function1, MutableState<Long> mutableState, MutableState<Boolean> mutableState2) {
            this.$context = context;
            this.$state$delegate = state;
            this.$vm = storageUsageViewModel;
            this.$onRootfsClick = function0;
            this.$onSessionClick = function1;
            this.$orphanConfirmBytes$delegate = mutableState;
            this.$showClearLogsDialog$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C195@9108L8499,195@9062L8545:StorageManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1553956894, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous> (StorageManagementScreen.kt:195)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer.startReplaceGroup(-675837099);
            ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changed(this.$state$delegate) | $composer.changedInstance(this.$vm) | $composer.changed(this.$onRootfsClick) | $composer.changed(this.$onSessionClick);
            final Context context = this.$context;
            final StorageUsageViewModel storageUsageViewModel = this.$vm;
            final Function0<Unit> function0 = this.$onRootfsClick;
            final State<StorageUsageViewModel.UiState> state = this.$state$delegate;
            final MutableState<Long> mutableState = this.$orphanConfirmBytes$delegate;
            final MutableState<Boolean> mutableState2 = this.$showClearLogsDialog$delegate;
            final Function1<String, Unit> function1 = this.$onSessionClick;
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StorageManagementScreenKt.C19738.invoke$lambda$6$lambda$5(context, storageUsageViewModel, function0, state, mutableState, mutableState2, function1, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, null, false, null, null, null, false, null, (Function1) value$iv, $composer, 6, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(final Context $context, final StorageUsageViewModel $vm, final Function0 $onRootfsClick, final State $state$delegate, final MutableState $orphanConfirmBytes$delegate, final MutableState $showClearLogsDialog$delegate, final Function1 $onSessionClick, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default(LazyColumn, "overview", null, ComposableLambdaKt.composableLambdaInstance(1765957545, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$1

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: StorageManagementScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ Function0<Unit> $onRootfsClick;
                    final /* synthetic */ State<StorageUsageViewModel.UiState> $state$delegate;
                    final /* synthetic */ StorageUsageViewModel $vm;

                    AnonymousClass1(Context context, StorageUsageViewModel storageUsageViewModel, Function0<Unit> function0, State<StorageUsageViewModel.UiState> state) {
                        this.$context = context;
                        this.$vm = storageUsageViewModel;
                        this.$onRootfsClick = function0;
                        this.$state$delegate = state;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C200@9379L47,202@9546L119,198@9261L471,210@9873L50,208@9753L318,216@10213L50,214@10092L329,222@10560L53,220@10442L344,229@10985L50,227@10860L341:StorageManagementScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1449202885, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:198)");
                            }
                            long jM9414getInk20d7_KjU = OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.storage_overview_shell, $composer, 0);
                            String fileSize = Formatter.formatFileSize(this.$context, StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).getShellSize());
                            Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                            $composer.startReplaceGroup(1958278741);
                            ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changed(this.$onRootfsClick);
                            final StorageUsageViewModel storageUsageViewModel = this.$vm;
                            final Function0<Unit> function0 = this.$onRootfsClick;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008d: CONSTRUCTOR (r5v8 'value$iv' java.lang.Object) = 
                                      (r6v2 'storageUsageViewModel' com.openminis.app.ui.settings.StorageUsageViewModel A[DONT_INLINE])
                                      (r7v0 'function0' kotlin.jvm.functions.Function0<kotlin.Unit> A[DONT_INLINE])
                                     A[DECLARE_VAR, MD:(com.openminis.app.ui.settings.StorageUsageViewModel, kotlin.jvm.functions.Function0):void (m)] call: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$1$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.ui.settings.StorageUsageViewModel, kotlin.jvm.functions.Function0):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$1.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes28.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 29 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 373
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$1.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(StorageUsageViewModel $vm, Function0 $onRootfsClick) {
                                $vm.onRootfsOpened();
                                $onRootfsClick.invoke();
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                            invoke(lazyItemScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter(item, "$this$item");
                            ComposerKt.sourceInformation($composer, "C197@9188L49,197@9239L2002,197@9163L2078:StorageManagementScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1765957545, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:197)");
                                }
                                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.storage_section_overview, $composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1449202885, true, new AnonymousClass1($context, $vm, $onRootfsClick, $state$delegate), $composer, 54), $composer, 3072, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }
                    }), 2, null);
                    if (StorageManagementScreenKt.StorageManagementScreen$lambda$7($state$delegate).getOrphanBytes() > 0 || StorageManagementScreenKt.StorageManagementScreen$lambda$7($state$delegate).isCleaningOrphans()) {
                        LazyListScope.item$default(LazyColumn, "orphans", null, ComposableLambdaKt.composableLambdaInstance(-139642642, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                invoke(lazyItemScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2$1, reason: invalid class name */
                            /* JADX INFO: compiled from: StorageManagementScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<Long> $orphanConfirmBytes$delegate;
                                final /* synthetic */ State<StorageUsageViewModel.UiState> $state$delegate;
                                final /* synthetic */ StorageUsageViewModel $vm;

                                AnonymousClass1(StorageUsageViewModel storageUsageViewModel, State<StorageUsageViewModel.UiState> state, MutableState<Long> mutableState) {
                                    this.$vm = storageUsageViewModel;
                                    this.$state$delegate = state;
                                    this.$orphanConfirmBytes$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                                    Function0<ComposeUiNode> function0;
                                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer, "C243@11712L140,240@11544L1439:StorageManagementScreen.kt#jsbuih");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1833878774, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:240)");
                                        }
                                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        boolean z = !StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).isCleaningOrphans();
                                        $composer.startReplaceGroup(1958348074);
                                        ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                        boolean invalid$iv = $composer.changedInstance(this.$vm);
                                        final StorageUsageViewModel storageUsageViewModel = this.$vm;
                                        final MutableState<Long> mutableState = this.$orphanConfirmBytes$delegate;
                                        Object it$iv = $composer.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0076: CONSTRUCTOR (r14v0 'value$iv' java.lang.Object) = 
                                                  (r5v2 'storageUsageViewModel' com.openminis.app.ui.settings.StorageUsageViewModel A[DONT_INLINE])
                                                  (r6v1 'mutableState' androidx.compose.runtime.MutableState<java.lang.Long> A[DONT_INLINE])
                                                 A[DECLARE_VAR, MD:(com.openminis.app.ui.settings.StorageUsageViewModel, androidx.compose.runtime.MutableState):void (m)] (LINE:244) call: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2$1$$ExternalSyntheticLambda1.<init>(com.openminis.app.ui.settings.StorageUsageViewModel, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes28.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2$1$$ExternalSyntheticLambda1, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 29 more
                                                */
                                            /*
                                                Method dump skipped, instruction units count: 731
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$2$lambda$1(StorageUsageViewModel $vm, final MutableState $orphanConfirmBytes$delegate) {
                                            $vm.previewOrphanCleanup(
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0005: INVOKE 
                                                  (r1v0 '$vm' com.openminis.app.ui.settings.StorageUsageViewModel A[D('$vm' com.openminis.app.ui.settings.StorageUsageViewModel)])
                                                  (wrap kotlin.jvm.functions.Function1<? super com.openminis.app.data.session.OrphanedSessionFiles$Scan, kotlin.Unit>:0x0002: CONSTRUCTOR 
                                                  (r2v0 '$orphanConfirmBytes$delegate' androidx.compose.runtime.MutableState A[D('$orphanConfirmBytes$delegate' androidx.compose.runtime.MutableState), DONT_INLINE])
                                                 A[MD:(androidx.compose.runtime.MutableState):void (m), WRAPPED] (LINE:245) call: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR)
                                                 VIRTUAL call: com.openminis.app.ui.settings.StorageUsageViewModel.previewOrphanCleanup(kotlin.jvm.functions.Function1):void A[MD:(kotlin.jvm.functions.Function1<? super com.openminis.app.data.session.OrphanedSessionFiles$Scan, kotlin.Unit>):void (m)] (LINE:245) in method: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2.1.invoke$lambda$2$lambda$1(com.openminis.app.ui.settings.StorageUsageViewModel, androidx.compose.runtime.MutableState):kotlin.Unit, file: classes28.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 15 more
                                                */
                                            /*
                                                com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2$1$$ExternalSyntheticLambda0 r0 = new com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2$1$$ExternalSyntheticLambda0
                                                r0.<init>(r2)
                                                r1.previewOrphanCleanup(r0)
                                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                                return r0
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$2.AnonymousClass1.invoke$lambda$2$lambda$1(com.openminis.app.ui.settings.StorageUsageViewModel, androidx.compose.runtime.MutableState):kotlin.Unit");
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $orphanConfirmBytes$delegate, OrphanedSessionFiles.Scan scan) {
                                            Intrinsics.checkNotNullParameter(scan, "scan");
                                            $orphanConfirmBytes$delegate.setValue(Long.valueOf(scan.getRemovableBytes()));
                                            return Unit.INSTANCE;
                                        }
                                    }

                                    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                        Intrinsics.checkNotNullParameter(item, "$this$item");
                                        ComposerKt.sourceInformation($composer, "C239@11474L46,239@11522L1479,239@11449L1552:StorageManagementScreen.kt#jsbuih");
                                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-139642642, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:239)");
                                            }
                                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.storage_orphan_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-1833878774, true, new AnonymousClass1($vm, $state$delegate, $orphanConfirmBytes$delegate), $composer, 54), $composer, 3072, 5);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer.skipToGroupEnd();
                                    }
                                }), 2, null);
                            }
                            LazyListScope.item$default(LazyColumn, Routes.LOGS, null, ComposableLambdaKt.composableLambdaInstance(1191178130, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                    invoke(lazyItemScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$3$1, reason: invalid class name */
                                /* JADX INFO: compiled from: StorageManagementScreen.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<Boolean> $showClearLogsDialog$delegate;
                                    final /* synthetic */ State<StorageUsageViewModel.UiState> $state$delegate;

                                    AnonymousClass1(State<StorageUsageViewModel.UiState> state, MutableState<Boolean> mutableState) {
                                        this.$state$delegate = state;
                                        this.$showClearLogsDialog$delegate = mutableState;
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                        invoke(columnScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                                        Function0<ComposeUiNode> function0;
                                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                        ComposerKt.sourceInformation($composer, "C274@13385L30,271@13220L1328:StorageManagementScreen.kt#jsbuih");
                                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1732627886, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:271)");
                                            }
                                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            boolean z = !StorageManagementScreenKt.StorageManagementScreen$lambda$7(this.$state$delegate).isClearingLogs();
                                            $composer.startReplaceGroup(1958401500);
                                            ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                            final MutableState<Boolean> mutableState = this.$showClearLogsDialog$delegate;
                                            Object it$iv = $composer.rememberedValue();
                                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv = 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006b: CONSTRUCTOR (r13v3 'value$iv' java.lang.Object) = (r5v2 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:275) call: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$3$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$3.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes28.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 29 more
                                                    */
                                                /*
                                                    Method dump skipped, instruction units count: 722
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$3.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearLogsDialog$delegate) {
                                                StorageManagementScreenKt.StorageManagementScreen$lambda$11($showClearLogsDialog$delegate, true);
                                                return Unit.INSTANCE;
                                            }
                                        }

                                        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter(item, "$this$item");
                                            ComposerKt.sourceInformation($composer, "C270@13139L57,270@13198L1368,270@13114L1452:StorageManagementScreen.kt#jsbuih");
                                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1191178130, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:270)");
                                                }
                                                SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.storage_clear_logs_caches_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(1732627886, true, new AnonymousClass1($state$delegate, $showClearLogsDialog$delegate), $composer, 54), $composer, 3072, 5);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer.skipToGroupEnd();
                                        }
                                    }), 2, null);
                                    LazyListScope.item$default(LazyColumn, "sessions-header", null, ComposableLambdaKt.composableLambdaInstance(949480817, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$4
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                            invoke(lazyItemScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter(item, "$this$item");
                                            ComposerKt.sourceInformation($composer, "C299@14667L49,299@14718L1120,299@14642L1196:StorageManagementScreen.kt#jsbuih");
                                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(949480817, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:299)");
                                                }
                                                String strStringResource = StringResources_androidKt.stringResource(R.string.storage_section_sessions, $composer, 0);
                                                final State<StorageUsageViewModel.UiState> state = $state$delegate;
                                                SettingsComponentsKt.SettingsSection(strStringResource, null, null, ComposableLambdaKt.rememberComposableLambda(1490930573, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$4.1
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                                        invoke(columnScope, composer, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(ColumnScope SettingsSection, Composer $composer2, int $changed2) {
                                                        Function0<ComposeUiNode> function0;
                                                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                                        ComposerKt.sourceInformation($composer2, "C:StorageManagementScreen.kt#jsbuih");
                                                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(1490930573, $changed2, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:300)");
                                                            }
                                                            if (!StorageManagementScreenKt.StorageManagementScreen$lambda$7(state).isLoading()) {
                                                                if (StorageManagementScreenKt.StorageManagementScreen$lambda$7(state).getRows().isEmpty()) {
                                                                    $composer2.startReplaceGroup(582734722);
                                                                    ComposerKt.sourceInformation($composer2, "310@15255L44,311@15351L11,312@15431L10,309@15221L322");
                                                                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.storage_no_sessions, $composer2, 0), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 48, 0, 65528);
                                                                    $composer2.endReplaceGroup();
                                                                } else {
                                                                    $composer2.startReplaceGroup(1958478562);
                                                                    $composer2.endReplaceGroup();
                                                                }
                                                            } else {
                                                                $composer2.startReplaceGroup(1958446812);
                                                                ComposerKt.sourceInformation($composer2, "301@14790L382");
                                                                Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16));
                                                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
                                                                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                                                int $changed$iv$iv = (54 << 3) & 112;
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
                                                                int i2 = ((54 >> 6) & 112) | 6;
                                                                ComposerKt.sourceInformationMarkerStart($composer2, 1722597368, "C307@15068L78:StorageManagementScreen.kt#jsbuih");
                                                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                $composer2.endNode();
                                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                                                $composer2.endReplaceGroup();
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
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer.skipToGroupEnd();
                                        }
                                    }), 2, null);
                                    if (!StorageManagementScreenKt.StorageManagementScreen$lambda$7($state$delegate).isLoading()) {
                                        final List<SessionStorageInfo> rows = StorageManagementScreenKt.StorageManagementScreen$lambda$7($state$delegate).getRows();
                                        final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return StorageManagementScreenKt.C19738.invoke$lambda$6$lambda$5$lambda$0(((Integer) obj).intValue(), (SessionStorageInfo) obj2);
                                            }
                                        };
                                        LazyColumn.items(rows.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$invoke$lambda$6$lambda$5$$inlined$itemsIndexed$default$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }

                                            public final Object invoke(int index) {
                                                return key$iv.invoke(Integer.valueOf(index), rows.get(index));
                                            }
                                        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$invoke$lambda$6$lambda$5$$inlined$itemsIndexed$default$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }

                                            public final Object invoke(int index) {
                                                rows.get(index);
                                                return null;
                                            }
                                        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$invoke$lambda$6$lambda$5$$inlined$itemsIndexed$default$3
                                            @Override // kotlin.jvm.functions.Function4
                                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                                                Function0<ComposeUiNode> function0;
                                                ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                                                int $dirty = $changed;
                                                if (($changed & 6) == 0) {
                                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                                }
                                                if (($changed & 48) == 0) {
                                                    $dirty |= $composer.changed(it) ? 32 : 16;
                                                }
                                                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                                    $composer.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                                                }
                                                int $changed2 = ($dirty & 14) | ($dirty & 112);
                                                final SessionStorageInfo session = (SessionStorageInfo) rows.get(it);
                                                $composer.startReplaceGroup(-2084290423);
                                                ComposerKt.sourceInformation($composer, "C*336@16647L11,331@16403L1094:StorageManagementScreen.kt#jsbuih");
                                                int last = StorageManagementScreenKt.StorageManagementScreen$lambda$7($state$delegate).getRows().size() - 1;
                                                RoundedCornerShape shape = RoundedCornerShapeKt.m1201RoundedCornerShapea9UjIt4(it == 0 ? Dp.m7946constructorimpl(14) : Dp.m7946constructorimpl(0), it == 0 ? Dp.m7946constructorimpl(14) : Dp.m7946constructorimpl(0), it == last ? Dp.m7946constructorimpl(14) : Dp.m7946constructorimpl(0), it == last ? Dp.m7946constructorimpl(14) : Dp.m7946constructorimpl(0));
                                                Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(LazyItemScope.animateItem$default($this$items, Modifier.INSTANCE, null, null, null, 7, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), shape), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainerLow(), null, 2, null);
                                                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                                                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                int i2 = ((0 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer, 584243803, "C343@17069L138,346@17251L141,338@16729L746:StorageManagementScreen.kt#jsbuih");
                                                String title = session.getTitle();
                                                if (title == null) {
                                                    title = "Untitled";
                                                }
                                                String str = title;
                                                String fileSize = Formatter.formatFileSize($context, session.getTotalSize());
                                                Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                                                boolean selecting = StorageManagementScreenKt.StorageManagementScreen$lambda$7($state$delegate).getSelecting();
                                                boolean zContains = StorageManagementScreenKt.StorageManagementScreen$lambda$7($state$delegate).getSelectedIds().contains(session.getId());
                                                $composer.startReplaceGroup(1958519496);
                                                ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                                boolean invalid$iv = $composer.changedInstance($vm) | $composer.changed($state$delegate) | (((($changed2 & 896) ^ 384) > 256 && $composer.changed(session)) || ($changed2 & 384) == 256) | $composer.changed($onSessionClick);
                                                Object it$iv = $composer.rememberedValue();
                                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                    final StorageUsageViewModel storageUsageViewModel = $vm;
                                                    final Function1 function1 = $onSessionClick;
                                                    final State state = $state$delegate;
                                                    Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$6$1$1$1
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                                            invoke2();
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2() {
                                                            if (StorageManagementScreenKt.StorageManagementScreen$lambda$7(state).getSelecting()) {
                                                                storageUsageViewModel.toggle(session.getId());
                                                            } else {
                                                                function1.invoke(session.getId());
                                                            }
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv);
                                                    it$iv = value$iv;
                                                }
                                                Function0 function2 = (Function0) it$iv;
                                                $composer.endReplaceGroup();
                                                $composer.startReplaceGroup(1958525323);
                                                ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                                boolean invalid$iv2 = $composer.changed($state$delegate) | $composer.changedInstance($vm) | (((($changed2 & 896) ^ 384) > 256 && $composer.changed(session)) || ($changed2 & 384) == 256);
                                                Object it$iv2 = $composer.rememberedValue();
                                                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                    final StorageUsageViewModel storageUsageViewModel2 = $vm;
                                                    final State state2 = $state$delegate;
                                                    Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$8$1$1$6$1$2$1
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                                            invoke2();
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2() {
                                                            if (StorageManagementScreenKt.StorageManagementScreen$lambda$7(state2).getSelecting()) {
                                                                storageUsageViewModel2.toggle(session.getId());
                                                            } else {
                                                                storageUsageViewModel2.startSelecting(session.getId());
                                                            }
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv2);
                                                    it$iv2 = value$iv2;
                                                }
                                                Function0 function3 = (Function0) it$iv2;
                                                $composer.endReplaceGroup();
                                                StorageManagementScreenKt.StorageSessionRow(str, fileSize, selecting, zContains, function2, function3, it < last, $composer, 0);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endReplaceGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }));
                                    }
                                    LazyListScope.item$default(LazyColumn, "bottom", null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12155getLambda3$app_githubDebug(), 2, null);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Object invoke$lambda$6$lambda$5$lambda$0(int i, SessionStorageInfo row) {
                                    Intrinsics.checkNotNullParameter(row, "row");
                                    return row.getId();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$33$lambda$28$lambda$27(MutableState $orphanConfirmBytes$delegate) {
                                $orphanConfirmBytes$delegate.setValue(null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$33$lambda$30$lambda$29(StorageUsageViewModel $vm, MutableState $orphanConfirmBytes$delegate) {
                                $orphanConfirmBytes$delegate.setValue(null);
                                $vm.cleanOrphans();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$33$lambda$32$lambda$31(MutableState $orphanConfirmBytes$delegate) {
                                $orphanConfirmBytes$delegate.setValue(null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$37$lambda$36$lambda$35(StorageUsageViewModel $vm) {
                                $vm.consumeOrphanResult();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$39$lambda$38(MutableState $showClearLogsDialog$delegate) {
                                StorageManagementScreen$lambda$11($showClearLogsDialog$delegate, false);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$12, reason: invalid class name */
                            /* JADX INFO: compiled from: StorageManagementScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<Boolean> $showClearLogsDialog$delegate;
                                final /* synthetic */ StorageUsageViewModel $vm;

                                AnonymousClass12(StorageUsageViewModel storageUsageViewModel, MutableState<Boolean> mutableState) {
                                    this.$vm = storageUsageViewModel;
                                    this.$showClearLogsDialog$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C418@20530L191,418@20504L287:StorageManagementScreen.kt#jsbuih");
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(737453961, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous> (StorageManagementScreen.kt:418)");
                                    }
                                    $composer.startReplaceGroup(-675479903);
                                    ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(this.$vm);
                                    final StorageUsageViewModel storageUsageViewModel = this.$vm;
                                    final MutableState<Boolean> mutableState = this.$showClearLogsDialog$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$12$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return StorageManagementScreenKt.AnonymousClass12.invoke$lambda$1$lambda$0(storageUsageViewModel, mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12159getLambda7$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(StorageUsageViewModel $vm, MutableState $showClearLogsDialog$delegate) {
                                    StorageManagementScreenKt.StorageManagementScreen$lambda$11($showClearLogsDialog$delegate, false);
                                    $vm.clearLogsAndCaches();
                                    return Unit.INSTANCE;
                                }
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$13, reason: invalid class name */
                            /* JADX INFO: compiled from: StorageManagementScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<Boolean> $showClearLogsDialog$delegate;

                                AnonymousClass13(MutableState<Boolean> mutableState) {
                                    this.$showClearLogsDialog$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearLogsDialog$delegate) {
                                    StorageManagementScreenKt.StorageManagementScreen$lambda$11($showClearLogsDialog$delegate, false);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C425@20879L31,425@20853L143:StorageManagementScreen.kt#jsbuih");
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-78593269, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous> (StorageManagementScreen.kt:425)");
                                    }
                                    $composer.startReplaceGroup(-675468895);
                                    ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    final MutableState<Boolean> mutableState = this.$showClearLogsDialog$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$13$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return StorageManagementScreenKt.AnonymousClass13.invoke$lambda$1$lambda$0(mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12160getLambda8$app_githubDebug(), $composer, 805306374, 510);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$41$lambda$40(MutableState $showBatchClearDialog$delegate) {
                                StorageManagementScreen$lambda$18($showBatchClearDialog$delegate, false);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$43$lambda$42(StorageUsageViewModel $vm, MutableState $showBatchClearDialog$delegate) {
                                StorageManagementScreen$lambda$18($showBatchClearDialog$delegate, false);
                                $vm.clearSelectedFiles();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$45$lambda$44(MutableState $showBatchDeleteDialog$delegate) {
                                StorageManagementScreen$lambda$21($showBatchDeleteDialog$delegate, false);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit StorageManagementScreen$lambda$47$lambda$46(StorageUsageViewModel $vm, MutableState $showBatchDeleteDialog$delegate) {
                                StorageManagementScreen$lambda$21($showBatchDeleteDialog$delegate, false);
                                $vm.deleteSelected();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            /* JADX WARN: Code duplicated, block: B:102:0x0378  */
                            /* JADX WARN: Code duplicated, block: B:103:0x0395  */
                            /* JADX WARN: Code duplicated, block: B:105:0x03fb  */
                            /* JADX WARN: Code duplicated, block: B:108:0x04a5  */
                            /* JADX WARN: Code duplicated, block: B:111:0x0520  */
                            /* JADX WARN: Code duplicated, block: B:113:0x052d  */
                            /* JADX WARN: Code duplicated, block: B:114:0x0537  */
                            /* JADX WARN: Code duplicated, block: B:118:0x05a2  */
                            /* JADX WARN: Code duplicated, block: B:96:0x0363  */
                            /* JADX WARN: Code duplicated, block: B:98:0x036b  */
                            /* JADX WARN: Code duplicated, block: B:99:0x0370  */
                            public static final void StorageSessionRow(final String title, final String size, final boolean selecting, final boolean selected, final Function0<Unit> function0, final Function0<Unit> function1, final boolean showDivider, Composer $composer, final int $changed) {
                                Function0<ComposeUiNode> function2;
                                Function0<ComposeUiNode> function3;
                                Arrangement.Horizontal horizontalArrangement$iv;
                                float fM7946constructorimpl;
                                Icons.Filled filled;
                                ImageVector radioButtonUnchecked;
                                long j;
                                Composer $composer2 = $composer.startRestartGroup(-1201460558);
                                ComposerKt.sourceInformation($composer2, "C(StorageSessionRow)P(6,5,3,2)483@22828L2072:StorageManagementScreen.kt#jsbuih");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer2.changed(title) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer2.changed(size) ? 32 : 16;
                                }
                                if (($changed & 384) == 0) {
                                    $dirty |= $composer2.changed(selecting) ? 256 : 128;
                                }
                                if (($changed & 3072) == 0) {
                                    $dirty |= $composer2.changed(selected) ? 2048 : 1024;
                                }
                                if (($changed & CpioConstants.C_ISBLK) == 0) {
                                    $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
                                }
                                if ((196608 & $changed) == 0) {
                                    $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
                                }
                                if ((1572864 & $changed) == 0) {
                                    $dirty |= $composer2.changed(showDivider) ? 1048576 : 524288;
                                }
                                int $dirty2 = $dirty;
                                if ((599187 & $dirty2) != 599186 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1201460558, $dirty2, -1, "com.openminis.app.ui.settings.StorageSessionRow (StorageManagementScreen.kt:482)");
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
                                        function2 = constructor;
                                        $composer2.createNode(function2);
                                    } else {
                                        function2 = constructor;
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
                                    ComposerKt.sourceInformationMarkerStart($composer2, -846682965, "C484@22845L1709:StorageManagementScreen.kt#jsbuih");
                                    Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m310combinedClickablehoGz1lA(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 2, null), (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function1, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, function0), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                    int $changed$iv$iv2 = (384 << 3) & 112;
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
                                        function3 = constructor2;
                                        $composer2.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                        horizontalArrangement$iv = horizontalArrangement$iv2;
                                    } else {
                                        horizontalArrangement$iv = horizontalArrangement$iv2;
                                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        int i4 = ((384 >> 6) & 112) | 6;
                                        RowScope $this$StorageSessionRow_u24lambda_u2450_u24lambda_u2449 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 569930683, "C504@23742L10,502@23675L230,509@23918L28,512@24025L10,513@24086L11,510@23959L200:StorageManagementScreen.kt#jsbuih");
                                        $composer2.startReplaceGroup(-674352682);
                                        ComposerKt.sourceInformation($composer2, "493@23215L387,500@23619L29");
                                        if (selecting) {
                                            filled = Icons.INSTANCE.getDefault();
                                            if (selected) {
                                                radioButtonUnchecked = CheckCircleKt.getCheckCircle(filled);
                                            } else {
                                                radioButtonUnchecked = RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
                                            }
                                            ImageVector imageVector = radioButtonUnchecked;
                                            if (selected) {
                                                $composer2.startReplaceGroup(-674345027);
                                                ComposerKt.sourceInformation($composer2, "496@23424L11");
                                                long primary = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                                                $composer2.endReplaceGroup();
                                                j = primary;
                                            } else {
                                                $composer2.startReplaceGroup(-674342584);
                                                ComposerKt.sourceInformation($composer2, "497@23483L11");
                                                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                                long jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                                                $composer2.endReplaceGroup();
                                                j = jM5201copywmQWz5c;
                                            }
                                            IconKt.m2682Iconww6aTOc(imageVector, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), j, $composer2, 432, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                                        }
                                        $composer2.endReplaceGroup();
                                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$StorageSessionRow_u24lambda_u2450_u24lambda_u2449, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty2 & 14, 3120, 55292);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                                        TextKt.m3225Text4IGK_g(size, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty2 >> 3) & 14, 3072, 57338);
                                        $composer2.startReplaceGroup(-674321110);
                                        ComposerKt.sourceInformation($composer2, "517@24206L28,521@24411L11,518@24251L279");
                                        if (!selecting) {
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                                            ImageVector keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                                            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                            IconKt.m2682Iconww6aTOc(keyboardArrowRight, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), $composer2, 432, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.startReplaceGroup(1912403554);
                                        ComposerKt.sourceInformation($composer2, "532@24823L11,527@24594L290");
                                        if (showDivider) {
                                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            if (selecting) {
                                                fM7946constructorimpl = Dp.m7946constructorimpl(50);
                                            } else {
                                                fM7946constructorimpl = Dp.m7946constructorimpl(16);
                                            }
                                            Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(modifierFillMaxWidth$default, fM7946constructorimpl, 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d));
                                            long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f), null, 2, null), $composer2, 0);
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
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    int i6 = ((384 >> 6) & 112) | 6;
                                    RowScope $this$StorageSessionRow_u24lambda_u2450_u24lambda_u24410 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 569930683, "C504@23742L10,502@23675L230,509@23918L28,512@24025L10,513@24086L11,510@23959L200:StorageManagementScreen.kt#jsbuih");
                                    $composer2.startReplaceGroup(-674352682);
                                    ComposerKt.sourceInformation($composer2, "493@23215L387,500@23619L29");
                                    if (selecting) {
                                        filled = Icons.INSTANCE.getDefault();
                                        if (selected) {
                                            radioButtonUnchecked = CheckCircleKt.getCheckCircle(filled);
                                        } else {
                                            radioButtonUnchecked = RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
                                        }
                                        ImageVector imageVector2 = radioButtonUnchecked;
                                        if (selected) {
                                            $composer2.startReplaceGroup(-674345027);
                                            ComposerKt.sourceInformation($composer2, "496@23424L11");
                                            long primary2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                                            $composer2.endReplaceGroup();
                                            j = primary2;
                                        } else {
                                            $composer2.startReplaceGroup(-674342584);
                                            ComposerKt.sourceInformation($composer2, "497@23483L11");
                                            long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                            long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c(onSurfaceVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant3) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant3) : 0.0f);
                                            $composer2.endReplaceGroup();
                                            j = jM5201copywmQWz5c2;
                                        }
                                        IconKt.m2682Iconww6aTOc(imageVector2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), j, $composer2, 432, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                                    }
                                    $composer2.endReplaceGroup();
                                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$StorageSessionRow_u24lambda_u2450_u24lambda_u24410, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty2 & 14, 3120, 55292);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                                    TextKt.m3225Text4IGK_g(size, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty2 >> 3) & 14, 3072, 57338);
                                    $composer2.startReplaceGroup(-674321110);
                                    ComposerKt.sourceInformation($composer2, "517@24206L28,521@24411L11,518@24251L279");
                                    if (!selecting) {
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                                        ImageVector keyboardArrowRight2 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                                        long onSurfaceVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                        IconKt.m2682Iconww6aTOc(keyboardArrowRight2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant4) : 0.0f), $composer2, 432, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.startReplaceGroup(1912403554);
                                    ComposerKt.sourceInformation($composer2, "532@24823L11,527@24594L290");
                                    if (showDivider) {
                                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        if (selecting) {
                                            fM7946constructorimpl = Dp.m7946constructorimpl(50);
                                        } else {
                                            fM7946constructorimpl = Dp.m7946constructorimpl(16);
                                        }
                                        Modifier modifierM873height3ABfNKs2 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(modifierFillMaxWidth$default2, fM7946constructorimpl, 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d));
                                        long outlineVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs2, Color.m5201copywmQWz5c(outlineVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant2) : 0.0f), null, 2, null), $composer2, 0);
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
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return StorageManagementScreenKt.StorageSessionRow$lambda$51(title, size, selecting, selected, function0, function1, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void StorageSelectionBar(final boolean busy, final boolean hasSelection, final boolean canClear, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
                                Composer $composer2 = $composer.startRestartGroup(-1697804241);
                                ComposerKt.sourceInformation($composer2, "C(StorageSelectionBar)P(!1,2)547@25190L11,547@25243L1825,547@25160L1908:StorageManagementScreen.kt#jsbuih");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer2.changed(busy) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer2.changed(hasSelection) ? 32 : 16;
                                }
                                if (($changed & 384) == 0) {
                                    $dirty |= $composer2.changed(canClear) ? 256 : 128;
                                }
                                if (($changed & 3072) == 0) {
                                    $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
                                }
                                if (($changed & CpioConstants.C_ISBLK) == 0) {
                                    $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
                                }
                                if (($dirty & 9363) != 9362 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1697804241, $dirty, -1, "com.openminis.app.ui.settings.StorageSelectionBar (StorageManagementScreen.kt:546)");
                                    }
                                    SurfaceKt.m3075SurfaceT9BRK9s(null, null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainer(), 0L, Dp.m7946constructorimpl(3), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-588682124, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt.StorageSelectionBar.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX WARN: Code duplicated, block: B:28:0x0171  */
                                        /* JADX WARN: Code duplicated, block: B:30:0x0206  */
                                        /* JADX WARN: Code duplicated, block: B:33:0x0212  */
                                        /* JADX WARN: Code duplicated, block: B:34:0x0218  */
                                        /* JADX WARN: Code duplicated, block: B:44:0x0343  */
                                        /* JADX WARN: Code duplicated, block: B:48:0x0359  */
                                        /* JADX WARN: Code duplicated, block: B:52:0x03f6  */
                                        /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
                                        public final void invoke(Composer $composer3, int $changed2) {
                                            Function0<ComposeUiNode> function2;
                                            Modifier modifier$iv$iv;
                                            RowScope $this$invoke_u24lambda_u241;
                                            boolean z;
                                            Composer $composer4;
                                            int compositeKeyHash$iv$iv;
                                            Function0<ComposeUiNode> constructor;
                                            Function0<ComposeUiNode> function3;
                                            Composer $this$Layout_u24lambda_u240$iv$iv;
                                            ComposerKt.sourceInformation($composer3, "C548@25253L1809:StorageManagementScreen.kt#jsbuih");
                                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                                $composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-588682124, $changed2, -1, "com.openminis.app.ui.settings.StorageSelectionBar.<anonymous> (StorageManagementScreen.kt:548)");
                                            }
                                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(6));
                                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                            boolean z2 = busy;
                                            final boolean z3 = hasSelection;
                                            final boolean z4 = canClear;
                                            Function0<Unit> function4 = function0;
                                            Function0<Unit> function5 = function1;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                            int $changed$iv$iv = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function2 = constructor2;
                                                $composer3.createNode(function2);
                                            } else {
                                                function2 = constructor2;
                                                $composer3.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                                modifier$iv$iv = modifier$iv;
                                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i2 = ((384 >> 6) & 112) | 6;
                                                $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1627855261, "C:StorageManagementScreen.kt#jsbuih");
                                                if (z2) {
                                                    $composer3.startReplaceGroup(-1627877768);
                                                    ComposerKt.sourceInformation($composer3, "556@25537L465");
                                                    Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(12));
                                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
                                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                                    int $changed$iv$iv2 = (432 << 3) & 112;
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
                                                        function3 = constructor;
                                                        $composer3.createNode(function3);
                                                    } else {
                                                        function3 = constructor;
                                                        $composer3.useNode();
                                                    }
                                                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                                                    }
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                    int i4 = ((432 >> 6) & 112) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -276865664, "C561@25781L78,562@25880L29,563@25935L48,563@25930L54:StorageManagementScreen.kt#jsbuih");
                                                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer3, 390, 26);
                                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                                                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.storage_clearing_status, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    $composer3.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    $composer3.endReplaceGroup();
                                                    $composer4 = $composer3;
                                                } else {
                                                    $composer3.startReplaceGroup(-1627362269);
                                                    ComposerKt.sourceInformation($composer3, "570@26222L330,566@26040L512,581@26740L298,577@26569L469");
                                                    if (z3 || !z4) {
                                                        z = false;
                                                    } else {
                                                        z = true;
                                                    }
                                                    MinisButtonKt.MinisTextButton(function4, RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1938599845, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageSelectionBar$1$1$2
                                                        @Override // kotlin.jvm.functions.Function3
                                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                                            invoke(rowScope, composer, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(RowScope MinisTextButton, Composer $composer5, int $changed3) {
                                                            long j;
                                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                                            ComposerKt.sourceInformation($composer5, "C572@26274L51,571@26244L290:StorageManagementScreen.kt#jsbuih");
                                                            if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-1938599845, $changed3, -1, "com.openminis.app.ui.settings.StorageSelectionBar.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:571)");
                                                                }
                                                                String strStringResource = StringResources_androidKt.stringResource(R.string.storage_batch_clear_button, $composer5, 0);
                                                                if (z3 && z4) {
                                                                    $composer5.startReplaceGroup(1653656925);
                                                                    ComposerKt.sourceInformation($composer5, "573@26403L11");
                                                                    long error = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getError();
                                                                    $composer5.endReplaceGroup();
                                                                    j = error;
                                                                } else {
                                                                    $composer5.startReplaceGroup(1653659434);
                                                                    ComposerKt.sourceInformation($composer5, "574@26464L11");
                                                                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant();
                                                                    long jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                                                                    $composer5.endReplaceGroup();
                                                                    j = jM5201copywmQWz5c;
                                                                }
                                                                TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131066);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            $composer5.skipToGroupEnd();
                                                        }
                                                    }, $composer3, 54), $composer3, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                                                    $composer4 = $composer3;
                                                    MinisButtonKt.MinisTextButton(function5, RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-638965934, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageSelectionBar$1$1$3
                                                        @Override // kotlin.jvm.functions.Function3
                                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                                            invoke(rowScope, composer, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(RowScope MinisTextButton, Composer $composer5, int $changed3) {
                                                            long j;
                                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                                            ComposerKt.sourceInformation($composer5, "C583@26792L31,582@26762L258:StorageManagementScreen.kt#jsbuih");
                                                            if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-638965934, $changed3, -1, "com.openminis.app.ui.settings.StorageSelectionBar.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:582)");
                                                                }
                                                                String strStringResource = StringResources_androidKt.stringResource(R.string.delete, $composer5, 0);
                                                                if (z3) {
                                                                    $composer5.startReplaceGroup(1653672477);
                                                                    ComposerKt.sourceInformation($composer5, "584@26889L11");
                                                                    long error = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getError();
                                                                    $composer5.endReplaceGroup();
                                                                    j = error;
                                                                } else {
                                                                    $composer5.startReplaceGroup(1653674986);
                                                                    ComposerKt.sourceInformation($composer5, "585@26950L11");
                                                                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant();
                                                                    long jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                                                                    $composer5.endReplaceGroup();
                                                                    j = jM5201copywmQWz5c;
                                                                }
                                                                TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131066);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            $composer5.skipToGroupEnd();
                                                        }
                                                    }, $composer3, 54), $composer4, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                                                    $composer4.endReplaceGroup();
                                                }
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
                                            modifier$iv$iv = modifier$iv;
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i5 = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i6 = ((384 >> 6) & 112) | 6;
                                            $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1627855261, "C:StorageManagementScreen.kt#jsbuih");
                                            if (z2) {
                                                $composer3.startReplaceGroup(-1627877768);
                                                ComposerKt.sourceInformation($composer3, "556@25537L465");
                                                Modifier modifier$iv3 = PaddingKt.m835padding3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(12));
                                                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getCenter();
                                                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                                                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                                int $changed$iv$iv3 = (432 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                                                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                                int i8 = ((432 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -276865664, "C561@25781L78,562@25880L29,563@25935L48,563@25930L54:StorageManagementScreen.kt#jsbuih");
                                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer3, 390, 26);
                                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.storage_clearing_status, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endReplaceGroup();
                                                $composer4 = $composer3;
                                            } else {
                                                $composer3.startReplaceGroup(-1627362269);
                                                ComposerKt.sourceInformation($composer3, "570@26222L330,566@26040L512,581@26740L298,577@26569L469");
                                                if (z3) {
                                                    z = false;
                                                } else {
                                                    z = false;
                                                }
                                                MinisButtonKt.MinisTextButton(function4, RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1938599845, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageSelectionBar$1$1$2
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                                        invoke(rowScope, composer, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(RowScope MinisTextButton, Composer $composer5, int $changed3) {
                                                        long j;
                                                        Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                                        ComposerKt.sourceInformation($composer5, "C572@26274L51,571@26244L290:StorageManagementScreen.kt#jsbuih");
                                                        if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-1938599845, $changed3, -1, "com.openminis.app.ui.settings.StorageSelectionBar.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:571)");
                                                            }
                                                            String strStringResource = StringResources_androidKt.stringResource(R.string.storage_batch_clear_button, $composer5, 0);
                                                            if (z3 && z4) {
                                                                $composer5.startReplaceGroup(1653656925);
                                                                ComposerKt.sourceInformation($composer5, "573@26403L11");
                                                                long error = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getError();
                                                                $composer5.endReplaceGroup();
                                                                j = error;
                                                            } else {
                                                                $composer5.startReplaceGroup(1653659434);
                                                                ComposerKt.sourceInformation($composer5, "574@26464L11");
                                                                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant();
                                                                long jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                                                                $composer5.endReplaceGroup();
                                                                j = jM5201copywmQWz5c;
                                                            }
                                                            TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131066);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        $composer5.skipToGroupEnd();
                                                    }
                                                }, $composer3, 54), $composer3, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                                                $composer4 = $composer3;
                                                MinisButtonKt.MinisTextButton(function5, RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-638965934, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageSelectionBar$1$1$3
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                                        invoke(rowScope, composer, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(RowScope MinisTextButton, Composer $composer5, int $changed3) {
                                                        long j;
                                                        Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                                        ComposerKt.sourceInformation($composer5, "C583@26792L31,582@26762L258:StorageManagementScreen.kt#jsbuih");
                                                        if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(-638965934, $changed3, -1, "com.openminis.app.ui.settings.StorageSelectionBar.<anonymous>.<anonymous>.<anonymous> (StorageManagementScreen.kt:582)");
                                                            }
                                                            String strStringResource = StringResources_androidKt.stringResource(R.string.delete, $composer5, 0);
                                                            if (z3) {
                                                                $composer5.startReplaceGroup(1653672477);
                                                                ComposerKt.sourceInformation($composer5, "584@26889L11");
                                                                long error = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getError();
                                                                $composer5.endReplaceGroup();
                                                                j = error;
                                                            } else {
                                                                $composer5.startReplaceGroup(1653674986);
                                                                ComposerKt.sourceInformation($composer5, "585@26950L11");
                                                                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant();
                                                                long jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                                                                $composer5.endReplaceGroup();
                                                                j = jM5201copywmQWz5c;
                                                            }
                                                            TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131066);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        $composer5.skipToGroupEnd();
                                                    }
                                                }, $composer3, 54), $composer4, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                                                $composer4.endReplaceGroup();
                                            }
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
                                    }, $composer2, 54), $composer2, 12607488, 107);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return StorageManagementScreenKt.StorageSelectionBar$lambda$52(busy, hasSelection, canClear, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit SessionStorageDetailScreen$lambda$54$lambda$53(String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit SessionStorageDetailScreen$lambda$56$lambda$55(String str, long j, long j2) {
                                Intrinsics.checkNotNullParameter(str, "<unused var>");
                                return Unit.INSTANCE;
                            }

                            public static final void SessionStorageDetailScreen(final String sessionId, final ChatDao chatDao, final Function0<Unit> onBack, Function1<? super String, Unit> function1, Function3<? super String, ? super Long, ? super Long, Unit> function3, Composer $composer, final int $changed, final int i) {
                                Function1<? super String, Unit> function2;
                                Function3<? super String, ? super Long, ? super Long, Unit> function4;
                                Function1<? super String, Unit> function5;
                                Function3<? super String, ? super Long, ? super Long, Unit> function6;
                                String title;
                                Composer $composer2;
                                final MutableState showClearDialog$delegate;
                                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                                Intrinsics.checkNotNullParameter(chatDao, "chatDao");
                                Intrinsics.checkNotNullParameter(onBack, "onBack");
                                Composer $composer3 = $composer.startRestartGroup(630851636);
                                ComposerKt.sourceInformation($composer3, "C(SessionStorageDetailScreen)P(4)599@27273L2,603@27583L14,605@27634L7,606@27658L24,608@27703L53,609@27778L35,610@27835L35,611@27893L34,612@27955L34,615@28167L46,617@28233L45,634@28964L12,634@28943L33,639@29129L3350,639@29058L3421,720@32560L27,725@32866L2069,766@34965L135,722@32692L144,719@32516L2595:StorageManagementScreen.kt#jsbuih");
                                int $dirty = $changed;
                                if ((i & 1) != 0) {
                                    $dirty |= 6;
                                } else if (($changed & 6) == 0) {
                                    $dirty |= $composer3.changed(sessionId) ? 4 : 2;
                                }
                                if ((i & 2) != 0) {
                                    $dirty |= 48;
                                } else if (($changed & 48) == 0) {
                                    $dirty |= ($changed & 64) == 0 ? $composer3.changed(chatDao) : $composer3.changedInstance(chatDao) ? 32 : 16;
                                }
                                if ((i & 4) != 0) {
                                    $dirty |= 384;
                                } else if (($changed & 384) == 0) {
                                    $dirty |= $composer3.changedInstance(onBack) ? 256 : 128;
                                }
                                int i2 = i & 8;
                                if (i2 != 0) {
                                    $dirty |= 3072;
                                    function2 = function1;
                                } else if (($changed & 3072) == 0) {
                                    function2 = function1;
                                    $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
                                } else {
                                    function2 = function1;
                                }
                                int i3 = i & 16;
                                if (i3 != 0) {
                                    $dirty |= CpioConstants.C_ISBLK;
                                    function4 = function3;
                                } else if (($changed & CpioConstants.C_ISBLK) == 0) {
                                    function4 = function3;
                                    $dirty |= $composer3.changedInstance(function4) ? 16384 : 8192;
                                } else {
                                    function4 = function3;
                                }
                                int $dirty2 = $dirty;
                                if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    function5 = function2;
                                    $composer2 = $composer3;
                                } else {
                                    if (i2 != 0) {
                                        $composer3.startReplaceGroup(-544602037);
                                        ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                        Object it$iv = $composer3.rememberedValue();
                                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda6
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return StorageManagementScreenKt.SessionStorageDetailScreen$lambda$54$lambda$53((String) obj);
                                                }
                                            };
                                            $composer3.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        $composer3.endReplaceGroup();
                                        function5 = (Function1) it$iv;
                                    } else {
                                        function5 = function2;
                                    }
                                    if (i3 != 0) {
                                        $composer3.startReplaceGroup(-544592105);
                                        ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                        Object it$iv2 = $composer3.rememberedValue();
                                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv2 = new Function3() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda7
                                                @Override // kotlin.jvm.functions.Function3
                                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                    return StorageManagementScreenKt.SessionStorageDetailScreen$lambda$56$lambda$55((String) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue());
                                                }
                                            };
                                            $composer3.updateRememberedValue(value$iv2);
                                            it$iv2 = value$iv2;
                                        }
                                        $composer3.endReplaceGroup();
                                        function6 = (Function3) it$iv2;
                                    } else {
                                        function6 = function4;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(630851636, $dirty2, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen (StorageManagementScreen.kt:604)");
                                    }
                                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = $composer3.consume(localContext);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    final Context context = (Context) objConsume;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                                    ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
                                    Object it$iv$iv = $composer3.rememberedValue();
                                    if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                                        $composer3.updateRememberedValue(value$iv$iv);
                                        it$iv$iv = value$iv$iv;
                                    }
                                    CoroutineScope scope = (CoroutineScope) it$iv$iv;
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.startReplaceGroup(-544588226);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    Object it$iv3 = $composer3.rememberedValue();
                                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                        $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                                        it$iv3 = mutableStateMutableStateOf$default;
                                    }
                                    MutableState session$delegate = (MutableState) it$iv3;
                                    $composer3.endReplaceGroup();
                                    $composer3.startReplaceGroup(-544585844);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    Object it$iv4 = $composer3.rememberedValue();
                                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv3 = SnapshotLongStateKt.mutableLongStateOf(0L);
                                        $composer3.updateRememberedValue(value$iv3);
                                        it$iv4 = value$iv3;
                                    }
                                    final MutableLongState minisSize$delegate = (MutableLongState) it$iv4;
                                    $composer3.endReplaceGroup();
                                    $composer3.startReplaceGroup(-544584020);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    Object it$iv5 = $composer3.rememberedValue();
                                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv4 = SnapshotLongStateKt.mutableLongStateOf(0L);
                                        $composer3.updateRememberedValue(value$iv4);
                                        it$iv5 = value$iv4;
                                    }
                                    final MutableLongState mediaSize$delegate = (MutableLongState) it$iv5;
                                    $composer3.endReplaceGroup();
                                    $composer3.startReplaceGroup(-544582165);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    Object it$iv6 = $composer3.rememberedValue();
                                    if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                        $composer3.updateRememberedValue(value$iv5);
                                        it$iv6 = value$iv5;
                                    }
                                    final MutableState isClearing$delegate = (MutableState) it$iv6;
                                    $composer3.endReplaceGroup();
                                    $composer3.startReplaceGroup(-544580181);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    Object it$iv7 = $composer3.rememberedValue();
                                    if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                        $composer3.updateRememberedValue(value$iv6);
                                        it$iv7 = value$iv6;
                                    }
                                    final MutableState mutableState = (MutableState) it$iv7;
                                    $composer3.endReplaceGroup();
                                    $composer3.startReplaceGroup(-544573385);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    Object it$iv8 = $composer3.rememberedValue();
                                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.listOf(sessionId), null, 2, null);
                                        $composer3.updateRememberedValue(value$iv7);
                                        it$iv8 = value$iv7;
                                    }
                                    MutableState memberIds$delegate = (MutableState) it$iv8;
                                    $composer3.endReplaceGroup();
                                    $composer3.startReplaceGroup(-544571274);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    Object it$iv9 = $composer3.rememberedValue();
                                    if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                                        File filesDir = context.getFilesDir();
                                        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
                                        Object value$iv8 = new SessionStorage(filesDir);
                                        $composer3.updateRememberedValue(value$iv8);
                                        it$iv9 = value$iv8;
                                    }
                                    SessionStorage storage = (SessionStorage) it$iv9;
                                    $composer3.endReplaceGroup();
                                    final File sessionsDir = storage.getSessionsRoot();
                                    Unit unit = Unit.INSTANCE;
                                    $composer3.startReplaceGroup(-544547915);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer3.changedInstance(scope) | (($dirty2 & 112) == 32 || (($dirty2 & 64) != 0 && $composer3.changedInstance(chatDao))) | (($dirty2 & 14) == 4) | $composer3.changedInstance(storage) | ((57344 & $dirty2) == 16384);
                                    Object value$iv9 = $composer3.rememberedValue();
                                    if (invalid$iv || value$iv9 == Composer.INSTANCE.getEmpty()) {
                                        value$iv9 = new StorageManagementScreenKt$SessionStorageDetailScreen$3$1(scope, function6, sessionId, chatDao, storage, session$delegate, memberIds$delegate, minisSize$delegate, mediaSize$delegate, null);
                                        $composer3.updateRememberedValue(value$iv9);
                                    }
                                    $composer3.endReplaceGroup();
                                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer3, 6);
                                    final long totalSize = SessionStorageDetailScreen$lambda$61(minisSize$delegate) + SessionStorageDetailScreen$lambda$64(mediaSize$delegate);
                                    final boolean hasFiles = totalSize > 0;
                                    ChatSessionEntity chatSessionEntitySessionStorageDetailScreen$lambda$58 = SessionStorageDetailScreen$lambda$58(session$delegate);
                                    if (chatSessionEntitySessionStorageDetailScreen$lambda$58 == null || (title = chatSessionEntitySessionStorageDetailScreen$lambda$58.getTitle()) == null) {
                                        title = "Session";
                                    }
                                    final Function1<? super String, Unit> function7 = function5;
                                    SettingsComponentsKt.SettingsScaffold(title, onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1481784042, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt.SessionStorageDetailScreen.4

                                        /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$4$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: StorageManagementScreen.kt */
                                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                            final /* synthetic */ Context $context;
                                            final /* synthetic */ MutableLongState $minisSize$delegate;
                                            final /* synthetic */ Function1<String, Unit> $onBrowseFiles;
                                            final /* synthetic */ String $sessionId;
                                            final /* synthetic */ File $sessionsDir;

                                            /* JADX WARN: Multi-variable type inference failed */
                                            AnonymousClass1(Context context, Function1<? super String, Unit> function1, File file, String str, MutableLongState mutableLongState) {
                                                this.$context = context;
                                                this.$onBrowseFiles = function1;
                                                this.$sessionsDir = file;
                                                this.$sessionId = str;
                                                this.$minisSize$delegate = mutableLongState;
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                                invoke(columnScope, composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                                                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                                ComposerKt.sourceInformation($composer, "C:StorageManagementScreen.kt#jsbuih");
                                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1590237490, $changed, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:641)");
                                                    }
                                                    if (StorageManagementScreenKt.SessionStorageDetailScreen$lambda$61(this.$minisSize$delegate) > 0) {
                                                        $composer.startReplaceGroup(-871651387);
                                                        ComposerKt.sourceInformation($composer, "643@29315L45,648@29619L11,645@29466L104,642@29269L438");
                                                        String strStringResource = StringResources_androidKt.stringResource(R.string.storage_browse_files, $composer, 0);
                                                        String fileSize = Formatter.formatFileSize(this.$context, StorageManagementScreenKt.SessionStorageDetailScreen$lambda$61(this.$minisSize$delegate));
                                                        Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                                                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                                        $composer.startReplaceGroup(-305205937);
                                                        ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                                        boolean invalid$iv = $composer.changed(this.$onBrowseFiles) | $composer.changedInstance(this.$sessionsDir) | $composer.changed(this.$sessionId);
                                                        final Function1<String, Unit> function1 = this.$onBrowseFiles;
                                                        final File file = this.$sessionsDir;
                                                        final String str = this.$sessionId;
                                                        Object it$iv = $composer.rememberedValue();
                                                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$4$1$$ExternalSyntheticLambda0
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    return StorageManagementScreenKt.AnonymousClass4.AnonymousClass1.invoke$lambda$1$lambda$0(function1, file, str);
                                                                }
                                                            };
                                                            $composer.updateRememberedValue(value$iv);
                                                            it$iv = value$iv;
                                                        }
                                                        $composer.endReplaceGroup();
                                                        SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource, fileSize, null, null, 0L, onSurfaceVariant, (Function0) it$iv, false, $composer, 12582912, 28);
                                                        $composer.endReplaceGroup();
                                                    } else {
                                                        $composer.startReplaceGroup(-871183938);
                                                        ComposerKt.sourceInformation($composer, "653@29771L47,654@29862L11,655@29934L10,652@29745L285");
                                                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.storage_no_minis_files, $composer, 0), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 48, 0, 65528);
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

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$1$lambda$0(Function1 $onBrowseFiles, File $sessionsDir, String $sessionId) {
                                                String absolutePath = new File($sessionsDir, $sessionId).getAbsolutePath();
                                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                                $onBrowseFiles.invoke(absolutePath);
                                                return Unit.INSTANCE;
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                            invoke(columnScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(ColumnScope SettingsScaffold, Composer $composer4, int $changed2) {
                                            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                                            ComposerKt.sourceInformation($composer4, "C640@29164L52,640@29218L836,640@29139L915,661@30089L46,661@30137L585,661@30064L658,679@30770L53,680@30835L1598,678@30732L1701,715@32443L30:StorageManagementScreen.kt#jsbuih");
                                            if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1481784042, $changed2, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous> (StorageManagementScreen.kt:640)");
                                                }
                                                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.storage_section_minis_files, $composer4, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1590237490, true, new AnonymousClass1(context, function7, sessionsDir, sessionId, minisSize$delegate), $composer4, 54), $composer4, 3072, 6);
                                                String strStringResource = StringResources_androidKt.stringResource(R.string.storage_section_media, $composer4, 0);
                                                final Context context2 = context;
                                                final MutableLongState mutableLongState = mediaSize$delegate;
                                                SettingsComponentsKt.SettingsSection(strStringResource, null, null, ComposableLambdaKt.rememberComposableLambda(718497691, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt.SessionStorageDetailScreen.4.2
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                                        invoke(columnScope, composer, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(ColumnScope SettingsSection, Composer $composer5, int $changed3) {
                                                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                                        ComposerKt.sourceInformation($composer5, "C:StorageManagementScreen.kt#jsbuih");
                                                        if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(718497691, $changed3, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:662)");
                                                            }
                                                            if (StorageManagementScreenKt.SessionStorageDetailScreen$lambda$64(mutableLongState) > 0) {
                                                                $composer5.startReplaceGroup(-870747520);
                                                                ComposerKt.sourceInformation($composer5, "663@30188L187");
                                                                String fileSize = Formatter.formatFileSize(context2, StorageManagementScreenKt.SessionStorageDetailScreen$lambda$64(mutableLongState));
                                                                Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                                                                SettingsComponentsKt.m12363SettingsValueRowbogVsAg("Media", fileSize, null, null, 0L, 0L, null, false, $composer5, 12582918, ConfigOffloadHandler.EXIT_TIMEOUT);
                                                                $composer5.endReplaceGroup();
                                                            } else {
                                                                $composer5.startReplaceGroup(-870521282);
                                                                ComposerKt.sourceInformation($composer5, "670@30439L47,671@30530L11,672@30602L10,669@30413L285");
                                                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.storage_no_media_files, $composer5, 0), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodyMedium(), $composer5, 48, 0, 65528);
                                                                $composer5.endReplaceGroup();
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        $composer5.skipToGroupEnd();
                                                    }
                                                }, $composer4, 54), $composer4, 3072, 6);
                                                SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.storage_clear_session_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-318512710, true, new AnonymousClass3(hasFiles, isClearing$delegate, mutableState, context, totalSize), $composer4, 54), $composer4, 3072, 5);
                                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer4, 6);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer4.skipToGroupEnd();
                                        }

                                        /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$4$3, reason: invalid class name */
                                        /* JADX INFO: compiled from: StorageManagementScreen.kt */
                                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                            final /* synthetic */ Context $context;
                                            final /* synthetic */ boolean $hasFiles;
                                            final /* synthetic */ MutableState<Boolean> $isClearing$delegate;
                                            final /* synthetic */ MutableState<Boolean> $showClearDialog$delegate;
                                            final /* synthetic */ long $totalSize;

                                            AnonymousClass3(boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Context context, long j) {
                                                this.$hasFiles = z;
                                                this.$isClearing$delegate = mutableState;
                                                this.$showClearDialog$delegate = mutableState2;
                                                this.$context = context;
                                                this.$totalSize = j;
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                                invoke(columnScope, composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                                                Function0<ComposeUiNode> function0;
                                                long j;
                                                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                                ComposerKt.sourceInformation($composer, "C684@30992L26,681@30849L1574:StorageManagementScreen.kt#jsbuih");
                                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-318512710, $changed, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:681)");
                                                    }
                                                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                                    boolean z = this.$hasFiles && !StorageManagementScreenKt.SessionStorageDetailScreen$lambda$67(this.$isClearing$delegate);
                                                    $composer.startReplaceGroup(-305157183);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                                    final MutableState<Boolean> mutableState = this.$showClearDialog$delegate;
                                                    Object it$iv = $composer.rememberedValue();
                                                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$4$3$$ExternalSyntheticLambda0
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return StorageManagementScreenKt.AnonymousClass4.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv);
                                                        it$iv = value$iv;
                                                    }
                                                    $composer.endReplaceGroup();
                                                    Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0 ? true : z, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                                    boolean z2 = this.$hasFiles;
                                                    Context context = this.$context;
                                                    long j2 = this.$totalSize;
                                                    MutableState<Boolean> mutableState2 = this.$isClearing$delegate;
                                                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                                    int $changed$iv$iv = (384 << 3) & 112;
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
                                                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                    int i2 = ((384 >> 6) & 112) | 6;
                                                    RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart($composer, -873713101, "C:StorageManagementScreen.kt#jsbuih");
                                                    if (StorageManagementScreenKt.SessionStorageDetailScreen$lambda$67(mutableState2)) {
                                                        $composer.startReplaceGroup(-873722123);
                                                        ComposerKt.sourceInformation($composer, "689@31221L78,690@31320L29,692@31400L48,693@31496L10,694@31564L11,691@31370L234");
                                                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer, 390, 26);
                                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.storage_clearing_status, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65530);
                                                        $composer.endReplaceGroup();
                                                    } else {
                                                        $composer.startReplaceGroup(-873285457);
                                                        ComposerKt.sourceInformation($composer, "698@31680L53,699@31781L10,697@31650L400,707@32241L10,708@32314L11,705@32111L258");
                                                        String strStringResource = StringResources_androidKt.stringResource(R.string.storage_clear_session_button, $composer, 0);
                                                        TextStyle bodyLarge = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge();
                                                        if (z2) {
                                                            $composer.startReplaceGroup(1772951947);
                                                            ComposerKt.sourceInformation($composer, "700@31863L11");
                                                            long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                                                            $composer.endReplaceGroup();
                                                            j = error;
                                                        } else {
                                                            $composer.startReplaceGroup(1772954456);
                                                            ComposerKt.sourceInformation($composer, "701@31924L11");
                                                            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                                                            long jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                                                            $composer.endReplaceGroup();
                                                            j = jM5201copywmQWz5c;
                                                        }
                                                        TextKt.m3225Text4IGK_g(strStringResource, RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyLarge, $composer, 0, 0, 65528);
                                                        if (z2) {
                                                            String fileSize = Formatter.formatFileSize(context, j2);
                                                            Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                                                            TextKt.m3225Text4IGK_g(fileSize, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
                                                        }
                                                        $composer.endReplaceGroup();
                                                    }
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
                                            public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearDialog$delegate) {
                                                StorageManagementScreenKt.SessionStorageDetailScreen$lambda$71($showClearDialog$delegate, true);
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }, $composer3, 54), $composer3, (($dirty2 >> 3) & 112) | 100663296, 252);
                                    if (SessionStorageDetailScreen$lambda$70(mutableState)) {
                                        $composer3.startReplaceGroup(-544432828);
                                        ComposerKt.sourceInformation($composer3, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                        Object it$iv10 = $composer3.rememberedValue();
                                        if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                                            showClearDialog$delegate = mutableState;
                                            Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda8
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return StorageManagementScreenKt.SessionStorageDetailScreen$lambda$78$lambda$77(showClearDialog$delegate);
                                                }
                                            };
                                            $composer3.updateRememberedValue(value$iv10);
                                            it$iv10 = value$iv10;
                                        } else {
                                            showClearDialog$delegate = mutableState;
                                        }
                                        $composer3.endReplaceGroup();
                                        MutableState showClearDialog$delegate2 = showClearDialog$delegate;
                                        $composer2 = $composer3;
                                        AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv10, ComposableLambdaKt.rememberComposableLambda(66935297, true, new AnonymousClass6(scope, storage, function6, sessionId, context, showClearDialog$delegate2, isClearing$delegate, memberIds$delegate, minisSize$delegate, mediaSize$delegate, totalSize), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(86476419, true, new AnonymousClass7(showClearDialog$delegate2), $composer2, 54), null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12153getLambda12$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(115788102, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt.SessionStorageDetailScreen.8
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                invoke(composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer4, int $changed2) {
                                                ComposerKt.sourceInformation($composer4, "C723@32710L112:StorageManagementScreen.kt#jsbuih");
                                                if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                                    $composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(115788102, $changed2, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous> (StorageManagementScreen.kt:723)");
                                                }
                                                TextKt.m3225Text4IGK_g("This will delete " + Formatter.formatFileSize(context, totalSize) + " of files. This action cannot be undone.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                                    } else {
                                        $composer2 = $composer3;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    function4 = function6;
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    final Function1<? super String, Unit> function8 = function5;
                                    final Function3<? super String, ? super Long, ? super Long, Unit> function9 = function4;
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda9
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return StorageManagementScreenKt.SessionStorageDetailScreen$lambda$79(sessionId, chatDao, onBack, function8, function9, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            private static final ChatSessionEntity SessionStorageDetailScreen$lambda$58(MutableState<ChatSessionEntity> mutableState) {
                                MutableState<ChatSessionEntity> $this$getValue$iv = mutableState;
                                return $this$getValue$iv.getValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final long SessionStorageDetailScreen$lambda$61(MutableLongState $minisSize$delegate) {
                                MutableLongState $this$getValue$iv = $minisSize$delegate;
                                return $this$getValue$iv.getLongValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final long SessionStorageDetailScreen$lambda$64(MutableLongState $mediaSize$delegate) {
                                MutableLongState $this$getValue$iv = $mediaSize$delegate;
                                return $this$getValue$iv.getLongValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final boolean SessionStorageDetailScreen$lambda$67(MutableState<Boolean> mutableState) {
                                MutableState<Boolean> $this$getValue$iv = mutableState;
                                return $this$getValue$iv.getValue().booleanValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void SessionStorageDetailScreen$lambda$68(MutableState<Boolean> mutableState, boolean z) {
                                mutableState.setValue(Boolean.valueOf(z));
                            }

                            private static final boolean SessionStorageDetailScreen$lambda$70(MutableState<Boolean> mutableState) {
                                MutableState<Boolean> $this$getValue$iv = mutableState;
                                return $this$getValue$iv.getValue().booleanValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void SessionStorageDetailScreen$lambda$71(MutableState<Boolean> mutableState, boolean z) {
                                mutableState.setValue(Boolean.valueOf(z));
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final List<String> SessionStorageDetailScreen$lambda$73(MutableState<List<String>> mutableState) {
                                MutableState<List<String>> $this$getValue$iv = mutableState;
                                return $this$getValue$iv.getValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void SessionStorageDetailScreen$reload(CoroutineScope scope, Function3<? super String, ? super Long, ? super Long, Unit> function3, String $sessionId, ChatDao $chatDao, SessionStorage storage, MutableState<ChatSessionEntity> mutableState, MutableState<List<String>> mutableState2, MutableLongState minisSize$delegate, MutableLongState mediaSize$delegate) {
                                BuildersKt__Builders_commonKt.launch$default(scope, null, null, new StorageManagementScreenKt$SessionStorageDetailScreen$reload$1(function3, $sessionId, $chatDao, storage, mutableState, mutableState2, minisSize$delegate, mediaSize$delegate, null), 3, null);
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit SessionStorageDetailScreen$lambda$78$lambda$77(MutableState $showClearDialog$delegate) {
                                SessionStorageDetailScreen$lambda$71($showClearDialog$delegate, false);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$6, reason: invalid class name */
                            /* JADX INFO: compiled from: StorageManagementScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ Context $context;
                                final /* synthetic */ MutableState<Boolean> $isClearing$delegate;
                                final /* synthetic */ MutableLongState $mediaSize$delegate;
                                final /* synthetic */ MutableState<List<String>> $memberIds$delegate;
                                final /* synthetic */ MutableLongState $minisSize$delegate;
                                final /* synthetic */ Function3<String, Long, Long, Unit> $onMeasured;
                                final /* synthetic */ CoroutineScope $scope;
                                final /* synthetic */ String $sessionId;
                                final /* synthetic */ MutableState<Boolean> $showClearDialog$delegate;
                                final /* synthetic */ SessionStorage $storage;
                                final /* synthetic */ long $totalSize;

                                /* JADX WARN: Multi-variable type inference failed */
                                AnonymousClass6(CoroutineScope coroutineScope, SessionStorage sessionStorage, Function3<? super String, ? super Long, ? super Long, Unit> function3, String str, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<List<String>> mutableState3, MutableLongState mutableLongState, MutableLongState mutableLongState2, long j) {
                                    this.$scope = coroutineScope;
                                    this.$storage = sessionStorage;
                                    this.$onMeasured = function3;
                                    this.$sessionId = str;
                                    this.$context = context;
                                    this.$showClearDialog$delegate = mutableState;
                                    this.$isClearing$delegate = mutableState2;
                                    this.$memberIds$delegate = mutableState3;
                                    this.$minisSize$delegate = mutableLongState;
                                    this.$mediaSize$delegate = mutableLongState2;
                                    this.$totalSize = j;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C726@32910L1796,759@34708L213,726@32884L2037:StorageManagementScreen.kt#jsbuih");
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(66935297, $changed, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous> (StorageManagementScreen.kt:726)");
                                    }
                                    $composer.startReplaceGroup(-937976724);
                                    ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$storage) | $composer.changed(this.$onMeasured) | $composer.changed(this.$sessionId) | $composer.changedInstance(this.$context);
                                    final CoroutineScope coroutineScope = this.$scope;
                                    final MutableState<Boolean> mutableState = this.$showClearDialog$delegate;
                                    final MutableState<Boolean> mutableState2 = this.$isClearing$delegate;
                                    final Function3<String, Long, Long, Unit> function3 = this.$onMeasured;
                                    final String str = this.$sessionId;
                                    final Context context = this.$context;
                                    final MutableState<List<String>> mutableState3 = this.$memberIds$delegate;
                                    final SessionStorage sessionStorage = this.$storage;
                                    final MutableLongState mutableLongState = this.$minisSize$delegate;
                                    final MutableLongState mutableLongState2 = this.$mediaSize$delegate;
                                    Object value$iv = $composer.rememberedValue();
                                    if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                        value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$6$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return StorageManagementScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, function3, str, context, mutableState3, sessionStorage, mutableLongState, mutableLongState2);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                    }
                                    $composer.endReplaceGroup();
                                    final Context context2 = this.$context;
                                    final long j = this.$totalSize;
                                    MinisButtonKt.MinisTextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-190998560, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt.SessionStorageDetailScreen.6.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                            invoke(rowScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                            ComposerKt.sourceInformation($composer2, "C762@34863L11,760@34730L173:StorageManagementScreen.kt#jsbuih");
                                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-190998560, $changed2, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:760)");
                                                }
                                                TextKt.m3225Text4IGK_g("Clear " + Formatter.formatFileSize(context2, j), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131066);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer2.skipToGroupEnd();
                                        }
                                    }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $showClearDialog$delegate, MutableState $isClearing$delegate, Function3 $onMeasured, String $sessionId, Context $context, MutableState $memberIds$delegate, SessionStorage $storage, MutableLongState $minisSize$delegate, MutableLongState $mediaSize$delegate) {
                                    StorageManagementScreenKt.SessionStorageDetailScreen$lambda$71($showClearDialog$delegate, false);
                                    StorageManagementScreenKt.SessionStorageDetailScreen$lambda$68($isClearing$delegate, true);
                                    BuildersKt__Builders_commonKt.launch$default($scope, null, null, new StorageManagementScreenKt$SessionStorageDetailScreen$6$1$1$1($onMeasured, $sessionId, $context, $memberIds$delegate, $storage, $minisSize$delegate, $mediaSize$delegate, $isClearing$delegate, null), 3, null);
                                    return Unit.INSTANCE;
                                }
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$7, reason: invalid class name */
                            /* JADX INFO: compiled from: StorageManagementScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<Boolean> $showClearDialog$delegate;

                                AnonymousClass7(MutableState<Boolean> mutableState) {
                                    this.$showClearDialog$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearDialog$delegate) {
                                    StorageManagementScreenKt.SessionStorageDetailScreen$lambda$71($showClearDialog$delegate, false);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C767@35009L27,767@34983L103:StorageManagementScreen.kt#jsbuih");
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                        $composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(86476419, $changed, -1, "com.openminis.app.ui.settings.SessionStorageDetailScreen.<anonymous> (StorageManagementScreen.kt:767)");
                                    }
                                    $composer.startReplaceGroup(-937911325);
                                    ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
                                    final MutableState<Boolean> mutableState = this.$showClearDialog$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$7$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return StorageManagementScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer.endReplaceGroup();
                                    MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12152getLambda11$app_githubDebug(), $composer, 805306374, 510);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            /* JADX WARN: Code duplicated, block: B:100:0x0301  */
                            /* JADX WARN: Code duplicated, block: B:104:0x044b  */
                            /* JADX WARN: Code duplicated, block: B:107:0x04c7  */
                            /* JADX WARN: Code duplicated, block: B:110:0x053b  */
                            /* JADX WARN: Code duplicated, block: B:85:0x01f4  */
                            /* JADX WARN: Code duplicated, block: B:86:0x0217  */
                            /* JADX WARN: Code duplicated, block: B:89:0x02a8  */
                            /* JADX WARN: Code duplicated, block: B:92:0x02b4  */
                            /* JADX WARN: Code duplicated, block: B:93:0x02ba  */
                            /* JADX WARN: Code duplicated, block: B:96:0x02eb  */
                            /* JADX WARN: Code duplicated, block: B:99:0x02fe  */
                            /* JADX INFO: renamed from: StorageOverviewRow-yWKOrZg, reason: not valid java name */
                            public static final void m12442StorageOverviewRowyWKOrZg(final long color, final String label, final String value, Function0<Unit> function0, final boolean showDivider, Composer $composer, final int $changed, final int i) {
                                Function0<Unit> function1;
                                Function0<Unit> function2;
                                Function0<ComposeUiNode> function3;
                                Modifier modifier$iv$iv;
                                MeasurePolicy measurePolicy$iv;
                                Modifier.Companion companionM300clickableoSLSa3U;
                                Modifier modifier$iv;
                                MeasurePolicy measurePolicy$iv2;
                                int compositeKeyHash$iv$iv;
                                Function0<ComposeUiNode> constructor;
                                Function0<ComposeUiNode> function4;
                                Composer $this$Layout_u24lambda_u240$iv$iv;
                                MeasurePolicy measurePolicy$iv3;
                                Modifier modifier$iv$iv2;
                                Composer $composer2 = $composer.startRestartGroup(-519830692);
                                ComposerKt.sourceInformation($composer2, "C(StorageOverviewRow)P(0:c#ui.graphics.Color!1,4)781@35290L1513:StorageManagementScreen.kt#jsbuih");
                                int $dirty = $changed;
                                if ((i & 1) != 0) {
                                    $dirty |= 6;
                                } else if (($changed & 6) == 0) {
                                    $dirty |= $composer2.changed(color) ? 4 : 2;
                                }
                                if ((i & 2) != 0) {
                                    $dirty |= 48;
                                } else if (($changed & 48) == 0) {
                                    $dirty |= $composer2.changed(label) ? 32 : 16;
                                }
                                if ((i & 4) != 0) {
                                    $dirty |= 384;
                                } else if (($changed & 384) == 0) {
                                    $dirty |= $composer2.changed(value) ? 256 : 128;
                                }
                                int i2 = i & 8;
                                if (i2 != 0) {
                                    $dirty |= 3072;
                                    function1 = function0;
                                } else if (($changed & 3072) == 0) {
                                    function1 = function0;
                                    $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
                                } else {
                                    function1 = function0;
                                }
                                if ((i & 16) != 0) {
                                    $dirty |= CpioConstants.C_ISBLK;
                                } else if (($changed & CpioConstants.C_ISBLK) == 0) {
                                    $dirty |= $composer2.changed(showDivider) ? 16384 : 8192;
                                }
                                if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    function2 = function1;
                                } else {
                                    function2 = i2 != 0 ? null : function1;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-519830692, $dirty, -1, "com.openminis.app.ui.settings.StorageOverviewRow (StorageManagementScreen.kt:780)");
                                    }
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier modifier$iv2 = Modifier.INSTANCE;
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function3 = constructor2;
                                        $composer2.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                        modifier$iv$iv = modifier$iv2;
                                        measurePolicy$iv = measurePolicy$iv4;
                                    } else {
                                        modifier$iv$iv = modifier$iv2;
                                        measurePolicy$iv = measurePolicy$iv4;
                                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        int i4 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1592317061, "C782@35307L1142:StorageManagementScreen.kt#jsbuih");
                                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        if (function2 != null) {
                                            companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function2);
                                        } else {
                                            companionM300clickableoSLSa3U = Modifier.INSTANCE;
                                        }
                                        modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                        ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                        measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                        int $changed$iv$iv2 = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                            measurePolicy$iv3 = measurePolicy$iv2;
                                            modifier$iv$iv2 = modifier$iv;
                                        } else {
                                            measurePolicy$iv3 = measurePolicy$iv2;
                                            modifier$iv$iv2 = modifier$iv;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i6 = ((384 >> 6) & 112) | 6;
                                            RowScope $this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2480 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1349931003, "C789@35620L166,795@35799L29,796@35875L10,796@35841L87,797@35975L10,797@36020L11,797@35941L108:StorageManagementScreen.kt#jsbuih");
                                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(21)), RoundedCornerShapeKt.getCircleShape()), color, null, 2, null), $composer2, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                                            TextKt.m3225Text4IGK_g(label, RowScope.weight$default($this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2480, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, ($dirty >> 3) & 14, 0, 65532);
                                            TextKt.m3225Text4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 6) & 14, 0, 65530);
                                            $composer2.startReplaceGroup(-597721788);
                                            ComposerKt.sourceInformation($composer2, "799@36101L28,803@36306L11,800@36146L279");
                                            if (function2 != null) {
                                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                                                ImageVector keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                                                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                                IconKt.m2682Iconww6aTOc(keyboardArrowRight, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), $composer2, 432, 0);
                                            }
                                            $composer2.endReplaceGroup();
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            $composer2.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            ComposerKt.sourceInformationMarkerEnd($composer2);
                                            $composer2.startReplaceGroup(-364241249);
                                            ComposerKt.sourceInformation($composer2, "809@36517L11,810@36575L212");
                                            if (showDivider) {
                                                long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                                long divider = Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f);
                                                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d)), divider, null, 2, null), $composer2, 0);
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
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        int i8 = ((384 >> 6) & 112) | 6;
                                        RowScope $this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2481 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1349931003, "C789@35620L166,795@35799L29,796@35875L10,796@35841L87,797@35975L10,797@36020L11,797@35941L108:StorageManagementScreen.kt#jsbuih");
                                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(21)), RoundedCornerShapeKt.getCircleShape()), color, null, 2, null), $composer2, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                                        TextKt.m3225Text4IGK_g(label, RowScope.weight$default($this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2481, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, ($dirty >> 3) & 14, 0, 65532);
                                        TextKt.m3225Text4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 6) & 14, 0, 65530);
                                        $composer2.startReplaceGroup(-597721788);
                                        ComposerKt.sourceInformation($composer2, "799@36101L28,803@36306L11,800@36146L279");
                                        if (function2 != null) {
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                                            ImageVector keyboardArrowRight2 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                                            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                            IconKt.m2682Iconww6aTOc(keyboardArrowRight2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), $composer2, 432, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.startReplaceGroup(-364241249);
                                        ComposerKt.sourceInformation($composer2, "809@36517L11,810@36575L212");
                                        if (showDivider) {
                                            long outlineVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                            long divider2 = Color.m5201copywmQWz5c(outlineVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant2) : 0.0f);
                                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d)), divider2, null, 2, null), $composer2, 0);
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
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i9 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                    int i10 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1592317061, "C782@35307L1142:StorageManagementScreen.kt#jsbuih");
                                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    if (function2 != null) {
                                        companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function2);
                                    } else {
                                        companionM300clickableoSLSa3U = Modifier.INSTANCE;
                                    }
                                    modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default2.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                    measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                    int $changed$iv$iv3 = (384 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                        measurePolicy$iv3 = measurePolicy$iv2;
                                        modifier$iv$iv2 = modifier$iv;
                                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        int i12 = ((384 >> 6) & 112) | 6;
                                        RowScope $this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2482 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1349931003, "C789@35620L166,795@35799L29,796@35875L10,796@35841L87,797@35975L10,797@36020L11,797@35941L108:StorageManagementScreen.kt#jsbuih");
                                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(21)), RoundedCornerShapeKt.getCircleShape()), color, null, 2, null), $composer2, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                                        TextKt.m3225Text4IGK_g(label, RowScope.weight$default($this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2482, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, ($dirty >> 3) & 14, 0, 65532);
                                        TextKt.m3225Text4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 6) & 14, 0, 65530);
                                        $composer2.startReplaceGroup(-597721788);
                                        ComposerKt.sourceInformation($composer2, "799@36101L28,803@36306L11,800@36146L279");
                                        if (function2 != null) {
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                                            ImageVector keyboardArrowRight3 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                                            long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                            IconKt.m2682Iconww6aTOc(keyboardArrowRight3, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant3) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant3) : 0.0f), $composer2, 432, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        ComposerKt.sourceInformationMarkerEnd($composer2);
                                        $composer2.startReplaceGroup(-364241249);
                                        ComposerKt.sourceInformation($composer2, "809@36517L11,810@36575L212");
                                        if (showDivider) {
                                            long outlineVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                            long divider3 = Color.m5201copywmQWz5c(outlineVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant3) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant3) : 0.0f);
                                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d)), divider3, null, 2, null), $composer2, 0);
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
                                    } else {
                                        measurePolicy$iv3 = measurePolicy$iv2;
                                        modifier$iv$iv2 = modifier$iv;
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i13 = ($changed$iv$iv$iv3 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    int i14 = ((384 >> 6) & 112) | 6;
                                    RowScope $this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2483 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1349931003, "C789@35620L166,795@35799L29,796@35875L10,796@35841L87,797@35975L10,797@36020L11,797@35941L108:StorageManagementScreen.kt#jsbuih");
                                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(21)), RoundedCornerShapeKt.getCircleShape()), color, null, 2, null), $composer2, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                                    TextKt.m3225Text4IGK_g(label, RowScope.weight$default($this$StorageOverviewRow_yWKOrZg_u24lambda_u2481_u24lambda_u2483, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, ($dirty >> 3) & 14, 0, 65532);
                                    TextKt.m3225Text4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ($dirty >> 6) & 14, 0, 65530);
                                    $composer2.startReplaceGroup(-597721788);
                                    ComposerKt.sourceInformation($composer2, "799@36101L28,803@36306L11,800@36146L279");
                                    if (function2 != null) {
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                                        ImageVector keyboardArrowRight4 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                                        long onSurfaceVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                                        IconKt.m2682Iconww6aTOc(keyboardArrowRight4, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant4) : 0.0f), $composer2, 432, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.startReplaceGroup(-364241249);
                                    ComposerKt.sourceInformation($composer2, "809@36517L11,810@36575L212");
                                    if (showDivider) {
                                        long outlineVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                        long divider4 = Color.m5201copywmQWz5c(outlineVariant4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant4) : 0.0f);
                                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d)), divider4, null, 2, null), $composer2, 0);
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
                                    final Function0<Unit> function5 = function2;
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return StorageManagementScreenKt.StorageOverviewRow_yWKOrZg$lambda$82(color, label, value, function5, showDivider, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final long directorySize(File dir) {
                                return SessionStorage.INSTANCE.directorySize(dir);
                            }
                        }
