package com.openminis.app.ui.chat;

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
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.R;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SessionMemorySheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0002\u0010\u000f\u001aO\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010\u0018\u001am\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u001f\u001a+\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010#\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010$\u001a\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00052\u0006\u0010&\u001a\u00020'2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006(²\u0006\n\u0010)\u001a\u00020*X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"SessionMemorySheet", "", "memoryRepository", "Lcom/openminis/app/data/repository/MemoryRepository;", "toolRecords", "", "Lcom/openminis/app/ui/chat/MemoryToolRecord;", "onDismiss", "Lkotlin/Function0;", "onRevokeRecord", "Lkotlin/Function1;", "Lcom/openminis/app/data/repository/MemoryRepository$EntryMutationResult;", "onSaveRecord", "Lkotlin/Function2;", "", "(Lcom/openminis/app/data/repository/MemoryRepository;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DetailToolbar", "showEdit", "", "showSave", "showRevoke", "onEdit", "onSave", "onRevoke", "(ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ListBody", "autoItems", "Lcom/openminis/app/ui/chat/AutoItem;", "onAutoItemClick", "onWriteClick", "onGetClick", "(Lcom/openminis/app/data/repository/MemoryRepository;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "MemoryToolRow", "record", "onClick", "showDivider", "(Lcom/openminis/app/ui/chat/MemoryToolRecord;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "buildAutoInjectedItems", "context", "Landroid/content/Context;", "app_githubDebug", "mode", "Lcom/openminis/app/ui/chat/MemorySheetMode;", "isEditing", "editedContent", "savedToastVisible", "showRevokeConfirm", "mutationResult"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SessionMemorySheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailToolbar$lambda$28(boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        DetailToolbar(z, z2, z3, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailToolbar$lambda$30(boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        DetailToolbar(z, z2, z3, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListBody$lambda$33(MemoryRepository memoryRepository, List list, List list2, Function1 function1, Function1 function2, Function1 function3, int i, Composer composer, int i2) {
        ListBody(memoryRepository, list, list2, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MemoryToolRow$lambda$38(MemoryToolRecord memoryToolRecord, Function0 function0, boolean z, int i, Composer composer, int i2) {
        MemoryToolRow(memoryToolRecord, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionMemorySheet$lambda$27(MemoryRepository memoryRepository, List list, Function0 function0, Function1 function1, Function2 function2, int i, Composer composer, int i2) {
        SessionMemorySheet(memoryRepository, list, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SessionMemorySheet(final MemoryRepository memoryRepository, final List<MemoryToolRecord> toolRecords, final Function0<Unit> onDismiss, final Function1<? super MemoryToolRecord, ? extends MemoryRepository.EntryMutationResult> onRevokeRecord, final Function2<? super MemoryToolRecord, ? super String, ? extends MemoryRepository.EntryMutationResult> onSaveRecord, Composer $composer, final int $changed) {
        ComposableLambda composableLambda;
        SessionMemorySheetKt$SessionMemorySheet$2$1 value$iv;
        String title;
        int i;
        ComposableLambda composableLambdaRememberComposableLambda;
        String str;
        Intrinsics.checkNotNullParameter(memoryRepository, "memoryRepository");
        Intrinsics.checkNotNullParameter(toolRecords, "toolRecords");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onRevokeRecord, "onRevokeRecord");
        Intrinsics.checkNotNullParameter(onSaveRecord, "onSaveRecord");
        Composer $composer2 = $composer.startRestartGroup(-176659224);
        ComposerKt.sourceInformation($composer2, "C(SessionMemorySheet)P(!1,4)72@3189L7,73@3213L66,74@3300L89,79@3624L40,80@3690L37,81@3757L34,84@3868L34,85@3929L72,88@4104L112,88@4070L146,96@4315L264,96@4283L296,133@5571L4160,113@4854L4877,244@10636L25,242@10553L119:SessionMemorySheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(memoryRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(toolRecords) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onRevokeRecord) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(onSaveRecord) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-176659224, $dirty2, -1, "com.openminis.app.ui.chat.SessionMemorySheet (SessionMemorySheet.kt:71)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-1174822628);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MemorySheetMode.List.INSTANCE, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            final MutableState mode$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1174819821);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(memoryRepository) | $composer2.changed(context);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = buildAutoInjectedItems(context, memoryRepository);
                $composer2.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            List autoItems = (List) it$iv2;
            $composer2.endReplaceGroup();
            MemorySheetMode memorySheetModeSessionMemorySheet$lambda$1 = SessionMemorySheet$lambda$1(mode$delegate);
            $composer2.startReplaceGroup(-1174809502);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(memorySheetModeSessionMemorySheet$lambda$1);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            MutableState isEditing$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            MemorySheetMode memorySheetModeSessionMemorySheet$lambda$2 = SessionMemorySheet$lambda$1(mode$delegate);
            $composer2.startReplaceGroup(-1174807393);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(memorySheetModeSessionMemorySheet$lambda$2);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            MutableState editedContent$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1174805252);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            MutableState savedToastVisible$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1174801700);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            final MutableState showRevokeConfirm$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1174799710);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            }
            final MutableState mutationResult$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(SessionMemorySheet$lambda$11(savedToastVisible$delegate));
            $composer2.startReplaceGroup(-1174794070);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            SessionMemorySheetKt$SessionMemorySheet$1$1 value$iv9 = $composer2.rememberedValue();
            if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new SessionMemorySheetKt$SessionMemorySheet$1$1(savedToastVisible$delegate, null);
                $composer2.updateRememberedValue(value$iv9);
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer2, 0);
            MemorySheetMode memorySheetModeSessionMemorySheet$lambda$3 = SessionMemorySheet$lambda$1(mode$delegate);
            Boolean boolValueOf2 = Boolean.valueOf(SessionMemorySheet$lambda$5(isEditing$delegate));
            $composer2.startReplaceGroup(-1174787166);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(isEditing$delegate) | $composer2.changed(editedContent$delegate);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                composableLambda = null;
                value$iv = new SessionMemorySheetKt$SessionMemorySheet$2$1(isEditing$delegate, mode$delegate, editedContent$delegate, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv8;
                composableLambda = null;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(memorySheetModeSessionMemorySheet$lambda$3, boolValueOf2, (Function2) value$iv, $composer2, 0);
            MemorySheetMode m = SessionMemorySheet$lambda$1(mode$delegate);
            $composer2.startReplaceGroup(-1174778155);
            ComposerKt.sourceInformation($composer2, "107@4651L45");
            if (Intrinsics.areEqual(m, MemorySheetMode.List.INSTANCE)) {
                title = StringResources_androidKt.stringResource(R.string.session_memory_title, $composer2, 0);
            } else if (m instanceof MemorySheetMode.AutoFile) {
                title = ((MemorySheetMode.AutoFile) m).getName();
            } else if (m instanceof MemorySheetMode.Write) {
                title = ((MemorySheetMode.Write) m).getRecord().getTitle();
            } else {
                if (!(m instanceof MemorySheetMode.Get)) {
                    throw new NoWhenBranchMatchedException();
                }
                title = ((MemorySheetMode.Get) m).getRecord().getTitle();
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1174766466);
            ComposerKt.sourceInformation($composer2, "117@4999L544");
            if (!Intrinsics.areEqual(SessionMemorySheet$lambda$1(mode$delegate), MemorySheetMode.List.INSTANCE)) {
                i = 54;
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(498658278, true, new AnonymousClass3(isEditing$delegate, mode$delegate), $composer2, 54);
            } else {
                i = 54;
                composableLambdaRememberComposableLambda = composableLambda;
            }
            $composer2.endReplaceGroup();
            $composer2 = $composer2;
            StandardChatSheetKt.StandardChatSheet(title, onDismiss, composableLambdaRememberComposableLambda, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(835979598, true, new AnonymousClass4(memoryRepository, autoItems, toolRecords, mode$delegate, isEditing$delegate, editedContent$delegate, context, savedToastVisible$delegate, onSaveRecord, mutationResult$delegate, showRevokeConfirm$delegate), $composer2, i), $composer2, (($dirty2 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
            $composer2.startReplaceGroup(-1174613194);
            ComposerKt.sourceInformation($composer2, "225@9902L495,236@10423L29,224@9857L606");
            if (!SessionMemorySheet$lambda$14(showRevokeConfirm$delegate) || !(SessionMemorySheet$lambda$1(mode$delegate) instanceof MemorySheetMode.Write)) {
                str = "CC(remember):SessionMemorySheet.kt#9igjgp";
            } else {
                MemorySheetMode memorySheetModeSessionMemorySheet$lambda$4 = SessionMemorySheet$lambda$1(mode$delegate);
                Intrinsics.checkNotNull(memorySheetModeSessionMemorySheet$lambda$4, "null cannot be cast to non-null type com.openminis.app.ui.chat.MemorySheetMode.Write");
                final MemorySheetMode.Write writeMode = (MemorySheetMode.Write) memorySheetModeSessionMemorySheet$lambda$4;
                $composer2.startReplaceGroup(-1174608151);
                str = "CC(remember):SessionMemorySheet.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv5 = $composer2.changed(writeMode) | (($dirty2 & 7168) == 2048);
                Object it$iv9 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMemorySheetKt.SessionMemorySheet$lambda$22$lambda$21(onRevokeRecord, writeMode, showRevokeConfirm$delegate, mutationResult$delegate, mode$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv9 = value$iv10;
                }
                Function0 function0 = (Function0) it$iv9;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1174591945);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMemorySheetKt.SessionMemorySheet$lambda$24$lambda$23(showRevokeConfirm$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv10 = value$iv11;
                }
                $composer2.endReplaceGroup();
                MemoryDetailScreensKt.RevokeConfirmDialog(function0, (Function0) it$iv10, $composer2, 48);
            }
            $composer2.endReplaceGroup();
            MemoryRepository.EntryMutationResult resultSnapshot = SessionMemorySheet$lambda$17(mutationResult$delegate);
            if (resultSnapshot != null) {
                $composer2.startReplaceGroup(-1174585133);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMemorySheetKt.SessionMemorySheet$lambda$26$lambda$25(mutationResult$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    it$iv11 = value$iv12;
                }
                $composer2.endReplaceGroup();
                MemoryDetailScreensKt.MutationResultDialog(resultSnapshot, (Function0) it$iv11, $composer2, 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMemorySheetKt.SessionMemorySheet$lambda$27(memoryRepository, toolRecords, onDismiss, onRevokeRecord, onSaveRecord, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemorySheetMode SessionMemorySheet$lambda$1(MutableState<MemorySheetMode> mutableState) {
        MutableState<MemorySheetMode> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMemorySheet$lambda$2(MutableState<MemorySheetMode> mutableState, MemorySheetMode memorySheetMode) {
        mutableState.setValue(memorySheetMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SessionMemorySheet$lambda$5(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMemorySheet$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SessionMemorySheet$lambda$8(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMemorySheet$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SessionMemorySheet$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMemorySheet$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SessionMemorySheet$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMemorySheet$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final MemoryRepository.EntryMutationResult SessionMemorySheet$lambda$17(MutableState<MemoryRepository.EntryMutationResult> mutableState) {
        MutableState<MemoryRepository.EntryMutationResult> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMemorySheet$lambda$18(MutableState<MemoryRepository.EntryMutationResult> mutableState, MemoryRepository.EntryMutationResult entryMutationResult) {
        mutableState.setValue(entryMutationResult);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: SessionMemorySheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $isEditing$delegate;
        final /* synthetic */ MutableState<MemorySheetMode> $mode$delegate;

        AnonymousClass3(MutableState<Boolean> mutableState, MutableState<MemorySheetMode> mutableState2) {
            this.$isEditing$delegate = mutableState;
            this.$mode$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C118@5038L257,118@5017L512:SessionMemorySheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(498658278, $changed, -1, "com.openminis.app.ui.chat.SessionMemorySheet.<anonymous> (SessionMemorySheet.kt:118)");
            }
            $composer.startReplaceGroup(-1561018118);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$isEditing$delegate);
            final MutableState<Boolean> mutableState = this.$isEditing$delegate;
            final MutableState<MemorySheetMode> mutableState2 = this.$mode$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionMemorySheetKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$SessionMemorySheetKt.INSTANCE.m10621getLambda1$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $isEditing$delegate, MutableState $mode$delegate) {
            if (SessionMemorySheetKt.SessionMemorySheet$lambda$5($isEditing$delegate)) {
                SessionMemorySheetKt.SessionMemorySheet$lambda$6($isEditing$delegate, false);
            } else {
                SessionMemorySheetKt.SessionMemorySheet$lambda$2($mode$delegate, MemorySheetMode.List.INSTANCE);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: SessionMemorySheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<AutoItem> $autoItems;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $editedContent$delegate;
        final /* synthetic */ MutableState<Boolean> $isEditing$delegate;
        final /* synthetic */ MemoryRepository $memoryRepository;
        final /* synthetic */ MutableState<MemorySheetMode> $mode$delegate;
        final /* synthetic */ MutableState<MemoryRepository.EntryMutationResult> $mutationResult$delegate;
        final /* synthetic */ Function2<MemoryToolRecord, String, MemoryRepository.EntryMutationResult> $onSaveRecord;
        final /* synthetic */ MutableState<Boolean> $savedToastVisible$delegate;
        final /* synthetic */ MutableState<Boolean> $showRevokeConfirm$delegate;
        final /* synthetic */ List<MemoryToolRecord> $toolRecords;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(MemoryRepository memoryRepository, List<AutoItem> list, List<MemoryToolRecord> list2, MutableState<MemorySheetMode> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, Context context, MutableState<Boolean> mutableState4, Function2<? super MemoryToolRecord, ? super String, ? extends MemoryRepository.EntryMutationResult> function2, MutableState<MemoryRepository.EntryMutationResult> mutableState5, MutableState<Boolean> mutableState6) {
            this.$memoryRepository = memoryRepository;
            this.$autoItems = list;
            this.$toolRecords = list2;
            this.$mode$delegate = mutableState;
            this.$isEditing$delegate = mutableState2;
            this.$editedContent$delegate = mutableState3;
            this.$context = context;
            this.$savedToastVisible$delegate = mutableState4;
            this.$onSaveRecord = function2;
            this.$mutationResult$delegate = mutableState5;
            this.$showRevokeConfirm$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x04f5  */
        /* JADX WARN: Code duplicated, block: B:103:0x04f7  */
        /* JADX WARN: Code duplicated, block: B:108:0x0503  */
        /* JADX WARN: Code duplicated, block: B:113:0x0510  */
        /* JADX WARN: Code duplicated, block: B:118:0x051d  */
        /* JADX WARN: Code duplicated, block: B:137:0x05e8  */
        /* JADX WARN: Code duplicated, block: B:138:0x05fa  */
        /* JADX WARN: Code duplicated, block: B:145:0x063c  */
        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            MeasurePolicy measurePolicy$iv;
            boolean canEditOrRevoke;
            boolean z;
            boolean z2;
            boolean z3;
            boolean invalid$iv;
            Object value$iv;
            boolean invalid$iv2;
            Object value$iv2;
            final MutableState<Boolean> mutableState;
            Object it$iv;
            boolean invalid$iv3;
            Object it$iv2;
            Function0<ComposeUiNode> function1;
            final MutableState<String> mutableState2;
            final MutableState<Boolean> mutableState3;
            ComposerKt.sourceInformation($composer, "C:SessionMemorySheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(835979598, $changed, -1, "com.openminis.app.ui.chat.SessionMemorySheet.<anonymous> (SessionMemorySheet.kt:134)");
            }
            final MemorySheetMode m = SessionMemorySheetKt.SessionMemorySheet$lambda$1(this.$mode$delegate);
            if (Intrinsics.areEqual(m, MemorySheetMode.List.INSTANCE)) {
                $composer.startReplaceGroup(-1560998562);
                ComposerKt.sourceInformation($composer, "139@5818L237,146@6088L44,147@6163L42,135@5639L581");
                MemoryRepository memoryRepository = this.$memoryRepository;
                List<AutoItem> list = this.$autoItems;
                List<MemoryToolRecord> list2 = this.$toolRecords;
                $composer.startReplaceGroup(-1560993178);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                final MutableState<MemorySheetMode> mutableState4 = this.$mode$delegate;
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState4, (AutoItem) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                Function1 function2 = (Function1) it$iv3;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1560984731);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                final MutableState<MemorySheetMode> mutableState5 = this.$mode$delegate;
                Object it$iv4 = $composer.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$3$lambda$2(mutableState5, (MemoryToolRecord) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                Function1 function3 = (Function1) it$iv4;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1560982333);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                final MutableState<MemorySheetMode> mutableState6 = this.$mode$delegate;
                Object it$iv5 = $composer.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState6, (MemoryToolRecord) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer.endReplaceGroup();
                SessionMemorySheetKt.ListBody(memoryRepository, list, list2, function2, function3, (Function1) it$iv5, $composer, 224256);
                $composer.endReplaceGroup();
            } else if (m instanceof MemorySheetMode.AutoFile) {
                $composer.startReplaceGroup(-1560977418);
                ComposerKt.sourceInformation($composer, "150@6265L1693");
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                final MutableState<Boolean> mutableState7 = this.$isEditing$delegate;
                final MutableState<String> mutableState8 = this.$editedContent$delegate;
                final MemoryRepository memoryRepository2 = this.$memoryRepository;
                final Context context = this.$context;
                final MutableState<MemorySheetMode> mutableState9 = this.$mode$delegate;
                final MutableState<Boolean> mutableState10 = this.$savedToastVisible$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -191407688, "C155@6522L47,156@6600L968,172@7601L2,151@6325L1297,178@7847L22,174@7639L305:SessionMemorySheet.kt#6dln9g");
                boolean z4 = ((MemorySheetMode.AutoFile) m).getEditable() && !SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState7);
                boolean z5 = ((MemorySheetMode.AutoFile) m).getEditable() && SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState7);
                $composer.startReplaceGroup(686566951);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                boolean invalid$iv4 = $composer.changed(mutableState7) | $composer.changed(mutableState8) | $composer.changed(m);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$14$lambda$7$lambda$6(m, mutableState7, mutableState8);
                        }
                    };
                    $composer.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                Function0 function4 = (Function0) it$iv6;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(686570368);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                boolean invalid$iv5 = $composer.changedInstance(memoryRepository2) | $composer.changed(m) | $composer.changed(mutableState8) | $composer.changedInstance(context) | $composer.changed(mutableState7);
                Object value$iv7 = $composer.rememberedValue();
                if (invalid$iv5 || value$iv7 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState8;
                    mutableState3 = mutableState7;
                    value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$14$lambda$9$lambda$8(memoryRepository2, m, context, mutableState2, mutableState9, mutableState3, mutableState10);
                        }
                    };
                    $composer.updateRememberedValue(value$iv7);
                } else {
                    mutableState2 = mutableState8;
                    mutableState3 = mutableState7;
                }
                Function0 function5 = (Function0) value$iv7;
                r12.endReplaceGroup();
                $composer.startReplaceGroup(686601434);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                Object it$iv7 = $composer.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer.updateRememberedValue(value$iv8);
                    it$iv7 = value$iv8;
                }
                $composer.endReplaceGroup();
                SessionMemorySheetKt.DetailToolbar(z4, z5, false, function4, function5, (Function0) it$iv7, $composer, 196992);
                String content = ((MemorySheetMode.AutoFile) m).getContent();
                boolean zSessionMemorySheet$lambda$5 = SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState3);
                String strSessionMemorySheet$lambda$8 = SessionMemorySheetKt.SessionMemorySheet$lambda$8(mutableState2);
                $composer.startReplaceGroup(686609326);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                boolean invalid$iv6 = $composer.changed(mutableState2);
                Object it$iv8 = $composer.rememberedValue();
                if (invalid$iv6 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$14$lambda$13$lambda$12(mutableState2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv9);
                    it$iv8 = value$iv9;
                }
                $composer.endReplaceGroup();
                MemoryDetailScreensKt.MemoryFileViewerBody(content, zSessionMemorySheet$lambda$5, strSessionMemorySheet$lambda$8, (Function1) it$iv8, SessionMemorySheetKt.SessionMemorySheet$lambda$11(mutableState10), $composer, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else if (m instanceof MemorySheetMode.Write) {
                $composer.startReplaceGroup(-1560921954);
                ComposerKt.sourceInformation($composer, "183@8000L1637");
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                final MutableState<Boolean> mutableState11 = this.$isEditing$delegate;
                final MutableState<String> mutableState12 = this.$editedContent$delegate;
                final Function2<MemoryToolRecord, String, MemoryRepository.EntryMutationResult> function6 = this.$onSaveRecord;
                final MutableState<MemorySheetMode> mutableState13 = this.$mode$delegate;
                MutableState<Boolean> mutableState14 = this.$savedToastVisible$delegate;
                final MutableState<MemoryRepository.EntryMutationResult> mutableState15 = this.$mutationResult$delegate;
                final MutableState<Boolean> mutableState16 = this.$showRevokeConfirm$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv = measurePolicy$iv3;
                } else {
                    measurePolicy$iv = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i4 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -189688304, "C189@8361L134,193@8526L703,207@9262L28,185@8130L1179,213@9526L22,209@9326L297:SessionMemorySheet.kt#6dln9g");
                    if (((MemorySheetMode.Write) m).getRecord().getWrittenContent() != null) {
                        canEditOrRevoke = true;
                    } else {
                        canEditOrRevoke = false;
                    }
                    if (canEditOrRevoke || SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState11)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (canEditOrRevoke || !SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState11)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (canEditOrRevoke || SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState11)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    $composer.startReplaceGroup(686625886);
                    ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                    invalid$iv = $composer.changed(mutableState11) | $composer.changed(mutableState12) | $composer.changed(m);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$16$lambda$15(m, mutableState11, mutableState12);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    Function0 function7 = (Function0) value$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(686631735);
                    ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                    invalid$iv2 = $composer.changed(function6) | $composer.changed(m) | $composer.changed(mutableState12) | $composer.changed(mutableState11);
                    value$iv2 = $composer.rememberedValue();
                    if (!invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState14;
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$18$lambda$17(function6, m, mutableState12, mutableState13, mutableState11, mutableState, mutableState15);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    } else {
                        mutableState = mutableState14;
                    }
                    Function0 function8 = (Function0) value$iv2;
                    r13.endReplaceGroup();
                    $composer.startReplaceGroup(686654612);
                    ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                    it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$20$lambda$19(mutableState16);
                            }
                        };
                        $composer.updateRememberedValue(value$iv10);
                        it$iv = value$iv10;
                    }
                    $composer.endReplaceGroup();
                    SessionMemorySheetKt.DetailToolbar(z, z2, z3, function7, function8, (Function0) it$iv, $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                    MemoryToolRecord record = ((MemorySheetMode.Write) m).getRecord();
                    boolean zSessionMemorySheet$lambda$6 = SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState11);
                    String strSessionMemorySheet$lambda$9 = SessionMemorySheetKt.SessionMemorySheet$lambda$8(mutableState12);
                    $composer.startReplaceGroup(686663054);
                    ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                    invalid$iv3 = $composer.changed(mutableState12);
                    it$iv2 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$22$lambda$21(mutableState12, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                        it$iv2 = value$iv11;
                    }
                    $composer.endReplaceGroup();
                    MemoryDetailScreensKt.MemoryWriteDetailBody(record, zSessionMemorySheet$lambda$6, strSessionMemorySheet$lambda$9, (Function1) it$iv2, SessionMemorySheetKt.SessionMemorySheet$lambda$11(mutableState), $composer, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i6 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -189688304, "C189@8361L134,193@8526L703,207@9262L28,185@8130L1179,213@9526L22,209@9326L297:SessionMemorySheet.kt#6dln9g");
                if (((MemorySheetMode.Write) m).getRecord().getWrittenContent() != null) {
                    canEditOrRevoke = true;
                } else {
                    canEditOrRevoke = false;
                }
                if (canEditOrRevoke) {
                    z = false;
                } else {
                    z = false;
                }
                if (canEditOrRevoke) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (canEditOrRevoke) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                $composer.startReplaceGroup(686625886);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                invalid$iv = $composer.changed(mutableState11) | $composer.changed(mutableState12) | $composer.changed(m);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                }
                value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$16$lambda$15(m, mutableState11, mutableState12);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                Function0 function9 = (Function0) value$iv;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(686631735);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                invalid$iv2 = $composer.changed(function6) | $composer.changed(m) | $composer.changed(mutableState12) | $composer.changed(mutableState11);
                value$iv2 = $composer.rememberedValue();
                if (invalid$iv2) {
                }
                mutableState = mutableState14;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$18$lambda$17(function6, m, mutableState12, mutableState13, mutableState11, mutableState, mutableState15);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                Function0 function10 = (Function0) value$iv2;
                r13.endReplaceGroup();
                $composer.startReplaceGroup(686654612);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$20$lambda$19(mutableState16);
                        }
                    };
                    $composer.updateRememberedValue(value$iv12);
                    it$iv = value$iv12;
                }
                $composer.endReplaceGroup();
                SessionMemorySheetKt.DetailToolbar(z, z2, z3, function9, function10, (Function0) it$iv, $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                MemoryToolRecord record2 = ((MemorySheetMode.Write) m).getRecord();
                boolean zSessionMemorySheet$lambda$7 = SessionMemorySheetKt.SessionMemorySheet$lambda$5(mutableState11);
                String strSessionMemorySheet$lambda$10 = SessionMemorySheetKt.SessionMemorySheet$lambda$8(mutableState12);
                $composer.startReplaceGroup(686663054);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                invalid$iv3 = $composer.changed(mutableState12);
                it$iv2 = $composer.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$22$lambda$21(mutableState12, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv13);
                    it$iv2 = value$iv13;
                } else {
                    Object value$iv14 = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$SessionMemorySheet$4$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionMemorySheetKt.AnonymousClass4.invoke$lambda$23$lambda$22$lambda$21(mutableState12, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv14);
                    it$iv2 = value$iv14;
                }
                $composer.endReplaceGroup();
                MemoryDetailScreensKt.MemoryWriteDetailBody(record2, zSessionMemorySheet$lambda$7, strSessionMemorySheet$lambda$10, (Function1) it$iv2, SessionMemorySheetKt.SessionMemorySheet$lambda$11(mutableState), $composer, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else {
                if (!(m instanceof MemorySheetMode.Get)) {
                    $composer.startReplaceGroup(-1560996855);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer.startReplaceGroup(-1560869889);
                ComposerKt.sourceInformation($composer, "218@9677L38");
                MemoryDetailScreensKt.MemoryGetDetailBody(((MemorySheetMode.Get) m).getRecord(), $composer, 0);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $mode$delegate, AutoItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            SessionMemorySheetKt.SessionMemorySheet$lambda$2($mode$delegate, new MemorySheetMode.AutoFile(item.getFileName(), item.getContent(), true));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $mode$delegate, MemoryToolRecord rec) {
            Intrinsics.checkNotNullParameter(rec, "rec");
            SessionMemorySheetKt.SessionMemorySheet$lambda$2($mode$delegate, new MemorySheetMode.Write(rec));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState $mode$delegate, MemoryToolRecord rec) {
            Intrinsics.checkNotNullParameter(rec, "rec");
            SessionMemorySheetKt.SessionMemorySheet$lambda$2($mode$delegate, new MemorySheetMode.Get(rec));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$7$lambda$6(MemorySheetMode $m, MutableState $isEditing$delegate, MutableState $editedContent$delegate) {
            SessionMemorySheetKt.SessionMemorySheet$lambda$6($isEditing$delegate, true);
            SessionMemorySheetKt.SessionMemorySheet$lambda$9($editedContent$delegate, ((MemorySheetMode.AutoFile) $m).getContent());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$9$lambda$8(MemoryRepository $memoryRepository, MemorySheetMode $m, Context $context, MutableState $editedContent$delegate, MutableState $mode$delegate, MutableState $isEditing$delegate, MutableState $savedToastVisible$delegate) {
            try {
                $memoryRepository.saveFile(((MemorySheetMode.AutoFile) $m).getName(), SessionMemorySheetKt.SessionMemorySheet$lambda$8($editedContent$delegate));
                if (Intrinsics.areEqual(((MemorySheetMode.AutoFile) $m).getName(), "SOUL.md")) {
                    SoulStore.INSTANCE.refreshCache($context);
                }
                SessionMemorySheetKt.SessionMemorySheet$lambda$2($mode$delegate, new MemorySheetMode.AutoFile(((MemorySheetMode.AutoFile) $m).getName(), SessionMemorySheetKt.SessionMemorySheet$lambda$8($editedContent$delegate), ((MemorySheetMode.AutoFile) $m).getEditable()));
                SessionMemorySheetKt.SessionMemorySheet$lambda$6($isEditing$delegate, false);
                SessionMemorySheetKt.SessionMemorySheet$lambda$12($savedToastVisible$delegate, true);
            } catch (Exception e) {
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$12(MutableState $editedContent$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SessionMemorySheetKt.SessionMemorySheet$lambda$9($editedContent$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$16$lambda$15(MemorySheetMode $m, MutableState $isEditing$delegate, MutableState $editedContent$delegate) {
            SessionMemorySheetKt.SessionMemorySheet$lambda$6($isEditing$delegate, true);
            String writtenContent = ((MemorySheetMode.Write) $m).getRecord().getWrittenContent();
            if (writtenContent == null) {
                writtenContent = "";
            }
            SessionMemorySheetKt.SessionMemorySheet$lambda$9($editedContent$delegate, writtenContent);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$18$lambda$17(Function2 $onSaveRecord, MemorySheetMode $m, MutableState $editedContent$delegate, MutableState $mode$delegate, MutableState $isEditing$delegate, MutableState $savedToastVisible$delegate, MutableState $mutationResult$delegate) {
            MemoryRepository.EntryMutationResult result = (MemoryRepository.EntryMutationResult) $onSaveRecord.invoke(((MemorySheetMode.Write) $m).getRecord(), SessionMemorySheetKt.SessionMemorySheet$lambda$8($editedContent$delegate));
            if (result instanceof MemoryRepository.EntryMutationResult.Success) {
                SessionMemorySheetKt.SessionMemorySheet$lambda$2($mode$delegate, new MemorySheetMode.Write(MemoryToolRecord.copy$default(((MemorySheetMode.Write) $m).getRecord(), null, false, null, null, SessionMemorySheetKt.SessionMemorySheet$lambda$8($editedContent$delegate), null, 47, null)));
                SessionMemorySheetKt.SessionMemorySheet$lambda$6($isEditing$delegate, false);
                SessionMemorySheetKt.SessionMemorySheet$lambda$12($savedToastVisible$delegate, true);
            } else {
                SessionMemorySheetKt.SessionMemorySheet$lambda$18($mutationResult$delegate, result);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$20$lambda$19(MutableState $showRevokeConfirm$delegate) {
            SessionMemorySheetKt.SessionMemorySheet$lambda$15($showRevokeConfirm$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$22$lambda$21(MutableState $editedContent$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SessionMemorySheetKt.SessionMemorySheet$lambda$9($editedContent$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionMemorySheet$lambda$22$lambda$21(Function1 $onRevokeRecord, MemorySheetMode.Write $writeMode, MutableState $showRevokeConfirm$delegate, MutableState $mutationResult$delegate, MutableState $mode$delegate) {
        SessionMemorySheet$lambda$15($showRevokeConfirm$delegate, false);
        MemoryRepository.EntryMutationResult result = (MemoryRepository.EntryMutationResult) $onRevokeRecord.invoke($writeMode.getRecord());
        $mutationResult$delegate.setValue(result);
        if (result instanceof MemoryRepository.EntryMutationResult.Success) {
            $mode$delegate.setValue(MemorySheetMode.List.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionMemorySheet$lambda$24$lambda$23(MutableState $showRevokeConfirm$delegate) {
        SessionMemorySheet$lambda$15($showRevokeConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionMemorySheet$lambda$26$lambda$25(MutableState $mutationResult$delegate) {
        $mutationResult$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DetailToolbar(final boolean showEdit, final boolean showSave, final boolean showRevoke, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function3;
        Composer $composer2;
        Composer $composer3;
        Composer $composer4;
        Composer $composer5 = $composer.startRestartGroup(1346617356);
        ComposerKt.sourceInformation($composer5, "C(DetailToolbar)P(3,5,4!1,2)265@11202L991:SessionMemorySheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer5.changed(showEdit) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer5.changed(showSave) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer5.changed(showRevoke) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer5.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer5.changedInstance(function1) ? 16384 : 8192;
        }
        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer5.changedInstance(function2) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer5.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1346617356, $dirty2, -1, "com.openminis.app.ui.chat.DetailToolbar (SessionMemorySheet.kt:263)");
            }
            if (!showEdit && !showSave && !showRevoke) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer5.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SessionMemorySheetKt.DetailToolbar$lambda$28(showEdit, showSave, showRevoke, function0, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer5, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function3 = constructor;
                $composer5.createNode(function3);
            } else {
                function3 = constructor;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, 815177091, "C:SessionMemorySheet.kt#6dln9g");
            $composer5.startReplaceGroup(996126863);
            ComposerKt.sourceInformation($composer5, "273@11470L210");
            if (showEdit) {
                $composer2 = $composer5;
                IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$SessionMemorySheetKt.INSTANCE.m10622getLambda2$app_githubDebug(), $composer2, (($dirty2 >> 9) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            } else {
                $composer2 = $composer5;
            }
            $composer2.endReplaceGroup();
            Composer $composer6 = $composer2;
            $composer6.startReplaceGroup(996134992);
            ComposerKt.sourceInformation($composer6, "281@11727L115");
            if (!showSave) {
                $composer3 = $composer6;
            } else {
                $composer3 = $composer6;
                MinisButtonKt.MinisTextButton(function1, null, false, null, null, null, null, null, null, ComposableSingletons$SessionMemorySheetKt.INSTANCE.m10623getLambda3$app_githubDebug(), $composer3, (($dirty2 >> 12) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
            }
            $composer3.endReplaceGroup();
            Composer $composer7 = $composer3;
            $composer7.startReplaceGroup(996140349);
            ComposerKt.sourceInformation($composer7, "286@11891L286");
            if (!showRevoke) {
                $composer4 = $composer7;
            } else {
                $composer4 = $composer7;
                IconButtonKt.IconButton(function2, null, false, null, null, ComposableSingletons$SessionMemorySheetKt.INSTANCE.m10624getLambda4$app_githubDebug(), $composer4, (($dirty2 >> 15) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer5.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer5.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMemorySheetKt.DetailToolbar$lambda$30(showEdit, showSave, showRevoke, function0, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ListBody(final MemoryRepository memoryRepository, final List<AutoItem> list, final List<MemoryToolRecord> list2, final Function1<? super AutoItem, Unit> function1, final Function1<? super MemoryToolRecord, Unit> function2, final Function1<? super MemoryToolRecord, Unit> function3, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1456818912);
        ComposerKt.sourceInformation($composer2, "C(ListBody)P(1!1,5!1,4)306@12528L1541,306@12482L1587:SessionMemorySheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(memoryRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(list2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1456818912, $dirty2, -1, "com.openminis.app.ui.chat.ListBody (SessionMemorySheet.kt:305)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-922141001);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMemorySheet.kt#9igjgp");
            boolean invalid$iv = ((458752 & $dirty2) == 131072) | $composer2.changedInstance(list) | (($dirty2 & 7168) == 2048) | $composer2.changedInstance(list2) | ((57344 & $dirty2) == 16384);
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SessionMemorySheetKt.ListBody$lambda$32$lambda$31(list2, list, function1, function2, function3, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, null, false, null, null, null, false, null, (Function1) value$iv, $composer2, 6, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMemorySheetKt.ListBody$lambda$33(memoryRepository, list, list2, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListBody$lambda$32$lambda$31(final List $toolRecords, final List $autoItems, final Function1 $onAutoItemClick, final Function1 $onWriteClick, final Function1 $onGetClick, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(771107381, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C310@12641L53,311@12721L60,312@12797L366,309@12599L564:SessionMemorySheet.kt#6dln9g");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(771107381, $changed, -1, "com.openminis.app.ui.chat.ListBody.<anonymous>.<anonymous>.<anonymous> (SessionMemorySheet.kt:309)");
                    }
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.memory_section_auto_injected, $composer, 0), StringResources_androidKt.stringResource(R.string.memory_section_auto_injected_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(571394457, true, new AnonymousClass1($autoItems, $onAutoItemClick), $composer, 54), $composer, 3072, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: SessionMemorySheet.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                final /* synthetic */ List<AutoItem> $autoItems;
                final /* synthetic */ Function1<AutoItem, Unit> $onAutoItemClick;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass1(List<AutoItem> list, Function1<? super AutoItem, Unit> function1) {
                    this.$autoItems = list;
                    this.$onAutoItemClick = function1;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer, "C*317@13017L25,314@12877L254:SessionMemorySheet.kt#6dln9g");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(571394457, $changed, -1, "com.openminis.app.ui.chat.ListBody.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionMemorySheet.kt:313)");
                        }
                        Iterable $this$forEachIndexed$iv = this.$autoItems;
                        final Function1<AutoItem, Unit> function1 = this.$onAutoItemClick;
                        List<AutoItem> list = this.$autoItems;
                        int index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final AutoItem item = (AutoItem) item$iv;
                            int index = index$iv;
                            String name = item.getName();
                            String detail = item.getDetail();
                            $composer.startReplaceGroup(-586442778);
                            ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(function1) | $composer.changed(item);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008f: CONSTRUCTOR (r0v2 'value$iv' java.lang.Object) = 
                                      (r12v1 'function1' kotlin.jvm.functions.Function1<com.openminis.app.ui.chat.AutoItem, kotlin.Unit> A[DONT_INLINE])
                                      (r10v1 'item' com.openminis.app.ui.chat.AutoItem A[D('item' com.openminis.app.ui.chat.AutoItem), DONT_INLINE])
                                     A[DECLARE_VAR, MD:(kotlin.jvm.functions.Function1, com.openminis.app.ui.chat.AutoItem):void (m)] (LINE:318) call: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$1$1$$ExternalSyntheticLambda0.<init>(kotlin.jvm.functions.Function1, com.openminis.app.ui.chat.AutoItem):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$1.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes22.dex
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
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 35 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 225
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$1.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onAutoItemClick, AutoItem $item) {
                                $onAutoItemClick.invoke($item);
                                return Unit.INSTANCE;
                            }
                        }
                    }), 3, null);
                    if (!$toolRecords.isEmpty()) {
                        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-176389552, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                invoke(lazyItemScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter(item, "$this$item");
                                ComposerKt.sourceInformation($composer, "C328@13358L53,329@13442L60,330@13522L457,327@13312L667:SessionMemorySheet.kt#6dln9g");
                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-176389552, $changed, -1, "com.openminis.app.ui.chat.ListBody.<anonymous>.<anonymous>.<anonymous> (SessionMemorySheet.kt:327)");
                                    }
                                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.memory_section_tool_activity, $composer, 0), StringResources_androidKt.stringResource(R.string.memory_section_tool_activity_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-537905996, true, new AnonymousClass1($toolRecords, $onWriteClick, $onGetClick), $composer, 54), $composer, 3072, 4);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2$1, reason: invalid class name */
                            /* JADX INFO: compiled from: SessionMemorySheet.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                final /* synthetic */ Function1<MemoryToolRecord, Unit> $onGetClick;
                                final /* synthetic */ Function1<MemoryToolRecord, Unit> $onWriteClick;
                                final /* synthetic */ List<MemoryToolRecord> $toolRecords;

                                /* JADX WARN: Multi-variable type inference failed */
                                AnonymousClass1(List<MemoryToolRecord> list, Function1<? super MemoryToolRecord, Unit> function1, Function1<? super MemoryToolRecord, Unit> function2) {
                                    this.$toolRecords = list;
                                    this.$onWriteClick = function1;
                                    this.$onGetClick = function2;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer, "C*334@13712L128,332@13614L325:SessionMemorySheet.kt#6dln9g");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-537905996, $changed, -1, "com.openminis.app.ui.chat.ListBody.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionMemorySheet.kt:331)");
                                        }
                                        Iterable $this$forEachIndexed$iv = this.$toolRecords;
                                        final Function1<MemoryToolRecord, Unit> function1 = this.$onWriteClick;
                                        final Function1<MemoryToolRecord, Unit> function2 = this.$onGetClick;
                                        List<MemoryToolRecord> list = this.$toolRecords;
                                        int index$iv = 0;
                                        for (Object item$iv : $this$forEachIndexed$iv) {
                                            int index$iv2 = index$iv + 1;
                                            if (index$iv < 0) {
                                                CollectionsKt.throwIndexOverflow();
                                            }
                                            final MemoryToolRecord record = (MemoryToolRecord) item$iv;
                                            $composer.startReplaceGroup(-586420435);
                                            ComposerKt.sourceInformation($composer, "CC(remember):SessionMemorySheet.kt#9igjgp");
                                            boolean invalid$iv = $composer.changed(record) | $composer.changed(function1) | $composer.changed(function2);
                                            Object value$iv = $composer.rememberedValue();
                                            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                                value$iv = 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0090: CONSTRUCTOR (r0v3 'value$iv' java.lang.Object) = 
                                                      (r13v1 'record' com.openminis.app.ui.chat.MemoryToolRecord A[D('record' com.openminis.app.ui.chat.MemoryToolRecord), DONT_INLINE])
                                                      (r5v1 'function1' kotlin.jvm.functions.Function1<com.openminis.app.ui.chat.MemoryToolRecord, kotlin.Unit> A[DONT_INLINE])
                                                      (r6v0 'function2' kotlin.jvm.functions.Function1<com.openminis.app.ui.chat.MemoryToolRecord, kotlin.Unit> A[DONT_INLINE])
                                                     A[MD:(com.openminis.app.ui.chat.MemoryToolRecord, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void (m)] call: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.ui.chat.MemoryToolRecord, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes22.dex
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
                                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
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
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 35 more
                                                    */
                                                /*
                                                    this = this;
                                                    r0 = r20
                                                    r1 = r22
                                                    r2 = r23
                                                    java.lang.String r3 = "$this$SettingsSection"
                                                    r4 = r21
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                                                    java.lang.String r3 = "C*334@13712L128,332@13614L325:SessionMemorySheet.kt#6dln9g"
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
                                                    r3 = r2 & 17
                                                    r5 = 16
                                                    if (r3 != r5) goto L24
                                                    boolean r3 = r22.getSkipping()
                                                    if (r3 != 0) goto L1f
                                                    goto L24
                                                L1f:
                                                    r22.skipToGroupEnd()
                                                    goto Lc0
                                                L24:
                                                    boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                                    if (r3 == 0) goto L33
                                                    r3 = -1
                                                    java.lang.String r5 = "com.openminis.app.ui.chat.ListBody.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionMemorySheet.kt:331)"
                                                    r6 = -537905996(0xffffffffdff034b4, float:-3.4617314E19)
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(r6, r2, r3, r5)
                                                L33:
                                                    java.util.List<com.openminis.app.ui.chat.MemoryToolRecord> r3 = r0.$toolRecords
                                                    java.lang.Iterable r3 = (java.lang.Iterable) r3
                                                    kotlin.jvm.functions.Function1<com.openminis.app.ui.chat.MemoryToolRecord, kotlin.Unit> r5 = r0.$onWriteClick
                                                    kotlin.jvm.functions.Function1<com.openminis.app.ui.chat.MemoryToolRecord, kotlin.Unit> r6 = r0.$onGetClick
                                                    java.util.List<com.openminis.app.ui.chat.MemoryToolRecord> r7 = r0.$toolRecords
                                                    r8 = 0
                                                    r9 = 0
                                                    java.util.Iterator r10 = r3.iterator()
                                                L43:
                                                    boolean r11 = r10.hasNext()
                                                    if (r11 == 0) goto Lb6
                                                    java.lang.Object r11 = r10.next()
                                                    int r12 = r9 + 1
                                                    if (r9 >= 0) goto L54
                                                    kotlin.collections.CollectionsKt.throwIndexOverflow()
                                                L54:
                                                    r13 = r11
                                                    com.openminis.app.ui.chat.MemoryToolRecord r13 = (com.openminis.app.ui.chat.MemoryToolRecord) r13
                                                    r14 = 0
                                                    r15 = -586420435(0xffffffffdd0bef2d, float:-6.3020797E17)
                                                    r1.startReplaceGroup(r15)
                                                    java.lang.String r15 = "CC(remember):SessionMemorySheet.kt#9igjgp"
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(r1, r15)
                                                    boolean r15 = r1.changed(r13)
                                                    boolean r16 = r1.changed(r5)
                                                    r15 = r15 | r16
                                                    boolean r16 = r1.changed(r6)
                                                    r15 = r15 | r16
                                                    r16 = r22
                                                    r17 = 0
                                                    java.lang.Object r0 = r16.rememberedValue()
                                                    r18 = 0
                                                    if (r15 != 0) goto L8b
                                                    androidx.compose.runtime.Composer$Companion r19 = androidx.compose.runtime.Composer.INSTANCE
                                                    java.lang.Object r2 = r19.getEmpty()
                                                    if (r0 != r2) goto L88
                                                    goto L8b
                                                L88:
                                                    r2 = r16
                                                    goto L9a
                                                L8b:
                                                    r2 = 0
                                                    r19 = r0
                                                    com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2$1$$ExternalSyntheticLambda0 r0 = new com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2$1$$ExternalSyntheticLambda0
                                                    r0.<init>(r13, r5, r6)
                                                    r2 = r16
                                                    r2.updateRememberedValue(r0)
                                                L9a:
                                                    kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                                    r22.endReplaceGroup()
                                                    int r2 = r7.size()
                                                    r15 = 1
                                                    int r2 = r2 - r15
                                                    r15 = 0
                                                    if (r9 >= r2) goto Lab
                                                    r2 = 1
                                                    goto Lac
                                                Lab:
                                                    r2 = r15
                                                Lac:
                                                    com.openminis.app.ui.chat.SessionMemorySheetKt.access$MemoryToolRow(r13, r0, r2, r1, r15)
                                                    r0 = r20
                                                    r2 = r23
                                                    r9 = r12
                                                    goto L43
                                                Lb6:
                                                    boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                                    if (r0 == 0) goto Lc0
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd()
                                                Lc0:
                                                    return
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.SessionMemorySheetKt$ListBody$1$1$2.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(MemoryToolRecord $record, Function1 $onWriteClick, Function1 $onGetClick) {
                                                if ($record.isWrite()) {
                                                    $onWriteClick.invoke($record);
                                                } else {
                                                    $onGetClick.invoke($record);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }), 3, null);
                                }
                                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$SessionMemorySheetKt.INSTANCE.m10625getLambda5$app_githubDebug(), 3, null);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            /* JADX WARN: Code duplicated, block: B:101:0x0655  */
                            /* JADX WARN: Code duplicated, block: B:104:0x0734  */
                            /* JADX WARN: Code duplicated, block: B:107:0x07af  */
                            /* JADX WARN: Code duplicated, block: B:53:0x0245  */
                            /* JADX WARN: Code duplicated, block: B:56:0x0251  */
                            /* JADX WARN: Code duplicated, block: B:57:0x0257  */
                            /* JADX WARN: Code duplicated, block: B:60:0x028a  */
                            /* JADX WARN: Code duplicated, block: B:63:0x029d  */
                            /* JADX WARN: Code duplicated, block: B:64:0x02a0  */
                            /* JADX WARN: Code duplicated, block: B:68:0x036e  */
                            /* JADX WARN: Code duplicated, block: B:71:0x037a  */
                            /* JADX WARN: Code duplicated, block: B:72:0x0380  */
                            /* JADX WARN: Code duplicated, block: B:75:0x03b3  */
                            /* JADX WARN: Code duplicated, block: B:79:0x03c9 A[ADDED_TO_REGION] */
                            /* JADX WARN: Code duplicated, block: B:83:0x0530  */
                            /* JADX WARN: Code duplicated, block: B:86:0x053c  */
                            /* JADX WARN: Code duplicated, block: B:87:0x0542  */
                            /* JADX WARN: Code duplicated, block: B:90:0x0573  */
                            /* JADX WARN: Code duplicated, block: B:94:0x0589 A[ADDED_TO_REGION] */
                            /* JADX WARN: Code duplicated, block: B:98:0x0650  */
                            /* JADX WARN: Code duplicated, block: B:99:0x0652  */
                            public static final void MemoryToolRow(final MemoryToolRecord record, final Function0<Unit> function0, final boolean showDivider, Composer $composer, final int $changed) {
                                Function0<ComposeUiNode> function1;
                                CompositionLocalMap localMap$iv$iv;
                                MeasurePolicy measurePolicy$iv;
                                int compositeKeyHash$iv$iv;
                                Function0<ComposeUiNode> constructor;
                                Function0<ComposeUiNode> function2;
                                Composer $this$Layout_u24lambda_u240$iv$iv;
                                Composer $composer2;
                                MeasurePolicy measurePolicy$iv2;
                                int compositeKeyHash$iv$iv2;
                                Function0<ComposeUiNode> constructor2;
                                Function0<ComposeUiNode> function3;
                                Composer $this$Layout_u24lambda_u240$iv$iv2;
                                int compositeKeyHash$iv$iv3;
                                Function0<ComposeUiNode> constructor3;
                                Function0<ComposeUiNode> function4;
                                Composer $this$Layout_u24lambda_u240$iv$iv3;
                                boolean z;
                                Composer $composer3 = $composer.startRestartGroup(776910171);
                                ComposerKt.sourceInformation($composer3, "C(MemoryToolRow)P(1)362@14569L11,364@14594L2157:SessionMemorySheet.kt#6dln9g");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer3.changed(record) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
                                }
                                if (($changed & 384) == 0) {
                                    $dirty |= $composer3.changed(showDivider) ? 256 : 128;
                                }
                                int $dirty2 = $dirty;
                                if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(776910171, $dirty2, -1, "com.openminis.app.ui.chat.MemoryToolRow (SessionMemorySheet.kt:360)");
                                    }
                                    String opLabel = record.isWrite() ? "memory_write" : "memory_get";
                                    long opColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                                    Modifier modifier$iv$iv = ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function1 = constructor4;
                                        $composer3.createNode(function1);
                                    } else {
                                        function1 = constructor4;
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                                        localMap$iv$iv = localMap$iv$iv2;
                                    } else {
                                        localMap$iv$iv = localMap$iv$iv2;
                                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        int i2 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -26455695, "C365@14661L1756:SessionMemorySheet.kt#6dln9g");
                                        Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
                                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                        measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                        int $changed$iv$iv2 = (390 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                        $composer2 = $composer3;
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                            measurePolicy$iv2 = measurePolicy$iv;
                                        } else {
                                            measurePolicy$iv2 = measurePolicy$iv;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                            int i4 = ((390 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -17618640, "C371@14865L1542:SessionMemorySheet.kt#6dln9g");
                                            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                            int $i$f$Column = ((6 >> 3) & 14) | ((6 >> 3) & 112);
                                            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, $i$f$Column);
                                            int $changed$iv$iv3 = (6 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function3 = constructor2;
                                                $composer3.createNode(function3);
                                            } else {
                                                function3 = constructor2;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                            int i6 = ((6 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 11388380, "C374@15008L10,375@15072L11,372@14926L274,379@15217L40,380@15274L621:SessionMemorySheet.kt#6dln9g");
                                            TextKt.m3225Text4IGK_g(record.getTitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55290);
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                            Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, Color.m5201copywmQWz5c(opColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(opColor) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(opColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(opColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(opColor) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(4))), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(2));
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                            int $changed$iv$iv4 = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function4 = constructor3;
                                                $composer3.createNode(function4);
                                            } else {
                                                function4 = constructor3;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                            int i8 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1145659574, "C388@15619L258:SessionMemorySheet.kt#6dln9g");
                                            TextKt.m3225Text4IGK_g(opLabel, (Modifier) null, opColor, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.startReplaceGroup(397933);
                                            ComposerKt.sourceInformation($composer3, "397@15967L40,400@16120L10,401@16228L11,398@16028L347");
                                            if (record.getPreview().length() > 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                                String preview = record.getPreview();
                                                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                                                TextKt.m3225Text4IGK_g(preview, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null), $composer3, 0, 3120, 55290);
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
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.startReplaceGroup(-416440660);
                                            ComposerKt.sourceInformation($composer3, "415@16674L11,410@16458L277");
                                            if (showDivider) {
                                                Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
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
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                        int i10 = ((390 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -17618640, "C371@14865L1542:SessionMemorySheet.kt#6dln9g");
                                        Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                                        int $i$f$Column2 = ((6 >> 3) & 14) | ((6 >> 3) & 112);
                                        MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, $i$f$Column2);
                                        int $changed$iv$iv5 = (6 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function3 = constructor2;
                                            $composer3.createNode(function3);
                                        } else {
                                            function3 = constructor2;
                                            $composer3.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                        int i12 = ((6 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 11388380, "C374@15008L10,375@15072L11,372@14926L274,379@15217L40,380@15274L621:SessionMemorySheet.kt#6dln9g");
                                        TextKt.m3225Text4IGK_g(record.getTitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55290);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                        Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, Color.m5201copywmQWz5c(opColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(opColor) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(opColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(opColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(opColor) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(4))), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(2));
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                        int $changed$iv$iv6 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function4 = constructor3;
                                            $composer3.createNode(function4);
                                        } else {
                                            function4 = constructor3;
                                            $composer3.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                        int i14 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1145659574, "C388@15619L258:SessionMemorySheet.kt#6dln9g");
                                        TextKt.m3225Text4IGK_g(opLabel, (Modifier) null, opColor, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.startReplaceGroup(397933);
                                        ComposerKt.sourceInformation($composer3, "397@15967L40,400@16120L10,401@16228L11,398@16028L347");
                                        if (record.getPreview().length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                            String preview2 = record.getPreview();
                                            TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                                            TextKt.m3225Text4IGK_g(preview2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall2.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall2.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall2.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall2.paragraphStyle.getTextMotion() : null), $composer3, 0, 3120, 55290);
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
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.startReplaceGroup(-416440660);
                                        ComposerKt.sourceInformation($composer3, "415@16674L11,410@16458L277");
                                        if (showDivider) {
                                            Modifier modifierM873height3ABfNKs2 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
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
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i15 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                                    int i16 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -26455695, "C365@14661L1756:SessionMemorySheet.kt#6dln9g");
                                    Modifier modifier$iv6 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                    measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv7 = (390 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
                                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                    $composer2 = $composer3;
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                        measurePolicy$iv2 = measurePolicy$iv;
                                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i17 = ($changed$iv$iv$iv7 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                        int i18 = ((390 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -17618640, "C371@14865L1542:SessionMemorySheet.kt#6dln9g");
                                        Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                                        int $i$f$Column3 = ((6 >> 3) & 14) | ((6 >> 3) & 112);
                                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, $i$f$Column3);
                                        int $changed$iv$iv8 = (6 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function3 = constructor2;
                                            $composer3.createNode(function3);
                                        } else {
                                            function3 = constructor2;
                                            $composer3.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i19 = ($changed$iv$iv$iv8 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                                        int i110 = ((6 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 11388380, "C374@15008L10,375@15072L11,372@14926L274,379@15217L40,380@15274L621:SessionMemorySheet.kt#6dln9g");
                                        TextKt.m3225Text4IGK_g(record.getTitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55290);
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                        Modifier modifier$iv8 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, Color.m5201copywmQWz5c(opColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(opColor) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(opColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(opColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(opColor) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(4))), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(2));
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                                        int $changed$iv$iv9 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function4 = constructor3;
                                            $composer3.createNode(function4);
                                        } else {
                                            function4 = constructor3;
                                            $composer3.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i111 = ($changed$iv$iv$iv9 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                        int i112 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1145659574, "C388@15619L258:SessionMemorySheet.kt#6dln9g");
                                        TextKt.m3225Text4IGK_g(opLabel, (Modifier) null, opColor, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.startReplaceGroup(397933);
                                        ComposerKt.sourceInformation($composer3, "397@15967L40,400@16120L10,401@16228L11,398@16028L347");
                                        if (record.getPreview().length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                            String preview3 = record.getPreview();
                                            TextStyle bodySmall3 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                                            TextKt.m3225Text4IGK_g(preview3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall3.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall3.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall3.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall3.paragraphStyle.getTextMotion() : null), $composer3, 0, 3120, 55290);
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
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.startReplaceGroup(-416440660);
                                        ComposerKt.sourceInformation($composer3, "415@16674L11,410@16458L277");
                                        if (showDivider) {
                                            Modifier modifierM873height3ABfNKs3 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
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
                                    } else {
                                        measurePolicy$iv2 = measurePolicy$iv;
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i113 = ($changed$iv$iv$iv7 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                                    int i114 = ((390 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -17618640, "C371@14865L1542:SessionMemorySheet.kt#6dln9g");
                                    Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                                    int $i$f$Column4 = ((6 >> 3) & 14) | ((6 >> 3) & 112);
                                    MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, $i$f$Column4);
                                    int $changed$iv$iv10 = (6 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function3 = constructor2;
                                        $composer3.createNode(function3);
                                    } else {
                                        function3 = constructor2;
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
                                    int i115 = ($changed$iv$iv$iv10 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                                    int i116 = ((6 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 11388380, "C374@15008L10,375@15072L11,372@14926L274,379@15217L40,380@15274L621:SessionMemorySheet.kt#6dln9g");
                                    TextKt.m3225Text4IGK_g(record.getTitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55290);
                                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                    Modifier modifier$iv10 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, Color.m5201copywmQWz5c(opColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(opColor) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(opColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(opColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(opColor) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(4))), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(2));
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                                    int $changed$iv$iv11 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function4 = constructor3;
                                        $composer3.createNode(function4);
                                    } else {
                                        function4 = constructor3;
                                        $composer3.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                    int i118 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1145659574, "C388@15619L258:SessionMemorySheet.kt#6dln9g");
                                    TextKt.m3225Text4IGK_g(opLabel, (Modifier) null, opColor, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.startReplaceGroup(397933);
                                    ComposerKt.sourceInformation($composer3, "397@15967L40,400@16120L10,401@16228L11,398@16028L347");
                                    if (record.getPreview().length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                                        String preview4 = record.getPreview();
                                        TextStyle bodySmall4 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                                        TextKt.m3225Text4IGK_g(preview4, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall4.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall4.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall4.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall4.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall4.paragraphStyle.getTextMotion() : null), $composer3, 0, 3120, 55290);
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
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.startReplaceGroup(-416440660);
                                    ComposerKt.sourceInformation($composer3, "415@16674L11,410@16458L277");
                                    if (showDivider) {
                                        Modifier modifierM873height3ABfNKs4 = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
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
                                } else {
                                    $composer3.skipToGroupEnd();
                                    $composer2 = $composer3;
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMemorySheetKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return SessionMemorySheetKt.MemoryToolRow$lambda$38(record, function0, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            private static final List<AutoItem> buildAutoInjectedItems(Context context, MemoryRepository memoryRepository) {
                                context = context;
                                memoryRepository = memoryRepository;
                                List items = new ArrayList();
                                String soulContent = memoryRepository.readFile("SOUL.md");
                                if (!StringsKt.isBlank(soulContent)) {
                                    items.add(new AutoItem("SOUL.md", StringsKt.lines(soulContent).size() + " lines (full)", "SOUL.md", soulContent));
                                } else {
                                    String string = context.getString(R.string.memory_file_empty);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    items.add(new AutoItem("SOUL.md", string, "SOUL.md", ""));
                                }
                                String globalContent = memoryRepository.loadGlobalMd();
                                if (!StringsKt.isBlank(globalContent)) {
                                    items.add(new AutoItem("GLOBAL.md", StringsKt.lines(globalContent).size() + " lines (full)", "GLOBAL.md", globalContent));
                                } else {
                                    String string2 = context.getString(R.string.memory_file_empty);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    items.add(new AutoItem("GLOBAL.md", string2, "GLOBAL.md", ""));
                                }
                                SimpleDateFormat dateFmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                                String today = dateFmt.format(new Date());
                                String yesterday = dateFmt.format(new Date(new Date().getTime() - 86400000));
                                for (String dateStr : CollectionsKt.listOf((Object[]) new String[]{today, yesterday})) {
                                    String fileName = dateStr + ".md";
                                    String label = context.getString(Intrinsics.areEqual(dateStr, today) ? R.string.time_today : R.string.time_yesterday);
                                    Intrinsics.checkNotNull(label);
                                    String content = memoryRepository.readFile(fileName);
                                    if (!StringsKt.isBlank(content)) {
                                        int lineCount = StringsKt.lines(content).size();
                                        int injected = Math.min(lineCount, 200);
                                        String detail = (lineCount > 200 ? new StringBuilder().append(injected).append("/").append(lineCount).append(" lines injected") : new StringBuilder().append(lineCount).append(" lines (full)")).toString();
                                        items.add(new AutoItem(label + " — " + fileName, detail, fileName, content));
                                        globalContent = globalContent;
                                    }
                                }
                                return items;
                            }
                        }
