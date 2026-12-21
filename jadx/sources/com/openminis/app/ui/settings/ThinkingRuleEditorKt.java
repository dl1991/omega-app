package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.BrowserTabPoolRegistry;
import com.openminis.app.browser.HeadlessRenderHost;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.provider.thinking.ReasoningEchoPolicy;
import com.openminis.app.provider.thinking.ThinkingResolveContext;
import com.openminis.app.provider.thinking.ThinkingRule;
import com.openminis.app.provider.thinking.ThinkingRuleResolver;
import com.openminis.app.provider.thinking.ThinkingWireFormat;
import com.openminis.app.ui.components.MinisButtonKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ThinkingRuleEditor.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002\u001a\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002\u001a\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\bH\u0002\u001a\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\b\u001a\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r\u001a,\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0017\u001a\u00020\u000b¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u001bX\u008a\u008e\u0002"}, d2 = {"ThinkingRuleEditorDialog", "", "request", "Lcom/openminis/app/ui/settings/ThinkingRuleEditorRequest;", "onDismiss", "Lkotlin/Function0;", "onSave", "Lkotlin/Function1;", "Lcom/openminis/app/provider/thinking/ThinkingRule;", "(Lcom/openminis/app/ui/settings/ThinkingRuleEditorRequest;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "formatOffValue", "", "fmt", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "formatPath", "previewJson", "rule", "ruleScopeSummary", "wireFormatSummary", "resolveHitDescription", "custom", "", "builtIns", "sampleModelId", "app_githubDebug", "label", "allModels", "", "pattern", "choice", "Lcom/openminis/app/ui/settings/FormatChoice;", "sendOffValue", "offValue", "path", "highValue", "formatMenuOpen"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ThinkingRuleEditorKt {

    /* JADX INFO: compiled from: ThinkingRuleEditor.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FormatChoice.values().length];
            try {
                iArr[FormatChoice.OMIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FormatChoice.REASONING_EFFORT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FormatChoice.REASONING_EFFORT_NESTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[FormatChoice.BOOLEAN_TOGGLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[FormatChoice.EXTRA_BODY_TOGGLE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[FormatChoice.DEEPSEEK_SIBLING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[FormatChoice.QWEN_DUAL.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[FormatChoice.CUSTOM_PATH.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingRuleEditorDialog$lambda$32(ThinkingRuleEditorRequest thinkingRuleEditorRequest, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ThinkingRuleEditorDialog(thinkingRuleEditorRequest, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ThinkingRuleEditorDialog(final ThinkingRuleEditorRequest request, final Function0<Unit> function0, final Function1<? super ThinkingRule, Unit> function1, Composer $composer, final int $changed) {
        String str;
        String lowerCase;
        String strStringResource;
        boolean z;
        String strStringResource2;
        Composer $composer2;
        String string;
        String str2;
        Map values;
        String pattern;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onSave");
        Composer $composer3 = $composer.startRestartGroup(1703547086);
        ComposerKt.sourceInformation($composer3, "C(ThinkingRuleEditorDialog)P(2)61@2589L39,62@2650L71,63@2741L104,66@2864L63,68@2998L68,69@3087L66,70@3170L62,71@3254L131,74@3412L34,296@14988L181,301@15195L109,132@6470L206,139@6693L8269,130@6403L8908:ThinkingRuleEditor.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(request) : $composer3.changedInstance(request) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1703547086, $dirty2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog (ThinkingRuleEditor.kt:59)");
            }
            ThinkingRule seed = request.getSeed();
            $composer3.startReplaceGroup(1552165167);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(seed.getLabel(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState label$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552167151);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(seed.getScope() instanceof ThinkingRule.Scope.AllModels), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState allModels$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552170096);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                ThinkingRule.Scope.ModelPattern scope = seed.getScope();
                ThinkingRule.Scope.ModelPattern modelPattern = scope instanceof ThinkingRule.Scope.ModelPattern ? scope : null;
                if (modelPattern == null || (pattern = modelPattern.getPattern()) == null) {
                    pattern = "";
                }
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(pattern, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState pattern$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552173991);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(FormatChoice.INSTANCE.from(seed.getWireFormat()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            MutableState choice$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552178284);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(formatOffValue(seed.getWireFormat()) != null), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv5 = mutableStateMutableStateOf$default2;
            }
            MutableState sendOffValue$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552181130);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                String offValue = formatOffValue(seed.getWireFormat());
                if (offValue == null) {
                    offValue = "";
                }
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(offValue, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv6 = mutableStateMutableStateOf$default3;
            }
            MutableState offValue$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552183782);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                String path = formatPath(seed.getWireFormat());
                if (path == null) {
                    path = "";
                }
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default(path, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv7 = mutableStateMutableStateOf$default4;
            }
            MutableState path$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552186539);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                ThinkingWireFormat.CustomPath wireFormat = seed.getWireFormat();
                ThinkingWireFormat.CustomPath customPath = wireFormat instanceof ThinkingWireFormat.CustomPath ? wireFormat : null;
                if (customPath == null || (values = customPath.getValues()) == null || (str2 = (String) values.get(ThinkingLevel.HIGH)) == null) {
                    str2 = "";
                }
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default(str2, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default5);
                it$iv8 = mutableStateMutableStateOf$default5;
            }
            MutableState highValue$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1552191498);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                str = null;
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv9 = value$iv4;
            } else {
                str = null;
            }
            MutableState formatMenuOpen$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            Set reservedRoots = SetsKt.setOf(new String[]{"messages", "model", "stream", "stream_options", "tools", "tool_choice", "n", "functions", "function_call", "response_format"});
            boolean isCustom = ThinkingRuleEditorDialog$lambda$10(choice$delegate) == FormatChoice.CUSTOM_PATH;
            String str3 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(ThinkingRuleEditorDialog$lambda$19(path$delegate), new String[]{"."}, false, 0, 6, (Object) null));
            if (str3 == null || (string = StringsKt.trim(str3).toString()) == null) {
                lowerCase = str;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            String pathRoot = lowerCase != null ? lowerCase : "";
            if (!isCustom) {
                $composer3.startReplaceGroup(875515349);
                $composer3.endReplaceGroup();
                strStringResource = str;
            } else if (StringsKt.isBlank(ThinkingRuleEditorDialog$lambda$19(path$delegate))) {
                $composer3.startReplaceGroup(1552264131);
                ComposerKt.sourceInformation($composer3, "113@5681L59");
                strStringResource = StringResources_androidKt.stringResource(R.string.thinking_rules_error_path_required, $composer3, 0);
                $composer3.endReplaceGroup();
            } else if (reservedRoots.contains(pathRoot)) {
                $composer3.startReplaceGroup(1552267245);
                ComposerKt.sourceInformation($composer3, "114@5778L69");
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.thinking_rules_error_path_reserved, new Object[]{pathRoot}, $composer3, 0);
                $composer3.endReplaceGroup();
                strStringResource = strStringResource3;
            } else {
                $composer3.startReplaceGroup(875727637);
                $composer3.endReplaceGroup();
                strStringResource = str;
            }
            String pathError = strStringResource;
            $composer3.startReplaceGroup(1552271603);
            ComposerKt.sourceInformation($composer3, "118@5950L60");
            String strStringResource4 = (isCustom && StringsKt.isBlank(ThinkingRuleEditorDialog$lambda$22(highValue$delegate))) ? StringResources_androidKt.stringResource(R.string.thinking_rules_error_value_required, $composer3, 0) : str;
            $composer3.endReplaceGroup();
            String valueError = strStringResource4;
            $composer3.startReplaceGroup(1552276438);
            ComposerKt.sourceInformation($composer3, "121@6128L64");
            if (isCustom && ThinkingRuleEditorDialog$lambda$13(sendOffValue$delegate) && StringsKt.isBlank(ThinkingRuleEditorDialog$lambda$16(offValue$delegate))) {
                z = false;
                strStringResource2 = StringResources_androidKt.stringResource(R.string.thinking_rules_error_off_value_required, $composer3, 0);
            } else {
                z = false;
                strStringResource2 = str;
            }
            $composer3.endReplaceGroup();
            String offValueError = strStringResource2;
            boolean isValid = (StringsKt.isBlank(ThinkingRuleEditorDialog$lambda$1(label$delegate)) || !((ThinkingRuleEditorDialog$lambda$4(allModels$delegate) || !StringsKt.isBlank(ThinkingRuleEditorDialog$lambda$7(pattern$delegate))) && pathError == null && valueError == null && offValueError == null)) ? z : true;
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1308528918, true, new AnonymousClass1(isValid, function1, allModels$delegate, pattern$delegate, choice$delegate, sendOffValue$delegate, offValue$delegate, path$delegate, highValue$delegate, label$delegate), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1975910808, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt.ThinkingRuleEditorDialog.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C302@15209L85:ThinkingRuleEditor.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1975910808, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous> (ThinkingRuleEditor.kt:302)");
                    }
                    MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m480getLambda2$app_githubDebug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1651674598, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt.ThinkingRuleEditorDialog.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C134@6506L145,133@6484L182:ThinkingRuleEditor.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1651674598, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous> (ThinkingRuleEditor.kt:133)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(request.isNew() ? R.string.thinking_rules_new_rule : R.string.thinking_rules_edit_rule, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(829499995, true, new AnonymousClass4(pathError, valueError, offValueError, label$delegate, allModels$delegate, pattern$delegate, formatMenuOpen$delegate, choice$delegate, sendOffValue$delegate, offValue$delegate, path$delegate, highValue$delegate), $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty2 >> 3) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$32(request, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ThinkingRuleEditorDialog$lambda$1(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$2(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ThinkingRuleEditorDialog$lambda$4(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ThinkingRuleEditorDialog$lambda$7(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$8(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FormatChoice ThinkingRuleEditorDialog$lambda$10(MutableState<FormatChoice> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (FormatChoice) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ThinkingRuleEditorDialog$lambda$13(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ThinkingRuleEditorDialog$lambda$16(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$17(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ThinkingRuleEditorDialog$lambda$19(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$20(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ThinkingRuleEditorDialog$lambda$22(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$23(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ThinkingRuleEditorDialog$lambda$25(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRuleEditorDialog$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final ThinkingWireFormat ThinkingRuleEditorDialog$buildWireFormat(MutableState<FormatChoice> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5) throws NoWhenBranchMatchedException {
        String str = null;
        switch (WhenMappings.$EnumSwitchMapping$0[ThinkingRuleEditorDialog$lambda$10(mutableState).ordinal()]) {
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                return ThinkingWireFormat.OmitEverything.INSTANCE;
            case 2:
                if (ThinkingRuleEditorDialog$lambda$13(mutableState2)) {
                    String strThinkingRuleEditorDialog$lambda$16 = ThinkingRuleEditorDialog$lambda$16(mutableState3);
                    if (!StringsKt.isBlank(strThinkingRuleEditorDialog$lambda$16)) {
                        str = strThinkingRuleEditorDialog$lambda$16;
                    }
                    str = str;
                }
                return new ThinkingWireFormat.ReasoningEffort(str);
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                if (ThinkingRuleEditorDialog$lambda$13(mutableState2)) {
                    String strThinkingRuleEditorDialog$lambda$17 = ThinkingRuleEditorDialog$lambda$16(mutableState3);
                    if (!StringsKt.isBlank(strThinkingRuleEditorDialog$lambda$17)) {
                        str = strThinkingRuleEditorDialog$lambda$17;
                    }
                    str = str;
                }
                return new ThinkingWireFormat.ReasoningEffortNested(str);
            case 4:
                String strThinkingRuleEditorDialog$lambda$19 = ThinkingRuleEditorDialog$lambda$19(mutableState4);
                if (StringsKt.isBlank(strThinkingRuleEditorDialog$lambda$19)) {
                    strThinkingRuleEditorDialog$lambda$19 = "thinking";
                }
                return new ThinkingWireFormat.BooleanToggle(strThinkingRuleEditorDialog$lambda$19);
            case 5:
                String strThinkingRuleEditorDialog$lambda$110 = ThinkingRuleEditorDialog$lambda$19(mutableState4);
                if (StringsKt.isBlank(strThinkingRuleEditorDialog$lambda$110)) {
                    strThinkingRuleEditorDialog$lambda$110 = "thinking.enabled";
                }
                return new ThinkingWireFormat.ExtraBodyToggle(strThinkingRuleEditorDialog$lambda$110);
            case BrowserTabPool.MAX_TABS_WITH_AGENTS /* 6 */:
                return ThinkingWireFormat.DeepSeekSibling.INSTANCE;
            case 7:
                return ThinkingWireFormat.QwenDual.INSTANCE;
            case BrowserTabPoolRegistry.GLOBAL_TAB_CAP /* 8 */:
                String strThinkingRuleEditorDialog$lambda$111 = ThinkingRuleEditorDialog$lambda$19(mutableState4);
                Map mapMapOf = !StringsKt.isBlank(ThinkingRuleEditorDialog$lambda$22(mutableState5)) ? MapsKt.mapOf(TuplesKt.to(ThinkingLevel.HIGH, ThinkingRuleEditorDialog$lambda$22(mutableState5))) : MapsKt.emptyMap();
                if (ThinkingRuleEditorDialog$lambda$13(mutableState2)) {
                    String strThinkingRuleEditorDialog$lambda$18 = ThinkingRuleEditorDialog$lambda$16(mutableState3);
                    if (!StringsKt.isBlank(strThinkingRuleEditorDialog$lambda$18)) {
                        str = strThinkingRuleEditorDialog$lambda$18;
                    }
                    str = str;
                }
                return new ThinkingWireFormat.CustomPath(strThinkingRuleEditorDialog$lambda$111, mapMapOf, str);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThinkingRule ThinkingRuleEditorDialog$buildRule(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<FormatChoice> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8) {
        return new ThinkingRule(ThinkingRule.Kind.CUSTOM, (ThinkingRule.Scope) (ThinkingRuleEditorDialog$lambda$4(mutableState) ? ThinkingRule.Scope.AllModels.INSTANCE : new ThinkingRule.Scope.ModelPattern(StringsKt.trim(ThinkingRuleEditorDialog$lambda$7(mutableState2)).toString())), ThinkingRuleEditorDialog$buildWireFormat(mutableState3, mutableState4, mutableState5, mutableState6, mutableState7), (ReasoningEchoPolicy) null, StringsKt.trim(ThinkingRuleEditorDialog$lambda$1(mutableState8)).toString(), (String) null, 40, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: ThinkingRuleEditor.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $allModels$delegate;
        final /* synthetic */ MutableState<FormatChoice> $choice$delegate;
        final /* synthetic */ MutableState<Boolean> $formatMenuOpen$delegate;
        final /* synthetic */ MutableState<String> $highValue$delegate;
        final /* synthetic */ MutableState<String> $label$delegate;
        final /* synthetic */ MutableState<String> $offValue$delegate;
        final /* synthetic */ String $offValueError;
        final /* synthetic */ MutableState<String> $path$delegate;
        final /* synthetic */ String $pathError;
        final /* synthetic */ MutableState<String> $pattern$delegate;
        final /* synthetic */ MutableState<Boolean> $sendOffValue$delegate;
        final /* synthetic */ String $valueError;

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$WhenMappings */
        /* JADX INFO: compiled from: ThinkingRuleEditor.kt */
        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FormatChoice.values().length];
                try {
                    iArr[FormatChoice.REASONING_EFFORT.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[FormatChoice.REASONING_EFFORT_NESTED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[FormatChoice.BOOLEAN_TOGGLE.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[FormatChoice.EXTRA_BODY_TOGGLE.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[FormatChoice.CUSTOM_PATH.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass4(String str, String str2, String str3, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<FormatChoice> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9) {
            this.$pathError = str;
            this.$valueError = str2;
            this.$offValueError = str3;
            this.$label$delegate = mutableState;
            this.$allModels$delegate = mutableState2;
            this.$pattern$delegate = mutableState3;
            this.$formatMenuOpen$delegate = mutableState4;
            this.$choice$delegate = mutableState5;
            this.$sendOffValue$delegate = mutableState6;
            this.$offValue$delegate = mutableState7;
            this.$path$delegate = mutableState8;
            this.$highValue$delegate = mutableState9;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            final MutableState<Boolean> mutableState;
            final MutableState<String> mutableState2;
            Function0 factory$iv$iv$iv4;
            int i;
            Function2 function2RememberComposableLambda;
            final MutableState<String> mutableState3;
            int i2;
            Function2 function2RememberComposableLambda2;
            final MutableState<String> mutableState4;
            Function0 factory$iv$iv$iv5;
            int i3;
            Function2 function2RememberComposableLambda3;
            ComposerKt.sourceInformation($composer, "C140@6749L21,140@6707L8245:ThinkingRuleEditor.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(829499995, $changed, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous> (ThinkingRuleEditor.kt:140)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            final String it = this.$pathError;
            final String it2 = this.$valueError;
            final String it3 = this.$offValueError;
            final MutableState<String> mutableState5 = this.$label$delegate;
            final MutableState<Boolean> mutableState6 = this.$allModels$delegate;
            final MutableState<String> mutableState7 = this.$pattern$delegate;
            final MutableState<Boolean> mutableState8 = this.$formatMenuOpen$delegate;
            final MutableState<FormatChoice> mutableState9 = this.$choice$delegate;
            MutableState<Boolean> mutableState10 = this.$sendOffValue$delegate;
            MutableState<String> mutableState11 = this.$offValue$delegate;
            MutableState<String> mutableState12 = this.$path$delegate;
            MutableState<String> mutableState13 = this.$highValue$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            MutableState<String> mutableState14 = mutableState13;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1642115490, "C144@6905L14,142@6815L307,149@7139L30,152@7217L432,174@8345L30,178@8467L52,179@8563L10,180@8629L11,177@8441L235,182@8693L637,196@9373L37,197@9454L10,198@9518L11,195@9347L218,282@14324L30,284@14397L55,285@14496L10,286@14562L11,283@14371L238,290@14727L10,292@14897L21,288@14626L312:ThinkingRuleEditor.kt#jsbuih");
            String strThinkingRuleEditorDialog$lambda$1 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$1(mutableState5);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer.startReplaceGroup(1854081556);
            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object value$iv = $composer.rememberedValue();
            if (value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$1$lambda$0(mutableState5, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strThinkingRuleEditorDialog$lambda$1, (Function1) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m481getLambda3$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
            SpacerKt.Spacer(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 1, (Object) null);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            final MutableState<String> mutableState15 = mutableState12;
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv7;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i7 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -457701432, "C157@7486L50,157@7481L56,158@7612L18,158@7558L73:ThinkingRuleEditor.kt#jsbuih");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_rules_all_models, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            boolean zThinkingRuleEditorDialog$lambda$4 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$4(mutableState6);
            $composer.startReplaceGroup(1509260151);
            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object value$iv2 = $composer.rememberedValue();
            if (value$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$4$lambda$3$lambda$2(mutableState6, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsSwitch(zThinkingRuleEditorDialog$lambda$4, (Function1) value$iv2, null, false, null, $composer, 48, 28);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(1854106556);
            ComposerKt.sourceInformation($composer, "163@7804L16,161@7704L339,169@8094L49,170@8191L10,171@8259L11,168@8064L246");
            if (!ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$4(mutableState6)) {
                String strThinkingRuleEditorDialog$lambda$7 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$7(mutableState7);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(1854110326);
                ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj) {
                            return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$6$lambda$5(mutableState7, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strThinkingRuleEditorDialog$lambda$7, (Function1) it$iv, modifierFillMaxWidth$default2, false, false, (TextStyle) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m482getLambda4$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_rules_glob_hint, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_rules_what_to_send, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv8;
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv8;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i9 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -456456720, "C183@8748L25,183@8775L85,183@8722L138,186@8940L26,186@8968L344,186@8881L431:ThinkingRuleEditor.kt#jsbuih");
            $composer.startReplaceGroup(1509296510);
            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object value$iv4 = $composer.rememberedValue();
            if (value$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$11$lambda$8$lambda$7(mutableState8);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) value$iv4, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(187520806, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$4$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope $this$MinisTextButton, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$MinisTextButton, "$this$MinisTextButton");
                    ComposerKt.sourceInformation($composer2, "C184@8806L31,184@8801L37:ThinkingRuleEditor.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(187520806, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ThinkingRuleEditor.kt:184)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$10(mutableState9).getTitleRes(), $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 805306374, 510);
            boolean zThinkingRuleEditorDialog$lambda$25 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$25(mutableState8);
            $composer.startReplaceGroup(1509302655);
            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$11$lambda$10$lambda$9(mutableState8);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv2 = value$iv5;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenu-IlH_yew(zThinkingRuleEditorDialog$lambda$25, (Function0) it$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1221943404, true, new ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$4$4(mutableState9, mutableState8), $composer, 54), $composer, 48, 48, 2044);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$10(mutableState9).getExplanationRes(), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            switch (WhenMappings.$EnumSwitchMapping$0[ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$10(mutableState9).ordinal()]) {
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                case 2:
                    mutableState = mutableState10;
                    mutableState2 = mutableState11;
                    $composer.startReplaceGroup(1644784155);
                    ComposerKt.sourceInformation($composer, "204@9753L493,215@10436L17,213@10319L385");
                    Modifier modifier$iv$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null);
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv4 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                    Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv9;
                        $composer.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv9;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    int i11 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -455150442, "C209@10057L54,209@10052L60,210@10198L21,210@10141L79:ThinkingRuleEditor.kt#jsbuih");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_rules_send_off_value, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                    boolean zThinkingRuleEditorDialog$lambda$13 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$13(mutableState);
                    $composer.startReplaceGroup(1509342906);
                    ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                    Object value$iv6 = $composer.rememberedValue();
                    if (value$iv6 == Composer.Companion.getEmpty()) {
                        value$iv6 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda9
                            public final Object invoke(Object obj) {
                                return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$14$lambda$13$lambda$12(mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv6);
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.SettingsSwitch(zThinkingRuleEditorDialog$lambda$13, (Function1) value$iv6, null, false, null, $composer, 48, 28);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$13(mutableState)) {
                        String strThinkingRuleEditorDialog$lambda$16 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$16(mutableState2);
                        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(1854194551);
                        ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                        Object it$iv3 = $composer.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda10
                                public final Object invoke(Object obj) {
                                    return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$16$lambda$15(mutableState2, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv7);
                            it$iv3 = value$iv7;
                        }
                        $composer.endReplaceGroup();
                        OutlinedTextFieldKt.OutlinedTextField(strThinkingRuleEditorDialog$lambda$16, (Function1) it$iv3, modifierFillMaxWidth$default3, false, false, (TextStyle) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m483getLambda5$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                    }
                    $composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    break;
                case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                case 4:
                    mutableState = mutableState10;
                    mutableState2 = mutableState11;
                    $composer.startReplaceGroup(1645864970);
                    ComposerKt.sourceInformation($composer, "225@10967L13,223@10862L354");
                    String strThinkingRuleEditorDialog$lambda$19 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$19(mutableState15);
                    Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    $composer.startReplaceGroup(1854211539);
                    ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                    Object it$iv4 = $composer.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda11
                            public final Object invoke(Object obj) {
                                return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$18$lambda$17(mutableState15, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv8);
                        it$iv4 = value$iv8;
                    }
                    $composer.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(strThinkingRuleEditorDialog$lambda$19, (Function1) it$iv4, modifierFillMaxWidth$default4, false, false, (TextStyle) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m484getLambda6$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                    $composer.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    mutableState14 = mutableState14;
                    mutableState15 = mutableState15;
                    break;
                case 5:
                    $composer.startReplaceGroup(1646390885);
                    ComposerKt.sourceInformation($composer, "238@11779L13,236@11674L490,247@12299L18,245@12189L504,258@13072L493,269@13755L17,267@13638L536");
                    String strThinkingRuleEditorDialog$lambda$110 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$19(mutableState15);
                    boolean z = it != null;
                    $composer.startReplaceGroup(1854246298);
                    ComposerKt.sourceInformation($composer, "*242@12059L12");
                    if (it == null) {
                        i = 1;
                        function2RememberComposableLambda = null;
                    } else {
                        i = 1;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1814549561, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$8$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C242@12061L8:ThinkingRuleEditor.kt#jsbuih");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1814549561, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ThinkingRuleEditor.kt:242)");
                                }
                                TextKt.Text--4IGK_g(it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54);
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i, (Object) null);
                    $composer.startReplaceGroup(1854237523);
                    ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                    Object it$iv5 = $composer.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        mutableState3 = mutableState15;
                        Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$21$lambda$20(mutableState3, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv9);
                        it$iv5 = value$iv9;
                    } else {
                        mutableState3 = mutableState15;
                    }
                    $composer.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(strThinkingRuleEditorDialog$lambda$110, (Function1) it$iv5, modifierFillMaxWidth$default5, false, false, (TextStyle) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m485getLambda7$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, function2RememberComposableLambda, z, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8245176);
                    String strThinkingRuleEditorDialog$lambda$22 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$22(mutableState14);
                    boolean z2 = it2 != null;
                    $composer.startReplaceGroup(1854263226);
                    ComposerKt.sourceInformation($composer, "*251@12588L12");
                    if (it2 == null) {
                        i2 = 1;
                        function2RememberComposableLambda2 = null;
                    } else {
                        i2 = 1;
                        function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2039357473, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$10$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C251@12590L8:ThinkingRuleEditor.kt#jsbuih");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2039357473, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ThinkingRuleEditor.kt:251)");
                                }
                                TextKt.Text--4IGK_g(it2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54);
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i2, (Object) null);
                    $composer.startReplaceGroup(1854254168);
                    ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                    Object it$iv6 = $composer.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        mutableState4 = mutableState14;
                        Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$24$lambda$23(mutableState4, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv10);
                        it$iv6 = value$iv10;
                    } else {
                        mutableState4 = mutableState14;
                    }
                    $composer.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(strThinkingRuleEditorDialog$lambda$22, (Function1) it$iv6, modifierFillMaxWidth$default6, false, false, (TextStyle) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m486getLambda8$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, function2RememberComposableLambda2, z2, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8245176);
                    Modifier modifier$iv$iv3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null);
                    Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically3, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv5 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv3);
                    Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv10;
                        $composer.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv10;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    int i13 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -451857994, "C263@13376L54,263@13371L60,264@13517L21,264@13460L79:ThinkingRuleEditor.kt#jsbuih");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_rules_send_off_value, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                    boolean zThinkingRuleEditorDialog$lambda$14 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$13(mutableState10);
                    $composer.startReplaceGroup(1509449114);
                    ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                    Object value$iv11 = $composer.rememberedValue();
                    if (value$iv11 == Composer.Companion.getEmpty()) {
                        mutableState = mutableState10;
                        value$iv11 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$27$lambda$26$lambda$25(mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                    } else {
                        mutableState = mutableState10;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.SettingsSwitch(zThinkingRuleEditorDialog$lambda$14, (Function1) value$iv11, null, false, null, $composer, 48, 28);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$13(mutableState)) {
                        String strThinkingRuleEditorDialog$lambda$17 = ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$16(mutableState11);
                        boolean z3 = it3 != null;
                        $composer.startReplaceGroup(1854310362);
                        ComposerKt.sourceInformation($composer, "*273@14061L12");
                        if (it3 == null) {
                            i3 = 1;
                            function2RememberComposableLambda3 = null;
                        } else {
                            i3 = 1;
                            function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(215849597, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$13$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed2) {
                                    ComposerKt.sourceInformation($composer2, "C273@14063L8:ThinkingRuleEditor.kt#jsbuih");
                                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(215849597, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ThinkingRuleEditor.kt:273)");
                                    }
                                    TextKt.Text--4IGK_g(it3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer, 54);
                        }
                        $composer.endReplaceGroup();
                        Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i3, (Object) null);
                        $composer.startReplaceGroup(1854300759);
                        ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                        Object it$iv7 = $composer.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            mutableState2 = mutableState11;
                            Object value$iv12 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$$ExternalSyntheticLambda4
                                public final Object invoke(Object obj) {
                                    return ThinkingRuleEditorKt.AnonymousClass4.invoke$lambda$31$lambda$30$lambda$29(mutableState2, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv12);
                            it$iv7 = value$iv12;
                        } else {
                            mutableState2 = mutableState11;
                        }
                        $composer.endReplaceGroup();
                        OutlinedTextFieldKt.OutlinedTextField(strThinkingRuleEditorDialog$lambda$17, (Function1) it$iv7, modifierFillMaxWidth$default7, false, false, (TextStyle) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m487getLambda9$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, function2RememberComposableLambda3, z3, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8245176);
                    } else {
                        mutableState2 = mutableState11;
                    }
                    $composer.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    mutableState14 = mutableState4;
                    mutableState15 = mutableState3;
                    break;
                default:
                    mutableState = mutableState10;
                    mutableState2 = mutableState11;
                    $composer.startReplaceGroup(1649240250);
                    $composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                    break;
            }
            SpacerKt.Spacer(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_rules_request_preview, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
            TextKt.Text--4IGK_g(ThinkingRuleEditorKt.previewJson(ThinkingRuleEditorKt.ThinkingRuleEditorDialog$buildRule(mutableState6, mutableState7, mutableState9, mutableState, mutableState2, mutableState15, mutableState14, mutableState5)), ScrollKt.verticalScroll$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(160), 1, (Object) null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65468);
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
        public static final Unit invoke$lambda$31$lambda$1$lambda$0(MutableState $label$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$2($label$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$4$lambda$3$lambda$2(MutableState $allModels$delegate, boolean it) {
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$5($allModels$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$6$lambda$5(MutableState $pattern$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$8($pattern$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$11$lambda$8$lambda$7(MutableState $formatMenuOpen$delegate) {
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$26($formatMenuOpen$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$11$lambda$10$lambda$9(MutableState $formatMenuOpen$delegate) {
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$26($formatMenuOpen$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$14$lambda$13$lambda$12(MutableState $sendOffValue$delegate, boolean it) {
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$14($sendOffValue$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$16$lambda$15(MutableState $offValue$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$17($offValue$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$18$lambda$17(MutableState $path$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$20($path$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$21$lambda$20(MutableState $path$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$20($path$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$24$lambda$23(MutableState $highValue$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$23($highValue$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$27$lambda$26$lambda$25(MutableState $sendOffValue$delegate, boolean it) {
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$14($sendOffValue$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$30$lambda$29(MutableState $offValue$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$17($offValue$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: ThinkingRuleEditor.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $allModels$delegate;
        final /* synthetic */ MutableState<FormatChoice> $choice$delegate;
        final /* synthetic */ MutableState<String> $highValue$delegate;
        final /* synthetic */ boolean $isValid;
        final /* synthetic */ MutableState<String> $label$delegate;
        final /* synthetic */ MutableState<String> $offValue$delegate;
        final /* synthetic */ Function1<ThinkingRule, Unit> $onSave;
        final /* synthetic */ MutableState<String> $path$delegate;
        final /* synthetic */ MutableState<String> $pattern$delegate;
        final /* synthetic */ MutableState<Boolean> $sendOffValue$delegate;

        AnonymousClass1(boolean z, Function1<? super ThinkingRule, Unit> function1, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<FormatChoice> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8) {
            this.$isValid = z;
            this.$onSave = function1;
            this.$allModels$delegate = mutableState;
            this.$pattern$delegate = mutableState2;
            this.$choice$delegate = mutableState3;
            this.$sendOffValue$delegate = mutableState4;
            this.$offValue$delegate = mutableState5;
            this.$path$delegate = mutableState6;
            this.$highValue$delegate = mutableState7;
            this.$label$delegate = mutableState8;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(boolean $isValid, Function1 $onSave, MutableState $allModels$delegate, MutableState $pattern$delegate, MutableState $choice$delegate, MutableState $sendOffValue$delegate, MutableState $offValue$delegate, MutableState $path$delegate, MutableState $highValue$delegate, MutableState $label$delegate) {
            if ($isValid) {
                $onSave.invoke(ThinkingRuleEditorKt.ThinkingRuleEditorDialog$buildRule($allModels$delegate, $pattern$delegate, $choice$delegate, $sendOffValue$delegate, $offValue$delegate, $path$delegate, $highValue$delegate, $label$delegate));
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C297@15028L36,297@15002L157:ThinkingRuleEditor.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1308528918, $changed, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous> (ThinkingRuleEditor.kt:297)");
            }
            $composer.startReplaceGroup(696164875);
            ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$isValid) | $composer.changed(this.$onSave);
            final boolean z = this.$isValid;
            final Function1<ThinkingRule, Unit> function1 = this.$onSave;
            final MutableState<Boolean> mutableState = this.$allModels$delegate;
            final MutableState<String> mutableState2 = this.$pattern$delegate;
            final MutableState<FormatChoice> mutableState3 = this.$choice$delegate;
            final MutableState<Boolean> mutableState4 = this.$sendOffValue$delegate;
            final MutableState<String> mutableState5 = this.$offValue$delegate;
            final MutableState<String> mutableState6 = this.$path$delegate;
            final MutableState<String> mutableState7 = this.$highValue$delegate;
            final MutableState<String> mutableState8 = this.$label$delegate;
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ThinkingRuleEditorKt.AnonymousClass1.invoke$lambda$1$lambda$0(z, function1, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) value$iv, (Modifier) null, this.$isValid, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ThinkingRuleEditorKt.INSTANCE.m479getLambda1$app_githubDebug(), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final String formatOffValue(ThinkingWireFormat fmt) {
        if (fmt instanceof ThinkingWireFormat.ReasoningEffort) {
            return ((ThinkingWireFormat.ReasoningEffort) fmt).getOffValue();
        }
        if (fmt instanceof ThinkingWireFormat.ReasoningEffortNested) {
            return ((ThinkingWireFormat.ReasoningEffortNested) fmt).getOffValue();
        }
        if (fmt instanceof ThinkingWireFormat.CustomPath) {
            return ((ThinkingWireFormat.CustomPath) fmt).getOffValue();
        }
        return null;
    }

    private static final String formatPath(ThinkingWireFormat fmt) {
        if (fmt instanceof ThinkingWireFormat.BooleanToggle) {
            return ((ThinkingWireFormat.BooleanToggle) fmt).getPath();
        }
        if (fmt instanceof ThinkingWireFormat.ExtraBodyToggle) {
            return ((ThinkingWireFormat.ExtraBodyToggle) fmt).getPath();
        }
        if (fmt instanceof ThinkingWireFormat.CustomPath) {
            return ((ThinkingWireFormat.CustomPath) fmt).getPath();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String previewJson(ThinkingRule rule) {
        String strReplace$default;
        String pattern;
        try {
            JSONObject body = new JSONObject();
            ThinkingRuleResolver.INSTANCE.setCustomRules("__preview__", CollectionsKt.listOf(rule));
            ThinkingRule.Scope.ModelPattern scope = rule.getScope();
            ThinkingRule.Scope.ModelPattern modelPattern = scope instanceof ThinkingRule.Scope.ModelPattern ? scope : null;
            if (modelPattern == null || (pattern = modelPattern.getPattern()) == null || (strReplace$default = StringsKt.replace$default(pattern, "*", "x", false, 4, (Object) null)) == null) {
                strReplace$default = "sample-model";
            }
            ThinkingResolveContext ctx = new ThinkingResolveContext(strReplace$default, "__preview__", true, (List) null, false, ThinkingLevel.HIGH, HeadlessRenderHost.MAX_EDGE_PX, false, false, false, false, false, false, (String) null, 6160, (DefaultConstructorMarker) null);
            ThinkingRuleResolver.INSTANCE.apply(body, ctx);
            ThinkingRuleResolver.INSTANCE.setCustomRules("__preview__", CollectionsKt.emptyList());
            String string = body.length() == 0 ? "{ }  (no thinking key sent)" : body.toString(2);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            return "(preview unavailable)";
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String ruleScopeSummary(ThinkingRule rule) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(rule, "rule");
        ThinkingRule.Scope.ModelPattern scope = rule.getScope();
        if (scope instanceof ThinkingRule.Scope.AllModels) {
            return "All models";
        }
        if (scope instanceof ThinkingRule.Scope.ModelPattern) {
            return scope.getPattern();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String wireFormatSummary(ThinkingWireFormat fmt) throws NoWhenBranchMatchedException {
        String it;
        String it2;
        if (fmt == null) {
            return "no opinion";
        }
        if (fmt instanceof ThinkingWireFormat.OmitEverything) {
            return "send nothing";
        }
        String str = "";
        if (fmt instanceof ThinkingWireFormat.ReasoningEffort) {
            String it3 = ((ThinkingWireFormat.ReasoningEffort) fmt).getOffValue();
            if (it3 != null && (it2 = " · off = " + it3) != null) {
                str = it2;
            }
            return "reasoning_effort" + str;
        }
        if (fmt instanceof ThinkingWireFormat.ReasoningEffortNested) {
            String it4 = ((ThinkingWireFormat.ReasoningEffortNested) fmt).getOffValue();
            if (it4 != null && (it = " · off = " + it4) != null) {
                str = it;
            }
            return "reasoning.effort" + str;
        }
        if (fmt instanceof ThinkingWireFormat.DeepSeekSibling) {
            return "thinking + reasoning_effort";
        }
        if (fmt instanceof ThinkingWireFormat.QwenDual) {
            return "enable_thinking + budget";
        }
        if (fmt instanceof ThinkingWireFormat.AnthropicThinking) {
            return "anthropic thinking";
        }
        if (fmt instanceof ThinkingWireFormat.GeminiBudget) {
            return "thinkingBudget · floor " + ((ThinkingWireFormat.GeminiBudget) fmt).getFloor();
        }
        if (fmt instanceof ThinkingWireFormat.GeminiThinkingLevel) {
            return "thinkingLevel";
        }
        if (fmt instanceof ThinkingWireFormat.BooleanToggle) {
            return "boolean toggle · " + ((ThinkingWireFormat.BooleanToggle) fmt).getPath();
        }
        if (fmt instanceof ThinkingWireFormat.ExtraBodyToggle) {
            return "extra_body toggle · " + ((ThinkingWireFormat.ExtraBodyToggle) fmt).getPath();
        }
        if (fmt instanceof ThinkingWireFormat.CustomPath) {
            return "custom path · " + ((ThinkingWireFormat.CustomPath) fmt).getPath();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String resolveHitDescription(List<ThinkingRule> list, List<ThinkingRule> list2, String sampleModelId) {
        Intrinsics.checkNotNullParameter(list, "custom");
        Intrinsics.checkNotNullParameter(list2, "builtIns");
        Intrinsics.checkNotNullParameter(sampleModelId, "sampleModelId");
        List all = CollectionsKt.plus(list, list2);
        int index$iv = 0;
        Iterator it = all.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                ThinkingRule it2 = (ThinkingRule) item$iv;
                if (it2.getScope().matches(sampleModelId)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int idx = index$iv;
        if (idx < 0) {
            return null;
        }
        ThinkingRule rule = (ThinkingRule) all.get(idx);
        return sampleModelId + " → rule #" + (idx + 1) + " “" + rule.getLabel() + "”";
    }
}
