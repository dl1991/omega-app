package com.openminis.app.ui.components;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ModelEntryRanking;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.speech.SystemTtsVoiceCatalog;
import com.openminis.app.speech.VoiceOutputState;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: UnifiedModelPickerSheet.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\u001a \u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u0015\u001a,\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00052\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0003¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010!X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u0005X\u008a\u0084\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050.X\u008a\u008e\u0002"}, d2 = {"UnifiedModelPickerSheet", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", ChatSearchUnits.TITLE, "", "modalityFilter", "Lcom/openminis/app/ui/components/PickerModalityFilter;", "boundGroup", "Lcom/openminis/app/data/model/ModelGroup;", "boundGroupName", "selectedId", "onSelect", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "onEditGroups", "onEditProvider", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "instanceId", "(Lcom/openminis/app/data/repository/ProviderRepository;Ljava/lang/String;Lcom/openminis/app/ui/components/PickerModalityFilter;Lcom/openminis/app/data/model/ModelGroup;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PickerSectionHeader", "label", "trailing", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SelectionMark", UiStates.SELECTED, "", "(ZLandroidx/compose/runtime/Composer;I)V", "systemEntrySubtitle", "entry", "Lcom/openminis/app/data/model/ModelEntry;", "(Lcom/openminis/app/data/model/ModelEntry;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "quickTestEntry", "searchText", "groupExpanded", "systemVoices", "", "Lcom/openminis/app/speech/SystemTtsVoiceCatalog$SystemVoice;", "pickedSystemVoice", "collapsedInstanceIds", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UnifiedModelPickerSheetKt {

    /* JADX INFO: compiled from: UnifiedModelPickerSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickerModalityFilter.values().length];
            try {
                iArr[PickerModalityFilter.AUDIO_INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PickerModalityFilter.AUDIO_OUTPUT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickerSectionHeader$lambda$24(String str, Function2 function2, int i, int i2, Composer composer, int i3) {
        PickerSectionHeader(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectionMark$lambda$25(boolean z, int i, Composer composer, int i2) {
        SelectionMark(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UnifiedModelPickerSheet$lambda$22(ProviderRepository providerRepository, String str, PickerModalityFilter pickerModalityFilter, ModelGroup modelGroup, String str2, String str3, Function1 function1, Function0 function0, Function0 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        UnifiedModelPickerSheet(providerRepository, str, pickerModalityFilter, modelGroup, str2, str3, function1, function0, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void UnifiedModelPickerSheet(final ProviderRepository providerRepository, final String title, final PickerModalityFilter modalityFilter, final ModelGroup boundGroup, final String boundGroupName, final String selectedId, final Function1<? super String, Unit> onSelect, final Function0<Unit> onDismiss, Function0<Unit> function0, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function2;
        Function1<? super String, Unit> function3;
        int $dirty;
        Composer $composer2;
        Function0<Unit> function4;
        Object objActiveVoiceGroupMemberId;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(modalityFilter, "modalityFilter");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(1567278319);
        ComposerKt.sourceInformation($composer3, "C(UnifiedModelPickerSheet)P(7,9,2!2,8,6)118@5807L16,119@5850L46,120@5919L31,121@5976L34,124@6226L7,125@6258L112,129@6467L16,130@6544L254,130@6513L285,138@6977L44,148@7335L34,154@7724L355,164@8115L11,169@8304L59,190@9148L40030,167@8227L40951,*840@49343L25,837@49223L156:UnifiedModelPickerSheet.kt#dpus3e");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(providerRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(title) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(modalityFilter) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(boundGroup) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer3.changed(boundGroupName) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty2 |= $composer3.changed(selectedId) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changedInstance(onSelect) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changedInstance(onDismiss) ? 8388608 : 4194304;
        }
        int i2 = i & 256;
        if (i2 != 0) {
            $dirty2 |= 100663296;
            function2 = function0;
        } else if (($changed & 100663296) == 0) {
            function2 = function0;
            $dirty2 |= $composer3.changedInstance(function2) ? 67108864 : 33554432;
        } else {
            function2 = function0;
        }
        int i3 = i & 512;
        if (i3 != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 536870912 : 268435456;
        }
        if (($dirty2 & 306783379) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function3 = function1;
            function4 = function2;
            $composer2 = $composer3;
            $dirty = $dirty2;
        } else {
            Function0<Unit> function5 = i2 != 0 ? null : function2;
            function3 = i3 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1567278319, $dirty2, -1, "com.openminis.app.ui.components.UnifiedModelPickerSheet (UnifiedModelPickerSheet.kt:117)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(816979668);
            ComposerKt.sourceInformation($composer3, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
            Object value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            }
            final MutableState quickTestEntry$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(816981861);
            ComposerKt.sourceInformation($composer3, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            MutableState searchText$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(816983688);
            ComposerKt.sourceInformation($composer3, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            MutableState groupExpanded$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context pickerContext = (Context) objConsume;
            $composer3.startReplaceGroup(816992790);
            ComposerKt.sourceInformation($composer3, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            MutableState systemVoices$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            State pickedSystemVoice$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.getSystemVoiceName(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(817002084);
            ComposerKt.sourceInformation($composer3, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 896) == 256) | $composer3.changedInstance(pickerContext);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$1$1(modalityFilter, pickerContext, systemVoices$delegate, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(modalityFilter, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer3, ($dirty2 >> 6) & 14);
            $composer3.startReplaceGroup(817015730);
            ComposerKt.sourceInformation($composer3, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            int $dirty3 = $dirty2;
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            MutableState collapsedInstanceIds$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            String query = ModelSearchKt.rememberDebouncedQuery(UnifiedModelPickerSheet$lambda$5(searchText$delegate), 0L, $composer3, 0, 2);
            ProviderConfig providerConfigUnifiedModelPickerSheet$lambda$0 = UnifiedModelPickerSheet$lambda$0(config$delegate);
            $composer3.startReplaceGroup(817039945);
            ComposerKt.sourceInformation($composer3, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
            $dirty = $dirty3;
            boolean invalid$iv2 = $composer3.changed(providerConfigUnifiedModelPickerSheet$lambda$0) | (($dirty & 896) == 256);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                switch (WhenMappings.$EnumSwitchMapping$0[modalityFilter.ordinal()]) {
                    case 1:
                        objActiveVoiceGroupMemberId = providerRepository.activeVoiceGroupMemberId(false);
                        break;
                    case 2:
                        objActiveVoiceGroupMemberId = providerRepository.activeVoiceGroupMemberId(true);
                        break;
                    default:
                        objActiveVoiceGroupMemberId = null;
                        break;
                }
                Object value$iv7 = objActiveVoiceGroupMemberId;
                $composer3.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            String activeGroupMemberId = (String) it$iv6;
            $composer3.endReplaceGroup();
            long cardColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh();
            RoundedCornerShape cardShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
            $composer2 = $composer3;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2), 0.0f, null, 0L, 0L, 0.0f, 0L, ComposableSingletons$UnifiedModelPickerSheetKt.INSTANCE.m11080getLambda1$app_githubDebug(), null, null, ComposableLambdaKt.rememberComposableLambda(-977598862, true, new AnonymousClass2(boundGroup, query, boundGroupName, cardColor, cardShape, function5, onSelect, onDismiss, selectedId, config$delegate, activeGroupMemberId, modalityFilter, pickedSystemVoice$delegate, function3, title, searchText$delegate, groupExpanded$delegate, systemVoices$delegate, collapsedInstanceIds$delegate, quickTestEntry$delegate), $composer2, 54), $composer2, (($dirty >> 21) & 14) | LZMA2Options.DICT_SIZE_MAX, 384, 3578);
            ModelEntry entry = UnifiedModelPickerSheet$lambda$2(quickTestEntry$delegate);
            if (entry != null) {
                $composer2.startReplaceGroup(1528345694);
                ComposerKt.sourceInformation($composer2, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
                Object value$iv8 = $composer2.rememberedValue();
                if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Function0() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$21$lambda$20$lambda$19(quickTestEntry$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                }
                $composer2.endReplaceGroup();
                QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) value$iv8, $composer2, (($dirty << 3) & 112) | 384);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function6 = function4;
            final Function1<? super String, Unit> function7 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$22(providerRepository, title, modalityFilter, boundGroup, boundGroupName, selectedId, onSelect, onDismiss, function6, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig UnifiedModelPickerSheet$lambda$0(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    private static final ModelEntry UnifiedModelPickerSheet$lambda$2(MutableState<ModelEntry> mutableState) {
        MutableState<ModelEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String UnifiedModelPickerSheet$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UnifiedModelPickerSheet$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UnifiedModelPickerSheet$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UnifiedModelPickerSheet$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SystemTtsVoiceCatalog.SystemVoice> UnifiedModelPickerSheet$lambda$11(MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> mutableState) {
        MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String UnifiedModelPickerSheet$lambda$13(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> UnifiedModelPickerSheet$lambda$16(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UnifiedModelPickerSheet$select(Function1<? super String, Unit> function1, Function0<Unit> function0, String id) {
        function1.invoke(id);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UnifiedModelPickerSheet$matches(String query, String text) {
        return (query.length() == 0) || ModelSearch.INSTANCE.score(text, query) > 0;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: UnifiedModelPickerSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $activeGroupMemberId;
        final /* synthetic */ ModelGroup $boundGroup;
        final /* synthetic */ String $boundGroupName;
        final /* synthetic */ long $cardColor;
        final /* synthetic */ RoundedCornerShape $cardShape;
        final /* synthetic */ MutableState<Set<String>> $collapsedInstanceIds$delegate;
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ MutableState<Boolean> $groupExpanded$delegate;
        final /* synthetic */ PickerModalityFilter $modalityFilter;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function0<Unit> $onEditGroups;
        final /* synthetic */ Function1<String, Unit> $onEditProvider;
        final /* synthetic */ Function1<String, Unit> $onSelect;
        final /* synthetic */ State<String> $pickedSystemVoice$delegate;
        final /* synthetic */ String $query;
        final /* synthetic */ MutableState<ModelEntry> $quickTestEntry$delegate;
        final /* synthetic */ MutableState<String> $searchText$delegate;
        final /* synthetic */ String $selectedId;
        final /* synthetic */ MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> $systemVoices$delegate;
        final /* synthetic */ String $title;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ModelGroup modelGroup, String str, String str2, long j, RoundedCornerShape roundedCornerShape, Function0<Unit> function0, Function1<? super String, Unit> function1, Function0<Unit> function2, String str3, State<ProviderConfig> state, String str4, PickerModalityFilter pickerModalityFilter, State<String> state2, Function1<? super String, Unit> function3, String str5, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> mutableState3, MutableState<Set<String>> mutableState4, MutableState<ModelEntry> mutableState5) {
            this.$boundGroup = modelGroup;
            this.$query = str;
            this.$boundGroupName = str2;
            this.$cardColor = j;
            this.$cardShape = roundedCornerShape;
            this.$onEditGroups = function0;
            this.$onSelect = function1;
            this.$onDismiss = function2;
            this.$selectedId = str3;
            this.$config$delegate = state;
            this.$activeGroupMemberId = str4;
            this.$modalityFilter = pickerModalityFilter;
            this.$pickedSystemVoice$delegate = state2;
            this.$onEditProvider = function3;
            this.$title = str5;
            this.$searchText$delegate = mutableState;
            this.$groupExpanded$delegate = mutableState2;
            this.$systemVoices$delegate = mutableState3;
            this.$collapsedInstanceIds$delegate = mutableState4;
            this.$quickTestEntry$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C194@9381L39791:UnifiedModelPickerSheet.kt#dpus3e");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-977598862, $changed, -1, "com.openminis.app.ui.components.UnifiedModelPickerSheet.<anonymous> (UnifiedModelPickerSheet.kt:194)");
                }
                Modifier modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.9f));
                final ModelGroup modelGroup = this.$boundGroup;
                final String str = this.$query;
                final String str2 = this.$boundGroupName;
                final long j = this.$cardColor;
                final RoundedCornerShape roundedCornerShape = this.$cardShape;
                final Function0<Unit> function3 = this.$onEditGroups;
                final Function1<String, Unit> function4 = this.$onSelect;
                final Function0<Unit> function5 = this.$onDismiss;
                final String str3 = this.$selectedId;
                final State<ProviderConfig> state = this.$config$delegate;
                final String str4 = this.$activeGroupMemberId;
                final PickerModalityFilter pickerModalityFilter = this.$modalityFilter;
                final State<String> state2 = this.$pickedSystemVoice$delegate;
                final Function1<String, Unit> function6 = this.$onEditProvider;
                String str5 = this.$title;
                final MutableState<String> mutableState = this.$searchText$delegate;
                final MutableState<Boolean> mutableState2 = this.$groupExpanded$delegate;
                final MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> mutableState3 = this.$systemVoices$delegate;
                final MutableState<Set<String>> mutableState4 = this.$collapsedInstanceIds$delegate;
                final MutableState<ModelEntry> mutableState5 = this.$quickTestEntry$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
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
                int i2 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u2413 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 541193980, "C202@9703L734,227@10912L39,236@11320L10,237@11390L11,239@11487L11,230@11048L19,241@11596L2242,228@10964L2889,288@14053L26,295@14298L34864,290@14093L35069:UnifiedModelPickerSheet.kt#dpus3e");
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2413_u24lambda_u241 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 252615872, "C208@9943L27,211@10062L10,209@9987L170,214@10174L249:UnifiedModelPickerSheet.kt#dpus3e");
                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                TextKt.m3225Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenterEnd();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor3;
                    $composer.createNode(function2);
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 176363516, "C215@10272L133:UnifiedModelPickerSheet.kt#dpus3e");
                MinisButtonKt.MinisTextButton(function5, null, false, null, null, null, null, null, null, ComposableSingletons$UnifiedModelPickerSheetKt.INSTANCE.m11082getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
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
                $composer.startReplaceGroup(848741131);
                ComposerKt.sourceInformation($composer, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                final MutableInteractionSource searchInteraction = (MutableInteractionSource) it$iv;
                $composer.endReplaceGroup();
                String strUnifiedModelPickerSheet$lambda$5 = UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$5(mutableState);
                Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), Dp.m7946constructorimpl(42));
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                TextStyle textStyleM7406copyp1EtxEg = bodyMedium.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium.spanStyle.m7321getColor0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), (16777183 & 2) != 0 ? bodyMedium.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? bodyMedium.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium.paragraphStyle.getTextMotion() : null);
                SolidColor solidColor = new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), null);
                $composer.startReplaceGroup(848745463);
                ComposerKt.sourceInformation($composer, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UnifiedModelPickerSheetKt.AnonymousClass2.invoke$lambda$13$lambda$4$lambda$3(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                BasicTextFieldKt.BasicTextField(strUnifiedModelPickerSheet$lambda$5, (Function1<? super String, Unit>) it$iv2, modifierM873height3ABfNKs, false, false, textStyleM7406copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, searchInteraction, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1807780059, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function7, Composer composer, Integer num) {
                        invoke((Function2<? super Composer, ? super Integer, Unit>) function7, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> innerTextField, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
                        ComposerKt.sourceInformation($composer2, "C271@13228L8,256@12427L553,273@13366L431,242@11662L2158:UnifiedModelPickerSheet.kt#dpus3e");
                        int $dirty = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty |= $composer2.changedInstance(innerTextField) ? 4 : 2;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1807780059, $dirty2, -1, "com.openminis.app.ui.components.UnifiedModelPickerSheet.<anonymous>.<anonymous>.<anonymous> (UnifiedModelPickerSheet.kt:242)");
                        }
                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                        String strUnifiedModelPickerSheet$lambda$6 = UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$5(mutableState);
                        VisualTransformation none = VisualTransformation.INSTANCE.getNone();
                        TextFieldColors textFieldColorsColors = OutlinedTextFieldDefaults.INSTANCE.colors($composer2, 6);
                        PaddingValues paddingValuesM829PaddingValuesYgX7TsA = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(0));
                        MutableInteractionSource mutableInteractionSource = searchInteraction;
                        Function2<Composer, Integer, Unit> function2M11083getLambda3$app_githubDebug = ComposableSingletons$UnifiedModelPickerSheetKt.INSTANCE.m11083getLambda3$app_githubDebug();
                        Function2<Composer, Integer, Unit> function2M11084getLambda4$app_githubDebug = ComposableSingletons$UnifiedModelPickerSheetKt.INSTANCE.m11084getLambda4$app_githubDebug();
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1127855294, true, new AnonymousClass1(mutableState), $composer2, 54);
                        final MutableInteractionSource mutableInteractionSource2 = searchInteraction;
                        outlinedTextFieldDefaults.DecorationBox(strUnifiedModelPickerSheet$lambda$6, innerTextField, true, true, none, mutableInteractionSource, false, null, function2M11083getLambda3$app_githubDebug, function2M11084getLambda4$app_githubDebug, composableLambdaRememberComposableLambda, null, null, null, textFieldColorsColors, paddingValuesM829PaddingValuesYgX7TsA, ComposableLambdaKt.rememberComposableLambda(-1454222344, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3.2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed3) {
                                ComposerKt.sourceInformation($composer3, "C278@13668L8,274@13422L349:UnifiedModelPickerSheet.kt#dpus3e");
                                if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1454222344, $changed3, -1, "com.openminis.app.ui.components.UnifiedModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UnifiedModelPickerSheet.kt:274)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2873Container4EFweAY(true, false, mutableInteractionSource2, null, OutlinedTextFieldDefaults.INSTANCE.colors($composer3, 6), RoundedCornerShapeKt.RoundedCornerShape(50), 0.0f, 0.0f, $composer3, 100663734, 200);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 920350080, 14352390, 14336);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: UnifiedModelPickerSheet.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<String> $searchText$delegate;

                        AnonymousClass1(MutableState<String> mutableState) {
                            this.$searchText$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "C258@12541L19,258@12520L404:UnifiedModelPickerSheet.kt#dpus3e");
                            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1127855294, $changed, -1, "com.openminis.app.ui.components.UnifiedModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UnifiedModelPickerSheet.kt:257)");
                                }
                                if (UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$5(this.$searchText$delegate).length() > 0) {
                                    $composer.startReplaceGroup(1529782293);
                                    ComposerKt.sourceInformation($composer, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
                                    final MutableState<String> mutableState = this.$searchText$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r7v1 'value$iv' java.lang.Object) = (r0v12 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:259) call: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes31.dex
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 35 more
                                            */
                                        /*
                                            this = this;
                                            java.lang.String r0 = "C258@12541L19,258@12520L404:UnifiedModelPickerSheet.kt#dpus3e"
                                            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                            r0 = r11 & 3
                                            r1 = 2
                                            if (r0 != r1) goto L16
                                            boolean r0 = r10.getSkipping()
                                            if (r0 != 0) goto L11
                                            goto L16
                                        L11:
                                            r10.skipToGroupEnd()
                                            goto L85
                                        L16:
                                            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                            if (r0 == 0) goto L25
                                            r0 = -1
                                            java.lang.String r1 = "com.openminis.app.ui.components.UnifiedModelPickerSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UnifiedModelPickerSheet.kt:257)"
                                            r2 = 1127855294(0x4339b4be, float:185.70602)
                                            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r0, r1)
                                        L25:
                                            androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                            java.lang.String r0 = com.openminis.app.ui.components.UnifiedModelPickerSheetKt.access$UnifiedModelPickerSheet$lambda$5(r0)
                                            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                                            int r0 = r0.length()
                                            r1 = 0
                                            if (r0 <= 0) goto L36
                                            r0 = 1
                                            goto L37
                                        L36:
                                            r0 = r1
                                        L37:
                                            if (r0 == 0) goto L7c
                                            r0 = 1529782293(0x5b2ea015, float:4.9152658E16)
                                            r10.startReplaceGroup(r0)
                                            java.lang.String r0 = "CC(remember):UnifiedModelPickerSheet.kt#9igjgp"
                                            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
                                            androidx.compose.runtime.MutableState<java.lang.String> r0 = r9.$searchText$delegate
                                            r2 = r10
                                            r3 = 0
                                            java.lang.Object r4 = r2.rememberedValue()
                                            r5 = 0
                                            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
                                            java.lang.Object r6 = r6.getEmpty()
                                            if (r4 != r6) goto L61
                                            r6 = 0
                                            com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3$1$$ExternalSyntheticLambda0 r7 = new com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3$1$$ExternalSyntheticLambda0
                                            r7.<init>(r0)
                                            r0 = r7
                                            r2.updateRememberedValue(r0)
                                            r4 = r0
                                            goto L62
                                        L61:
                                        L62:
                                            r0 = r4
                                            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                            r10.endReplaceGroup()
                                            com.openminis.app.ui.components.ComposableSingletons$UnifiedModelPickerSheetKt r1 = com.openminis.app.ui.components.ComposableSingletons$UnifiedModelPickerSheetKt.INSTANCE
                                            kotlin.jvm.functions.Function2 r5 = r1.m11085getLambda5$app_githubDebug()
                                            r7 = 196614(0x30006, float:2.75515E-40)
                                            r8 = 30
                                            r1 = 0
                                            r2 = 0
                                            r3 = 0
                                            r4 = 0
                                            r6 = r10
                                            androidx.compose.material3.IconButtonKt.IconButton(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                                        L7c:
                                            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                            if (r0 == 0) goto L85
                                            androidx.compose.runtime.ComposerKt.traceEventEnd()
                                        L85:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$3.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(MutableState $searchText$delegate) {
                                        UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$6($searchText$delegate, "");
                                        return Unit.INSTANCE;
                                    }
                                }
                            }, $composer, 54), $composer, 100663728, 199680, 7896);
                            NestedScrollConnection unifiedPickerScrollGuard = SheetScrollGuardKt.rememberSheetScrollGuard($composer, 0);
                            Modifier modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default($this$invoke_u24lambda_u2413.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false), unifiedPickerScrollGuard, null, 2, null);
                            $composer.startReplaceGroup(848884308);
                            ComposerKt.sourceInformation($composer, "CC(remember):UnifiedModelPickerSheet.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(modelGroup) | $composer.changed(str) | $composer.changed(str2) | $composer.changed(j) | $composer.changed(roundedCornerShape) | $composer.changed(function3) | $composer.changed(function4) | $composer.changed(function5) | $composer.changed(str3) | $composer.changed(state) | $composer.changed(str4) | $composer.changed(pickerModalityFilter) | $composer.changed(state2) | $composer.changed(function6);
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return UnifiedModelPickerSheetKt.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$11(modelGroup, str2, pickerModalityFilter, str, j, roundedCornerShape, function3, function4, function5, str3, state, mutableState2, str4, state2, mutableState3, mutableState4, function6, mutableState5, (LazyListScope) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            r11.endReplaceGroup();
                            LazyDslKt.LazyColumn(modifierNestedScroll$default, null, null, false, null, null, null, false, null, (Function1) it$iv3, r11, 0, 510);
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
                    public static final Unit invoke$lambda$13$lambda$4$lambda$3(MutableState $searchText$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$6($searchText$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$13$lambda$12$lambda$11(ModelGroup $boundGroup, String $boundGroupName, PickerModalityFilter $modalityFilter, String $query, long $cardColor, RoundedCornerShape $cardShape, Function0 $onEditGroups, Function1 $onSelect, Function0 $onDismiss, String $selectedId, State $config$delegate, MutableState $groupExpanded$delegate, String $activeGroupMemberId, State $pickedSystemVoice$delegate, MutableState $systemVoices$delegate, MutableState $collapsedInstanceIds$delegate, Function1 $onEditProvider, MutableState $quickTestEntry$delegate, LazyListScope LazyColumn) {
                        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                        if ($boundGroup != null) {
                            if (UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$matches($query, $boundGroupName == null ? "" : $boundGroupName)) {
                                LazyListScope.item$default(LazyColumn, "group_card", null, ComposableLambdaKt.composableLambdaInstance(1563788696, true, new UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$4$1$1($cardColor, $cardShape, $onEditGroups, $onSelect, $onDismiss, $boundGroup, $selectedId, $boundGroupName, $config$delegate, $groupExpanded$delegate, $activeGroupMemberId)), 2, null);
                                LazyListScope.item$default(LazyColumn, "group_footer", null, ComposableSingletons$UnifiedModelPickerSheetKt.INSTANCE.m11087getLambda7$app_githubDebug(), 2, null);
                            }
                        }
                        Iterable $this$filter$iv = $modalityFilter.systemEntries();
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            ModelEntry it = (ModelEntry) element$iv$iv;
                            if (UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$matches($query, it.getModel().getDisplayName())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        List systemEntries = (List) destination$iv$iv;
                        if (!systemEntries.isEmpty()) {
                            LazyListScope.item$default(LazyColumn, "system_card", null, ComposableLambdaKt.composableLambdaInstance(988324943, true, new UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$4$1$2($cardColor, $cardShape, systemEntries, $modalityFilter, $onSelect, $onDismiss, $selectedId, $activeGroupMemberId, $pickedSystemVoice$delegate, $systemVoices$delegate, $query)), 2, null);
                        }
                        Iterable $this$filter$iv2 = UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$0($config$delegate).getInstances();
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv2) {
                            ProviderInstance it2 = (ProviderInstance) element$iv$iv2;
                            if (it2.isEnabled()) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
                        int $i$f$mapNotNull = 0;
                        Collection destination$iv$iv3 = new ArrayList();
                        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
                            ProviderInstance inst = (ProviderInstance) element$iv$iv$iv;
                            ModelEntryRanking modelEntryRanking = ModelEntryRanking.INSTANCE;
                            Iterable $this$filter$iv3 = UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$lambda$0($config$delegate).getModelEntries();
                            Collection destination$iv$iv4 = new ArrayList();
                            Iterator it3 = $this$filter$iv3.iterator();
                            while (true) {
                                boolean z = false;
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                                Object element$iv$iv3 = it3.next();
                                ModelEntry e = (ModelEntry) element$iv$iv3;
                                int $i$f$mapNotNull2 = $i$f$mapNotNull;
                                Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
                                if (Intrinsics.areEqual(e.getProviderInstanceId(), inst.getId()) && !e.isHidden()) {
                                    if ($modalityFilter.matches(e.getModel())) {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    destination$iv$iv4.add(element$iv$iv3);
                                }
                                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                                $i$f$mapNotNull = $i$f$mapNotNull2;
                                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                            }
                            Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv;
                            int $i$f$mapNotNull3 = $i$f$mapNotNull;
                            Iterable $this$mapNotNullTo$iv$iv3 = $this$mapNotNullTo$iv$iv;
                            List<ModelEntry> listSortedByReleaseRank = modelEntryRanking.sortedByReleaseRank((List) destination$iv$iv4);
                            String label = inst.getLabel();
                            if (label.length() == 0) {
                                label = inst.getProviderType().getDisplayName();
                            }
                            List<ModelEntry> listRank = UnifiedModelPickerSheetKt.UnifiedModelPickerSheet$matches($query, label) ? listSortedByReleaseRank : ModelSearch.INSTANCE.rank(listSortedByReleaseRank, $query);
                            Pair pair = listRank.isEmpty() ? null : TuplesKt.to(inst, listRank);
                            if (pair != null) {
                                destination$iv$iv3.add(pair);
                            }
                            $this$mapNotNull$iv = $this$mapNotNull$iv3;
                            $i$f$mapNotNull = $i$f$mapNotNull3;
                            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv3;
                        }
                        Iterable entriesByInstance = (List) destination$iv$iv3;
                        Iterable $this$forEach$iv = entriesByInstance;
                        for (Object element$iv : $this$forEach$iv) {
                            Pair pair2 = (Pair) element$iv;
                            ProviderInstance inst2 = (ProviderInstance) pair2.component1();
                            List entries = (List) pair2.component2();
                            LazyListScope.item$default(LazyColumn, "p_" + inst2.getId(), null, ComposableLambdaKt.composableLambdaInstance(-1500898188, true, new UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$2$1$4$1$3$1(inst2, $cardColor, $cardShape, $collapsedInstanceIds$delegate, entries, $onEditProvider, $onSelect, $onDismiss, $selectedId, $quickTestEntry$delegate)), 2, null);
                        }
                        LazyListScope.item$default(LazyColumn, "bottom_pad", null, ComposableSingletons$UnifiedModelPickerSheetKt.INSTANCE.m11081getLambda10$app_githubDebug(), 2, null);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit UnifiedModelPickerSheet$lambda$21$lambda$20$lambda$19(MutableState $quickTestEntry$delegate) {
                    $quickTestEntry$delegate.setValue(null);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:53:0x023f  */
                /* JADX WARN: Code duplicated, block: B:56:0x026a  */
                public static final void PickerSectionHeader(final String label, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
                    Function2<? super Composer, ? super Integer, Unit> function3;
                    Function0<ComposeUiNode> function0;
                    Composer $composer2;
                    final Function2<? super Composer, ? super Integer, Unit> function4;
                    Composer $composer3 = $composer.startRestartGroup(1858799924);
                    ComposerKt.sourceInformation($composer3, "C(PickerSectionHeader)851@49570L485:UnifiedModelPickerSheet.kt#dpus3e");
                    int $dirty = $changed;
                    if ((i & 1) != 0) {
                        $dirty |= 6;
                    } else if (($changed & 6) == 0) {
                        $dirty |= $composer3.changed(label) ? 4 : 2;
                    }
                    int i2 = i & 2;
                    if (i2 != 0) {
                        $dirty |= 48;
                        function3 = function2;
                    } else if (($changed & 48) == 0) {
                        function3 = function2;
                        $dirty |= $composer3.changedInstance(function3) ? 32 : 16;
                    } else {
                        function3 = function2;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        function4 = function3;
                        $composer2 = $composer3;
                    } else {
                        Function2<? super Composer, ? super Integer, Unit> function5 = i2 != 0 ? null : function3;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1858799924, $dirty2, -1, "com.openminis.app.ui.components.PickerSectionHeader (UnifiedModelPickerSheet.kt:850)");
                        }
                        Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv = (390 << 3) & 112;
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
                            int i3 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i4 = ((390 >> 6) & 112) | 6;
                            RowScope $this$PickerSectionHeader_u24lambda_u2423 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer3, 982184270, "C857@49750L10,859@49854L11,855@49691L331:UnifiedModelPickerSheet.kt#dpus3e");
                            $composer2 = $composer3;
                            TextKt.m3225Text4IGK_g(label, PaddingKt.m839paddingqDBjuR0$default(RowScope.weight$default($this$PickerSectionHeader_u24lambda_u2423, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(6), 4, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, ($dirty2 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                            $composer3.startReplaceGroup(1694262199);
                            ComposerKt.sourceInformation($composer3, "864@50041L8");
                            function4 = function5;
                            if (function4 != null) {
                                function4.invoke($composer3, Integer.valueOf(($dirty2 >> 3) & 14));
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
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i6 = ((390 >> 6) & 112) | 6;
                        RowScope $this$PickerSectionHeader_u24lambda_u2424 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 982184270, "C857@49750L10,859@49854L11,855@49691L331:UnifiedModelPickerSheet.kt#dpus3e");
                        $composer2 = $composer3;
                        TextKt.m3225Text4IGK_g(label, PaddingKt.m839paddingqDBjuR0$default(RowScope.weight$default($this$PickerSectionHeader_u24lambda_u2424, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(6), 4, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, ($dirty2 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                        $composer3.startReplaceGroup(1694262199);
                        ComposerKt.sourceInformation($composer3, "864@50041L8");
                        function4 = function5;
                        if (function4 != null) {
                            function4.invoke($composer3, Integer.valueOf(($dirty2 >> 3) & 14));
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
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return UnifiedModelPickerSheetKt.PickerSectionHeader$lambda$24(label, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void SelectionMark(final boolean selected, Composer $composer, final int $changed) {
                    long jM5201copywmQWz5c;
                    Composer $composer2 = $composer.startRestartGroup(228732299);
                    ComposerKt.sourceInformation($composer2, "C(SelectionMark)870@50122L316:UnifiedModelPickerSheet.kt#dpus3e");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer2.changed(selected) ? 4 : 2;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(228732299, $dirty2, -1, "com.openminis.app.ui.components.SelectionMark (UnifiedModelPickerSheet.kt:869)");
                        }
                        Icons.Filled filled = Icons.INSTANCE.getDefault();
                        ImageVector checkCircle = selected ? CheckCircleKt.getCheckCircle(filled) : RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
                        $composer2.startReplaceGroup(-70586176);
                        ComposerKt.sourceInformation($composer2, "874@50343L11");
                        if (selected) {
                            jM5201copywmQWz5c = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
                        } else {
                            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                        }
                        $composer2.endReplaceGroup();
                        IconKt.m2682Iconww6aTOc(checkCircle, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), jM5201copywmQWz5c, $composer2, 432, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.UnifiedModelPickerSheetKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return UnifiedModelPickerSheetKt.SelectionMark$lambda$25(selected, $changed, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:20:0x0082  */
                public static final String systemEntrySubtitle(ModelEntry entry, Composer $composer, int $changed) {
                    String strStringResource;
                    $composer.startReplaceGroup(1838913375);
                    ComposerKt.sourceInformation($composer, "C(systemEntrySubtitle):UnifiedModelPickerSheet.kt#dpus3e");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1838913375, $changed, -1, "com.openminis.app.ui.components.systemEntrySubtitle (UnifiedModelPickerSheet.kt:881)");
                    }
                    switch (entry.getModel().getId()) {
                        case "system-asr-offline":
                            $composer.startReplaceGroup(1178144861);
                            ComposerKt.sourceInformation($composer, "884@50835L54");
                            strStringResource = StringResources_androidKt.stringResource(R.string.voice_system_offline_subtitle, $composer, 0);
                            $composer.endReplaceGroup();
                            break;
                        case "system-asr-online":
                            $composer.startReplaceGroup(1178141820);
                            ComposerKt.sourceInformation($composer, "883@50740L53");
                            strStringResource = StringResources_androidKt.stringResource(R.string.voice_system_online_subtitle, $composer, 0);
                            $composer.endReplaceGroup();
                            break;
                        case "system-tts":
                            $composer.startReplaceGroup(1178138905);
                            ComposerKt.sourceInformation($composer, "882@50649L50");
                            strStringResource = StringResources_androidKt.stringResource(R.string.voice_system_tts_subtitle, $composer, 0);
                            $composer.endReplaceGroup();
                            break;
                        default:
                            $composer.startReplaceGroup(-2132150121);
                            $composer.endReplaceGroup();
                            strStringResource = "";
                            break;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    $composer.endReplaceGroup();
                    return strStringResource;
                }
            }
