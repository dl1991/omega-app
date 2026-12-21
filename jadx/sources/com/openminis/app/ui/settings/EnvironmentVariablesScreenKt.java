package com.openminis.app.ui.settings;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SwitchKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.data.EnvVarPrivacyStore;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.deeplink.DeepLinkCoordinator;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.components.DialogTextFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aU\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"EnvironmentVariablesScreen", "", "envVarRepository", "Lcom/openminis/app/data/repository/EnvVarRepository;", "onBack", "Lkotlin/Function0;", "(Lcom/openminis/app/data/repository/EnvVarRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EnvVarFormSheet", "editEntry", "Lcom/openminis/app/data/repository/EnvVarRepository$EnvVarEntry;", "onDismiss", "prefillKey", "", "prefillValue", "prefillNote", "highlightEnabled", "", "(Lcom/openminis/app/data/repository/EnvVarRepository$EnvVarEntry;Lcom/openminis/app/data/repository/EnvVarRepository;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "app_githubDebug", "entries", "", "showAddSheet", "editEntryId", "deleteEntryId", "prefill", "Lcom/openminis/app/deeplink/DeepLinkCoordinator$EnvVarCreate;", "privacyEnabled", "keyText", "valueText", "noteText", "enabled"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EnvironmentVariablesScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvVarFormSheet$lambda$43(EnvVarRepository.EnvVarEntry envVarEntry, EnvVarRepository envVarRepository, Function0 function0, String str, String str2, String str3, boolean z, int i, int i2, Composer composer, int i3) {
        EnvVarFormSheet(envVarEntry, envVarRepository, function0, str, str2, str3, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvironmentVariablesScreen$lambda$27(EnvVarRepository envVarRepository, Function0 function0, int i, Composer composer, int i2) {
        EnvironmentVariablesScreen(envVarRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EnvironmentVariablesScreen(final EnvVarRepository envVarRepository, final Function0<Unit> onBack, Composer $composer, int $changed) {
        final int i;
        EnvVarRepository.EnvVarEntry editing;
        String str;
        Object it$iv;
        final MutableState prefill$delegate;
        final MutableState showAddSheet$delegate;
        final MutableState deleteEntryId$delegate;
        Object next;
        EnvVarRepository.EnvVarEntry it;
        final EnvVarRepository envVarRepository2;
        Composer $composer2;
        Object next2;
        final MutableState deleteEntryId$delegate2;
        EnvVarRepository.EnvVarEntry it2;
        Intrinsics.checkNotNullParameter(envVarRepository, "envVarRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1321648123);
        ComposerKt.sourceInformation($composer3, "C(EnvironmentVariablesScreen)63@2865L16,64@2906L34,65@2964L42,66@3032L42,70@3296L68,73@3544L34,74@3601L44,75@3695L7,77@3729L775,77@3708L796,95@4582L16,96@4623L54,99@4717L38,103@4915L184,108@5107L6801,98@4683L7225,253@12740L24,256@12946L316,264@13292L168,254@12786L47,252@12696L775:EnvironmentVariablesScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(envVarRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1321648123, $dirty2, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen (EnvironmentVariablesScreen.kt:62)");
            }
            final State entries$delegate = SnapshotStateKt.collectAsState(envVarRepository.getEntries(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-1297803911);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            MutableState showAddSheet$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1297802047);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            final MutableState editEntryId$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1297799871);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            final MutableState deleteEntryId$delegate3 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1297791397);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            MutableState prefill$delegate2 = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1297783495);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            final MutableState highlightEnabled$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1297781661);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv7 = value$iv5;
            }
            final MutableState visibleKeys = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localClipboardManager);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final ClipboardManager clipboardManager = (ClipboardManager) objConsume;
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1297776834);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(envVarRepository);
            Object value$iv6 = $composer3.rememberedValue();
            if (invalid$iv || value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$1$1(envVarRepository, prefill$delegate2, editEntryId$delegate, highlightEnabled$delegate, showAddSheet$delegate2, null);
                $composer3.updateRememberedValue(value$iv6);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv6, $composer3, 6);
            final State privacyEnabled$delegate = SnapshotStateKt.collectAsState(EnvVarPrivacyStore.INSTANCE.getEnabled(), null, $composer3, 0, 1);
            List<EnvVarRepository.EnvVarEntry> listEnvironmentVariablesScreen$lambda$0 = EnvironmentVariablesScreen$lambda$0(entries$delegate);
            $composer3.startReplaceGroup(-1297748947);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(listEnvironmentVariablesScreen$lambda$0);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = envVarRepository.duplicateKeys();
                $composer3.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            final Set duplicateKeys = (Set) it$iv8;
            $composer3.endReplaceGroup();
            MutableState showAddSheet$delegate3 = deleteEntryId$delegate3;
            i = $changed;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.env_var_title, $composer3, 0), onBack, ComposableLambdaKt.rememberComposableLambda(-958592189, true, new AnonymousClass2(showAddSheet$delegate2), $composer3, 54), null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-2099176615, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt.EnvironmentVariablesScreen.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer4, "C110@5155L47,111@5225L47,112@5284L304,109@5117L471,122@5636L47,123@5706L47,124@5765L6097,121@5598L6264,227@11872L30:EnvironmentVariablesScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2099176615, $changed2, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen.<anonymous> (EnvironmentVariablesScreen.kt:109)");
                        }
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.env_var_privacy_header, $composer4, 0), StringResources_androidKt.stringResource(R.string.env_var_privacy_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-89943363, true, new AnonymousClass1(privacyEnabled$delegate), $composer4, 54), $composer4, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.env_var_section_header, $composer4, 0), StringResources_androidKt.stringResource(R.string.env_var_section_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1685233804, true, new AnonymousClass2(entries$delegate, visibleKeys, envVarRepository, duplicateKeys, editEntryId$delegate, clipboardManager, deleteEntryId$delegate3), $composer4, 54), $composer4, 3072, 4);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ State<Boolean> $privacyEnabled$delegate;

                    AnonymousClass1(State<Boolean> state) {
                        this.$privacyEnabled$delegate = state;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C114@5341L47,116@5466L60,113@5298L280:EnvironmentVariablesScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-89943363, $changed, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen.<anonymous>.<anonymous> (EnvironmentVariablesScreen.kt:113)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.env_var_privacy_toggle, $composer, 0);
                            boolean zEnvironmentVariablesScreen$lambda$18 = EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$18(this.$privacyEnabled$delegate);
                            $composer.startReplaceGroup(-1130643951);
                            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return EnvironmentVariablesScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, zEnvironmentVariablesScreen$lambda$18, (Function1) it$iv, null, 0L, false, false, $composer, 12585984, 114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(boolean it) {
                        EnvVarPrivacyStore.INSTANCE.setEnabled(it);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ ClipboardManager $clipboardManager;
                    final /* synthetic */ MutableState<String> $deleteEntryId$delegate;
                    final /* synthetic */ Set<String> $duplicateKeys;
                    final /* synthetic */ MutableState<String> $editEntryId$delegate;
                    final /* synthetic */ State<List<EnvVarRepository.EnvVarEntry>> $entries$delegate;
                    final /* synthetic */ EnvVarRepository $envVarRepository;
                    final /* synthetic */ MutableState<Set<String>> $visibleKeys;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(State<? extends List<EnvVarRepository.EnvVarEntry>> state, MutableState<Set<String>> mutableState, EnvVarRepository envVarRepository, Set<String> set, MutableState<String> mutableState2, ClipboardManager clipboardManager, MutableState<String> mutableState3) {
                        this.$entries$delegate = state;
                        this.$visibleKeys = mutableState;
                        this.$envVarRepository = envVarRepository;
                        this.$duplicateKeys = set;
                        this.$editEntryId$delegate = mutableState2;
                        this.$clipboardManager = clipboardManager;
                        this.$deleteEntryId$delegate = mutableState3;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        String value;
                        char c;
                        String strStringResource;
                        long j;
                        int index;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation(composer, "C:EnvironmentVariablesScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1685233804, $changed, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen.<anonymous>.<anonymous> (EnvironmentVariablesScreen.kt:125)");
                            }
                            if (EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$0(this.$entries$delegate).isEmpty()) {
                                composer.startReplaceGroup(-689858218);
                                ComposerKt.sourceInformation(composer, "129@6021L878");
                                Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(24));
                                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerHorizontally, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                int $changed$iv$iv = (438 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv$iv);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    composer.createNode(constructor);
                                } else {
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
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i2 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -1444257827, "C137@6413L44,138@6505L10,139@6574L11,136@6383L235,142@6669L45,143@6762L10,144@6830L11,141@6639L242:EnvironmentVariablesScreen.kt#jsbuih");
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_empty_title, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65530);
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_empty_action, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(-688631672);
                                ComposerKt.sourceInformation(composer, "163@7944L48,164@8079L49,*174@8766L26,175@8829L2968,167@8340L3480");
                                Iterable $this$forEachIndexed$iv = EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$0(this.$entries$delegate);
                                MutableState<Set<String>> mutableState = this.$visibleKeys;
                                EnvVarRepository envVarRepository = this.$envVarRepository;
                                Set<String> set = this.$duplicateKeys;
                                State<List<EnvVarRepository.EnvVarEntry>> state = this.$entries$delegate;
                                final MutableState<String> mutableState2 = this.$editEntryId$delegate;
                                ClipboardManager clipboardManager = this.$clipboardManager;
                                MutableState<String> mutableState3 = this.$deleteEntryId$delegate;
                                int index$iv = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv2 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final EnvVarRepository.EnvVarEntry entry = (EnvVarRepository.EnvVarEntry) item$iv;
                                    boolean isVisible = mutableState.getValue().contains(entry.getKey());
                                    if (isVisible) {
                                        value = envVarRepository.getValue(entry.getKey());
                                        if (value == null) {
                                            value = "";
                                        }
                                    } else {
                                        value = "••••••••";
                                    }
                                    String displayValue = value;
                                    String[] strArr = new String[2];
                                    if (entry.getEnabled()) {
                                        c = 0;
                                        strStringResource = null;
                                    } else {
                                        c = 0;
                                        strStringResource = StringResources_androidKt.stringResource(R.string.env_var_status_disabled, composer, 0);
                                    }
                                    strArr[c] = strStringResource;
                                    String upperCase = entry.getKey().toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    strArr[1] = set.contains(upperCase) ? "⚠ " + StringResources_androidKt.stringResource(R.string.env_var_status_duplicate, composer, 0) : null;
                                    String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                                    if (strJoinToString$default.length() == 0) {
                                        strJoinToString$default = null;
                                    }
                                    String tags = strJoinToString$default;
                                    String[] strArr2 = new String[3];
                                    strArr2[0] = tags;
                                    strArr2[1] = displayValue;
                                    String note = entry.getNote();
                                    if (note.length() == 0) {
                                        note = null;
                                    }
                                    strArr2[2] = note;
                                    String subtitleText = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.LF, null, null, 0, null, null, 62, null);
                                    String key = entry.getKey();
                                    if (entry.getEnabled()) {
                                        composer.startReplaceGroup(230573821);
                                        ComposerKt.sourceInformation(composer, "170@8515L11");
                                        long onSurface = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface();
                                        $composer.endReplaceGroup();
                                        j = onSurface;
                                    } else {
                                        composer.startReplaceGroup(230576231);
                                        ComposerKt.sourceInformation(composer, "171@8580L11");
                                        long onSurface2 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface();
                                        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurface2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface2) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface2) : 0.0f);
                                        $composer.endReplaceGroup();
                                        j = jM5201copywmQWz5c;
                                    }
                                    boolean z = index$iv < EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$0(state).size() - 1;
                                    composer.startReplaceGroup(230581486);
                                    ComposerKt.sourceInformation(composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
                                    boolean invalid$iv = composer.changed(entry);
                                    Object value$iv = $composer.rememberedValue();
                                    if (!invalid$iv) {
                                        index = index$iv;
                                        if (value$iv == Composer.INSTANCE.getEmpty()) {
                                        }
                                        Function0 function0 = (Function0) value$iv;
                                        $composer.endReplaceGroup();
                                        ClipboardManager clipboardManager2 = clipboardManager;
                                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-515382459, true, new EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$3$2$2$2(isVisible, entry, envVarRepository, clipboardManager2, mutableState, mutableState3), composer, 54);
                                        composer = $composer;
                                        SettingsComponentsKt.m12361SettingsRowGQfvpZY(key, subtitleText, null, 0L, function0, false, z, j, composableLambdaRememberComposableLambda, 0.0f, null, composer, 100859904, 0, 1548);
                                        mutableState = mutableState;
                                        mutableState2 = mutableState2;
                                        state = state;
                                        clipboardManager = clipboardManager2;
                                        mutableState3 = mutableState3;
                                        set = set;
                                        index$iv = index$iv2;
                                        envVarRepository = envVarRepository;
                                    } else {
                                        index = index$iv;
                                    }
                                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return EnvironmentVariablesScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$5$lambda$4$lambda$3(entry, mutableState2);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    Function0 function1 = (Function0) value$iv;
                                    $composer.endReplaceGroup();
                                    ClipboardManager clipboardManager3 = clipboardManager;
                                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-515382459, true, new EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$3$2$2$2(isVisible, entry, envVarRepository, clipboardManager3, mutableState, mutableState3), composer, 54);
                                    composer = $composer;
                                    SettingsComponentsKt.m12361SettingsRowGQfvpZY(key, subtitleText, null, 0L, function1, false, z, j, composableLambdaRememberComposableLambda2, 0.0f, null, composer, 100859904, 0, 1548);
                                    mutableState = mutableState;
                                    mutableState2 = mutableState2;
                                    state = state;
                                    clipboardManager = clipboardManager3;
                                    mutableState3 = mutableState3;
                                    set = set;
                                    index$iv = index$iv2;
                                    envVarRepository = envVarRepository;
                                }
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
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3(EnvVarRepository.EnvVarEntry $entry, MutableState $editEntryId$delegate) {
                        EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$6($editEntryId$delegate, $entry.getId());
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), $composer3, ($dirty2 & 112) | 100663680, 248);
            $composer3.startReplaceGroup(-1297514355);
            ComposerKt.sourceInformation($composer3, "240@12390L159,233@12065L495");
            if (EnvironmentVariablesScreen$lambda$2(showAddSheet$delegate2) || EnvironmentVariablesScreen$lambda$5(editEntryId$delegate) != null) {
                String id = EnvironmentVariablesScreen$lambda$5(editEntryId$delegate);
                if (id != null) {
                    Iterator<T> it3 = EnvironmentVariablesScreen$lambda$0(entries$delegate).iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it3.next();
                            it = (EnvVarRepository.EnvVarEntry) next;
                        }
                    } while (!Intrinsics.areEqual(it.getId(), id));
                    editing = (EnvVarRepository.EnvVarEntry) next;
                } else {
                    editing = null;
                }
                DeepLinkCoordinator.EnvVarCreate envVarCreateEnvironmentVariablesScreen$lambda$11 = EnvironmentVariablesScreen$lambda$11(prefill$delegate2);
                String key = envVarCreateEnvironmentVariablesScreen$lambda$11 != null ? envVarCreateEnvironmentVariablesScreen$lambda$11.getKey() : null;
                String str2 = key == null ? "" : key;
                DeepLinkCoordinator.EnvVarCreate envVarCreateEnvironmentVariablesScreen$lambda$12 = EnvironmentVariablesScreen$lambda$11(prefill$delegate2);
                String value = envVarCreateEnvironmentVariablesScreen$lambda$12 != null ? envVarCreateEnvironmentVariablesScreen$lambda$12.getValue() : null;
                String str3 = value == null ? "" : value;
                DeepLinkCoordinator.EnvVarCreate envVarCreateEnvironmentVariablesScreen$lambda$13 = EnvironmentVariablesScreen$lambda$11(prefill$delegate2);
                String note = envVarCreateEnvironmentVariablesScreen$lambda$13 != null ? envVarCreateEnvironmentVariablesScreen$lambda$13.getNote() : null;
                if (note == null) {
                    note = "";
                }
                boolean zEnvironmentVariablesScreen$lambda$14 = EnvironmentVariablesScreen$lambda$14(highlightEnabled$delegate);
                $composer3.startReplaceGroup(-1297500298);
                str = "CC(remember):EnvironmentVariablesScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer3, str);
                Object it$iv9 = $composer3.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    prefill$delegate = prefill$delegate2;
                    showAddSheet$delegate = showAddSheet$delegate2;
                    deleteEntryId$delegate = editEntryId$delegate;
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$23$lambda$22(showAddSheet$delegate, deleteEntryId$delegate, prefill$delegate, highlightEnabled$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv8);
                    it$iv = value$iv8;
                } else {
                    it$iv = it$iv9;
                    prefill$delegate = prefill$delegate2;
                    showAddSheet$delegate = showAddSheet$delegate2;
                    deleteEntryId$delegate = editEntryId$delegate;
                }
                $composer3.endReplaceGroup();
                EnvVarFormSheet(editing, envVarRepository, (Function0) it$iv, str2, str3, note, zEnvironmentVariablesScreen$lambda$14, $composer3, (($dirty2 << 3) & 112) | 384, 0);
            } else {
                showAddSheet$delegate = showAddSheet$delegate2;
                showAddSheet$delegate3 = showAddSheet$delegate3;
                prefill$delegate = prefill$delegate2;
                str = "CC(remember):EnvironmentVariablesScreen.kt#9igjgp";
            }
            r7.endReplaceGroup();
            if (EnvironmentVariablesScreen$lambda$8(showAddSheet$delegate3) == null) {
                envVarRepository2 = envVarRepository;
                $composer2 = r7;
            } else {
                Iterator<T> it4 = EnvironmentVariablesScreen$lambda$0(entries$delegate).iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it4.next();
                        it2 = (EnvVarRepository.EnvVarEntry) next2;
                    }
                } while (!Intrinsics.areEqual(it2.getId(), EnvironmentVariablesScreen$lambda$8(showAddSheet$delegate3)));
                final EnvVarRepository.EnvVarEntry entry = (EnvVarRepository.EnvVarEntry) next2;
                r7.startReplaceGroup(-1297489233);
                ComposerKt.sourceInformation(r7, str);
                Object it$iv10 = r7.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    deleteEntryId$delegate2 = showAddSheet$delegate3;
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$26$lambda$25(deleteEntryId$delegate2);
                        }
                    };
                    r7.updateRememberedValue(value$iv9);
                    it$iv10 = value$iv9;
                } else {
                    deleteEntryId$delegate2 = showAddSheet$delegate3;
                }
                $composer2 = $composer3;
                $composer2.endReplaceGroup();
                envVarRepository2 = envVarRepository;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv10, ComposableLambdaKt.rememberComposableLambda(1800945925, true, new AnonymousClass6(envVarRepository2, deleteEntryId$delegate2), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1923749565, true, new AnonymousClass7(deleteEntryId$delegate2), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1353477759, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt.EnvironmentVariablesScreen.8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        String key2;
                        ComposerKt.sourceInformation($composer4, "C254@12788L43:EnvironmentVariablesScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1353477759, $changed2, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen.<anonymous> (EnvironmentVariablesScreen.kt:254)");
                        }
                        EnvVarRepository.EnvVarEntry envVarEntry = entry;
                        if (envVarEntry == null || (key2 = envVarEntry.getKey()) == null) {
                            key2 = "variable";
                        }
                        TextKt.m3225Text4IGK_g("Delete " + key2 + "?", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), ComposableSingletons$EnvironmentVariablesScreenKt.INSTANCE.m11908getLambda6$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            envVarRepository2 = envVarRepository;
            $composer2 = $composer3;
            i = $changed;
            onBack = onBack;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$27(envVarRepository2, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<EnvVarRepository.EnvVarEntry> EnvironmentVariablesScreen$lambda$0(State<? extends List<EnvVarRepository.EnvVarEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean EnvironmentVariablesScreen$lambda$2(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvironmentVariablesScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String EnvironmentVariablesScreen$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvironmentVariablesScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String EnvironmentVariablesScreen$lambda$8(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvironmentVariablesScreen$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final DeepLinkCoordinator.EnvVarCreate EnvironmentVariablesScreen$lambda$11(MutableState<DeepLinkCoordinator.EnvVarCreate> mutableState) {
        MutableState<DeepLinkCoordinator.EnvVarCreate> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean EnvironmentVariablesScreen$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvironmentVariablesScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean EnvironmentVariablesScreen$lambda$18(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showAddSheet$delegate;

        AnonymousClass2(MutableState<Boolean> mutableState) {
            this.$showAddSheet$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showAddSheet$delegate) {
            EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$3($showAddSheet$delegate, true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C104@4950L23,104@4929L160:EnvironmentVariablesScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-958592189, $changed, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen.<anonymous> (EnvironmentVariablesScreen.kt:104)");
            }
            $composer.startReplaceGroup(-1406800787);
            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showAddSheet$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EnvironmentVariablesScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$EnvironmentVariablesScreenKt.INSTANCE.m11903getLambda1$app_githubDebug(), $composer, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvironmentVariablesScreen$lambda$23$lambda$22(MutableState $showAddSheet$delegate, MutableState $editEntryId$delegate, MutableState $prefill$delegate, MutableState $highlightEnabled$delegate) {
        EnvironmentVariablesScreen$lambda$3($showAddSheet$delegate, false);
        $editEntryId$delegate.setValue(null);
        $prefill$delegate.setValue(null);
        EnvironmentVariablesScreen$lambda$15($highlightEnabled$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvironmentVariablesScreen$lambda$26$lambda$25(MutableState $deleteEntryId$delegate) {
        $deleteEntryId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteEntryId$delegate;
        final /* synthetic */ EnvVarRepository $envVarRepository;

        AnonymousClass6(EnvVarRepository envVarRepository, MutableState<String> mutableState) {
            this.$envVarRepository = envVarRepository;
            this.$deleteEntryId$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C257@12990L131,257@12964L284:EnvironmentVariablesScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1800945925, $changed, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen.<anonymous> (EnvironmentVariablesScreen.kt:257)");
            }
            $composer.startReplaceGroup(-1406543399);
            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$envVarRepository);
            final MutableState<String> mutableState = this.$deleteEntryId$delegate;
            final EnvVarRepository envVarRepository = this.$envVarRepository;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EnvironmentVariablesScreenKt.AnonymousClass6.invoke$lambda$2$lambda$1(mutableState, envVarRepository);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$EnvironmentVariablesScreenKt.INSTANCE.m11906getLambda4$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState $deleteEntryId$delegate, EnvVarRepository $envVarRepository) throws JSONException {
            String it = EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$8($deleteEntryId$delegate);
            if (it != null) {
                $envVarRepository.delete(it);
            }
            EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$9($deleteEntryId$delegate, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteEntryId$delegate;

        AnonymousClass7(MutableState<String> mutableState) {
            this.$deleteEntryId$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $deleteEntryId$delegate) {
            EnvironmentVariablesScreenKt.EnvironmentVariablesScreen$lambda$9($deleteEntryId$delegate, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C265@13336L24,265@13310L136:EnvironmentVariablesScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1923749565, $changed, -1, "com.openminis.app.ui.settings.EnvironmentVariablesScreen.<anonymous> (EnvironmentVariablesScreen.kt:265)");
            }
            $composer.startReplaceGroup(-1406532434);
            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            final MutableState<String> mutableState = this.$deleteEntryId$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvironmentVariablesScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EnvironmentVariablesScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$EnvironmentVariablesScreenKt.INSTANCE.m11907getLambda5$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:141:0x0209  */
    private static final void EnvVarFormSheet(final EnvVarRepository.EnvVarEntry editEntry, final EnvVarRepository envVarRepository, final Function0<Unit> function0, String prefillKey, String prefillValue, String prefillNote, boolean highlightEnabled, Composer $composer, final int $changed, final int i) {
        String str;
        String str2;
        String str3;
        boolean z;
        String prefillKey2;
        String prefillValue2;
        String prefillNote2;
        boolean highlightEnabled2;
        String str4;
        String errorText;
        Composer $composer2;
        boolean z2;
        boolean z3;
        String key;
        Composer $composer3 = $composer.startRestartGroup(-1348813695);
        ComposerKt.sourceInformation($composer3, "C(EnvVarFormSheet)P(!2,3,4,6,5)286@13943L59,287@14022L57,290@14232L227,297@14480L134,300@14634L55,317@15325L6009,314@15230L6104:EnvironmentVariablesScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(editEntry) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(envVarRepository) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            str = prefillKey;
        } else if (($changed & 3072) == 0) {
            str = prefillKey;
            $dirty |= $composer3.changed(str) ? 2048 : 1024;
        } else {
            str = prefillKey;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            str2 = prefillValue;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            str2 = prefillValue;
            $dirty |= $composer3.changed(str2) ? 16384 : 8192;
        } else {
            str2 = prefillValue;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            str3 = prefillNote;
        } else if ((196608 & $changed) == 0) {
            str3 = prefillNote;
            $dirty |= $composer3.changed(str3) ? 131072 : 65536;
        } else {
            str3 = prefillNote;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
            z = highlightEnabled;
        } else if ((1572864 & $changed) == 0) {
            z = highlightEnabled;
            $dirty |= $composer3.changed(z) ? 1048576 : 524288;
        } else {
            z = highlightEnabled;
        }
        if (($dirty & 599187) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            prefillKey2 = str;
            prefillValue2 = str2;
            prefillNote2 = str3;
            highlightEnabled2 = z;
            $composer2 = $composer3;
        } else {
            prefillKey2 = i2 != 0 ? "" : str;
            prefillValue2 = i3 != 0 ? "" : str2;
            prefillNote2 = i4 != 0 ? "" : str3;
            highlightEnabled2 = i5 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1348813695, $dirty, -1, "com.openminis.app.ui.settings.EnvVarFormSheet (EnvironmentVariablesScreen.kt:283)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2);
            $composer3.startReplaceGroup(1567607891);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default((editEntry == null || (key = editEntry.getKey()) == null) ? prefillKey2 : key, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState keyText$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1567614781);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                String it = prefillValue2;
                if (editEntry == null) {
                    z3 = false;
                } else {
                    if (it.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                String value = z3 ? prefillValue2 : null;
                if (value == null) {
                    value = editEntry != null ? envVarRepository.getValue(editEntry.getKey()) : null;
                    if (value == null) {
                        value = prefillValue2;
                    }
                }
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(value, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState valueText$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1567622624);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                String it2 = prefillNote2;
                if (editEntry == null) {
                    z2 = false;
                } else {
                    if (it2.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                String note = z2 ? prefillNote2 : null;
                if (note == null) {
                    note = editEntry != null ? editEntry.getNote() : null;
                    if (note == null) {
                        note = prefillNote2;
                    }
                }
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(note, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState noteText$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1567627473);
            ComposerKt.sourceInformation($composer3, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                str4 = null;
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(editEntry != null ? editEntry.getEnabled() : true), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            } else {
                str4 = null;
            }
            MutableState enabled$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            int $dirty2 = $dirty;
            boolean isEditing = editEntry != null;
            String normalizedKey = StringsKt.trim((CharSequence) EnvVarFormSheet$lambda$29(keyText$delegate)).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(normalizedKey, "toUpperCase(...)");
            boolean isValid = envVarRepository.isValidKey(normalizedKey);
            boolean isDuplicate = envVarRepository.isDuplicateKey(normalizedKey, editEntry != null ? editEntry.getId() : str4);
            boolean canSave = (!isValid || isDuplicate || StringsKt.isBlank(EnvVarFormSheet$lambda$29(keyText$delegate))) ? false : true;
            if (!StringsKt.isBlank(EnvVarFormSheet$lambda$29(keyText$delegate)) && !isValid) {
                $composer3.startReplaceGroup(1567641580);
                ComposerKt.sourceInformation($composer3, "309@15075L50");
                String strStringResource = StringResources_androidKt.stringResource(R.string.env_var_error_invalid_key, $composer3, 0);
                $composer3.endReplaceGroup();
                errorText = strStringResource;
            } else if (isDuplicate) {
                $composer3.startReplaceGroup(1567643946);
                ComposerKt.sourceInformation($composer3, "310@15149L48");
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.env_var_error_duplicate, $composer3, 0);
                $composer3.endReplaceGroup();
                errorText = strStringResource2;
            } else {
                $composer3.startReplaceGroup(1352385187);
                $composer3.endReplaceGroup();
                errorText = str4;
            }
            $composer2 = $composer3;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(function0, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(1887678430, true, new AnonymousClass1(isEditing, errorText, highlightEnabled2, keyText$delegate, valueText$delegate, noteText$delegate, enabled$delegate, function0, envVarRepository, editEntry, canSave), $composer3, 54), $composer2, ($dirty2 >> 6) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str5 = prefillKey2;
            final String str6 = prefillValue2;
            final String str7 = prefillNote2;
            final boolean z4 = highlightEnabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$43(editEntry, envVarRepository, function0, str5, str6, str7, z4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String EnvVarFormSheet$lambda$29(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvVarFormSheet$lambda$30(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String EnvVarFormSheet$lambda$34(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvVarFormSheet$lambda$35(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String EnvVarFormSheet$lambda$38(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvVarFormSheet$lambda$39(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean EnvVarFormSheet$lambda$41(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvVarFormSheet$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvVarFormSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: EnvironmentVariablesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $canSave;
        final /* synthetic */ EnvVarRepository.EnvVarEntry $editEntry;
        final /* synthetic */ MutableState<Boolean> $enabled$delegate;
        final /* synthetic */ EnvVarRepository $envVarRepository;
        final /* synthetic */ String $errorText;
        final /* synthetic */ boolean $highlightEnabled;
        final /* synthetic */ boolean $isEditing;
        final /* synthetic */ MutableState<String> $keyText$delegate;
        final /* synthetic */ MutableState<String> $noteText$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<String> $valueText$delegate;

        AnonymousClass1(boolean z, String str, boolean z2, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Function0<Unit> function0, EnvVarRepository envVarRepository, EnvVarRepository.EnvVarEntry envVarEntry, boolean z3) {
            this.$isEditing = z;
            this.$errorText = str;
            this.$highlightEnabled = z2;
            this.$keyText$delegate = mutableState;
            this.$valueText$delegate = mutableState2;
            this.$noteText$delegate = mutableState3;
            this.$enabled$delegate = mutableState4;
            this.$onDismiss = function0;
            this.$envVarRepository = envVarRepository;
            this.$editEntry = envVarEntry;
            this.$canSave = z3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            int i;
            int i2;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C318@15335L5993:EnvironmentVariablesScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1887678430, $changed, -1, "com.openminis.app.ui.settings.EnvVarFormSheet.<anonymous> (EnvironmentVariablesScreen.kt:318)");
            }
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(32), 7, null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
            final boolean z = this.$isEditing;
            String str = this.$errorText;
            boolean z2 = this.$highlightEnabled;
            final MutableState<String> mutableState = this.$keyText$delegate;
            final MutableState<String> mutableState2 = this.$valueText$delegate;
            final MutableState<String> mutableState3 = this.$noteText$delegate;
            final MutableState<Boolean> mutableState4 = this.$enabled$delegate;
            final Function0<Unit> function3 = this.$onDismiss;
            final EnvVarRepository envVarRepository = this.$envVarRepository;
            final EnvVarRepository.EnvVarEntry envVarEntry = this.$editEntry;
            boolean z3 = this.$canSave;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -655907053, "C327@15783L10,325@15598L222,331@15863L43,332@15946L10,333@16008L11,330@15834L217,335@16064L29,341@16340L10,338@16188L28,336@16106L310,353@16760L44,354@16844L10,355@16906L11,352@16731L218,357@16962L29,360@17088L18,363@17216L10,358@17004L288,370@17531L43,371@17614L10,372@17676L11,369@17502L217,374@17732L29,377@17857L17,378@17906L55,375@17774L237,423@20132L1186:EnvironmentVariablesScreen.kt#jsbuih");
            if (z) {
                $composer.startReplaceGroup(117384776);
                ComposerKt.sourceInformation($composer, "326@15642L48");
                i2 = R.string.env_var_form_edit_title;
                i = 0;
            } else {
                i = 0;
                $composer.startReplaceGroup(117386503);
                ComposerKt.sourceInformation($composer, "326@15696L47");
                i2 = R.string.env_var_form_add_title;
            }
            String strStringResource = StringResources_androidKt.stringResource(i2, $composer, i);
            $composer.endReplaceGroup();
            TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 0, 0, 65534);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_field_name, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
            String strEnvVarFormSheet$lambda$29 = EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$29(mutableState);
            boolean z4 = str != null;
            TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
            TextStyle textStyleM7406copyp1EtxEg = bodyMedium.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyMedium.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodyMedium.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium.paragraphStyle.getTextMotion() : null);
            $composer.startReplaceGroup(117402228);
            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvVarFormSheet$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EnvironmentVariablesScreenKt.AnonymousClass1.invoke$lambda$13$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strEnvVarFormSheet$lambda$29, (Function1) it$iv, null, null, z4, true, false, false, 0, null, null, null, null, textStyleM7406copyp1EtxEg, null, $composer, 196656, 0, 24524);
            $composer.startReplaceGroup(117410200);
            ComposerKt.sourceInformation($composer, "344@16470L29,347@16602L10,348@16667L11,345@16516L187");
            if (str != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                TextKt.m3225Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
            }
            $composer.endReplaceGroup();
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_field_value, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
            String strEnvVarFormSheet$lambda$34 = EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$34(mutableState2);
            $composer.startReplaceGroup(117431018);
            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvVarFormSheet$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EnvironmentVariablesScreenKt.AnonymousClass1.invoke$lambda$13$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
            DialogTextFieldKt.DialogTextField(strEnvVarFormSheet$lambda$34, (Function1) it$iv2, null, null, false, false, false, false, 3, null, null, null, null, bodyMedium2.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyMedium2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium2.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodyMedium2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium2.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium2.paragraphStyle.getTextMotion() : null), null, $composer, 100859952, 0, 24284);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_field_note, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
            String strEnvVarFormSheet$lambda$38 = EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$38(mutableState3);
            $composer.startReplaceGroup(117455625);
            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvVarFormSheet$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EnvironmentVariablesScreenKt.AnonymousClass1.invoke$lambda$13$lambda$5$lambda$4(mutableState3, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            DialogTextFieldKt.DialogTextField(strEnvVarFormSheet$lambda$38, (Function1) it$iv3, null, StringResources_androidKt.stringResource(R.string.env_var_field_note_placeholder, $composer, 0), false, true, false, false, 0, null, null, null, null, null, null, $composer, 196656, 0, 32724);
            $composer.startReplaceGroup(117465712);
            ComposerKt.sourceInformation($composer, "384@18143L1961");
            if (z) {
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(117469725);
                ComposerKt.sourceInformation($composer, "389@18391L11");
                Modifier.Companion companionM259backgroundbw27NRU = (!z2 || EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$41(mutableState4)) ? Modifier.INSTANCE : BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimaryContainer(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
                $composer.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default.then(companionM259backgroundbw27NRU), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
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
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -834116778, "C403@19157L567,415@19782L47,416@19877L10,417@19946L11,414@19745L341:EnvironmentVariablesScreen.kt#jsbuih");
                $composer.startReplaceGroup(2051302039);
                ComposerKt.sourceInformation($composer, "397@18789L51,398@18892L10,399@18964L11,396@18748L366");
                if (z2 && !EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$41(mutableState4)) {
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_disabled_highlight, $composer, 0), PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnPrimaryContainer(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv3 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                int $i$f$Row = ((390 >> 3) & 14) | ((390 >> 3) & 112);
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $i$f$Row);
                int $changed$iv$iv3 = (390 << 3) & 112;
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
                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2413_u24lambda_u249_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1179293280, "C408@19410L47,409@19509L10,407@19369L247,412@19685L16,412@19641L61:EnvironmentVariablesScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_enabled_toggle, $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u249_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65532);
                boolean zEnvVarFormSheet$lambda$41 = EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$41(mutableState4);
                $composer.startReplaceGroup(1901630726);
                ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
                Object value$iv4 = $composer.rememberedValue();
                if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvVarFormSheet$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EnvironmentVariablesScreenKt.AnonymousClass1.invoke$lambda$13$lambda$9$lambda$8$lambda$7$lambda$6(mutableState4, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                }
                $composer.endReplaceGroup();
                SwitchKt.Switch(zEnvVarFormSheet$lambda$41, (Function1) value$iv4, null, null, false, null, null, $composer, 48, ConfigOffloadHandler.EXIT_TIMEOUT);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_var_enabled_footer, $composer, 0), PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 48, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            } else {
                mutableState2 = mutableState2;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv4 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor4);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i10 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -832551030, "C427@20278L121,431@20463L643,443@21165L139,430@20416L888:EnvironmentVariablesScreen.kt#jsbuih");
            MinisButtonKt.MinisTextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$EnvironmentVariablesScreenKt.INSTANCE.m11909getLambda7$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            $composer.startReplaceGroup(2051359034);
            ComposerKt.sourceInformation($composer, "CC(remember):EnvironmentVariablesScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(z) | $composer.changedInstance(envVarRepository) | $composer.changed(envVarEntry) | $composer.changed(function3);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                final MutableState<String> mutableState5 = mutableState2;
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvVarFormSheet$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EnvironmentVariablesScreenKt.AnonymousClass1.invoke$lambda$13$lambda$12$lambda$11$lambda$10(z, envVarRepository, envVarEntry, function3, mutableState, mutableState5, mutableState3, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            r9.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv4, null, z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(787944110, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.EnvironmentVariablesScreenKt$EnvVarFormSheet$1$1$5$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope MinisTextButton, Composer $composer2, int $changed2) {
                    int i11;
                    Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                    ComposerKt.sourceInformation($composer2, "C444@21187L99:EnvironmentVariablesScreen.kt#jsbuih");
                    if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(787944110, $changed2, -1, "com.openminis.app.ui.settings.EnvVarFormSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EnvironmentVariablesScreen.kt:444)");
                    }
                    if (z) {
                        $composer2.startReplaceGroup(1901679450);
                        ComposerKt.sourceInformation($composer2, "444@21207L36");
                        i11 = R.string.common_save;
                    } else {
                        $composer2.startReplaceGroup(1901680794);
                        ComposerKt.sourceInformation($composer2, "444@21249L36");
                        i11 = R.string.env_var_add;
                    }
                    String strStringResource2 = StringResources_androidKt.stringResource(i11, $composer2, 0);
                    $composer2.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(strStringResource2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$1$lambda$0(MutableState $keyText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String upperCase = it.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$30($keyText$delegate, upperCase);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$3$lambda$2(MutableState $valueText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$35($valueText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$5$lambda$4(MutableState $noteText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$39($noteText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$9$lambda$8$lambda$7$lambda$6(MutableState $enabled$delegate, boolean it) {
            EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$42($enabled$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$10(boolean $isEditing, EnvVarRepository $envVarRepository, EnvVarRepository.EnvVarEntry $editEntry, Function0 $onDismiss, MutableState $keyText$delegate, MutableState $valueText$delegate, MutableState $noteText$delegate, MutableState $enabled$delegate) {
            boolean success;
            if (!$isEditing) {
                success = EnvVarRepository.add$default($envVarRepository, EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$29($keyText$delegate), EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$34($valueText$delegate), EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$38($noteText$delegate), false, 8, null);
            } else {
                Intrinsics.checkNotNull($editEntry);
                success = $envVarRepository.update($editEntry.getId(), EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$29($keyText$delegate), EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$34($valueText$delegate), EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$38($noteText$delegate)) && (EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$41($enabled$delegate) == $editEntry.getEnabled() || $envVarRepository.setEnabled($editEntry.getId(), EnvironmentVariablesScreenKt.EnvVarFormSheet$lambda$41($enabled$delegate)));
            }
            if (success) {
                $onDismiss.invoke();
            }
            return Unit.INSTANCE;
        }
    }
}
