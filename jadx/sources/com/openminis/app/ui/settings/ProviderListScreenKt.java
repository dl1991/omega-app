package com.openminis.app.ui.settings;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.FileDownloadKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material.icons.outlined.VpnKeyKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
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
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.components.MinisAlertDialogKt;
import com.openminis.app.ui.components.SafePickerLaunchKt;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProviderListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\u000b\u001aG\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0016\u001a\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002\u001a#\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001c\u001a\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0010H\u0000¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0%X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"ProviderListScreen", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "onAddProvider", "onProviderClick", "Lkotlin/Function1;", "", "onVoiceServiceClick", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ProviderInstanceRow", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "modelCount", "", "apiKey", "isConfigured", "", "needsReauth", "onClick", "(Lcom/openminis/app/data/model/ProviderInstance;ILjava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "maskKey", "key", "ShadowVoiceRow", "shadow", "Lcom/openminis/app/data/repository/ProviderRepository$ShadowVoiceProvider;", "(Lcom/openminis/app/data/repository/ProviderRepository$ShadowVoiceProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "providerRowHasDividerAbove", "index", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "showMenu", "instanceToDelete", "localOrder", "", "elevation", "Landroidx/compose/ui/unit/Dp;"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ProviderListScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderInstanceRow$lambda$27(ProviderInstance providerInstance, int i, String str, boolean z, boolean z2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        ProviderInstanceRow(providerInstance, i, str, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$23(ProviderRepository providerRepository, Function0 function0, Function0 function1, Function1 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        ProviderListScreen(providerRepository, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShadowVoiceRow$lambda$31(ProviderRepository.ShadowVoiceProvider shadowVoiceProvider, Function0 function0, int i, Composer composer, int i2) {
        ShadowVoiceRow(shadowVoiceProvider, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void ProviderListScreen(final ProviderRepository providerRepository, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function4;
        Function1<? super String, Unit> function5;
        Composer $composer2;
        MutableState showMenu$delegate;
        String str;
        final MutableState instanceToDelete$delegate;
        final MutableState showMenu$delegate2;
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onAddProvider");
        Intrinsics.checkNotNullParameter(function2, "onProviderClick");
        Composer $composer3 = $composer.startRestartGroup(-1647153470);
        ComposerKt.sourceInformation($composer3, "C(ProviderListScreen)P(4,1)70@3199L2,72@3251L16,75@3401L7,77@3430L34,81@3682L93,87@3902L2025,85@3802L2125,126@5967L48,128@6060L195,133@6263L12176,125@5933L12506,*387@20978L56,388@21055L125,392@21208L38,386@20929L27,394@21306L292,385@20880L729:ProviderListScreen.kt#jsbuih");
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
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            function4 = function3;
        } else if (($changed & 24576) == 0) {
            function4 = function3;
            $dirty |= $composer3.changedInstance(function4) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        } else {
            function4 = function3;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function5 = function4;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(-1355935868);
                ComposerKt.sourceInformation($composer3, "CC(remember):ProviderListScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj) {
                            return ProviderListScreenKt.ProviderListScreen$lambda$1$lambda$0((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function5 = (Function1) it$iv;
            } else {
                function5 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1647153470, $dirty2, -1, "com.openminis.app.ui.settings.ProviderListScreen (ProviderListScreen.kt:71)");
            }
            final State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            final List<ProviderInstance> instances = ProviderListScreen$lambda$2(config$delegate).getInstances();
            List<ProviderInstance> list$iv$iv = instances;
            final Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : list$iv$iv) {
                ProviderInstance it = (ProviderInstance) element$iv$iv;
                ProviderType providerType = it.getProviderType();
                Object value$iv$iv$iv = destination$iv$iv.get(providerType);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv.put(providerType, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                ((List) answer$iv$iv$iv).add(element$iv$iv);
                list$iv$iv = list$iv$iv;
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-1355928444);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderListScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState showMenu$delegate3 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1355920321);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderListScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState instanceToDelete$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            ActivityResultContract openDocument = new ActivityResultContracts.OpenDocument();
            $composer3.startReplaceGroup(-1355911349);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderListScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(context) | $composer3.changedInstance(providerRepository);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj) {
                        return ProviderListScreenKt.ProviderListScreen$lambda$15$lambda$14(context, providerRepository, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher importLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) it$iv4, $composer3, 0);
            final Function1<? super String, Unit> function6 = function5;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.provider_list_providers, $composer3, 0), function0, ComposableLambdaKt.rememberComposableLambda(-1648809462, true, new AnonymousClass2(showMenu$delegate3), $composer3, 54), null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(1580617248, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt.ProviderListScreen.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer4, int $changed2) {
                    String strStringResource;
                    Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer4, "C303@17183L62,331@18403L30:ProviderListScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1580617248, $changed2, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous> (ProviderListScreen.kt:134)");
                        }
                        if (instances.isEmpty()) {
                            $composer4.startReplaceGroup(-1521322660);
                            ComposerKt.sourceInformation($composer4, "141@6610L11,135@6312L1389");
                            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(20), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getSurfaceContainerLow-0d7_KjU(), (Shape) null, 2, (Object) null), 0.0f, Dp.constructor-impl(32), 1, (Object) null);
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally, $composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv);
                            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                $composer4.createNode(factory$iv$iv$iv);
                            } else {
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                            int i3 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i4 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1452432453, "C150@7061L11,146@6857L270,153@7177L62,154@7283L10,155@7348L11,152@7144L251,158@7445L68,159@7557L10,160@7621L11,157@7412L275:ProviderListScreen.kt#jsbuih");
                            IconKt.Icon-ww6aTOc(VpnKeyKt.getVpnKey(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer4, 432, 0);
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_no_providers_configured, $composer4, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 0, 65530);
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_add_a_provider_to_get_started, $composer4, 0), (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(-1519675506);
                            ComposerKt.sourceInformation($composer4, "*165@7858L8974,165@7807L9025");
                            Map<ProviderType, List<ProviderInstance>> map = destination$iv$iv;
                            ProviderRepository providerRepository2 = providerRepository;
                            Context context2 = context;
                            Function1<String, Unit> function7 = function2;
                            MutableState<ProviderInstance> mutableState = instanceToDelete$delegate2;
                            for (Map.Entry<ProviderType, List<ProviderInstance>> entry : map.entrySet()) {
                                ProviderType providerType2 = entry.getKey();
                                SettingsComponentsKt.SettingsSection(providerType2.getDisplayName(), null, null, ComposableLambdaKt.rememberComposableLambda(1175549123, true, new ProviderListScreenKt$ProviderListScreen$3$2$1(entry.getValue(), providerRepository2, context2, function7, mutableState), $composer4, 54), $composer4, 3072, 6);
                            }
                            $composer4.endReplaceGroup();
                        }
                        ProviderConfig providerConfigProviderListScreen$lambda$2 = ProviderListScreenKt.ProviderListScreen$lambda$2(config$delegate);
                        $composer4.startReplaceGroup(-1572748609);
                        ComposerKt.sourceInformation($composer4, "CC(remember):ProviderListScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer4.changed(providerConfigProviderListScreen$lambda$2);
                        ProviderRepository providerRepository3 = providerRepository;
                        Object it$iv5 = $composer4.rememberedValue();
                        if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv5 = providerRepository3.shadowVoiceProviders();
                            $composer4.updateRememberedValue(value$iv5);
                            it$iv5 = value$iv5;
                        }
                        List shadows = (List) it$iv5;
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(-1572745259);
                        ComposerKt.sourceInformation($composer4, "306@17336L47,312@17622L762,305@17294L1090");
                        if (!shadows.isEmpty()) {
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_services_section, $composer4, 0);
                            $composer4.startReplaceGroup(-1572741211);
                            ComposerKt.sourceInformation($composer4, "308@17484L54");
                            if (providerRepository.hasFoldedShadowDuplicates()) {
                                strStringResource = StringResources_androidKt.stringResource(R.string.voice_services_duplicate_hint, $composer4, 0);
                            } else {
                                strStringResource = null;
                            }
                            $composer4.endReplaceGroup();
                            SettingsComponentsKt.SettingsSection(strStringResource2, strStringResource, null, ComposableLambdaKt.rememberComposableLambda(-456079786, true, new C00393(shadows, function6), $composer4, 54), $composer4, 3072, 4);
                        }
                        $composer4.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(80)), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ProviderListScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class C00393 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<String, Unit> $onVoiceServiceClick;
                    final /* synthetic */ List<ProviderRepository.ShadowVoiceProvider> $shadows;

                    /* JADX WARN: Multi-variable type inference failed */
                    C00393(List<ProviderRepository.ShadowVoiceProvider> list, Function1<? super String, Unit> function1) {
                        this.$shadows = list;
                        this.$onVoiceServiceClick = function1;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*316@17793L42,314@17702L156:ProviderListScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-456079786, $changed, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous>.<anonymous> (ProviderListScreen.kt:313)");
                            }
                            Iterable $this$forEachIndexed$iv = this.$shadows;
                            final Function1<String, Unit> function1 = this.$onVoiceServiceClick;
                            List<ProviderRepository.ShadowVoiceProvider> list = this.$shadows;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final ProviderRepository.ShadowVoiceProvider shadow = (ProviderRepository.ShadowVoiceProvider) item$iv;
                                $composer.startReplaceGroup(-1251673751);
                                ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(shadow);
                                Object value$iv = $composer.rememberedValue();
                                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$3$$ExternalSyntheticLambda0
                                        public final Object invoke() {
                                            return ProviderListScreenKt.AnonymousClass3.C00393.invoke$lambda$2$lambda$1$lambda$0(function1, shadow);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                }
                                $composer.endReplaceGroup();
                                ProviderListScreenKt.ShadowVoiceRow(shadow, (Function0) value$iv, $composer, 0);
                                $composer.startReplaceGroup(-1753910311);
                                ComposerKt.sourceInformation($composer, "319@17963L11,320@18033L297");
                                if (index$iv < list.size() - 1) {
                                    long divider = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(38), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), divider, (Shape) null, 2, (Object) null), $composer, 0);
                                }
                                $composer.endReplaceGroup();
                                index$iv = index$iv2;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onVoiceServiceClick, ProviderRepository.ShadowVoiceProvider $shadow) {
                        $onVoiceServiceClick.invoke($shadow.getInstanceId());
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), $composer3, ($dirty2 & 112) | 100663680, 248);
            $composer2 = $composer3;
            $composer2.startReplaceGroup(-1355445810);
            ComposerKt.sourceInformation($composer2, "336@18518L20,337@18565L59,338@18636L1991,335@18469L2158");
            if (ProviderListScreen$lambda$5(showMenu$delegate3)) {
                $composer2.startReplaceGroup(-1355445642);
                str = "CC(remember):ProviderListScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    showMenu$delegate2 = showMenu$delegate3;
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return ProviderListScreenKt.ProviderListScreen$lambda$17$lambda$16(showMenu$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                } else {
                    showMenu$delegate2 = showMenu$delegate3;
                }
                $composer2.endReplaceGroup();
                showMenu$delegate = showMenu$delegate2;
                ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) it$iv5, (Modifier) null, ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, $composer2, 6, 2), 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-332306502, true, new AnonymousClass5(function1, importLauncher, context, showMenu$delegate2), $composer2, 54), $composer2, 6, 384, 4090);
            } else {
                showMenu$delegate = showMenu$delegate3;
                str = "CC(remember):ProviderListScreen.kt#9igjgp";
            }
            $composer2.endReplaceGroup();
            final ProviderInstance target = ProviderListScreen$lambda$8(instanceToDelete$delegate2);
            if (target != null) {
                String strStringResource = StringResources_androidKt.stringResource(R.string.provider_detail_delete_provider, $composer2, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.provider_detail_delete_provider_confirm, new Object[]{target.getLabel()}, $composer2, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.common_delete, $composer2, 0);
                $composer2.startReplaceGroup(-1572628772);
                ComposerKt.sourceInformation($composer2, str);
                Object value$iv6 = $composer2.rememberedValue();
                if (value$iv6 == Composer.Companion.getEmpty()) {
                    instanceToDelete$delegate = instanceToDelete$delegate2;
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return ProviderListScreenKt.ProviderListScreen$lambda$22$lambda$19$lambda$18(instanceToDelete$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                } else {
                    instanceToDelete$delegate = instanceToDelete$delegate2;
                }
                Function0 function7 = (Function0) value$iv6;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1572616443);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv2 = $composer2.changedInstance(providerRepository) | $composer2.changedInstance(target);
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ProviderListScreenKt.ProviderListScreen$lambda$22$lambda$21$lambda$20(providerRepository, target, instanceToDelete$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv6 = value$iv7;
                }
                $composer2.endReplaceGroup();
                MinisAlertDialogKt.MinisAlertDialog-dbPd8LY(function7, strStringResource, strStringResource3, (Function0) it$iv6, strStringResource2, (String) null, true, (Function0) null, (String) null, (Function0) null, (Color) null, $composer2, 1572870, 0, 1952);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function8 = function5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderListScreenKt.ProviderListScreen$lambda$23(providerRepository, function0, function1, function2, function8, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig ProviderListScreen$lambda$2(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    private static final boolean ProviderListScreen$lambda$5(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderListScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final ProviderInstance ProviderListScreen$lambda$8(MutableState<ProviderInstance> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ProviderInstance) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    public static final Unit ProviderListScreen$lambda$15$lambda$14(final Context $context, final ProviderRepository $providerRepository, Uri uri) {
        boolean looksLikeZip;
        if (uri == null) {
            return Unit.INSTANCE;
        }
        String mime = $context.getContentResolver().getType(uri);
        if (mime == null) {
            mime = "";
        }
        String strQueryDisplayName = ProviderImportZip.INSTANCE.queryDisplayName($context, uri);
        String name = strQueryDisplayName != null ? strQueryDisplayName : "";
        String text = null;
        if (Intrinsics.areEqual(mime, "application/zip") || Intrinsics.areEqual(mime, "application/x-zip-compressed")) {
            looksLikeZip = true;
        } else {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.endsWith$default(lowerCase, ".zip", false, 2, (Object) null)) {
                looksLikeZip = true;
            } else {
                looksLikeZip = false;
            }
        }
        try {
            if (looksLikeZip) {
                final String toastFailed = $context.getString(R.string.import_zip_extract_failed);
                Intrinsics.checkNotNullExpressionValue(toastFailed, "getString(...)");
                final String toastNoSupported = $context.getString(R.string.import_zip_no_supported);
                Intrinsics.checkNotNullExpressionValue(toastNoSupported, "getString(...)");
                ProviderImportZip.INSTANCE.importFromZip($context, uri, new Function1() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return ProviderListScreenKt.ProviderListScreen$lambda$15$lambda$14$lambda$10($providerRepository, (String) obj);
                    }
                }, new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return ProviderListScreenKt.ProviderListScreen$lambda$15$lambda$14$lambda$11($context, toastFailed);
                    }
                }, new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return ProviderListScreenKt.ProviderListScreen$lambda$15$lambda$14$lambda$12($context, toastNoSupported);
                    }
                }, new Function2() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj, Object obj2) {
                        return ProviderListScreenKt.ProviderListScreen$lambda$15$lambda$14$lambda$13($context, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                });
            } else {
                InputStream inputStreamOpenInputStream = $context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    Reader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, Charsets.UTF_8);
                    text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, ResourceWatermark.TASK_SCAN_CAP));
                }
                String jsonStr = text;
                if (jsonStr != null) {
                    String label = $providerRepository.importInstanceJSON(jsonStr);
                    if (label != null) {
                        Toast.makeText($context, "Imported provider \"" + label + "\"", 0).show();
                    } else {
                        Toast.makeText($context, "Invalid provider configuration file", 0).show();
                    }
                }
            }
        } catch (Exception e) {
            Toast.makeText($context, "Failed to read file", 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderListScreen$lambda$15$lambda$14$lambda$10(ProviderRepository $providerRepository, String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        return $providerRepository.importInstanceJSON(jsonStr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$15$lambda$14$lambda$11(Context $context, String $toastFailed) {
        Toast.makeText($context, $toastFailed, 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$15$lambda$14$lambda$12(Context $context, String $toastNoSupported) {
        Toast.makeText($context, $toastNoSupported, 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$15$lambda$14$lambda$13(Context $context, int ok, int total) {
        String msg = $context.getString(R.string.import_zip_summary, Integer.valueOf(ok), Integer.valueOf(total));
        Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
        Toast.makeText($context, msg, 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderListScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showMenu$delegate;

        AnonymousClass2(MutableState<Boolean> mutableState) {
            this.$showMenu$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showMenu$delegate) {
            ProviderListScreenKt.ProviderListScreen$lambda$6($showMenu$delegate, true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C129@6095L19,129@6074L171:ProviderListScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1648809462, $changed, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous> (ProviderListScreen.kt:129)");
            }
            $composer.startReplaceGroup(-1573103468);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showMenu$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderListScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ProviderListScreenKt.INSTANCE.m394getLambda1$app_githubDebug(), $composer, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$17$lambda$16(MutableState $showMenu$delegate) {
        ProviderListScreen$lambda$6($showMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderListScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $importLauncher;
        final /* synthetic */ Function0<Unit> $onAddProvider;
        final /* synthetic */ MutableState<Boolean> $showMenu$delegate;

        AnonymousClass5(Function0<Unit> function0, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher, Context context, MutableState<Boolean> mutableState) {
            this.$onAddProvider = function0;
            this.$importLauncher = managedActivityResultLauncher;
            this.$context = context;
            this.$showMenu$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C339@18650L1967:ProviderListScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-332306502, $changed, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous> (ProviderListScreen.kt:339)");
                }
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(32), 7, (Object) null);
                final Function0<Unit> function0 = this.$onAddProvider;
                final ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher = this.$importLauncher;
                final Context context = this.$context;
                final MutableState<Boolean> mutableState = this.$showMenu$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1464233192, "C343@18840L116,340@18720L690,354@19427L66,358@19630L507,355@19510L1093:ProviderListScreen.kt#jsbuih");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(-1753879916);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function0);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$5$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderListScreenKt.AnonymousClass5.invoke$lambda$6$lambda$1$lambda$0(function0, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(14));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i4 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -145840763, "C350@19137L83,351@19241L29,352@19296L51,352@19371L10,352@19291L101:ProviderListScreen.kt#jsbuih");
                IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_add_provider, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(20), 0.0f, 2, (Object) null), 0.0f, 0L, $composer, 6, 6);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(-1753854245);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(managedActivityResultLauncher) | $composer.changedInstance(context);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$5$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ProviderListScreenKt.AnonymousClass5.invoke$lambda$6$lambda$4$lambda$3(managedActivityResultLauncher, context, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(14));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv5);
                } else {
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
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i6 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -144668839, "C373@20318L92,374@20431L29,375@20486L54,375@20564L10,375@20481L104:ProviderListScreen.kt#jsbuih");
                IconKt.Icon-ww6aTOc(FileDownloadKt.getFileDownload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_import_provider, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65534);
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(Function0 $onAddProvider, MutableState $showMenu$delegate) {
            ProviderListScreenKt.ProviderListScreen$lambda$6($showMenu$delegate, false);
            $onAddProvider.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$4$lambda$3(ManagedActivityResultLauncher $importLauncher, Context $context, MutableState $showMenu$delegate) {
            ProviderListScreenKt.ProviderListScreen$lambda$6($showMenu$delegate, false);
            SafePickerLaunchKt.safeLaunchPicker$default((ActivityResultLauncher) $importLauncher, new String[]{"application/json", "application/zip", "application/x-zip-compressed"}, $context, "ProviderList", 0, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$22$lambda$19$lambda$18(MutableState $instanceToDelete$delegate) {
        $instanceToDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderListScreen$lambda$22$lambda$21$lambda$20(ProviderRepository $providerRepository, ProviderInstance $target, MutableState $instanceToDelete$delegate) {
        $providerRepository.removeInstance($target.getId());
        AppLogger.INSTANCE.info("ProviderList", "Deleted provider instance " + $target.getId() + " (" + $target.getLabel() + ") via swipe");
        $instanceToDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderInstanceRow(final ProviderInstance instance, final int modelCount, final String apiKey, final boolean isConfigured, boolean needsReauth, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        Function0 factory$iv$iv$iv;
        long j;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        String strMaskKey;
        long j2;
        boolean needsReauth2;
        Composer $composer2 = $composer.startRestartGroup(-168921588);
        ComposerKt.sourceInformation($composer2, "C(ProviderInstanceRow)P(1,3)417@21887L3777:ProviderListScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(instance) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modelCount) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(apiKey) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isConfigured) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            z = needsReauth;
        } else if (($changed & 24576) == 0) {
            z = needsReauth;
            $dirty |= $composer2.changed(z) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        } else {
            z = needsReauth;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            needsReauth2 = z;
        } else {
            boolean needsReauth3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-168921588, $dirty2, -1, "com.openminis.app.ui.settings.ProviderInstanceRow (ProviderListScreen.kt:414)");
            }
            boolean isActive = isConfigured && instance.isEnabled();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$ProviderInstanceRow_u24lambda_u2426 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 951841447, "C424@22122L407,435@22539L29,437@22578L2167,501@25555L11,498@25405L253:ProviderListScreen.kt#jsbuih");
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8));
            if (needsReauth3) {
                $composer2.startReplaceGroup(1416179633);
                ComposerKt.sourceInformation($composer2, "428@22275L11");
                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU();
                $composer2.endReplaceGroup();
                j = j3;
            } else if (isActive) {
                $composer2.startReplaceGroup(1416182094);
                $composer2.endReplaceGroup();
                j = OmegaTokens.INSTANCE.getOk-0d7_KjU();
            } else {
                $composer2.startReplaceGroup(1416184511);
                ComposerKt.sourceInformation($composer2, "430@22410L11");
                long j4 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer2.endReplaceGroup();
                j = j4;
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU(modifier, j, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$ProviderInstanceRow_u24lambda_u2426, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1062946965, "C443@22799L10,445@22907L11,441@22716L227,447@22956L1443:ProviderListScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(instance.getLabel(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 196608, 0, 65498);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv3 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i8 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1778541549, "C452@23158L46,453@23248L10,454@23312L11,451@23125L234,458@23456L10,459@23520L11,456@23376L210,468@24162L10,461@23603L782:ProviderListScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_api_key, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            TextKt.Text--4IGK_g("·", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 6, 0, 65530);
            if (needsReauth3) {
                $composer2.startReplaceGroup(-2020817151);
                ComposerKt.sourceInformation($composer2, "464@23804L55");
                String strStringResource = StringResources_androidKt.stringResource(R.string.provider_oauth_sign_in_expired, $composer2, 0);
                $composer2.endReplaceGroup();
                strMaskKey = strStringResource;
            } else {
                String str = apiKey;
                if (!(str == null || StringsKt.isBlank(str))) {
                    $composer2.startReplaceGroup(-2020813543);
                    $composer2.endReplaceGroup();
                    strMaskKey = maskKey(apiKey);
                } else if (instance.getAllowsEmptyAPIKey()) {
                    $composer2.startReplaceGroup(-2020811045);
                    ComposerKt.sourceInformation($composer2, "466@23995L49");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.provider_no_key_required, $composer2, 0);
                    $composer2.endReplaceGroup();
                    strMaskKey = strStringResource2;
                } else {
                    $composer2.startReplaceGroup(-2020808522);
                    ComposerKt.sourceInformation($composer2, "467@24074L44");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.provider_no_api_key, $composer2, 0);
                    $composer2.endReplaceGroup();
                    strMaskKey = strStringResource3;
                }
            }
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
            if (needsReauth3) {
                $composer2.startReplaceGroup(-2020802769);
                ComposerKt.sourceInformation($composer2, "469@24243L11");
                long j5 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU();
                $composer2.endReplaceGroup();
                j2 = j5;
            } else {
                $composer2.startReplaceGroup(-2020800806);
                ComposerKt.sourceInformation($composer2, "470@24304L11");
                long j6 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                $composer2.endReplaceGroup();
                j2 = j6;
            }
            TextKt.Text--4IGK_g(strMaskKey, (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, bodySmall, $composer2, 0, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-1766774130);
            ComposerKt.sourceInformation($composer2, "476@24483L63,477@24590L10,478@24655L11,475@24450L271");
            if (modelCount > 0) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_models_count, new Object[]{Integer.valueOf(modelCount)}, $composer2, 0), (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(1416259244);
            ComposerKt.sourceInformation($composer2, "485@24823L47,486@24910L10,487@25008L11,490@25153L11,484@24794L550,495@25357L28");
            if (!instance.isEnabled()) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_disabled, $composer2, 0), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(6), Dp.constructor-impl(2)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, 0, 0, 65528);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            }
            $composer2.endReplaceGroup();
            IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            needsReauth2 = needsReauth3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = needsReauth2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderListScreenKt.ProviderInstanceRow$lambda$27(instance, modelCount, apiKey, isConfigured, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String maskKey(String key) {
        if (key.length() <= 8) {
            return "****";
        }
        return StringsKt.take(key, 6) + "..." + StringsKt.takeLast(key, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShadowVoiceRow(final ProviderRepository.ShadowVoiceProvider shadow, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-256503245);
        ComposerKt.sourceInformation($composer2, "C(ShadowVoiceRow)P(1)518@25993L1814:ProviderListScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(shadow) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-256503245, $dirty2, -1, "com.openminis.app.ui.settings.ShadowVoiceRow (ProviderListScreen.kt:517)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$ShadowVoiceRow_u24lambda_u2430 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1075977552, "C529@26403L11,525@26228L205,531@26442L29,532@26480L1059,561@27698L11,558@27548L253:ProviderListScreen.kt#jsbuih");
            IconKt.Icon-ww6aTOc(GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$ShadowVoiceRow_u24lambda_u2430, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1488668487, "C538@26705L10,540@26813L11,536@26618L231:ProviderListScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(shadow.getDisplayName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 196608, 0, 65498);
            $composer2.startReplaceGroup(48029218);
            ComposerKt.sourceInformation($composer2, "");
            List $this$ShadowVoiceRow_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = CollectionsKt.createListBuilder();
            $composer2.startReplaceGroup(48029897);
            ComposerKt.sourceInformation($composer2, "544@26965L74");
            if (!shadow.getInputModels().isEmpty()) {
                $this$ShadowVoiceRow_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428.add(StringResources_androidKt.stringResource(R.string.voice_services_stt_count, new Object[]{Integer.valueOf(shadow.getInputModels().size())}, $composer2, 0));
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(48035435);
            ComposerKt.sourceInformation($composer2, "547@27139L75");
            if (!shadow.getOutputModels().isEmpty()) {
                $this$ShadowVoiceRow_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428.add(StringResources_androidKt.stringResource(R.string.voice_services_tts_count, new Object[]{Integer.valueOf(shadow.getOutputModels().size())}, $composer2, 0));
            }
            $composer2.endReplaceGroup();
            List parts = CollectionsKt.build($this$ShadowVoiceRow_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428);
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(48041466);
            ComposerKt.sourceInformation($composer2, "553@27404L10,554@27468L11,551@27302L213");
            if (!parts.isEmpty()) {
                TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(parts, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderListScreenKt.ShadowVoiceRow$lambda$31(shadow, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean providerRowHasDividerAbove(int index) {
        return index > 0;
    }
}
