package com.openminis.app.ui.sessions;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.R;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: GroupPickerSheet.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000\u001a\u0093\u0001\u0010\b\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0019\u001a=\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\b\b\u0002\u0010 \u001a\u00020!H\u0003¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"groupPickerOrder", "", "Lcom/openminis/app/data/db/FolderEntity;", "folders", "lastActivity", "", "", "", "GroupPickerSheet", "", "memberCounts", "", "sessionCount", "anyFiled", "", "onChoose", "Lkotlin/Function1;", "Lcom/openminis/app/ui/sessions/GroupChoice;", "onDismiss", "Lkotlin/Function0;", "suggesting", "suggestFailed", "suggestion", "Lcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion;", "onSuggest", "(Ljava/util/List;Ljava/util/Map;IZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZZLcom/openminis/app/ui/sessions/SessionListViewModel$GroupSuggestion;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "GroupRow", ChatSearchUnits.TITLE, "subtitle", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "newName", "newDesc"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GroupPickerSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupPickerSheet$lambda$10(List list, Map map, int i, boolean z, Function1 function1, Function0 function0, boolean z2, boolean z3, SessionListViewModel.GroupSuggestion groupSuggestion, Function0 function2, int i2, int i3, Composer composer, int i4) {
        GroupPickerSheet(list, map, i, z, function1, function0, z2, z3, groupSuggestion, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupRow$lambda$13(String str, String str2, ImageVector imageVector, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GroupRow(str, str2, imageVector, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<FolderEntity> groupPickerOrder(List<FolderEntity> folders, final Map<String, Long> lastActivity) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        Intrinsics.checkNotNullParameter(lastActivity, "lastActivity");
        List<FolderEntity> $this$sortedByDescending$iv = folders;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$groupPickerOrder$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FolderEntity f = (FolderEntity) t2;
                long updatedAt = f.getUpdatedAt();
                long createdAt = f.getCreatedAt();
                Long l = (Long) lastActivity.get(f.getId());
                Long lValueOf = Long.valueOf(Math.max(updatedAt, Math.max(createdAt, l != null ? l.longValue() : Long.MIN_VALUE)));
                FolderEntity f2 = (FolderEntity) t;
                long updatedAt2 = f2.getUpdatedAt();
                long createdAt2 = f2.getCreatedAt();
                Long l2 = (Long) lastActivity.get(f2.getId());
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(Math.max(updatedAt2, Math.max(createdAt2, l2 != null ? l2.longValue() : Long.MIN_VALUE))));
            }
        });
    }

    public static final void GroupPickerSheet(final List<FolderEntity> folders, final Map<String, Integer> memberCounts, final int sessionCount, final boolean anyFiled, final Function1<? super GroupChoice, Unit> onChoose, final Function0<Unit> onDismiss, boolean suggesting, boolean suggestFailed, SessionListViewModel.GroupSuggestion suggestion, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean suggesting2;
        boolean suggestFailed2;
        Function0<Unit> function1;
        GroupPickerSheetKt$GroupPickerSheet$1$1 value$iv;
        SessionListViewModel.GroupSuggestion.Create createSuggestion;
        Object obj;
        Object value$iv2;
        String title;
        SessionListViewModel.GroupSuggestion suggestion2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(folders, "folders");
        Intrinsics.checkNotNullParameter(memberCounts, "memberCounts");
        Intrinsics.checkNotNullParameter(onChoose, "onChoose");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(1229232366);
        ComposerKt.sourceInformation($composer3, "C(GroupPickerSheet)P(1,2,6!3,8,7,9)105@4706L59,106@4785L31,107@4836L31,113@5248L198,113@5215L231,124@5739L169,136@6352L9941,136@6280L10013:GroupPickerSheet.kt#k9x8lb");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(folders) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(memberCounts) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(sessionCount) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(anyFiled) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(onChoose) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 131072 : 65536;
        }
        int i2 = i & 64;
        if (i2 != 0) {
            $dirty |= 1572864;
        } else if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changed(suggesting) ? 1048576 : 524288;
        }
        int i3 = i & 128;
        if (i3 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(suggestFailed) ? 8388608 : 4194304;
        }
        int i4 = i & 256;
        int i5 = 100663296;
        if (i4 != 0) {
            $dirty |= i5;
        } else if (($changed & 100663296) == 0) {
            i5 = ($changed & 134217728) == 0 ? $composer3.changed(suggestion) : $composer3.changedInstance(suggestion) ? 67108864 : 33554432;
            $dirty |= i5;
        }
        int i6 = i & 512;
        if (i6 != 0) {
            $dirty |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 536870912 : 268435456;
        }
        if (($dirty & 306783379) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            suggesting2 = suggesting;
            suggestFailed2 = suggestFailed;
            suggestion2 = suggestion;
            function1 = function0;
            $composer2 = $composer3;
        } else {
            suggesting2 = i2 != 0 ? false : suggesting;
            suggestFailed2 = i3 != 0 ? false : suggestFailed;
            SessionListViewModel.GroupSuggestion suggestion3 = i4 != 0 ? null : suggestion;
            function1 = i6 != 0 ? null : function0;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1229232366, $dirty, -1, "com.openminis.app.ui.sessions.GroupPickerSheet (GroupPickerSheet.kt:104)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2);
            $composer3.startReplaceGroup(-1004992226);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupPickerSheet.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            MutableState newName$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1004990594);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupPickerSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            MutableState newDesc$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            SessionListViewModel.GroupSuggestion.Create createSuggestion2 = suggestion3 instanceof SessionListViewModel.GroupSuggestion.Create ? (SessionListViewModel.GroupSuggestion.Create) suggestion3 : null;
            $composer3.startReplaceGroup(-1004977243);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupPickerSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(createSuggestion2);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv = new GroupPickerSheetKt$GroupPickerSheet$1$1(createSuggestion2, newName$delegate, newDesc$delegate, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(createSuggestion2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 0);
            String trimmedName = StringsKt.trim((CharSequence) GroupPickerSheet$lambda$2(newName$delegate)).toString();
            $composer3.startReplaceGroup(-1004961560);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupPickerSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(trimmedName) | $composer3.changed(folders);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                boolean invalid$iv3 = false;
                if (trimmedName.length() == 0) {
                    createSuggestion = createSuggestion2;
                    value$iv2 = null;
                } else {
                    List<FolderEntity> $this$firstOrNull$iv = folders;
                    Iterator it = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            createSuggestion = createSuggestion2;
                            obj = null;
                            break;
                        }
                        Object element$iv = it.next();
                        FolderEntity it2 = (FolderEntity) element$iv;
                        boolean z = invalid$iv3;
                        createSuggestion = createSuggestion2;
                        if (StringsKt.equals(StringsKt.trim((CharSequence) it2.getName()).toString(), trimmedName, true)) {
                            obj = element$iv;
                            break;
                        } else {
                            invalid$iv3 = z;
                            createSuggestion2 = createSuggestion;
                        }
                    }
                    value$iv2 = (FolderEntity) obj;
                }
                $composer3.updateRememberedValue(value$iv2);
                it$iv4 = value$iv2;
            } else {
                createSuggestion = createSuggestion2;
            }
            FolderEntity duplicate = (FolderEntity) it$iv4;
            $composer3.endReplaceGroup();
            if (sessionCount > 1 && anyFiled) {
                $composer3.startReplaceGroup(-1004954175);
                ComposerKt.sourceInformation($composer3, "130@5973L66");
                String strStringResource = StringResources_androidKt.stringResource(R.string.group_picker_title_change_n, new Object[]{Integer.valueOf(sessionCount)}, $composer3, 0);
                $composer3.endReplaceGroup();
                title = strStringResource;
            } else if (sessionCount > 1) {
                $composer3.startReplaceGroup(-1004951137);
                ComposerKt.sourceInformation($composer3, "131@6068L64");
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.group_picker_title_move_n, new Object[]{Integer.valueOf(sessionCount)}, $composer3, 0);
                $composer3.endReplaceGroup();
                title = strStringResource2;
            } else if (anyFiled) {
                $composer3.startReplaceGroup(-1004948431);
                ComposerKt.sourceInformation($composer3, "132@6153L50");
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.group_picker_title_change, $composer3, 0);
                $composer3.endReplaceGroup();
                title = strStringResource3;
            } else {
                $composer3.startReplaceGroup(-1004946289);
                ComposerKt.sourceInformation($composer3, "133@6220L48");
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.group_picker_title_move, $composer3, 0);
                $composer3.endReplaceGroup();
                title = strStringResource4;
            }
            suggestion2 = suggestion3;
            $composer2 = $composer3;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(2114900619, true, new AnonymousClass2(title, duplicate, onChoose, suggestion3, folders, anyFiled, memberCounts, newName$delegate, newDesc$delegate, function1, suggesting2, trimmedName, suggestFailed2), $composer2, 54), $composer2, ($dirty >> 15) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = suggesting2;
            final boolean z3 = suggestFailed2;
            final SessionListViewModel.GroupSuggestion groupSuggestion = suggestion2;
            final Function0<Unit> function2 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return GroupPickerSheetKt.GroupPickerSheet$lambda$10(folders, memberCounts, sessionCount, anyFiled, onChoose, onDismiss, z2, z3, groupSuggestion, function2, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String GroupPickerSheet$lambda$2(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupPickerSheet$lambda$3(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String GroupPickerSheet$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupPickerSheet$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: GroupPickerSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $anyFiled;
        final /* synthetic */ FolderEntity $duplicate;
        final /* synthetic */ List<FolderEntity> $folders;
        final /* synthetic */ Map<String, Integer> $memberCounts;
        final /* synthetic */ MutableState<String> $newDesc$delegate;
        final /* synthetic */ MutableState<String> $newName$delegate;
        final /* synthetic */ Function1<GroupChoice, Unit> $onChoose;
        final /* synthetic */ Function0<Unit> $onSuggest;
        final /* synthetic */ boolean $suggestFailed;
        final /* synthetic */ boolean $suggesting;
        final /* synthetic */ SessionListViewModel.GroupSuggestion $suggestion;
        final /* synthetic */ String $title;
        final /* synthetic */ String $trimmedName;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, FolderEntity folderEntity, Function1<? super GroupChoice, Unit> function1, SessionListViewModel.GroupSuggestion groupSuggestion, List<FolderEntity> list, boolean z, Map<String, Integer> map, MutableState<String> mutableState, MutableState<String> mutableState2, Function0<Unit> function0, boolean z2, String str2, boolean z3) {
            this.$title = str;
            this.$duplicate = folderEntity;
            this.$onChoose = function1;
            this.$suggestion = groupSuggestion;
            this.$folders = list;
            this.$anyFiled = z;
            this.$memberCounts = map;
            this.$newName$delegate = mutableState;
            this.$newDesc$delegate = mutableState2;
            this.$onSuggest = function0;
            this.$suggesting = z2;
            this.$trimmedName = str2;
            this.$suggestFailed = z3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v20 boolean
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final void invoke(androidx.compose.foundation.layout.ColumnScope r141, androidx.compose.runtime.Composer r142, int r143) {
            /*
                Method dump skipped, instruction units count: 3858
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.sessions.GroupPickerSheetKt.AnonymousClass2.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$1$lambda$0(MutableState $newName$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            GroupPickerSheetKt.GroupPickerSheet$lambda$3($newName$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$3$lambda$2(MutableState $newDesc$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            GroupPickerSheetKt.GroupPickerSheet$lambda$6($newDesc$delegate, StringsKt.take(it, 100));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$5$lambda$4(Function1 $onChoose, FolderEntity $duplicate) {
            $onChoose.invoke(new GroupChoice.Existing($duplicate.getId()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$11$lambda$9$lambda$8(Function1 $onChoose, SessionListViewModel.GroupSuggestion.Merge $merge) {
            $onChoose.invoke(new GroupChoice.Existing($merge.getFolderId()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$18$lambda$13$lambda$12(Function0 $onSuggest) {
            $onSuggest.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$18$lambda$17$lambda$16(Function1 $onChoose, String $trimmedName, MutableState $newDesc$delegate) {
            String string = StringsKt.trim((CharSequence) GroupPickerSheetKt.GroupPickerSheet$lambda$5($newDesc$delegate)).toString();
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            $onChoose.invoke(new GroupChoice.Create($trimmedName, string));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$24$lambda$23(boolean $anyFiled, final List $folders, final Function1 $onChoose, final Map $memberCounts, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            if ($anyFiled) {
                LazyListScope.item$default(LazyColumn, "no_group", null, ComposableLambdaKt.composableLambdaInstance(1830533907, true, new GroupPickerSheetKt$GroupPickerSheet$2$1$7$1$1($onChoose)), 2, null);
            }
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$2$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GroupPickerSheetKt.AnonymousClass2.invoke$lambda$25$lambda$24$lambda$23$lambda$19((FolderEntity) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$2$invoke$lambda$25$lambda$24$lambda$23$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((FolderEntity) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(FolderEntity folderEntity) {
                    return null;
                }
            };
            LazyColumn.items($folders.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$2$invoke$lambda$25$lambda$24$lambda$23$$inlined$items$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke($folders.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$2$invoke$lambda$25$lambda$24$lambda$23$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke($folders.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$2$invoke$lambda$25$lambda$24$lambda$23$$inlined$items$default$4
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
                    if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int $changed2 = $dirty & 14;
                    final FolderEntity folder = (FolderEntity) $folders.get(it);
                    $composer.startReplaceGroup(328915289);
                    ComposerKt.sourceInformation($composer, "C*325@16151L45,317@15600L623:GroupPickerSheet.kt#k9x8lb");
                    Integer num = (Integer) $memberCounts.get(folder.getId());
                    int count = num != null ? num.intValue() : 0;
                    String name = folder.getName();
                    String it2 = folder.getDescription();
                    if (it2 == null || !Boolean.valueOf(!StringsKt.isBlank(it2)).booleanValue()) {
                        it2 = null;
                    }
                    $composer.startReplaceGroup(-543569934);
                    ComposerKt.sourceInformation($composer, "");
                    if (it2 == null) {
                        if (count > 0) {
                            $composer.startReplaceGroup(-543567001);
                            ComposerKt.sourceInformation($composer, "322@15935L45");
                            it2 = StringResources_androidKt.stringResource(R.string.group_n_chats, new Object[]{Integer.valueOf(count)}, $composer, 0);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(-543564354);
                            ComposerKt.sourceInformation($composer, "323@16018L36");
                            it2 = StringResources_androidKt.stringResource(R.string.group_empty, $composer, 0);
                            $composer.endReplaceGroup();
                        }
                    }
                    $composer.endReplaceGroup();
                    ImageVector folder2 = FolderKt.getFolder(Icons.INSTANCE.getDefault());
                    $composer.startReplaceGroup(-543560089);
                    ComposerKt.sourceInformation($composer, "CC(remember):GroupPickerSheet.kt#9igjgp");
                    boolean invalid$iv = $composer.changed($onChoose) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(folder)) || ($changed2 & 48) == 32);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final Function1 function1 = $onChoose;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$GroupPickerSheet$2$1$7$1$3$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function1.invoke(new GroupChoice.Existing(folder.getId()));
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    GroupPickerSheetKt.GroupRow(name, it2, folder2, (Function0) it$iv, null, $composer, 0, 16);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$25$lambda$24$lambda$23$lambda$19(FolderEntity it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupRow(final String title, final String subtitle, final ImageVector icon, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-901800579);
        ComposerKt.sourceInformation($composer2, "C(GroupRow)P(4,3!1,2)342@16499L764:GroupPickerSheet.kt#k9x8lb");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(icon) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            modifier2 = modifier;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-901800579, $dirty, -1, "com.openminis.app.ui.sessions.GroupRow (GroupPickerSheet.kt:341)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier3 = modifier4;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 713047921, "C352@16830L11,349@16734L180,355@16923L28,356@16960L297:GroupPickerSheet.kt#k9x8lb");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), $composer2, (($dirty >> 6) & 14) | 432, 0);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer2, 6);
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv2 = (6 << 3) & 112;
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
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 425671596, "C357@17040L10,357@17006L55,360@17144L10,361@17204L11,358@17074L173:GroupPickerSheet.kt#k9x8lb");
            TextKt.m3225Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty & 14, 0, 65534);
            TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sessions.GroupPickerSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GroupPickerSheetKt.GroupRow$lambda$13(title, subtitle, icon, function0, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
