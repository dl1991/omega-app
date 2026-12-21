package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.config.audit.ConfigAuditEntry;
import com.openminis.app.config.audit.ConfigAuditStatus;
import com.openminis.app.config.confirm.PendingConfigChangeItem;
import com.openminis.app.config.readable.ConfigReadableStrings;
import com.openminis.app.config.readable.ReadableSummary;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: ConfigReadableUi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0003\u001a\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0000\u001a+\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0001¢\u0006\u0002\u0010\u000f\u001a\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0000\u001a\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002\u001a\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0001¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"rememberReadableLocalizer", "Lkotlin/Function1;", "", "(Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function1;", "ConfigReadableDivider", "", "(Landroidx/compose/runtime/Composer;I)V", "configSummaryLines", "", "items", "Lcom/openminis/app/config/confirm/PendingConfigChangeItem;", "localize", "configRevertMessage", "entry", "Lcom/openminis/app/config/audit/ConfigAuditEntry;", "(Lcom/openminis/app/config/audit/ConfigAuditEntry;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "prettyConfigJSON", "json", "pretty", "v", "", "depth", "", "ConfigAuditStatusBadge", "status", "Lcom/openminis/app/config/audit/ConfigAuditStatus;", "(Lcom/openminis/app/config/audit/ConfigAuditStatus;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ConfigReadableUiKt {

    /* JADX INFO: compiled from: ConfigReadableUi.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConfigAuditStatus.values().length];
            try {
                iArr[ConfigAuditStatus.APPLIED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ConfigAuditStatus.REJECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ConfigAuditStatus.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ConfigAuditStatus.REVERTED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ConfigAuditStatusBadge$lambda$9(ConfigAuditStatus configAuditStatus, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ConfigAuditStatusBadge(configAuditStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigReadableDivider$lambda$3(int i, Composer composer, int i2) {
        ConfigReadableDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Function1<String, String> rememberReadableLocalizer(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1867097474);
        ComposerKt.sourceInformation($composer, "C(rememberReadableLocalizer)38@1647L7,39@1666L83:ConfigReadableUi.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1867097474, $changed, -1, "com.openminis.app.ui.settings.rememberReadableLocalizer (ConfigReadableUi.kt:37)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Context context = (Context) objConsume;
        $composer.startReplaceGroup(146367320);
        ComposerKt.sourceInformation($composer, "CC(remember):ConfigReadableUi.kt#9igjgp");
        boolean invalid$iv = $composer.changed(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ConfigReadableUiKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return ConfigReadableUiKt.rememberReadableLocalizer$lambda$1$lambda$0(context, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function1<String, String> function1 = (Function1) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rememberReadableLocalizer$lambda$1$lambda$0(Context $context, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ConfigReadableStrings.INSTANCE.lookup($context, key);
    }

    public static final void ConfigReadableDivider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1515260390);
        ComposerKt.sourceInformation($composer2, "C(ConfigReadableDivider)*51@2201L7,55@2358L11,52@2228L163:ConfigReadableUi.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1515260390, $changed, -1, "com.openminis.app.ui.settings.ConfigReadableDivider (ConfigReadableUi.kt:50)");
            }
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density $this$ConfigReadableDivider_u24lambda_u242 = (Density) objConsume;
            float onePx = $this$ConfigReadableDivider_u24lambda_u242.toDp-u2uoSUM(1.0f);
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 1, (Object) null), onePx, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), $composer2, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigReadableUiKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigReadableUiKt.ConfigReadableDivider$lambda$3($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List<String> configSummaryLines(List<PendingConfigChangeItem> list, Function1<? super String, String> function1) {
        ReadableSummary r;
        Object answer$iv;
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(function1, "localize");
        LinkedHashMap bySubject = new LinkedHashMap();
        for (PendingConfigChangeItem item : list) {
            if (item.isApproved() && (r = item.getReadable()) != null) {
                LinkedHashMap $this$getOrPut$iv = bySubject;
                String subject = r.getSubject();
                if (subject == null) {
                    subject = "~global";
                }
                Object value$iv = $this$getOrPut$iv.get(subject);
                if (value$iv == null) {
                    answer$iv = new ArrayList();
                    $this$getOrPut$iv.put(subject, answer$iv);
                } else {
                    answer$iv = value$iv;
                }
                ((List) answer$iv).addAll(StringsKt.split$default(r.displayText(function1), new String[]{"\n"}, false, 0, 6, (Object) null));
            }
        }
        Collection collectionValues = bySubject.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterable $this$filter$iv = CollectionsKt.flatten(collectionValues);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public static final String configRevertMessage(ConfigAuditEntry entry, Function1<? super String, String> function1, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(function1, "localize");
        $composer.startReplaceGroup(-489378567);
        ComposerKt.sourceInformation($composer, "C(configRevertMessage)79@3366L51:ConfigReadableUi.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-489378567, $changed, -1, "com.openminis.app.ui.settings.configRevertMessage (ConfigReadableUi.kt:76)");
        }
        ReadableSummary readable = entry.getReadable();
        if (readable != null) {
            String str = StringResources_androidKt.stringResource(R.string.config_audit_revert_undoes, $composer, 0) + "\n" + readable.displayText(function1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return str;
        }
        String str2 = entry.getKey() + "\n" + prettyConfigJSON(entry.getNewValueJSON()) + " → " + prettyConfigJSON(entry.getOldValueJSON());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str2;
    }

    public static final String prettyConfigJSON(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.length() == 0) {
            return "—";
        }
        try {
            Object v = new JSONTokener(json).nextValue();
            if (v instanceof String) {
                return (String) v;
            }
            if ((v instanceof JSONObject) || (v instanceof JSONArray)) {
                return pretty(v, 0);
            }
            return json;
        } catch (Exception e) {
            return json;
        }
    }

    private static final String pretty(final Object v, final int depth) {
        final String pad = StringsKt.repeat("  ", depth + 1);
        String end = StringsKt.repeat("  ", depth);
        if (v instanceof JSONObject) {
            if (((JSONObject) v).length() == 0) {
                return "{}";
            }
            Iterator<String> itKeys = ((JSONObject) v).keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            List keys = CollectionsKt.sorted(SequencesKt.toList(SequencesKt.asSequence(itKeys)));
            return CollectionsKt.joinToString$default(keys, ",\n", "{\n", "\n" + end + "}", 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.settings.ConfigReadableUiKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return ConfigReadableUiKt.pretty$lambda$6(pad, v, depth, (String) obj);
                }
            }, 24, (Object) null);
        }
        if (v instanceof JSONArray) {
            return ((JSONArray) v).length() == 0 ? "[]" : CollectionsKt.joinToString$default(RangesKt.until(0, ((JSONArray) v).length()), ",\n", "[\n", "\n" + end + "]", 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.settings.ConfigReadableUiKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return ConfigReadableUiKt.pretty$lambda$7(pad, v, depth, ((Integer) obj).intValue());
                }
            }, 24, (Object) null);
        }
        if (v instanceof String) {
            String strQuote = JSONObject.quote((String) v);
            Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
            return StringsKt.replace$default(strQuote, "\\/", "/", false, 4, (Object) null);
        }
        if (v == null || Intrinsics.areEqual(v, JSONObject.NULL)) {
            return "null";
        }
        return v.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence pretty$lambda$6(String $pad, Object $v, int $depth, String k) {
        return $pad + JSONObject.quote(k) + " : " + pretty(((JSONObject) $v).opt(k), $depth + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence pretty$lambda$7(String $pad, Object $v, int $depth, int i) {
        return $pad + pretty(((JSONArray) $v).opt(i), $depth + 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:51:0x02c7  */
    public static final void ConfigAuditStatusBadge(final ConfigAuditStatus status, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        long color;
        String label;
        CompositionLocalMap localMap$iv$iv;
        Intrinsics.checkNotNullParameter(status, "status");
        Composer $composer2 = $composer.startRestartGroup(953386004);
        ComposerKt.sourceInformation($composer2, "C(ConfigAuditStatusBadge)136@5614L358:ConfigReadableUi.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(status) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(953386004, $dirty, -1, "com.openminis.app.ui.settings.ConfigAuditStatusBadge (ConfigReadableUi.kt:123)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                    color = ColorKt.Color(4281896508L);
                    break;
                case 2:
                    color = ColorKt.Color(4285887861L);
                    break;
                case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                    color = ColorKt.Color(4293284096L);
                    break;
                case 4:
                    color = ColorKt.Color(4287519961L);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                    $composer2.startReplaceGroup(-2028955374);
                    ComposerKt.sourceInformation($composer2, "131@5281L51");
                    String strStringResource = StringResources_androidKt.stringResource(R.string.logs_config_status_applied, $composer2, 0);
                    $composer2.endReplaceGroup();
                    label = strStringResource;
                    break;
                case 2:
                    $composer2.startReplaceGroup(-2028952493);
                    ComposerKt.sourceInformation($composer2, "132@5371L52");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.logs_config_status_rejected, $composer2, 0);
                    $composer2.endReplaceGroup();
                    label = strStringResource2;
                    break;
                case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                    $composer2.startReplaceGroup(-2028949614);
                    ComposerKt.sourceInformation($composer2, "133@5461L51");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.logs_config_status_timeout, $composer2, 0);
                    $composer2.endReplaceGroup();
                    label = strStringResource3;
                    break;
                case 4:
                    $composer2.startReplaceGroup(-2028946733);
                    ComposerKt.sourceInformation($composer2, "134@5551L52");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.logs_config_status_reverted, $composer2, 0);
                    $composer2.endReplaceGroup();
                    label = strStringResource4;
                    break;
                default:
                    $composer2.startReplaceGroup(-2028956740);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, color, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Dp.constructor-impl(6), Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 854094857, "C143@5844L10,141@5778L188:ConfigReadableUi.kt#jsbuih");
                TextKt.Text--4IGK_g(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (Object) null), $composer2, 384, 0, 65530);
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
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 854094857, "C143@5844L10,141@5778L188:ConfigReadableUi.kt#jsbuih");
            TextKt.Text--4IGK_g(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (Object) null), $composer2, 384, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigReadableUiKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigReadableUiKt.ConfigAuditStatusBadge$lambda$9(status, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
