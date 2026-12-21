package com.openminis.app.ui.chat.voice;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.components.PickerModalityFilter;
import com.openminis.app.ui.components.UnifiedModelPickerSheetKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceInputPickerSheet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001aJ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052%\b\u0002\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\f\u001aJ\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052%\b\u0002\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\f¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2 = {"VoiceInputPickerSheet", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onDismiss", "Lkotlin/Function0;", "onEditProvider", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "instanceId", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "VoiceOutputPickerSheet", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class VoiceInputPickerSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceInputPickerSheet$lambda$5(ProviderRepository providerRepository, Function0 function0, Function1 function1, int i, int i2, Composer composer, int i3) {
        VoiceInputPickerSheet(providerRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceOutputPickerSheet$lambda$11(ProviderRepository providerRepository, Function0 function0, Function1 function1, int i, int i2, Composer composer, int i3) {
        VoiceOutputPickerSheet(providerRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void VoiceInputPickerSheet(final ProviderRepository providerRepository, final Function0<Unit> function0, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function2;
        Function1<? super String, Unit> function3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(1576734092);
        ComposerKt.sourceInformation($composer3, "C(VoiceInputPickerSheet)P(2)32@1436L16,35@1547L49,42@1934L53,33@1457L609:VoiceInputPickerSheet.kt#ntidds");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function2 = function1;
        } else if (($changed & 384) == 0) {
            function2 = function1;
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function3 = function2;
            $composer2 = $composer3;
        } else {
            function3 = i2 != 0 ? null : function2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1576734092, $dirty2, -1, "com.openminis.app.ui.chat.voice.VoiceInputPickerSheet (VoiceInputPickerSheet.kt:31)");
            }
            Object obj = null;
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_input_picker_title, $composer3, 0);
            PickerModalityFilter pickerModalityFilter = PickerModalityFilter.AUDIO_INPUT;
            String gid = VoiceInputPickerSheet$lambda$0(config$delegate).getVoiceInputGroupId();
            if (gid != null) {
                for (Object obj2 : VoiceInputPickerSheet$lambda$0(config$delegate).getModelGroups()) {
                    ModelGroup it = (ModelGroup) obj2;
                    if (Intrinsics.areEqual(it.getId(), gid)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (ModelGroup) obj;
            }
            ModelGroup modelGroup = obj;
            String strVoiceInputGroupName = providerRepository.voiceInputGroupName();
            String voiceInputOverrideEntryId = providerRepository.getVoiceInputOverrideEntryId();
            $composer3.startReplaceGroup(535225088);
            ComposerKt.sourceInformation($composer3, "CC(remember):VoiceInputPickerSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(providerRepository);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.VoiceInputPickerSheetKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj3) {
                        return VoiceInputPickerSheetKt.VoiceInputPickerSheet$lambda$4$lambda$3(providerRepository, (String) obj3);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            UnifiedModelPickerSheetKt.UnifiedModelPickerSheet(providerRepository, strStringResource, pickerModalityFilter, modelGroup, strVoiceInputGroupName, voiceInputOverrideEntryId, (Function1) it$iv, function0, (Function0) null, function3, $composer3, ($dirty2 & 14) | 384 | (($dirty2 << 18) & 29360128) | (($dirty2 << 21) & 1879048192), 256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.VoiceInputPickerSheetKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj3, Object obj4) {
                    return VoiceInputPickerSheetKt.VoiceInputPickerSheet$lambda$5(providerRepository, function0, function4, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final ProviderConfig VoiceInputPickerSheet$lambda$0(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceInputPickerSheet$lambda$4$lambda$3(ProviderRepository $providerRepository, String it) {
        $providerRepository.setVoiceInputOverrideEntryId(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void VoiceOutputPickerSheet(final ProviderRepository providerRepository, final Function0<Unit> function0, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function2;
        Function1<? super String, Unit> function3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-1694162963);
        ComposerKt.sourceInformation($composer3, "C(VoiceOutputPickerSheet)P(2)61@2647L16,64@2758L49,71@3149L54,62@2668L614:VoiceInputPickerSheet.kt#ntidds");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function2 = function1;
        } else if (($changed & 384) == 0) {
            function2 = function1;
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function3 = function2;
            $composer2 = $composer3;
        } else {
            function3 = i2 != 0 ? null : function2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1694162963, $dirty2, -1, "com.openminis.app.ui.chat.voice.VoiceOutputPickerSheet (VoiceInputPickerSheet.kt:60)");
            }
            Object obj = null;
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            String strStringResource = StringResources_androidKt.stringResource(R.string.tts_capsule_picker_title, $composer3, 0);
            PickerModalityFilter pickerModalityFilter = PickerModalityFilter.AUDIO_OUTPUT;
            String gid = VoiceOutputPickerSheet$lambda$6(config$delegate).getVoiceOutputGroupId();
            if (gid != null) {
                for (Object obj2 : VoiceOutputPickerSheet$lambda$6(config$delegate).getModelGroups()) {
                    ModelGroup it = (ModelGroup) obj2;
                    if (Intrinsics.areEqual(it.getId(), gid)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (ModelGroup) obj;
            }
            ModelGroup modelGroup = obj;
            String strVoiceOutputGroupName = providerRepository.voiceOutputGroupName();
            String voiceOutputOverrideEntryId = providerRepository.getVoiceOutputOverrideEntryId();
            $composer3.startReplaceGroup(-1214135166);
            ComposerKt.sourceInformation($composer3, "CC(remember):VoiceInputPickerSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(providerRepository);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.VoiceInputPickerSheetKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj3) {
                        return VoiceInputPickerSheetKt.VoiceOutputPickerSheet$lambda$10$lambda$9(providerRepository, (String) obj3);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            UnifiedModelPickerSheetKt.UnifiedModelPickerSheet(providerRepository, strStringResource, pickerModalityFilter, modelGroup, strVoiceOutputGroupName, voiceOutputOverrideEntryId, (Function1) it$iv, function0, (Function0) null, function3, $composer3, ($dirty2 & 14) | 384 | (($dirty2 << 18) & 29360128) | (($dirty2 << 21) & 1879048192), 256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.VoiceInputPickerSheetKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj3, Object obj4) {
                    return VoiceInputPickerSheetKt.VoiceOutputPickerSheet$lambda$11(providerRepository, function0, function4, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final ProviderConfig VoiceOutputPickerSheet$lambda$6(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceOutputPickerSheet$lambda$10$lambda$9(ProviderRepository $providerRepository, String it) {
        $providerRepository.setVoiceOutputOverrideEntryId(it);
        return Unit.INSTANCE;
    }
}
