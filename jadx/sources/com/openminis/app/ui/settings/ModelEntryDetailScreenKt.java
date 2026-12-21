package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BoltKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.HeadlessRenderHost;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMModelKt;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.QuickTestSheetKt;
import com.openminis.app.ui.components.SectionDesignKt;
import com.openminis.app.ui.components.SectionTextFieldKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\t\u001al\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0018\u001a\u00020\u000fH\u0000¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"ModelEntryDetailScreen", "", "instanceId", "", "entryId", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "buildModelOverrides", "Lcom/openminis/app/data/model/ModelOverrides;", "existing", "displayNameText", "displayNameTouched", "", "maxOutputTokensText", "contextWindowText", "thinkingEnabled", "thinkingTouched", "inputModalities", "", "inputModalitiesTouched", "outputModalities", "outputModalitiesTouched", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "modelId", "displayName", "isHidden", "showQuickTest", "imageInput", "pdfInput", "audioInput", "videoInput", "imageOutput", "audioOutput"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ModelEntryDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelEntryDetailScreen$lambda$3(String str, String str2, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        ModelEntryDetailScreen(str, str2, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelEntryDetailScreen$lambda$59(String str, String str2, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        ModelEntryDetailScreen(str, str2, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ModelEntryDetailScreen(final String instanceId, final String entryId, final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object next;
        Object next2;
        Composer $composer2;
        String string;
        String string2;
        ProviderInstance it;
        ModelEntry it2;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(62187302);
        ComposerKt.sourceInformation($composer3, "C(ModelEntryDetailScreen)P(1!1,3)53@2404L16,65@2744L41,66@2809L75,67@2915L34,68@2981L72,69@3083L70,70@3181L108,76@3546L34,77@3601L43,78@3670L34,103@5055L54,104@5130L52,105@5205L54,106@5282L54,107@5360L55,108@5439L55,112@5748L34,113@5818L34,116@5892L49,134@6785L2638,125@6413L352,181@9431L7904,115@5858L11477,356@17522L25,353@17402L156:ModelEntryDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(instanceId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(entryId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(62187302, $dirty2, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen (ModelEntryDetailScreen.kt:52)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            Iterator<T> it3 = ModelEntryDetailScreen$lambda$0(config$delegate).getModelEntries().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it3.next();
                    it2 = (ModelEntry) next;
                }
            } while (!(Intrinsics.areEqual(it2.getId(), entryId) && Intrinsics.areEqual(it2.getProviderInstanceId(), instanceId)));
            final ModelEntry entry = (ModelEntry) next;
            Iterator<T> it4 = ModelEntryDetailScreen$lambda$0(config$delegate).getInstances().iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it4.next();
                    it = (ProviderInstance) next2;
                }
            } while (!Intrinsics.areEqual(it.getId(), instanceId));
            final ProviderInstance instance = (ProviderInstance) next2;
            if (entry == null) {
                function0.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$3(instanceId, entryId, providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final LLMModel baseModel = entry.getBaseModel();
            ModelOverrides overrides = entry.getOverrides();
            $composer3.startReplaceGroup(1357217430);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(baseModel.getId(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState modelId$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357219544);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                String displayName = overrides.getDisplayName();
                if (displayName == null) {
                    displayName = baseModel.getDisplayName();
                }
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(displayName, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState displayName$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357222895);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState displayNameTouched$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357225045);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Integer maxOutputTokens = overrides.getMaxOutputTokens();
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((maxOutputTokens == null || (string2 = maxOutputTokens.toString()) == null) ? "" : string2, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState maxOutputTokensText$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357228307);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Integer contextWindow = overrides.getContextWindow();
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default((contextWindow == null || (string = contextWindow.toString()) == null) ? "" : string, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableState contextWindowText$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357231481);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Boolean supportsReasoning = overrides.getSupportsReasoning();
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf((supportsReasoning == null && (supportsReasoning = baseModel.getSupportsReasoning()) == null) ? false : supportsReasoning.booleanValue()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final MutableState thinkingEnabled$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357243087);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            final MutableState thinkingTouched$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357244856);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(entry.isHidden()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            final MutableState isHidden$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357247055);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            final MutableState showQuickTest$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            Iterable inputModalities = overrides.getInputModalities();
            if (inputModalities == null && (inputModalities = LLMModelKt.getEffectiveInputModalities(baseModel)) == null) {
                inputModalities = CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = inputModalities;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it5 = (String) item$iv$iv;
                destination$iv$iv.add(LLMModelKt.normalizeModalityName(it5));
            }
            List effectiveInput = (List) destination$iv$iv;
            Iterable outputModalities = overrides.getOutputModalities();
            if (outputModalities == null && (outputModalities = LLMModelKt.getEffectiveOutputModalities(baseModel)) == null) {
                outputModalities = CollectionsKt.emptyList();
            }
            Iterable $this$map$iv2 = outputModalities;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String it6 = (String) item$iv$iv2;
                destination$iv$iv2.add(LLMModelKt.normalizeModalityName(it6));
                $this$map$iv2 = $this$map$iv2;
            }
            List effectiveOutput = (List) destination$iv$iv2;
            $composer3.startReplaceGroup(1357291395);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(effectiveInput.contains("image")), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            final MutableState imageInput$delegate = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357293793);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(effectiveInput.contains("pdf")), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            final MutableState pdfInput$delegate = (MutableState) it$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357296195);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv12 = $composer3.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(effectiveInput.contains("audio")), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv12);
                it$iv12 = value$iv12;
            }
            final MutableState audioInput$delegate = (MutableState) it$iv12;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357298659);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv13 = $composer3.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv13 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(effectiveInput.contains("video")), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv13);
                it$iv13 = value$iv13;
            }
            final MutableState videoInput$delegate = (MutableState) it$iv13;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357301156);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv14 = $composer3.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv14 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(effectiveOutput.contains("image")), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv14);
                it$iv14 = value$iv14;
            }
            final MutableState imageOutput$delegate = (MutableState) it$iv14;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357303684);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv15 = $composer3.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(effectiveOutput.contains("audio")), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv15);
                it$iv15 = value$iv15;
            }
            final MutableState audioOutput$delegate = (MutableState) it$iv15;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357313551);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv16 = $composer3.rememberedValue();
            if (it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv16);
                it$iv16 = value$iv16;
            }
            final MutableState inputModalitiesTouched$delegate = (MutableState) it$iv16;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1357315791);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
            Object it$iv17 = $composer3.rememberedValue();
            if (it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv17 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv17);
                it$iv17 = value$iv17;
            }
            final MutableState outputModalitiesTouched$delegate = (MutableState) it$iv17;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.model_entry_model_detail, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-980456850, true, new AnonymousClass2(overrides, entry, baseModel, providerRepository, function0, imageInput$delegate, pdfInput$delegate, audioInput$delegate, videoInput$delegate, imageOutput$delegate, audioOutput$delegate, displayName$delegate, displayNameTouched$delegate, maxOutputTokensText$delegate, contextWindowText$delegate, thinkingEnabled$delegate, thinkingTouched$delegate, inputModalitiesTouched$delegate, outputModalitiesTouched$delegate, modelId$delegate, isHidden$delegate), $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-731178449, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt.ModelEntryDetailScreen.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C130@6644L11,129@6577L114,126@6427L328:ModelEntryDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-731178449, $changed2, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous> (ModelEntryDetailScreen.kt:126)");
                        }
                        MinisButtonKt.MinisTextButton(function0, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), false, (Shape) null, ButtonDefaults.INSTANCE.textButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, 0L, $composer4, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelEntryDetailScreenKt.INSTANCE.m263getLambda2$app_githubDebug(), $composer4, 805306416, 492);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), true, null, false, null, ComposableLambdaKt.rememberComposableLambda(1113916548, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt.ModelEntryDetailScreen.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer4, int $changed2) {
                    String strStringResource;
                    Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer4, "C184@9555L46,187@9802L1054,183@9517L1339,214@10980L57,215@11060L56,216@11128L2315,213@10942L2501,261@13567L47,262@13637L77,263@13726L251,260@13529L448,274@14101L59,275@14183L58,276@14253L1014,273@14063L1204,302@15391L60,303@15474L59,304@15545L542,301@15353L734,320@16163L41,321@16216L287,319@16125L378,349@17299L30:ModelEntryDetailScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1113916548, $changed2, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous> (ModelEntryDetailScreen.kt:183)");
                        }
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.add_provider_identity, $composer4, 0);
                        if (entry.isCustom()) {
                            $composer4.startReplaceGroup(77161383);
                            ComposerKt.sourceInformation($composer4, "185@9644L59");
                            strStringResource = StringResources_androidKt.stringResource(R.string.modeldetail_identity_footer_custom, $composer4, 0);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(77164136);
                            ComposerKt.sourceInformation($composer4, "186@9730L60");
                            strStringResource = StringResources_androidKt.stringResource(R.string.modeldetail_identity_footer_builtin, $composer4, 0);
                            $composer4.endReplaceGroup();
                        }
                        final ProviderInstance providerInstance = instance;
                        final String str = instanceId;
                        final ModelEntry modelEntry = entry;
                        final MutableState<String> mutableState = modelId$delegate;
                        final MutableState<String> mutableState2 = displayName$delegate;
                        final MutableState<Boolean> mutableState3 = displayNameTouched$delegate;
                        SettingsComponentsKt.SettingsSection(strStringResource2, strStringResource, null, ComposableLambdaKt.rememberComposableLambda(-1837377560, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt.ModelEntryDetailScreen.4.1

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                            @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                            static final class C00251 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<String> $displayName$delegate;
                                final /* synthetic */ MutableState<Boolean> $displayNameTouched$delegate;
                                final /* synthetic */ ModelEntry $entry;
                                final /* synthetic */ MutableState<String> $modelId$delegate;

                                C00251(ModelEntry modelEntry, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
                                    this.$entry = modelEntry;
                                    this.$modelId$delegate = mutableState;
                                    this.$displayName$delegate = mutableState2;
                                    this.$displayNameTouched$delegate = mutableState3;
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                                    ComposerKt.sourceInformation($composer, "C189@9868L50,189@9852L67,192@10027L36,195@10198L10,190@9936L342,197@10295L30,198@10358L49,198@10342L66,201@10520L47,199@10425L200:ModelEntryDetailScreen.kt#jsbuih");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1893396854, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:189)");
                                        }
                                        SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.add_custom_model_model_id, $composer, 0), (Modifier) null, $composer, 0, 2);
                                        String strModelEntryDetailScreen$lambda$5 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$5(this.$modelId$delegate);
                                        $composer.startReplaceGroup(413535470);
                                        ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                                        boolean invalid$iv = $composer.changedInstance(this.$entry);
                                        final ModelEntry modelEntry = this.$entry;
                                        final MutableState<String> mutableState = this.$modelId$delegate;
                                        Object it$iv = $composer.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$1$1$$ExternalSyntheticLambda0
                                                public final Object invoke(Object obj) {
                                                    return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass1.C00251.invoke$lambda$1$lambda$0(modelEntry, mutableState, (String) obj);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        $composer.endReplaceGroup();
                                        SectionTextFieldKt.SectionTextField-izyzRew(strModelEntryDetailScreen$lambda$5, (Function1) it$iv, (Modifier) null, (String) null, false, true, !this.$entry.isCustom(), false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), (Modifier) null, (Color) null, 0.0f, $composer, 196608, 0, 122780);
                                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                                        SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.model_entry_display_name, $composer, 0), (Modifier) null, $composer, 0, 2);
                                        String strModelEntryDetailScreen$lambda$8 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$8(this.$displayName$delegate);
                                        $composer.startReplaceGroup(413551257);
                                        ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                                        final MutableState<String> mutableState2 = this.$displayName$delegate;
                                        final MutableState<Boolean> mutableState3 = this.$displayNameTouched$delegate;
                                        Object it$iv2 = $composer.rememberedValue();
                                        if (it$iv2 == Composer.Companion.getEmpty()) {
                                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$1$1$$ExternalSyntheticLambda1
                                                public final Object invoke(Object obj) {
                                                    return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass1.C00251.invoke$lambda$3$lambda$2(mutableState2, mutableState3, (String) obj);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv2);
                                            it$iv2 = value$iv2;
                                        }
                                        $composer.endReplaceGroup();
                                        SectionTextFieldKt.SectionTextField-izyzRew(strModelEntryDetailScreen$lambda$8, (Function1) it$iv2, (Modifier) null, (String) null, false, true, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, (Modifier) null, (Color) null, 0.0f, $composer, 196656, 0, 131036);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer.skipToGroupEnd();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(ModelEntry $entry, MutableState $modelId$delegate, String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if ($entry.isCustom()) {
                                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$6($modelId$delegate, it);
                                    }
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(MutableState $displayName$delegate, MutableState $displayNameTouched$delegate, String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$9($displayName$delegate, it);
                                    ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$12($displayNameTouched$delegate, true);
                                    return Unit.INSTANCE;
                                }
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer5, int $changed3) {
                                String label;
                                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer5, "C188@9834L805,188@9816L823,206@10694L45,205@10652L194:ModelEntryDetailScreen.kt#jsbuih");
                                if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1837377560, $changed3, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:188)");
                                    }
                                    SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-1893396854, true, new C00251(modelEntry, mutableState, mutableState2, mutableState3), $composer5, 54), $composer5, 48, 1);
                                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.model_entry_provider, $composer5, 0);
                                    ProviderInstance providerInstance2 = providerInstance;
                                    if (providerInstance2 == null || (label = providerInstance2.getLabel()) == null) {
                                        label = str;
                                    }
                                    SettingsComponentsKt.m684SettingsValueRowbogVsAg(strStringResource3, label, null, null, 0L, 0L, null, false, $composer5, 12582912, 124);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), $composer4, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.modeldetail_section_capabilities, $composer4, 0), StringResources_androidKt.stringResource(R.string.modeldetail_capabilities_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1077609057, true, new AnonymousClass2(baseModel, contextWindowText$delegate, maxOutputTokensText$delegate, thinkingEnabled$delegate, thinkingTouched$delegate), $composer4, 54), $composer4, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.model_entry_visibility, $composer4, 0), StringResources_androidKt.stringResource(R.string.model_entry_hidden_models_won_t_appear_in_the_model_, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(432412768, true, new AnonymousClass3(isHidden$delegate), $composer4, 54), $composer4, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.modeldetail_section_input_modality, $composer4, 0), StringResources_androidKt.stringResource(R.string.modeldetail_input_modality_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(1942434593, true, new C00264(imageInput$delegate, inputModalitiesTouched$delegate, pdfInput$delegate, audioInput$delegate, videoInput$delegate), $composer4, 54), $composer4, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.modeldetail_section_output_modality, $composer4, 0), StringResources_androidKt.stringResource(R.string.modeldetail_output_modality_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-842510878, true, new AnonymousClass5(imageOutput$delegate, outputModalitiesTouched$delegate, audioOutput$delegate), $composer4, 54), $composer4, 3072, 4);
                        SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.quicktest_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(667510947, true, new AnonymousClass6(showQuickTest$delegate), $composer4, 54), $composer4, 3072, 5);
                        $composer4.startReplaceGroup(77384264);
                        ComposerKt.sourceInformation($composer4, "334@16690L77,335@16783L496,333@16648L631");
                        if (!entry.isCustom() && entry.isUserModified()) {
                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.model_entry_restores_the_provider_reported_display_n, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(572356547, true, new AnonymousClass7(providerRepository, entry, function0), $composer4, 54), $composer4, 3072, 5);
                        }
                        $composer4.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$2, reason: invalid class name */
                /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ LLMModel $baseModel;
                    final /* synthetic */ MutableState<String> $contextWindowText$delegate;
                    final /* synthetic */ MutableState<String> $maxOutputTokensText$delegate;
                    final /* synthetic */ MutableState<Boolean> $thinkingEnabled$delegate;
                    final /* synthetic */ MutableState<Boolean> $thinkingTouched$delegate;

                    AnonymousClass2(LLMModel lLMModel, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
                        this.$baseModel = lLMModel;
                        this.$contextWindowText$delegate = mutableState;
                        this.$maxOutputTokensText$delegate = mutableState2;
                        this.$thinkingEnabled$delegate = mutableState3;
                        this.$thinkingTouched$delegate = mutableState4;
                    }

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ LLMModel $baseModel;
                        final /* synthetic */ MutableState<String> $contextWindowText$delegate;
                        final /* synthetic */ MutableState<String> $maxOutputTokensText$delegate;

                        AnonymousClass1(LLMModel lLMModel, MutableState<String> mutableState, MutableState<String> mutableState2) {
                            this.$baseModel = lLMModel;
                            this.$contextWindowText$delegate = mutableState;
                            this.$maxOutputTokensText$delegate = mutableState2;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer, int $changed) {
                            String strStringResource;
                            String strStringResource2;
                            Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                            ComposerKt.sourceInformation($composer, "C218@11194L51,218@11178L68,221@11364L54,219@11263L456,227@11736L30,228@11799L54,228@11783L71,231@11974L56,229@11871L462,243@12792L29,245@12872L74,246@12994L10,247@13062L11,244@12842L279:ModelEntryDetailScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(922424257, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:218)");
                                }
                                SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.modeldetail_context_window, $composer, 0), (Modifier) null, $composer, 0, 2);
                                String strModelEntryDetailScreen$lambda$17 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$17(this.$contextWindowText$delegate);
                                $composer.startReplaceGroup(413578272);
                                ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                                final MutableState<String> mutableState = this.$contextWindowText$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$2$1$$ExternalSyntheticLambda0
                                        public final Object invoke(Object obj) {
                                            return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass2.AnonymousClass1.invoke$lambda$2$lambda$1(mutableState, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function1 function1 = (Function1) it$iv;
                                $composer.endReplaceGroup();
                                Integer contextWindow = this.$baseModel.getContextWindow();
                                String string = contextWindow != null ? contextWindow.toString() : null;
                                $composer.startReplaceGroup(413581214);
                                ComposerKt.sourceInformation($composer, "223@11517L53");
                                if (string != null) {
                                    strStringResource = string;
                                } else {
                                    strStringResource = StringResources_androidKt.stringResource(R.string.modeldetail_provider_default, $composer, 0);
                                }
                                $composer.endReplaceGroup();
                                SectionTextFieldKt.SectionTextField-izyzRew(strModelEntryDetailScreen$lambda$17, function1, (Modifier) null, strStringResource, false, true, false, false, 0, new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, (Modifier) null, (Color) null, 0.0f, $composer, 805503024, 0, 130516);
                                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                                SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.model_entry_max_output_tokens, $composer, 0), (Modifier) null, $composer, 0, 2);
                                String strModelEntryDetailScreen$lambda$14 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$14(this.$maxOutputTokensText$delegate);
                                $composer.startReplaceGroup(413597794);
                                ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                                final MutableState<String> mutableState2 = this.$maxOutputTokensText$delegate;
                                Object it$iv2 = $composer.rememberedValue();
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$2$1$$ExternalSyntheticLambda1
                                        public final Object invoke(Object obj) {
                                            return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass2.AnonymousClass1.invoke$lambda$5$lambda$4(mutableState2, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                Function1 function2 = (Function1) it$iv2;
                                $composer.endReplaceGroup();
                                Integer maxOutputTokens = this.$baseModel.getMaxOutputTokens();
                                String string2 = maxOutputTokens != null ? maxOutputTokens.toString() : null;
                                $composer.startReplaceGroup(413600800);
                                ComposerKt.sourceInformation($composer, "233@12131L53");
                                if (string2 != null) {
                                    strStringResource2 = string2;
                                } else {
                                    strStringResource2 = StringResources_androidKt.stringResource(R.string.modeldetail_provider_default, $composer, 0);
                                }
                                $composer.endReplaceGroup();
                                SectionTextFieldKt.SectionTextField-izyzRew(strModelEntryDetailScreen$lambda$14, function2, (Modifier) null, strStringResource2, false, true, false, false, 0, new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, (Modifier) null, (Color) null, 0.0f, $composer, 805503024, 0, 130516);
                                Integer enteredTokens = StringsKt.toIntOrNull(StringsKt.trim(ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$14(this.$maxOutputTokensText$delegate)).toString());
                                Integer baseLimit = this.$baseModel.getMaxOutputTokens();
                                if (enteredTokens != null && baseLimit != null && enteredTokens.intValue() > baseLimit.intValue()) {
                                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.modeldetail_max_tokens_exceeds_warning, new Object[]{baseLimit}, $composer, 0), (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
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
                        public static final Unit invoke$lambda$2$lambda$1(MutableState $contextWindowText$delegate, String it) throws IOException {
                            Intrinsics.checkNotNullParameter(it, "it");
                            String $this$filterTo$iv$iv = it;
                            Appendable destination$iv$iv = new StringBuilder();
                            int length = $this$filterTo$iv$iv.length();
                            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                                if (Character.isDigit(element$iv$iv)) {
                                    destination$iv$iv.append(element$iv$iv);
                                }
                            }
                            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
                            ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$18($contextWindowText$delegate, $this$filter$iv);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MutableState $maxOutputTokensText$delegate, String it) throws IOException {
                            Intrinsics.checkNotNullParameter(it, "it");
                            String $this$filterTo$iv$iv = it;
                            Appendable destination$iv$iv = new StringBuilder();
                            int length = $this$filterTo$iv$iv.length();
                            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                                if (Character.isDigit(element$iv$iv)) {
                                    destination$iv$iv.append(element$iv$iv);
                                }
                            }
                            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
                            ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$15($maxOutputTokensText$delegate, $this$filter$iv);
                            return Unit.INSTANCE;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C217@11160L1993,217@11142L2011,252@13209L45,254@13333L48,251@13166L267:ModelEntryDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1077609057, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:217)");
                            }
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(922424257, true, new AnonymousClass1(this.$baseModel, this.$contextWindowText$delegate, this.$maxOutputTokensText$delegate), $composer, 54), $composer, 48, 1);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.modeldetail_thinking, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$20 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$20(this.$thinkingEnabled$delegate);
                            $composer.startReplaceGroup(-1733103429);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$thinkingEnabled$delegate;
                            final MutableState<Boolean> mutableState2 = this.$thinkingTouched$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$2$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, mutableState2, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zModelEntryDetailScreen$lambda$20, (Function1) it$iv, null, 0L, false, false, $composer, 12585984, 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $thinkingEnabled$delegate, MutableState $thinkingTouched$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$21($thinkingEnabled$delegate, it);
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$24($thinkingTouched$delegate, true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$3, reason: invalid class name */
                /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $isHidden$delegate;

                    AnonymousClass3(MutableState<Boolean> mutableState) {
                        this.$isHidden$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C265@13783L43,267@13898L17,264@13740L227:ModelEntryDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(432412768, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:264)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.model_entry_hidden, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$26 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$26(this.$isHidden$delegate);
                            $composer.startReplaceGroup(-1733085380);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$isHidden$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$3$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zModelEntryDetailScreen$lambda$26, (Function1) it$iv, null, 0L, false, false, $composer, 12585984, 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $isHidden$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$27($isHidden$delegate, it);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$4, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class C00264 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $audioInput$delegate;
                    final /* synthetic */ MutableState<Boolean> $imageInput$delegate;
                    final /* synthetic */ MutableState<Boolean> $inputModalitiesTouched$delegate;
                    final /* synthetic */ MutableState<Boolean> $pdfInput$delegate;
                    final /* synthetic */ MutableState<Boolean> $videoInput$delegate;

                    C00264(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
                        this.$imageInput$delegate = mutableState;
                        this.$inputModalitiesTouched$delegate = mutableState2;
                        this.$pdfInput$delegate = mutableState3;
                        this.$audioInput$delegate = mutableState4;
                        this.$videoInput$delegate = mutableState5;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C278@14310L48,280@14432L50,277@14267L230,283@14553L46,285@14671L48,282@14510L224,288@14790L48,290@14912L50,287@14747L230,293@15033L48,295@15155L50,292@14990L267:ModelEntryDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1942434593, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:277)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.modeldetail_image_input, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$34 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$34(this.$imageInput$delegate);
                            $composer.startReplaceGroup(-1733068259);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$imageInput$delegate;
                            final MutableState<Boolean> mutableState2 = this.$inputModalitiesTouched$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$4$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.C00264.invoke$lambda$1$lambda$0(mutableState, mutableState2, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zModelEntryDetailScreen$lambda$34, (Function1) it$iv, null, 0L, false, false, $composer, 3072, 242);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.modeldetail_pdf_input, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$37 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$37(this.$pdfInput$delegate);
                            $composer.startReplaceGroup(-1733060613);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState3 = this.$pdfInput$delegate;
                            final MutableState<Boolean> mutableState4 = this.$inputModalitiesTouched$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$4$$ExternalSyntheticLambda1
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.C00264.invoke$lambda$3$lambda$2(mutableState3, mutableState4, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource2, null, zModelEntryDetailScreen$lambda$37, (Function1) it$iv2, null, 0L, false, false, $composer, 3072, 242);
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.modeldetail_audio_input, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$40 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$40(this.$audioInput$delegate);
                            $composer.startReplaceGroup(-1733052899);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState5 = this.$audioInput$delegate;
                            final MutableState<Boolean> mutableState6 = this.$inputModalitiesTouched$delegate;
                            Object it$iv3 = $composer.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$4$$ExternalSyntheticLambda2
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.C00264.invoke$lambda$5$lambda$4(mutableState5, mutableState6, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource3, null, zModelEntryDetailScreen$lambda$40, (Function1) it$iv3, null, 0L, false, false, $composer, 3072, 242);
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.modeldetail_video_input, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$43 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$43(this.$videoInput$delegate);
                            $composer.startReplaceGroup(-1733045123);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState7 = this.$videoInput$delegate;
                            final MutableState<Boolean> mutableState8 = this.$inputModalitiesTouched$delegate;
                            Object it$iv4 = $composer.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$4$$ExternalSyntheticLambda3
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.C00264.invoke$lambda$7$lambda$6(mutableState7, mutableState8, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                                it$iv4 = value$iv4;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource4, null, zModelEntryDetailScreen$lambda$43, (Function1) it$iv4, null, 0L, false, false, $composer, 12585984, 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $imageInput$delegate, MutableState $inputModalitiesTouched$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$35($imageInput$delegate, it);
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$53($inputModalitiesTouched$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableState $pdfInput$delegate, MutableState $inputModalitiesTouched$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$38($pdfInput$delegate, it);
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$53($inputModalitiesTouched$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(MutableState $audioInput$delegate, MutableState $inputModalitiesTouched$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$41($audioInput$delegate, it);
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$53($inputModalitiesTouched$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$7$lambda$6(MutableState $videoInput$delegate, MutableState $inputModalitiesTouched$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$44($videoInput$delegate, it);
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$53($inputModalitiesTouched$delegate, true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$5, reason: invalid class name */
                /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $audioOutput$delegate;
                    final /* synthetic */ MutableState<Boolean> $imageOutput$delegate;
                    final /* synthetic */ MutableState<Boolean> $outputModalitiesTouched$delegate;

                    AnonymousClass5(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
                        this.$imageOutput$delegate = mutableState;
                        this.$outputModalitiesTouched$delegate = mutableState2;
                        this.$audioOutput$delegate = mutableState3;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C306@15602L49,308@15726L52,305@15559L234,311@15849L49,313@15973L52,310@15806L271:ModelEntryDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-842510878, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:305)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.modeldetail_image_output, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$46 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$46(this.$imageOutput$delegate);
                            $composer.startReplaceGroup(-1733026849);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$imageOutput$delegate;
                            final MutableState<Boolean> mutableState2 = this.$outputModalitiesTouched$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$5$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState, mutableState2, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, zModelEntryDetailScreen$lambda$46, (Function1) it$iv, null, 0L, false, false, $composer, 3072, 242);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.modeldetail_audio_output, $composer, 0);
                            boolean zModelEntryDetailScreen$lambda$49 = ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$49(this.$audioOutput$delegate);
                            $composer.startReplaceGroup(-1733018945);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState3 = this.$audioOutput$delegate;
                            final MutableState<Boolean> mutableState4 = this.$outputModalitiesTouched$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$5$$ExternalSyntheticLambda1
                                    public final Object invoke(Object obj) {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass5.invoke$lambda$3$lambda$2(mutableState3, mutableState4, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource2, null, zModelEntryDetailScreen$lambda$49, (Function1) it$iv2, null, 0L, false, false, $composer, 12585984, 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $imageOutput$delegate, MutableState $outputModalitiesTouched$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$47($imageOutput$delegate, it);
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$56($outputModalitiesTouched$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableState $audioOutput$delegate, MutableState $outputModalitiesTouched$delegate, boolean it) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$50($audioOutput$delegate, it);
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$56($outputModalitiesTouched$delegate, true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$6, reason: invalid class name */
                /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $showQuickTest$delegate;

                    AnonymousClass6(MutableState<Boolean> mutableState) {
                        this.$showQuickTest$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C323@16267L41,327@16454L24,322@16230L263:ModelEntryDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(667510947, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:322)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.quicktest_button, $composer, 0);
                            ImageVector bolt = BoltKt.getBolt(Icons.Outlined.INSTANCE);
                            $composer.startReplaceGroup(-1733003581);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$showQuickTest$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$6$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource, null, bolt, 0L, (Function0) it$iv, false, false, 0L, null, 0.0f, null, $composer, 1794048, 0, 1930);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $showQuickTest$delegate) {
                        ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$30($showQuickTest$delegate, true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$7, reason: invalid class name */
                /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ ModelEntry $entry;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ ProviderRepository $providerRepository;

                    AnonymousClass7(ProviderRepository providerRepository, ModelEntry modelEntry, Function0<Unit> function0) {
                        this.$providerRepository = providerRepository;
                        this.$entry = modelEntry;
                        this.$onBack = function0;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C337@16842L53,338@16944L11,341@17075L171,336@16801L464:ModelEntryDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(572356547, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous>.<anonymous> (ModelEntryDetailScreen.kt:336)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.model_entry_reset_to_default, $composer, 0);
                            long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU();
                            $composer.startReplaceGroup(-1732983562);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$entry) | $composer.changed(this.$onBack);
                            final ProviderRepository providerRepository = this.$providerRepository;
                            final ModelEntry modelEntry = this.$entry;
                            final Function0<Unit> function0 = this.$onBack;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$4$7$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return ModelEntryDetailScreenKt.AnonymousClass4.AnonymousClass7.invoke$lambda$1$lambda$0(providerRepository, modelEntry, function0);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource, null, null, 0L, (Function0) it$iv, false, false, j, null, 0.0f, null, $composer, 1769472, 0, 1806);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ModelEntry $entry, Function0 $onBack) {
                        $providerRepository.updateEntry($entry.copy((233 & 1) != 0 ? $entry.providerInstanceId : null, (233 & 2) != 0 ? $entry.baseModel : null, (233 & 4) != 0 ? $entry.overrides : new ModelOverrides((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null), (233 & 8) != 0 ? $entry.isCustom : false, (233 & 16) != 0 ? $entry.isHidden : false, (233 & 32) != 0 ? $entry.uuid : null, (233 & 64) != 0 ? $entry.userModifiedAt : null, (233 & 128) != 0 ? $entry.absentSince : null));
                        $onBack.invoke();
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, 100691376, 224);
            if (ModelEntryDetailScreen$lambda$29(showQuickTest$delegate)) {
                $composer2.startReplaceGroup(1357690310);
                ComposerKt.sourceInformation($composer2, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                Object it$iv18 = $composer2.rememberedValue();
                if (it$iv18 == Composer.Companion.getEmpty()) {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$58$lambda$57(showQuickTest$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv18);
                    it$iv18 = value$iv18;
                }
                $composer2.endReplaceGroup();
                QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv18, $composer2, (($dirty2 >> 3) & 112) | 384);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$59(instanceId, entryId, providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ProviderConfig ModelEntryDetailScreen$lambda$0(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelEntryDetailScreen$lambda$5(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelEntryDetailScreen$lambda$8(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$11(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelEntryDetailScreen$lambda$14(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$15(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelEntryDetailScreen$lambda$17(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$18(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$20(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$23(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$26(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$27(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ModelEntryDetailScreen$lambda$29(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$34(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$37(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$38(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$40(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$43(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$44(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$46(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$49(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$52(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$53(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelEntryDetailScreen$lambda$55(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelEntryDetailScreen$lambda$56(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $audioInput$delegate;
        final /* synthetic */ MutableState<Boolean> $audioOutput$delegate;
        final /* synthetic */ LLMModel $baseModel;
        final /* synthetic */ MutableState<String> $contextWindowText$delegate;
        final /* synthetic */ MutableState<String> $displayName$delegate;
        final /* synthetic */ MutableState<Boolean> $displayNameTouched$delegate;
        final /* synthetic */ ModelEntry $entry;
        final /* synthetic */ MutableState<Boolean> $imageInput$delegate;
        final /* synthetic */ MutableState<Boolean> $imageOutput$delegate;
        final /* synthetic */ MutableState<Boolean> $inputModalitiesTouched$delegate;
        final /* synthetic */ MutableState<Boolean> $isHidden$delegate;
        final /* synthetic */ MutableState<String> $maxOutputTokensText$delegate;
        final /* synthetic */ MutableState<String> $modelId$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ MutableState<Boolean> $outputModalitiesTouched$delegate;
        final /* synthetic */ ModelOverrides $overrides;
        final /* synthetic */ MutableState<Boolean> $pdfInput$delegate;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ MutableState<Boolean> $thinkingEnabled$delegate;
        final /* synthetic */ MutableState<Boolean> $thinkingTouched$delegate;
        final /* synthetic */ MutableState<Boolean> $videoInput$delegate;

        AnonymousClass2(ModelOverrides modelOverrides, ModelEntry modelEntry, LLMModel lLMModel, ProviderRepository providerRepository, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, MutableState<Boolean> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<Boolean> mutableState11, MutableState<Boolean> mutableState12, MutableState<Boolean> mutableState13, MutableState<Boolean> mutableState14, MutableState<String> mutableState15, MutableState<Boolean> mutableState16) {
            this.$overrides = modelOverrides;
            this.$entry = modelEntry;
            this.$baseModel = lLMModel;
            this.$providerRepository = providerRepository;
            this.$onBack = function0;
            this.$imageInput$delegate = mutableState;
            this.$pdfInput$delegate = mutableState2;
            this.$audioInput$delegate = mutableState3;
            this.$videoInput$delegate = mutableState4;
            this.$imageOutput$delegate = mutableState5;
            this.$audioOutput$delegate = mutableState6;
            this.$displayName$delegate = mutableState7;
            this.$displayNameTouched$delegate = mutableState8;
            this.$maxOutputTokensText$delegate = mutableState9;
            this.$contextWindowText$delegate = mutableState10;
            this.$thinkingEnabled$delegate = mutableState11;
            this.$thinkingTouched$delegate = mutableState12;
            this.$inputModalitiesTouched$delegate = mutableState13;
            this.$outputModalitiesTouched$delegate = mutableState14;
            this.$modelId$delegate = mutableState15;
            this.$isHidden$delegate = mutableState16;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C136@6838L2456,135@6799L2614:ModelEntryDetailScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-980456850, $changed, -1, "com.openminis.app.ui.settings.ModelEntryDetailScreen.<anonymous> (ModelEntryDetailScreen.kt:135)");
                }
                $composer.startReplaceGroup(77073988);
                ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$overrides) | $composer.changedInstance(this.$entry) | $composer.changedInstance(this.$baseModel) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$onBack);
                final ModelOverrides modelOverrides = this.$overrides;
                final ModelEntry modelEntry = this.$entry;
                final LLMModel lLMModel = this.$baseModel;
                final ProviderRepository providerRepository = this.$providerRepository;
                final Function0<Unit> function0 = this.$onBack;
                final MutableState<Boolean> mutableState = this.$imageInput$delegate;
                final MutableState<Boolean> mutableState2 = this.$pdfInput$delegate;
                final MutableState<Boolean> mutableState3 = this.$audioInput$delegate;
                final MutableState<Boolean> mutableState4 = this.$videoInput$delegate;
                final MutableState<Boolean> mutableState5 = this.$imageOutput$delegate;
                final MutableState<Boolean> mutableState6 = this.$audioOutput$delegate;
                final MutableState<String> mutableState7 = this.$displayName$delegate;
                final MutableState<Boolean> mutableState8 = this.$displayNameTouched$delegate;
                final MutableState<String> mutableState9 = this.$maxOutputTokensText$delegate;
                final MutableState<String> mutableState10 = this.$contextWindowText$delegate;
                final MutableState<Boolean> mutableState11 = this.$thinkingEnabled$delegate;
                final MutableState<Boolean> mutableState12 = this.$thinkingTouched$delegate;
                final MutableState<Boolean> mutableState13 = this.$inputModalitiesTouched$delegate;
                final MutableState<Boolean> mutableState14 = this.$outputModalitiesTouched$delegate;
                final MutableState<String> mutableState15 = this.$modelId$delegate;
                final MutableState<Boolean> mutableState16 = this.$isHidden$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelEntryDetailScreenKt$ModelEntryDetailScreen$2$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ModelEntryDetailScreenKt.AnonymousClass2.invoke$lambda$3$lambda$2(modelOverrides, modelEntry, lLMModel, providerRepository, function0, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableState16);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelEntryDetailScreenKt.INSTANCE.m262getLambda1$app_githubDebug(), $composer, 805306416, 508);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(ModelOverrides $overrides, ModelEntry $entry, LLMModel $baseModel, ProviderRepository $providerRepository, Function0 $onBack, MutableState $imageInput$delegate, MutableState $pdfInput$delegate, MutableState $audioInput$delegate, MutableState $videoInput$delegate, MutableState $imageOutput$delegate, MutableState $audioOutput$delegate, MutableState $displayName$delegate, MutableState $displayNameTouched$delegate, MutableState $maxOutputTokensText$delegate, MutableState $contextWindowText$delegate, MutableState $thinkingEnabled$delegate, MutableState $thinkingTouched$delegate, MutableState $inputModalitiesTouched$delegate, MutableState $outputModalitiesTouched$delegate, MutableState $modelId$delegate, MutableState $isHidden$delegate) {
            List $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240 = CollectionsKt.createListBuilder();
            if (ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$34($imageInput$delegate)) {
                $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240.add("image");
            }
            if (ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$37($pdfInput$delegate)) {
                $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240.add("pdf");
            }
            if (ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$40($audioInput$delegate)) {
                $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240.add("audio");
            }
            if (ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$43($videoInput$delegate)) {
                $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240.add("video");
            }
            List newInputs = CollectionsKt.build($this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240);
            List $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u241 = CollectionsKt.createListBuilder();
            if (ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$46($imageOutput$delegate)) {
                $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u241.add("image");
            }
            if (ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$49($audioOutput$delegate)) {
                $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u241.add("audio");
            }
            List newOutputs = CollectionsKt.build($this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u241);
            ModelOverrides newOverrides = ModelEntryDetailScreenKt.buildModelOverrides($overrides, ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$8($displayName$delegate), ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$11($displayNameTouched$delegate), ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$14($maxOutputTokensText$delegate), ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$17($contextWindowText$delegate), ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$20($thinkingEnabled$delegate), ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$23($thinkingTouched$delegate), newInputs, ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$52($inputModalitiesTouched$delegate), newOutputs, ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$55($outputModalitiesTouched$delegate));
            ModelEntry updated = $entry.isCustom() ? $entry.copy((233 & 1) != 0 ? $entry.providerInstanceId : null, (233 & 2) != 0 ? $entry.baseModel : $baseModel.copy((13311 & 1) != 0 ? $baseModel.id : ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$5($modelId$delegate), (13311 & 2) != 0 ? $baseModel.displayName : null, (13311 & 4) != 0 ? $baseModel.provider : null, (13311 & 8) != 0 ? $baseModel.contextWindow : null, (13311 & 16) != 0 ? $baseModel.maxOutputTokens : null, (13311 & 32) != 0 ? $baseModel.limitsReportedByEndpoint : null, (13311 & 64) != 0 ? $baseModel.supportsReasoning : null, (13311 & 128) != 0 ? $baseModel.interleavedReasoningField : null, (13311 & 256) != 0 ? $baseModel.reasoningEffortValues : null, (13311 & 512) != 0 ? $baseModel.declaresNoEffortTiers : null, (13311 & 1024) != 0 ? $baseModel.inputModalities : null, (13311 & 2048) != 0 ? $baseModel.outputModalities : null, (13311 & HeadlessRenderHost.MAX_EDGE_PX) != 0 ? $baseModel.voiceRole : null, (13311 & ResourceWatermark.TASK_SCAN_CAP) != 0 ? $baseModel.serviceTiers : null), (233 & 4) != 0 ? $entry.overrides : newOverrides, (233 & 8) != 0 ? $entry.isCustom : false, (233 & 16) != 0 ? $entry.isHidden : ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$26($isHidden$delegate), (233 & 32) != 0 ? $entry.uuid : null, (233 & 64) != 0 ? $entry.userModifiedAt : null, (233 & 128) != 0 ? $entry.absentSince : null) : $entry.copy((233 & 1) != 0 ? $entry.providerInstanceId : null, (233 & 2) != 0 ? $entry.baseModel : null, (233 & 4) != 0 ? $entry.overrides : newOverrides, (233 & 8) != 0 ? $entry.isCustom : false, (233 & 16) != 0 ? $entry.isHidden : ModelEntryDetailScreenKt.ModelEntryDetailScreen$lambda$26($isHidden$delegate), (233 & 32) != 0 ? $entry.uuid : null, (233 & 64) != 0 ? $entry.userModifiedAt : null, (233 & 128) != 0 ? $entry.absentSince : null);
            $providerRepository.updateEntry(updated);
            $onBack.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelEntryDetailScreen$lambda$58$lambda$57(MutableState $showQuickTest$delegate) {
        ModelEntryDetailScreen$lambda$30($showQuickTest$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    public static final ModelOverrides buildModelOverrides(ModelOverrides existing, String displayNameText, boolean displayNameTouched, String maxOutputTokensText, String contextWindowText, boolean thinkingEnabled, boolean thinkingTouched, List<String> list, boolean inputModalitiesTouched, List<String> list2, boolean outputModalitiesTouched) {
        String displayName;
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(existing, "existing");
        Intrinsics.checkNotNullParameter(displayNameText, "displayNameText");
        Intrinsics.checkNotNullParameter(maxOutputTokensText, "maxOutputTokensText");
        Intrinsics.checkNotNullParameter(contextWindowText, "contextWindowText");
        Intrinsics.checkNotNullParameter(list, "inputModalities");
        Intrinsics.checkNotNullParameter(list2, "outputModalities");
        if (displayNameTouched) {
            String it = StringsKt.trim(displayNameText).toString();
            displayName = it.length() > 0 ? it : null;
        } else {
            displayName = existing.getDisplayName();
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim(maxOutputTokensText).toString());
        if (intOrNull != null) {
            int it2 = intOrNull.intValue();
            int it3 = it2 > 0 ? 1 : 0;
            if (it3 != 0) {
                num = intOrNull;
            } else {
                num = null;
            }
        } else {
            num = null;
        }
        Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.trim(contextWindowText).toString());
        if (intOrNull2 != null) {
            int it4 = intOrNull2.intValue();
            if (it4 > 0) {
                num2 = intOrNull2;
            } else {
                num2 = null;
            }
        } else {
            num2 = null;
        }
        return new ModelOverrides(displayName, num, num2, thinkingTouched ? Boolean.valueOf(thinkingEnabled) : existing.getSupportsReasoning(), inputModalitiesTouched ? list : existing.getInputModalities(), outputModalitiesTouched ? list2 : existing.getOutputModalities(), existing.getMaxThinkingLevel(), existing.getTemperature(), existing.getTopP(), existing.getCustomHeaders(), existing.getExtraBodyParams());
    }
}
