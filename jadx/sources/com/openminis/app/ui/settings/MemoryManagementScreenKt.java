package com.openminis.app.ui.settings;

import android.content.Context;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.data.MemoryGlobalPrefs;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.ui.components.DocumentEditorFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import java.util.List;
import kotlin.Metadata;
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
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MemoryManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\u001a]\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u000528\b\u0002\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000e\u001a3\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0014\u001a3\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002"}, d2 = {"MemoryManagementScreen", "", "memoryRepository", "Lcom/openminis/app/data/repository/MemoryRepository;", "onBack", "Lkotlin/Function0;", "onFileClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "fileName", "", "isGlobal", "(Lcom/openminis/app/data/repository/MemoryRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "MemoryFileRow", "file", "Lcom/openminis/app/data/repository/MemoryRepository$MemoryFileInfo;", "onClick", "onDelete", "(Lcom/openminis/app/data/repository/MemoryRepository$MemoryFileInfo;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MemoryFileEditScreen", "(Ljava/lang/String;ZLcom/openminis/app/data/repository/MemoryRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "files", "", "deleteFileName", "globalMemoryOn", "content", "saveError"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MemoryManagementScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MemoryFileEditScreen$lambda$27(String str, boolean z, MemoryRepository memoryRepository, Function0 function0, int i, Composer composer, int i2) {
        MemoryFileEditScreen(str, z, memoryRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MemoryFileRow$lambda$19(MemoryRepository.MemoryFileInfo memoryFileInfo, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        MemoryFileRow(memoryFileInfo, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MemoryManagementScreen$lambda$14(MemoryRepository memoryRepository, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        MemoryManagementScreen(memoryRepository, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MemoryManagementScreen$lambda$1$lambda$0(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void MemoryManagementScreen(final MemoryRepository memoryRepository, final Function0<Unit> onBack, Function2<? super String, ? super Boolean, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function2<? super String, ? super Boolean, Unit> function3;
        Function2<? super String, ? super Boolean, Unit> function4;
        final MutableState deleteFileName$delegate;
        Intrinsics.checkNotNullParameter(memoryRepository, "memoryRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-495700976);
        ComposerKt.sourceInformation($composer2, "C(MemoryManagementScreen)62@2685L11,64@2719L79,65@2825L42,66@2928L7,73@3351L106,77@3484L55,77@3463L76,81@3570L37,81@3626L2587,81@3545L2668,143@6328L25,146@6571L430,157@7031L169,144@6375L84,142@6284L927:MemoryManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(memoryRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function3 = function2;
        } else if (($changed & 384) == 0) {
            function3 = function2;
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        } else {
            function3 = function2;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(-127731518);
                ComposerKt.sourceInformation($composer2, "CC(remember):MemoryManagementScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function2() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MemoryManagementScreenKt.MemoryManagementScreen$lambda$1$lambda$0((String) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function4 = (Function2) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function4 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-495700976, $dirty, -1, "com.openminis.app.ui.settings.MemoryManagementScreen (MemoryManagementScreen.kt:63)");
            }
            $composer2.startReplaceGroup(-127730362);
            ComposerKt.sourceInformation($composer2, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState files$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-127727007);
            ComposerKt.sourceInformation($composer2, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState deleteFileName$delegate2 = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-127710111);
            ComposerKt.sourceInformation($composer2, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(MemoryGlobalPrefs.INSTANCE.isGlobalEnabled(context)), null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState globalMemoryOn$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-127705906);
            ComposerKt.sourceInformation($composer2, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(memoryRepository);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new MemoryManagementScreenKt$MemoryManagementScreen$2$1(memoryRepository, files$delegate, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer2, 6);
            final Function2<? super String, ? super Boolean, Unit> function5 = function4;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.memory_title, $composer2, 0), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(2036674542, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt.MemoryManagementScreen.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer3, "C85@3816L54,86@3893L54,87@3959L525,84@3778L706,99@4493L41:MemoryManagementScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2036674542, $changed2, -1, "com.openminis.app.ui.settings.MemoryManagementScreen.<anonymous> (MemoryManagementScreen.kt:84)");
                        }
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.settings_memory_global_header, $composer3, 0), StringResources_androidKt.stringResource(R.string.settings_memory_global_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(174546514, true, new AnonymousClass1(context, globalMemoryOn$delegate), $composer3, 54), $composer3, 3072, 4);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer3, 6);
                        if (MemoryManagementScreenKt.MemoryManagementScreen$lambda$3(files$delegate).isEmpty()) {
                            $composer3.startReplaceGroup(2043314659);
                            ComposerKt.sourceInformation($composer3, "102@4579L689");
                            Modifier modifier$iv$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(32));
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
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
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i3 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i4 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 159500990, "C109@4859L43,109@4926L10,109@4854L95,110@4966L40,112@5049L49,113@5142L10,114@5207L11,111@5023L231:MemoryManagementScreen.kt#jsbuih");
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.memory_empty_title, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleMedium(), $composer3, 0, 0, 65534);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.memory_empty_description, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(2044034417);
                            ComposerKt.sourceInformation($composer3, "119@5340L45,120@5412L46,121@5474L669,118@5298L845,136@6156L41");
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.memory_section_files, $composer3, 0), StringResources_androidKt.stringResource(R.string.memory_section_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-486105098, true, new C02993(files$delegate, function5, deleteFileName$delegate2), $composer3, 54), $composer3, 3072, 4);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer3, 6);
                            $composer3.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: MemoryManagementScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ MutableState<Boolean> $globalMemoryOn$delegate;

                    AnonymousClass1(Context context, MutableState<Boolean> mutableState) {
                        this.$context = context;
                        this.$globalMemoryOn$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C89@4016L61,90@4106L64,92@4248L174,88@3973L501:MemoryManagementScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(174546514, $changed, -1, "com.openminis.app.ui.settings.MemoryManagementScreen.<anonymous>.<anonymous> (MemoryManagementScreen.kt:88)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.settings_memory_global_enabled_title, $composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_memory_global_enabled_subtitle, $composer, 0);
                            boolean zMemoryManagementScreen$lambda$9 = MemoryManagementScreenKt.MemoryManagementScreen$lambda$9(this.$globalMemoryOn$delegate);
                            $composer.startReplaceGroup(-133421757);
                            ComposerKt.sourceInformation($composer, "CC(remember):MemoryManagementScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$context);
                            final Context context = this.$context;
                            final MutableState<Boolean> mutableState = this.$globalMemoryOn$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MemoryManagementScreenKt.C19503.AnonymousClass1.invoke$lambda$1$lambda$0(context, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, strStringResource2, zMemoryManagementScreen$lambda$9, (Function1) it$iv, null, 0L, false, false, $composer, 12582912, 112);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $globalMemoryOn$delegate, boolean newValue) {
                        MemoryManagementScreenKt.MemoryManagementScreen$lambda$10($globalMemoryOn$delegate, newValue);
                        MemoryGlobalPrefs.INSTANCE.setGlobalEnabled($context, newValue);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: MemoryManagementScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02993 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $deleteFileName$delegate;
                    final /* synthetic */ MutableState<List<MemoryRepository.MemoryFileInfo>> $files$delegate;
                    final /* synthetic */ Function2<String, Boolean, Unit> $onFileClick;

                    /* JADX WARN: Multi-variable type inference failed */
                    C02993(MutableState<List<MemoryRepository.MemoryFileInfo>> mutableState, Function2<? super String, ? super Boolean, Unit> function2, MutableState<String> mutableState2) {
                        this.$files$delegate = mutableState;
                        this.$onFileClick = function2;
                        this.$deleteFileName$delegate = mutableState2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Function0 function0;
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*125@5636L41,123@5550L251:MemoryManagementScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-486105098, $changed, -1, "com.openminis.app.ui.settings.MemoryManagementScreen.<anonymous>.<anonymous> (MemoryManagementScreen.kt:122)");
                            }
                            Iterable $this$forEachIndexed$iv = MemoryManagementScreenKt.MemoryManagementScreen$lambda$3(this.$files$delegate);
                            final Function2<String, Boolean, Unit> function2 = this.$onFileClick;
                            final MutableState<String> mutableState = this.$deleteFileName$delegate;
                            MutableState<List<MemoryRepository.MemoryFileInfo>> mutableState2 = this.$files$delegate;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final MemoryRepository.MemoryFileInfo file = (MemoryRepository.MemoryFileInfo) item$iv;
                                int index = index$iv;
                                $composer.startReplaceGroup(614948029);
                                ComposerKt.sourceInformation($composer, "CC(remember):MemoryManagementScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(function2) | $composer.changed(file);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$3$3$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MemoryManagementScreenKt.C19503.C02993.invoke$lambda$4$lambda$1$lambda$0(function2, file);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                Function0 function1 = (Function0) it$iv;
                                $composer.endReplaceGroup();
                                $composer.startReplaceGroup(-133374955);
                                ComposerKt.sourceInformation($composer, "126@5736L30");
                                if (file.isGlobal()) {
                                    function0 = null;
                                } else {
                                    $composer.startReplaceGroup(614951218);
                                    ComposerKt.sourceInformation($composer, "CC(remember):MemoryManagementScreen.kt#9igjgp");
                                    boolean invalid$iv2 = $composer.changed(file);
                                    Object it$iv2 = $composer.rememberedValue();
                                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$3$3$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return MemoryManagementScreenKt.C19503.C02993.invoke$lambda$4$lambda$3$lambda$2(file, mutableState);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv2 = value$iv2;
                                    }
                                    function0 = (Function0) it$iv2;
                                    $composer.endReplaceGroup();
                                }
                                $composer.endReplaceGroup();
                                MemoryManagementScreenKt.MemoryFileRow(file, function1, function0, $composer, 0);
                                $composer.startReplaceGroup(-133371274);
                                ComposerKt.sourceInformation($composer, "131@6017L11,129@5876L213");
                                if (index < MemoryManagementScreenKt.MemoryManagementScreen$lambda$3(mutableState2).size() - 1) {
                                    Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
                                    long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant();
                                    DividerKt.m2604HorizontalDivider9IZ8Weo(modifierM839paddingqDBjuR0$default, 0.0f, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f), $composer, 6, 2);
                                }
                                $composer.endReplaceGroup();
                                index$iv = index$iv2;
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
                    public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function2 $onFileClick, MemoryRepository.MemoryFileInfo $file) {
                        $onFileClick.invoke($file.getName(), Boolean.valueOf($file.isGlobal()));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MemoryRepository.MemoryFileInfo $file, MutableState $deleteFileName$delegate) {
                        MemoryManagementScreenKt.MemoryManagementScreen$lambda$7($deleteFileName$delegate, $file.getName());
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, ($dirty & 112) | 100663296, 252);
            if (MemoryManagementScreen$lambda$6(deleteFileName$delegate2) != null) {
                $composer2.startReplaceGroup(-127614928);
                ComposerKt.sourceInformation($composer2, "CC(remember):MemoryManagementScreen.kt#9igjgp");
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    deleteFileName$delegate = deleteFileName$delegate2;
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MemoryManagementScreenKt.MemoryManagementScreen$lambda$13$lambda$12(deleteFileName$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                } else {
                    deleteFileName$delegate = deleteFileName$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv6, ComposableLambdaKt.rememberComposableLambda(-370214621, true, new AnonymousClass5(memoryRepository, deleteFileName$delegate, files$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(200057185, true, new AnonymousClass6(deleteFileName$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(770328991, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt.MemoryManagementScreen.7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C144@6382L74,144@6377L80:MemoryManagementScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(770328991, $changed2, -1, "com.openminis.app.ui.settings.MemoryManagementScreen.<anonymous> (MemoryManagementScreen.kt:144)");
                        }
                        int i3 = R.string.memory_delete_confirm_title;
                        String strMemoryManagementScreen$lambda$6 = MemoryManagementScreenKt.MemoryManagementScreen$lambda$6(deleteFileName$delegate);
                        if (strMemoryManagementScreen$lambda$6 == null) {
                            strMemoryManagementScreen$lambda$6 = "";
                        }
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i3, new Object[]{strMemoryManagementScreen$lambda$6}, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), ComposableSingletons$MemoryManagementScreenKt.INSTANCE.m11951getLambda3$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function2<? super String, ? super Boolean, Unit> function6 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MemoryManagementScreenKt.MemoryManagementScreen$lambda$14(memoryRepository, onBack, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MemoryRepository.MemoryFileInfo> MemoryManagementScreen$lambda$3(MutableState<List<MemoryRepository.MemoryFileInfo>> mutableState) {
        MutableState<List<MemoryRepository.MemoryFileInfo>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MemoryManagementScreen$lambda$4(MutableState<List<MemoryRepository.MemoryFileInfo>> mutableState, List<MemoryRepository.MemoryFileInfo> list) {
        mutableState.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MemoryManagementScreen$lambda$6(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MemoryManagementScreen$lambda$7(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MemoryManagementScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MemoryManagementScreen$lambda$9(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MemoryManagementScreen$lambda$13$lambda$12(MutableState $deleteFileName$delegate) {
        $deleteFileName$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteFileName$delegate;
        final /* synthetic */ MutableState<List<MemoryRepository.MemoryFileInfo>> $files$delegate;
        final /* synthetic */ MemoryRepository $memoryRepository;

        AnonymousClass5(MemoryRepository memoryRepository, MutableState<String> mutableState, MutableState<List<MemoryRepository.MemoryFileInfo>> mutableState2) {
            this.$memoryRepository = memoryRepository;
            this.$deleteFileName$delegate = mutableState;
            this.$files$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C147@6615L245,147@6589L398:MemoryManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-370214621, $changed, -1, "com.openminis.app.ui.settings.MemoryManagementScreen.<anonymous> (MemoryManagementScreen.kt:147)");
            }
            $composer.startReplaceGroup(-1042400149);
            ComposerKt.sourceInformation($composer, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$memoryRepository);
            final MutableState<String> mutableState = this.$deleteFileName$delegate;
            final MemoryRepository memoryRepository = this.$memoryRepository;
            final MutableState<List<MemoryRepository.MemoryFileInfo>> mutableState2 = this.$files$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MemoryManagementScreenKt.AnonymousClass5.invoke$lambda$2$lambda$1(mutableState, memoryRepository, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$MemoryManagementScreenKt.INSTANCE.m11949getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState $deleteFileName$delegate, MemoryRepository $memoryRepository, MutableState $files$delegate) {
            String it = MemoryManagementScreenKt.MemoryManagementScreen$lambda$6($deleteFileName$delegate);
            if (it != null) {
                $memoryRepository.deleteFile(it);
                MemoryManagementScreenKt.MemoryManagementScreen$lambda$4($files$delegate, $memoryRepository.listAllFiles());
            }
            MemoryManagementScreenKt.MemoryManagementScreen$lambda$7($deleteFileName$delegate, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $deleteFileName$delegate;

        AnonymousClass6(MutableState<String> mutableState) {
            this.$deleteFileName$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $deleteFileName$delegate) {
            MemoryManagementScreenKt.MemoryManagementScreen$lambda$7($deleteFileName$delegate, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C158@7075L25,158@7049L137:MemoryManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(200057185, $changed, -1, "com.openminis.app.ui.settings.MemoryManagementScreen.<anonymous> (MemoryManagementScreen.kt:158)");
            }
            $composer.startReplaceGroup(-1042385649);
            ComposerKt.sourceInformation($composer, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            final MutableState<String> mutableState = this.$deleteFileName$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryManagementScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MemoryManagementScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$MemoryManagementScreenKt.INSTANCE.m11950getLambda2$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0730  */
    /* JADX WARN: Code duplicated, block: B:101:0x076a  */
    /* JADX WARN: Code duplicated, block: B:104:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0241  */
    /* JADX WARN: Code duplicated, block: B:52:0x024d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0253  */
    /* JADX WARN: Code duplicated, block: B:64:0x0372  */
    /* JADX WARN: Code duplicated, block: B:67:0x037e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0384  */
    /* JADX WARN: Code duplicated, block: B:79:0x049e  */
    /* JADX WARN: Code duplicated, block: B:82:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:83:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:94:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:97:0x06a7  */
    /* JADX WARN: Not found block with instruction: 0x0218: MOVE (r13v0 ?? I:??[OBJECT, ARRAY] A[D('$composer' androidx.compose.runtime.Composer)]) A[DONT_GENERATE, REMOVE] */
    public static final void MemoryFileRow(final MemoryRepository.MemoryFileInfo file, final Function0<Unit> function0, Function0<Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function2;
        Modifier modifier$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function5;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Composer $composer2;
        final Function0<Unit> function6 = function1;
        Composer $composer3 = $composer.startRestartGroup(-1939735619);
        ComposerKt.sourceInformation($composer3, "C(MemoryFileRow)172@7365L4755:MemoryManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(file) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function6) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1939735619, $dirty2, -1, "com.openminis.app.ui.settings.MemoryFileRow (MemoryManagementScreen.kt:171)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor4;
                $composer3.createNode(function2);
            } else {
                function2 = constructor4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$MemoryFileRow_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -712895924, "C179@7600L3342,265@12011L11,262@11875L239:MemoryManagementScreen.kt#jsbuih");
                Modifier modifier$iv2 = RowScope.weight$default($this$MemoryFileRow_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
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
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -2129191040, "C180@7653L2861:MemoryManagementScreen.kt#jsbuih");
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv3 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor2;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((438 >> 6) & 112) | 6;
                RowScope $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -758136528, "C203@9156L1000,225@10173L39,228@10316L10,229@10381L11,226@10229L271:MemoryManagementScreen.kt#jsbuih");
                Modifier modifier$iv$iv2 = $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416.weight(Modifier.INSTANCE, 1.0f, false);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv4 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function5 = constructor3;
                    $composer3.createNode(function5);
                } else {
                    function5 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((432 >> 6) & 112) | 6;
                RowScope $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1220953590, "C210@9494L10,208@9407L296:MemoryManagementScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(file.getName(), $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416_u24lambda_u2415.weight(Modifier.INSTANCE, 1.0f, false), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55292);
                $composer3.startReplaceGroup(1563416080);
                ComposerKt.sourceInformation($composer3, "218@9881L10,219@9954L11,216@9782L334");
                if (!StringsKt.isBlank(file.getFileSize())) {
                    String fileSize = file.getFileSize();
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall();
                    long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    TextKt.m3225Text4IGK_g(fileSize, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer3, 0, 3456, 53242);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                TextKt.m3225Text4IGK_g(file.getModifiedDate(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 3456, 53242);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(1039784169);
                ComposerKt.sourceInformation($composer3, "239@10746L11,240@10818L10,235@10576L342");
                if (!StringsKt.isBlank(file.getPreview())) {
                    TextKt.m3225Text4IGK_g(file.getPreview(), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(2), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 3120, 55288);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(1916784954);
                ComposerKt.sourceInformation($composer3, "253@11481L375");
                if (function6 != null) {
                    $composer2 = $composer3;
                    IconButtonKt.IconButton(function1, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), false, null, null, ComposableSingletons$MemoryManagementScreenKt.INSTANCE.m11952getLambda4$app_githubDebug(), $composer2, (($dirty2 >> 6) & 14) | 196656, 28);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ImageVector keyboardArrowRight = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
                long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                IconKt.m2682Iconww6aTOc(keyboardArrowRight, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), $composer2, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r40.endNode();
                ComposerKt.sourceInformationMarkerEnd(r40);
                ComposerKt.sourceInformationMarkerEnd(r40);
                ComposerKt.sourceInformationMarkerEnd(r40);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                modifier$iv$iv = modifier$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((384 >> 6) & 112) | 6;
            RowScope $this$MemoryFileRow_u24lambda_u2419 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -712895924, "C179@7600L3342,265@12011L11,262@11875L239:MemoryManagementScreen.kt#jsbuih");
            Modifier modifier$iv4 = RowScope.weight$default($this$MemoryFileRow_u24lambda_u2419, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2129191040, "C180@7653L2861:MemoryManagementScreen.kt#jsbuih");
            Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv6 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function4 = constructor2;
                $composer3.createNode(function4);
            } else {
                function4 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((438 >> 6) & 112) | 6;
            RowScope $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -758136528, "C203@9156L1000,225@10173L39,228@10316L10,229@10381L11,226@10229L271:MemoryManagementScreen.kt#jsbuih");
            Modifier modifier$iv$iv3 = $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417.weight(Modifier.INSTANCE, 1.0f, false);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv7 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function5 = constructor3;
                $composer3.createNode(function5);
            } else {
                function5 = constructor3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i16 = ((432 >> 6) & 112) | 6;
            RowScope $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416_u24lambda_u2416 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1220953590, "C210@9494L10,208@9407L296:MemoryManagementScreen.kt#jsbuih");
            TextKt.m3225Text4IGK_g(file.getName(), $this$MemoryFileRow_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416_u24lambda_u2416.weight(Modifier.INSTANCE, 1.0f, false), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55292);
            $composer3.startReplaceGroup(1563416080);
            ComposerKt.sourceInformation($composer3, "218@9881L10,219@9954L11,216@9782L334");
            if (!StringsKt.isBlank(file.getFileSize())) {
                String fileSize2 = file.getFileSize();
                TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall();
                long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                TextKt.m3225Text4IGK_g(fileSize2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant3) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant3) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall2, $composer3, 0, 3456, 53242);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
            TextKt.m3225Text4IGK_g(file.getModifiedDate(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 3456, 53242);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(1039784169);
            ComposerKt.sourceInformation($composer3, "239@10746L11,240@10818L10,235@10576L342");
            if (!StringsKt.isBlank(file.getPreview())) {
                TextKt.m3225Text4IGK_g(file.getPreview(), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(2), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 3120, 55288);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(1916784954);
            ComposerKt.sourceInformation($composer3, "253@11481L375");
            if (function6 != null) {
                $composer2 = $composer3;
                IconButtonKt.IconButton(function1, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), false, null, null, ComposableSingletons$MemoryManagementScreenKt.INSTANCE.m11952getLambda4$app_githubDebug(), $composer2, (($dirty2 >> 6) & 14) | 196656, 28);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ImageVector keyboardArrowRight2 = KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE);
            long onSurfaceVariant4 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            IconKt.m2682Iconww6aTOc(keyboardArrowRight2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(onSurfaceVariant4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant4) : 0.0f), $composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r40.endNode();
            ComposerKt.sourceInformationMarkerEnd(r40);
            ComposerKt.sourceInformationMarkerEnd(r40);
            ComposerKt.sourceInformationMarkerEnd(r40);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $changed = $changed;
            function6 = function6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MemoryManagementScreenKt.MemoryFileRow$lambda$19(file, function0, function6, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MemoryFileEditScreen(final String fileName, final boolean isGlobal, final MemoryRepository memoryRepository, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(memoryRepository, "memoryRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(754041616);
        ComposerKt.sourceInformation($composer3, "C(MemoryFileEditScreen)292@13012L31,293@13065L42,294@13139L7,301@13590L42,303@13663L61,303@13638L86,308@13757L1208,337@14973L1727,307@13730L2970:MemoryManagementScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(fileName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(isGlobal) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(memoryRepository) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(754041616, $dirty2, -1, "com.openminis.app.ui.settings.MemoryFileEditScreen (MemoryManagementScreen.kt:291)");
            }
            $composer3.startReplaceGroup(-1113644007);
            ComposerKt.sourceInformation($composer3, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState content$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1113642300);
            ComposerKt.sourceInformation($composer3, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState saveError$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            final String savedToastText = StringResources_androidKt.stringResource(R.string.memory_save_toast, $composer3, 0);
            $composer3.startReplaceGroup(-1113623145);
            ComposerKt.sourceInformation($composer3, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(memoryRepository) | (($dirty2 & 14) == 4);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new MemoryManagementScreenKt$MemoryFileEditScreen$1$1(memoryRepository, fileName, content$delegate, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(fileName, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, $dirty2 & 14);
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(363284940, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt.MemoryFileEditScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C310@13824L18,311@13877L217,316@14122L818,309@13787L1168:MemoryManagementScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(363284940, $changed2, -1, "com.openminis.app.ui.settings.MemoryFileEditScreen.<anonymous> (MemoryManagementScreen.kt:309)");
                        }
                        final String str = fileName;
                        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-99661052, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt.MemoryFileEditScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C310@13826L14:MemoryManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-99661052, $changed3, -1, "com.openminis.app.ui.settings.MemoryFileEditScreen.<anonymous>.<anonymous> (MemoryManagementScreen.kt:310)");
                                }
                                TextKt.m3225Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function0 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(composableLambdaRememberComposableLambda2, null, ComposableLambdaKt.rememberComposableLambda(-1824503290, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt.MemoryFileEditScreen.2.2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C312@13899L177:MemoryManagementScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1824503290, $changed3, -1, "com.openminis.app.ui.settings.MemoryFileEditScreen.<anonymous>.<anonymous> (MemoryManagementScreen.kt:312)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MemoryManagementScreenKt.INSTANCE.m11953getLambda5$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(-982568657, true, new AnonymousClass3(memoryRepository, fileName, context, savedToastText, content$delegate, saveError$delegate), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryFileEditScreen$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: MemoryManagementScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $content$delegate;
                    final /* synthetic */ Context $context;
                    final /* synthetic */ String $fileName;
                    final /* synthetic */ MemoryRepository $memoryRepository;
                    final /* synthetic */ MutableState<String> $saveError$delegate;
                    final /* synthetic */ String $savedToastText;

                    AnonymousClass3(MemoryRepository memoryRepository, String str, Context context, String str2, MutableState<String> mutableState, MutableState<String> mutableState2) {
                        this.$memoryRepository = memoryRepository;
                        this.$fileName = str;
                        this.$context = context;
                        this.$savedToastText = str2;
                        this.$content$delegate = mutableState;
                        this.$saveError$delegate = mutableState2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C319@14312L548,319@14286L636:MemoryManagementScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-982568657, $changed, -1, "com.openminis.app.ui.settings.MemoryFileEditScreen.<anonymous>.<anonymous> (MemoryManagementScreen.kt:319)");
                        }
                        $composer.startReplaceGroup(1888876572);
                        ComposerKt.sourceInformation($composer, "CC(remember):MemoryManagementScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.$memoryRepository) | $composer.changed(this.$fileName) | $composer.changedInstance(this.$context) | $composer.changed(this.$savedToastText);
                        final MemoryRepository memoryRepository = this.$memoryRepository;
                        final String str = this.$fileName;
                        final Context context = this.$context;
                        final String str2 = this.$savedToastText;
                        final MutableState<String> mutableState = this.$content$delegate;
                        final MutableState<String> mutableState2 = this.$saveError$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryFileEditScreen$2$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MemoryManagementScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$1$lambda$0(memoryRepository, str, context, str2, mutableState, mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$MemoryManagementScreenKt.INSTANCE.m11954getLambda6$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MemoryRepository $memoryRepository, String $fileName, Context $context, String $savedToastText, MutableState $content$delegate, MutableState $saveError$delegate) {
                        try {
                            $memoryRepository.saveFile($fileName, MemoryManagementScreenKt.MemoryFileEditScreen$lambda$21($content$delegate));
                            MemoryManagementScreenKt.MemoryFileEditScreen$lambda$25($saveError$delegate, null);
                            Toast.makeText($context, $savedToastText, 0).show();
                        } catch (Exception e) {
                            MemoryManagementScreenKt.MemoryFileEditScreen$lambda$25($saveError$delegate, e.getMessage());
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1716863137, true, new AnonymousClass3(isGlobal, content$delegate, saveError$delegate), $composer3, 54);
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda, null, null, null, 0, 0L, 0L, null, composableLambdaRememberComposableLambda2, $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MemoryManagementScreenKt.MemoryFileEditScreen$lambda$27(fileName, isGlobal, memoryRepository, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MemoryFileEditScreen$lambda$21(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MemoryFileEditScreen$lambda$22(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MemoryFileEditScreen$lambda$24(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MemoryFileEditScreen$lambda$25(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryFileEditScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryManagementScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $content$delegate;
        final /* synthetic */ boolean $isGlobal;
        final /* synthetic */ MutableState<String> $saveError$delegate;

        AnonymousClass3(boolean z, MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$isGlobal = z;
            this.$content$delegate = mutableState;
            this.$saveError$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C338@14994L1700:MemoryManagementScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1716863137, $dirty, -1, "com.openminis.app.ui.settings.MemoryFileEditScreen.<anonymous> (MemoryManagementScreen.kt:338)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            boolean z = this.$isGlobal;
            final MutableState<String> mutableState = this.$content$delegate;
            MutableState<String> mutableState2 = this.$saveError$delegate;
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
            ColumnScope $this$invoke_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1573488288, "C344@15169L40,353@15572L10,356@15733L50,350@15476L52,348@15390L504,380@16643L41:MemoryManagementScreen.kt#jsbuih");
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            String strMemoryFileEditScreen$lambda$21 = MemoryManagementScreenKt.MemoryFileEditScreen$lambda$21(mutableState);
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
            TextStyle textStyleM7406copyp1EtxEg = bodySmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodySmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodySmall.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodySmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodySmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodySmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodySmall.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodySmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodySmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodySmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodySmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodySmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodySmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodySmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodySmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodySmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodySmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodySmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodySmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodySmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodySmall.platformStyle : null, (16777183 & 1048576) != 0 ? bodySmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodySmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodySmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodySmall.paragraphStyle.getTextMotion() : null);
            String strStringResource = StringResources_androidKt.stringResource(R.string.memory_editor_placeholder, $composer, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            $composer.startReplaceGroup(1888913324);
            ComposerKt.sourceInformation($composer, "CC(remember):MemoryManagementScreen.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryFileEditScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MemoryManagementScreenKt.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            DocumentEditorFieldKt.m11093DocumentEditorFieldeKw1uXw(strMemoryFileEditScreen$lambda$21, (Function1) it$iv, modifierFillMaxWidth$default, textStyleM7406copyp1EtxEg, strStringResource, null, true, false, 0.0f, $composer, 1572912, 416);
            $composer.startReplaceGroup(1888928318);
            ComposerKt.sourceInformation($composer, "364@15993L45,365@16082L10,366@16146L11,363@15967L312");
            if (z) {
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.memory_global_footer, $composer, 0), PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1888940186);
            ComposerKt.sourceInformation($composer, "374@16429L10,375@16493L11,372@16348L267");
            if (MemoryManagementScreenKt.MemoryFileEditScreen$lambda$24(mutableState2) != null) {
                String strMemoryFileEditScreen$lambda$24 = MemoryManagementScreenKt.MemoryFileEditScreen$lambda$24(mutableState2);
                Intrinsics.checkNotNull(strMemoryFileEditScreen$lambda$24);
                TextKt.m3225Text4IGK_g(strMemoryFileEditScreen$lambda$24, PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $content$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MemoryManagementScreenKt.MemoryFileEditScreen$lambda$22($content$delegate, it);
            return Unit.INSTANCE;
        }
    }
}
