package com.openminis.app.ui.sandbox;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ListItemDefaults;
import androidx.compose.material3.ListItemKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.R;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.ui.components.SettingsSectionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ContainerNetworkSection.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002\u001a3\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"ContainerNetworkSection", "", "(Landroidx/compose/runtime/Composer;I)V", "ModeRow", "label", "", "description", UiStates.SELECTED, "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "mode", "Lcom/openminis/app/sandbox/ContainerDns$DnsMode;", "savedServers", "draft", "effective", "Lcom/openminis/app/sandbox/ContainerDns$Plan;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContainerNetworkSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContainerNetworkSection$lambda$22(int i, Composer composer, int i2) {
        ContainerNetworkSection(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModeRow$lambda$23(String str, String str2, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ModeRow(str, str2, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:103:0x0749  */
    /* JADX WARN: Code duplicated, block: B:106:0x0760  */
    /* JADX WARN: Code duplicated, block: B:107:0x0797  */
    /* JADX WARN: Code duplicated, block: B:109:0x079f  */
    /* JADX WARN: Code duplicated, block: B:112:0x082d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0844  */
    /* JADX WARN: Code duplicated, block: B:48:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x033b  */
    /* JADX WARN: Code duplicated, block: B:59:0x038f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0392  */
    /* JADX WARN: Code duplicated, block: B:67:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0402  */
    /* JADX WARN: Code duplicated, block: B:72:0x0483  */
    /* JADX WARN: Code duplicated, block: B:75:0x048f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0493  */
    /* JADX WARN: Code duplicated, block: B:87:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:94:0x0665  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void ContainerNetworkSection(Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2;
        boolean z;
        boolean invalid$iv;
        Object value$iv;
        String str;
        boolean z2;
        boolean invalid$iv2;
        Object value$iv2;
        ContainerDns.Plan p;
        String str2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Object it$iv;
        final MutableState draft$delegate;
        final String normalizedDraft;
        boolean z3;
        boolean invalid$iv3;
        Object value$iv3;
        Composer $composer3 = $composer.startRestartGroup(1837808773);
        ComposerKt.sourceInformation($composer3, "C(ContainerNetworkSection)53@2352L7,54@2376L24,56@2418L55,57@2498L61,58@2577L41,59@2640L55,62@2759L41,76@3371L3365:ContainerNetworkSection.kt#ov3rmr");
        if ($changed == 0 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1837808773, $changed, -1, "com.openminis.app.ui.sandbox.ContainerNetworkSection (ContainerNetworkSection.kt:52)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1905092732);
            ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ContainerDns.INSTANCE.mode(context), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            final MutableState mode$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1905090166);
            ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ContainerDns.INSTANCE.rawServers(context), null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            final MutableState savedServers$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1905087658);
            ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ContainerNetworkSection$lambda$4(savedServers$delegate), null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            MutableState draft$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1905085628);
            ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ContainerDns.INSTANCE.plan(context), null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv5 = value$iv7;
            }
            final MutableState effective$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            final ContainerDns.ParseResult parsed = ContainerDns.INSTANCE.parse(ContainerNetworkSection$lambda$7(draft$delegate2));
            final String savedMsg = StringResources_androidKt.stringResource(R.string.rootfs_dns_saved, $composer3, 0);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                function0 = constructor2;
            } else {
                function0 = constructor2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                $composer2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer3, -124235991, "C78@3406L40,79@3482L10,77@3388L208,83@3634L40,84@3702L45,86@3816L80,82@3605L302,89@3945L42,90@4015L47,92@4133L84,88@3916L312,128@6206L20,134@6556L10,135@6612L11,129@6235L495:ContainerNetworkSection.kt#ov3rmr");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_dns_mode, $composer3, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(16), 0.0f, 8, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 0, 0, 65532);
                String strStringResource = StringResources_androidKt.stringResource(R.string.rootfs_dns_auto, $composer3, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.rootfs_dns_auto_desc, $composer3, 0);
                if (ContainerNetworkSection$lambda$1(mode$delegate) == ContainerDns.DnsMode.AUTO) {
                    z = true;
                } else {
                    z = false;
                }
                $composer3.startReplaceGroup(-1389470500);
                ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(context) | $composer3.changedInstance(scope) | $composer3.changed(savedMsg);
                value$iv = $composer3.rememberedValue();
                if (!invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    str = "C89@4557L9:Column.kt#2w3rfo";
                    value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$13$lambda$12(mode$delegate, savedServers$delegate, context, scope, savedMsg, effective$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    str = "C89@4557L9:Column.kt#2w3rfo";
                }
                $composer3.endReplaceGroup();
                ModeRow(strStringResource, strStringResource2, z, (Function0) value$iv, $composer3, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.rootfs_dns_custom, $composer3, 0);
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.rootfs_dns_custom_desc, $composer3, 0);
                if (ContainerNetworkSection$lambda$1(mode$delegate) == ContainerDns.DnsMode.CUSTOM) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                $composer3.startReplaceGroup(-1389460352);
                ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
                invalid$iv2 = $composer3.changedInstance(context) | $composer3.changedInstance(scope) | $composer3.changed(savedMsg);
                value$iv2 = $composer3.rememberedValue();
                if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$15$lambda$14(mode$delegate, savedServers$delegate, context, scope, savedMsg, effective$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                }
                $composer3.endReplaceGroup();
                ModeRow(strStringResource3, strStringResource4, z2, (Function0) value$iv2, $composer3, 0);
                $composer3.startReplaceGroup(-1389455118);
                ComposerKt.sourceInformation($composer3, "96@4280L20,97@4313L1873");
                if (ContainerNetworkSection$lambda$1(mode$delegate) == ContainerDns.DnsMode.CUSTOM) {
                    SettingsSectionKt.SettingsRowDivider(null, $composer3, 0, 1);
                    Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv2 = (6 << 3) & 112;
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
                        $composer3.createNode(constructor);
                    } else {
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
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, str);
                    int i4 = ((6 >> 6) & 112) | 6;
                    ColumnScope $this$ContainerNetworkSection_u24lambda_u2421_u24lambda_u2420 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -31032346, "C104@4791L10,100@4484L14,108@5088L632,98@4394L1345,121@5866L73,120@5828L344:ContainerNetworkSection.kt#ov3rmr");
                    String strContainerNetworkSection$lambda$7 = ContainerNetworkSection$lambda$7(draft$delegate2);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
                    TextStyle textStyleM7406copyp1EtxEg = bodyMedium.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyMedium.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodyMedium.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium.paragraphStyle.getTextMotion() : null);
                    boolean z4 = !parsed.isValid();
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) false, KeyboardType.INSTANCE.m7625getUriPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 121, (DefaultConstructorMarker) null);
                    $composer3.startReplaceGroup(553189401);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        draft$delegate = draft$delegate2;
                        Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$20$lambda$17$lambda$16(draft$delegate, (String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv8);
                        it$iv = value$iv8;
                    } else {
                        draft$delegate = draft$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(strContainerNetworkSection$lambda$7, (Function1<? super String, Unit>) it$iv, modifierFillMaxWidth$default, false, false, textStyleM7406copyp1EtxEg, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ContainerNetworkSectionKt.INSTANCE.m11507getLambda1$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ContainerNetworkSectionKt.INSTANCE.m11508getLambda2$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-2132080105, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$ContainerNetworkSection$1$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            String msg;
                            ComposerKt.sourceInformation($composer4, "C116@5689L9:ContainerNetworkSection.kt#ov3rmr");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2132080105, $changed2, -1, "com.openminis.app.ui.sandbox.ContainerNetworkSection.<anonymous>.<anonymous>.<anonymous> (ContainerNetworkSection.kt:109)");
                                }
                                if (!parsed.isValid()) {
                                    $composer4.startReplaceGroup(961061016);
                                    ComposerKt.sourceInformation($composer4, "110@5178L78");
                                    msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_invalid, new Object[]{CollectionsKt.joinToString$default(parsed.getInvalid(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)}, $composer4, 0);
                                    $composer4.endReplaceGroup();
                                } else if (parsed.getServers().isEmpty()) {
                                    $composer4.startReplaceGroup(961065299);
                                    ComposerKt.sourceInformation($composer4, "111@5313L41");
                                    msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_empty, $composer4, 0);
                                    $composer4.endReplaceGroup();
                                } else if (parsed.getServers().size() > 3) {
                                    $composer4.startReplaceGroup(961070489);
                                    ComposerKt.sourceInformation($composer4, "113@5474L79");
                                    msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_too_many, new Object[]{3}, $composer4, 0);
                                    $composer4.endReplaceGroup();
                                } else {
                                    $composer4.startReplaceGroup(961074170);
                                    ComposerKt.sourceInformation($composer4, "114@5590L48");
                                    msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_servers_hint, $composer4, 0);
                                    $composer4.endReplaceGroup();
                                }
                                TextKt.m3225Text4IGK_g(msg, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), z4, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, false, 0, 3, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer3, 14156208, 805306752, 0, 7819032);
                    normalizedDraft = CollectionsKt.joinToString$default(parsed.getServers(), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (parsed.isValid() || Intrinsics.areEqual(normalizedDraft, ContainerNetworkSection$lambda$4(savedServers$delegate))) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default($this$ContainerNetworkSection_u24lambda_u2421_u24lambda_u2420.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd()), 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null);
                    $composer3.startReplaceGroup(553233684);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
                    invalid$iv3 = $composer3.changedInstance(context) | $composer3.changedInstance(scope) | $composer3.changed(savedMsg) | $composer3.changed(normalizedDraft);
                    value$iv3 = $composer3.rememberedValue();
                    if (invalid$iv3 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState = draft$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$20$lambda$19$lambda$18(normalizedDraft, mutableState, context, scope, mode$delegate, savedServers$delegate, savedMsg, effective$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    r9.endReplaceGroup();
                    ButtonKt.Button((Function0) value$iv3, modifierM839paddingqDBjuR0$default, z3, null, null, null, null, null, null, ComposableSingletons$ContainerNetworkSectionKt.INSTANCE.m11509getLambda3$app_githubDebug(), r9, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                SettingsSectionKt.SettingsRowDivider(null, $composer3, 0, 1);
                p = ContainerNetworkSection$lambda$10(effective$delegate);
                if (p instanceof ContainerDns.Plan.Custom) {
                    $composer3.startReplaceGroup(-1389390146);
                    ComposerKt.sourceInformation($composer3, "131@6327L82");
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.rootfs_dns_effective_custom, new Object[]{CollectionsKt.joinToString$default(((ContainerDns.Plan.Custom) p).getServers(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)}, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str2 = strStringResource5;
                } else {
                    if (Intrinsics.areEqual(p, ContainerDns.Plan.System.INSTANCE)) {
                        $composer3.startReplaceGroup(-1389392329);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    $composer3.startReplaceGroup(-1389386112);
                    ComposerKt.sourceInformation($composer3, "132@6454L52");
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.rootfs_dns_effective_system, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str2 = strStringResource6;
                }
                TextKt.m3225Text4IGK_g(str2, PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 0, 65528);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -124235991, "C78@3406L40,79@3482L10,77@3388L208,83@3634L40,84@3702L45,86@3816L80,82@3605L302,89@3945L42,90@4015L47,92@4133L84,88@3916L312,128@6206L20,134@6556L10,135@6612L11,129@6235L495:ContainerNetworkSection.kt#ov3rmr");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_dns_mode, $composer3, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(16), 0.0f, 8, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 0, 0, 65532);
            String strStringResource7 = StringResources_androidKt.stringResource(R.string.rootfs_dns_auto, $composer3, 0);
            String strStringResource8 = StringResources_androidKt.stringResource(R.string.rootfs_dns_auto_desc, $composer3, 0);
            if (ContainerNetworkSection$lambda$1(mode$delegate) == ContainerDns.DnsMode.AUTO) {
                z = true;
            } else {
                z = false;
            }
            $composer3.startReplaceGroup(-1389470500);
            ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(context) | $composer3.changedInstance(scope) | $composer3.changed(savedMsg);
            value$iv = $composer3.rememberedValue();
            if (invalid$iv) {
                str = "C89@4557L9:Column.kt#2w3rfo";
                value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$13$lambda$12(mode$delegate, savedServers$delegate, context, scope, savedMsg, effective$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                str = "C89@4557L9:Column.kt#2w3rfo";
                value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$13$lambda$12(mode$delegate, savedServers$delegate, context, scope, savedMsg, effective$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            ModeRow(strStringResource7, strStringResource8, z, (Function0) value$iv, $composer3, 0);
            String strStringResource9 = StringResources_androidKt.stringResource(R.string.rootfs_dns_custom, $composer3, 0);
            String strStringResource10 = StringResources_androidKt.stringResource(R.string.rootfs_dns_custom_desc, $composer3, 0);
            if (ContainerNetworkSection$lambda$1(mode$delegate) == ContainerDns.DnsMode.CUSTOM) {
                z2 = true;
            } else {
                z2 = false;
            }
            $composer3.startReplaceGroup(-1389460352);
            ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
            invalid$iv2 = $composer3.changedInstance(context) | $composer3.changedInstance(scope) | $composer3.changed(savedMsg);
            value$iv2 = $composer3.rememberedValue();
            if (invalid$iv2) {
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$15$lambda$14(mode$delegate, savedServers$delegate, context, scope, savedMsg, effective$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$15$lambda$14(mode$delegate, savedServers$delegate, context, scope, savedMsg, effective$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
            }
            $composer3.endReplaceGroup();
            ModeRow(strStringResource9, strStringResource10, z2, (Function0) value$iv2, $composer3, 0);
            $composer3.startReplaceGroup(-1389455118);
            ComposerKt.sourceInformation($composer3, "96@4280L20,97@4313L1873");
            if (ContainerNetworkSection$lambda$1(mode$delegate) == ContainerDns.DnsMode.CUSTOM) {
                SettingsSectionKt.SettingsRowDivider(null, $composer3, 0, 1);
                Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv3 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, str);
                int i8 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$ContainerNetworkSection_u24lambda_u2421_u24lambda_u2421 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -31032346, "C104@4791L10,100@4484L14,108@5088L632,98@4394L1345,121@5866L73,120@5828L344:ContainerNetworkSection.kt#ov3rmr");
                String strContainerNetworkSection$lambda$8 = ContainerNetworkSection$lambda$7(draft$delegate2);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
                TextStyle textStyleM7406copyp1EtxEg2 = bodyMedium2.m7406copyp1EtxEg((16777183 & 1) != 0 ? bodyMedium2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyMedium2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyMedium2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyMedium2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyMedium2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyMedium2.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? bodyMedium2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyMedium2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyMedium2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyMedium2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyMedium2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyMedium2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyMedium2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyMedium2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyMedium2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyMedium2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyMedium2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? bodyMedium2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyMedium2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyMedium2.platformStyle : null, (16777183 & 1048576) != 0 ? bodyMedium2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyMedium2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyMedium2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyMedium2.paragraphStyle.getTextMotion() : null);
                boolean z5 = !parsed.isValid();
                KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) false, KeyboardType.INSTANCE.m7625getUriPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 121, (DefaultConstructorMarker) null);
                $composer3.startReplaceGroup(553189401);
                ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    draft$delegate = draft$delegate2;
                    Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$20$lambda$17$lambda$16(draft$delegate, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv9);
                    it$iv = value$iv9;
                } else {
                    draft$delegate = draft$delegate2;
                }
                $composer3.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strContainerNetworkSection$lambda$8, (Function1<? super String, Unit>) it$iv, modifierFillMaxWidth$default2, false, false, textStyleM7406copyp1EtxEg2, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ContainerNetworkSectionKt.INSTANCE.m11507getLambda1$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ContainerNetworkSectionKt.INSTANCE.m11508getLambda2$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-2132080105, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$ContainerNetworkSection$1$3$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        String msg;
                        ComposerKt.sourceInformation($composer4, "C116@5689L9:ContainerNetworkSection.kt#ov3rmr");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2132080105, $changed2, -1, "com.openminis.app.ui.sandbox.ContainerNetworkSection.<anonymous>.<anonymous>.<anonymous> (ContainerNetworkSection.kt:109)");
                            }
                            if (!parsed.isValid()) {
                                $composer4.startReplaceGroup(961061016);
                                ComposerKt.sourceInformation($composer4, "110@5178L78");
                                msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_invalid, new Object[]{CollectionsKt.joinToString$default(parsed.getInvalid(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)}, $composer4, 0);
                                $composer4.endReplaceGroup();
                            } else if (parsed.getServers().isEmpty()) {
                                $composer4.startReplaceGroup(961065299);
                                ComposerKt.sourceInformation($composer4, "111@5313L41");
                                msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_empty, $composer4, 0);
                                $composer4.endReplaceGroup();
                            } else if (parsed.getServers().size() > 3) {
                                $composer4.startReplaceGroup(961070489);
                                ComposerKt.sourceInformation($composer4, "113@5474L79");
                                msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_too_many, new Object[]{3}, $composer4, 0);
                                $composer4.endReplaceGroup();
                            } else {
                                $composer4.startReplaceGroup(961074170);
                                ComposerKt.sourceInformation($composer4, "114@5590L48");
                                msg = StringResources_androidKt.stringResource(R.string.rootfs_dns_servers_hint, $composer4, 0);
                                $composer4.endReplaceGroup();
                            }
                            TextKt.m3225Text4IGK_g(msg, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), z5, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, false, 0, 3, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer3, 14156208, 805306752, 0, 7819032);
                normalizedDraft = CollectionsKt.joinToString$default(parsed.getServers(), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (parsed.isValid()) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                Modifier modifierM839paddingqDBjuR0$default2 = PaddingKt.m839paddingqDBjuR0$default($this$ContainerNetworkSection_u24lambda_u2421_u24lambda_u2421.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd()), 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null);
                $composer3.startReplaceGroup(553233684);
                ComposerKt.sourceInformation($composer3, "CC(remember):ContainerNetworkSection.kt#9igjgp");
                invalid$iv3 = $composer3.changedInstance(context) | $composer3.changedInstance(scope) | $composer3.changed(savedMsg) | $composer3.changed(normalizedDraft);
                value$iv3 = $composer3.rememberedValue();
                if (invalid$iv3) {
                    final MutableState mutableState2 = draft$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$20$lambda$19$lambda$18(normalizedDraft, mutableState2, context, scope, mode$delegate, savedServers$delegate, savedMsg, effective$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    final MutableState mutableState3 = draft$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$21$lambda$20$lambda$19$lambda$18(normalizedDraft, mutableState3, context, scope, mode$delegate, savedServers$delegate, savedMsg, effective$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                }
                r9.endReplaceGroup();
                ButtonKt.Button((Function0) value$iv3, modifierM839paddingqDBjuR0$default2, z3, null, null, null, null, null, null, ComposableSingletons$ContainerNetworkSectionKt.INSTANCE.m11509getLambda3$app_githubDebug(), r9, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            SettingsSectionKt.SettingsRowDivider(null, $composer3, 0, 1);
            p = ContainerNetworkSection$lambda$10(effective$delegate);
            if (p instanceof ContainerDns.Plan.Custom) {
                $composer3.startReplaceGroup(-1389390146);
                ComposerKt.sourceInformation($composer3, "131@6327L82");
                String strStringResource11 = StringResources_androidKt.stringResource(R.string.rootfs_dns_effective_custom, new Object[]{CollectionsKt.joinToString$default(((ContainerDns.Plan.Custom) p).getServers(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)}, $composer3, 0);
                $composer3.endReplaceGroup();
                str2 = strStringResource11;
            } else {
                if (Intrinsics.areEqual(p, ContainerDns.Plan.System.INSTANCE)) {
                    $composer3.startReplaceGroup(-1389392329);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer3.startReplaceGroup(-1389386112);
                ComposerKt.sourceInformation($composer3, "132@6454L52");
                String strStringResource12 = StringResources_androidKt.stringResource(R.string.rootfs_dns_effective_system, $composer3, 0);
                $composer3.endReplaceGroup();
                str2 = strStringResource12;
            }
            TextKt.m3225Text4IGK_g(str2, PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 0, 65528);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContainerNetworkSectionKt.ContainerNetworkSection$lambda$22($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ContainerDns.DnsMode ContainerNetworkSection$lambda$1(MutableState<ContainerDns.DnsMode> mutableState) {
        MutableState<ContainerDns.DnsMode> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String ContainerNetworkSection$lambda$4(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String ContainerNetworkSection$lambda$7(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ContainerDns.Plan ContainerNetworkSection$lambda$10(MutableState<ContainerDns.Plan> mutableState) {
        MutableState<ContainerDns.Plan> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final void ContainerNetworkSection$persist(Context context, CoroutineScope scope, MutableState<ContainerDns.DnsMode> mutableState, MutableState<String> mutableState2, String savedMsg, MutableState<ContainerDns.Plan> mutableState3, ContainerDns.DnsMode newMode, String servers, boolean toast) {
        ContainerDns.INSTANCE.save(context, newMode, servers);
        mutableState.setValue(newMode);
        mutableState2.setValue(ContainerDns.INSTANCE.rawServers(context));
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ContainerNetworkSectionKt$ContainerNetworkSection$persist$1(context, toast, savedMsg, mutableState3, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContainerNetworkSection$lambda$21$lambda$13$lambda$12(MutableState $mode$delegate, MutableState $savedServers$delegate, Context $context, CoroutineScope $scope, String $savedMsg, MutableState $effective$delegate) {
        if (ContainerNetworkSection$lambda$1($mode$delegate) != ContainerDns.DnsMode.AUTO) {
            ContainerNetworkSection$persist($context, $scope, $mode$delegate, $savedServers$delegate, $savedMsg, $effective$delegate, ContainerDns.DnsMode.AUTO, ContainerNetworkSection$lambda$4($savedServers$delegate), false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContainerNetworkSection$lambda$21$lambda$15$lambda$14(MutableState $mode$delegate, MutableState $savedServers$delegate, Context $context, CoroutineScope $scope, String $savedMsg, MutableState $effective$delegate) {
        if (ContainerNetworkSection$lambda$1($mode$delegate) != ContainerDns.DnsMode.CUSTOM) {
            ContainerNetworkSection$persist($context, $scope, $mode$delegate, $savedServers$delegate, $savedMsg, $effective$delegate, ContainerDns.DnsMode.CUSTOM, ContainerNetworkSection$lambda$4($savedServers$delegate), false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContainerNetworkSection$lambda$21$lambda$20$lambda$17$lambda$16(MutableState $draft$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $draft$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContainerNetworkSection$lambda$21$lambda$20$lambda$19$lambda$18(String $normalizedDraft, MutableState $draft$delegate, Context $context, CoroutineScope $scope, MutableState $mode$delegate, MutableState $savedServers$delegate, String $savedMsg, MutableState $effective$delegate) {
        ContainerNetworkSection$persist($context, $scope, $mode$delegate, $savedServers$delegate, $savedMsg, $effective$delegate, ContainerDns.DnsMode.CUSTOM, ContainerNetworkSection$lambda$7($draft$delegate), true);
        $draft$delegate.setValue($normalizedDraft);
        return Unit.INSTANCE;
    }

    private static final void ModeRow(final String label, final String description, final boolean selected, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(142600124);
        ComposerKt.sourceInformation($composer2, "C(ModeRow)P(1!1,3)152@7295L42,144@6890L15,145@6935L65,146@7027L159,143@6854L490:ContainerNetworkSection.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(description) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(142600124, $dirty2, -1, "com.openminis.app.ui.sandbox.ModeRow (ContainerNetworkSection.kt:142)");
            }
            ListItemKt.m2727ListItemHXNGIdc(ComposableLambdaKt.rememberComposableLambda(579993754, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt.ModeRow.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C144@6892L11:ContainerNetworkSection.kt#ov3rmr");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(579993754, $changed2, -1, "com.openminis.app.ui.sandbox.ModeRow.<anonymous> (ContainerNetworkSection.kt:144)");
                    }
                    TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ClickableKt.m300clickableoSLSa3U(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), null, ComposableLambdaKt.rememberComposableLambda(-842084195, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt.ModeRow.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C145@6977L10,145@6937L61:ContainerNetworkSection.kt#ov3rmr");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-842084195, $changed2, -1, "com.openminis.app.ui.sandbox.ModeRow.<anonymous> (ContainerNetworkSection.kt:145)");
                    }
                    TextKt.m3225Text4IGK_g(description, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1316110178, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt.ModeRow.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C147@7041L135:ContainerNetworkSection.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1316110178, $changed2, -1, "com.openminis.app.ui.sandbox.ModeRow.<anonymous> (ContainerNetworkSection.kt:147)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        boolean z = selected;
                        Function0<Unit> function1 = function0;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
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
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i2 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 176715846, "C148@7111L51:ContainerNetworkSection.kt#ov3rmr");
                        RadioButtonKt.RadioButton(z, function1, null, false, null, null, $composer3, 0, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), null, ListItemDefaults.INSTANCE.m2725colorsJ08w3E(Color.INSTANCE.m5238getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, (ListItemDefaults.$stable << 27) | 6, 510), 0.0f, 0.0f, $composer2, 27654, UnixStat.DEFAULT_FILE_PERM);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.ContainerNetworkSectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContainerNetworkSectionKt.ModeRow$lambda$23(label, description, selected, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
