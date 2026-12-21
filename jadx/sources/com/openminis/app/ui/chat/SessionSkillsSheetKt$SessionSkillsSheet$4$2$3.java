package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.settings.SkillRowItemKt;
import com.openminis.app.ui.settings.SkillSourceUrl;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionSkillsSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SessionSkillsSheetKt$SessionSkillsSheet$4$2$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ State<List<SkillRepository.Skill>> $filteredSkills$delegate;
    final /* synthetic */ HapticFeedback $haptic;
    final /* synthetic */ SnapshotStateMap<String, Boolean> $overrides;
    final /* synthetic */ MutableState<SessionSkillsPage> $page$delegate;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ SkillRepository $skillRepository;

    /* JADX WARN: Multi-variable type inference failed */
    SessionSkillsSheetKt$SessionSkillsSheet$4$2$3(State<? extends List<SkillRepository.Skill>> state, SnapshotStateMap<String, Boolean> snapshotStateMap, SkillRepository skillRepository, String str, MutableState<SessionSkillsPage> mutableState, HapticFeedback hapticFeedback, Context context) {
        this.$filteredSkills$delegate = state;
        this.$overrides = snapshotStateMap;
        this.$skillRepository = skillRepository;
        this.$sessionId = str;
        this.$page$delegate = mutableState;
        this.$haptic = hapticFeedback;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function0;
        final HapticFeedback hapticFeedback;
        final MutableState menuExpanded$delegate;
        Function0 function1;
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation(composer, "C*255@11912L44,256@11985L2161:SessionSkillsSheet.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1710825204, $changed, -1, "com.openminis.app.ui.chat.SessionSkillsSheet.<anonymous>.<anonymous>.<anonymous> (SessionSkillsSheet.kt:251)");
            }
            Iterable $this$forEachIndexed$iv = SessionSkillsSheetKt.SessionSkillsSheet$lambda$9(this.$filteredSkills$delegate);
            final SnapshotStateMap<String, Boolean> snapshotStateMap = this.$overrides;
            final SkillRepository skillRepository = this.$skillRepository;
            final String str = this.$sessionId;
            final MutableState<SessionSkillsPage> mutableState = this.$page$delegate;
            State<List<SkillRepository.Skill>> state = this.$filteredSkills$delegate;
            HapticFeedback hapticFeedback2 = this.$haptic;
            Context context = this.$context;
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            Iterator it = $this$forEachIndexed$iv.iterator();
            while (it.hasNext()) {
                Object item$iv = it.next();
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final SkillRepository.Skill skill = (SkillRepository.Skill) item$iv;
                String sourceUrl = SkillSourceUrl.INSTANCE.copyable(skill);
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                String id = skill.getId();
                composer.startReplaceGroup(-1610314495);
                ComposerKt.sourceInformation(composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                boolean invalid$iv = composer.changed(id);
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                Object it$iv = $composer.rememberedValue();
                Iterator it2 = it;
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                MutableState menuExpanded$delegate2 = (MutableState) value$iv;
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                Context context2 = context;
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                HapticFeedback hapticFeedback3 = hapticFeedback2;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    composer.createNode(function0);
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 344448706, "C262@12367L225,266@12640L45,257@12023L1137:SessionSkillsSheet.kt#6dln9g");
                String name = skill.getName();
                String description = skill.getDescription();
                SkillRepository.ImportSource importSource = skill.getImportSource();
                Boolean bool = snapshotStateMap.get(skill.getId());
                boolean zBooleanValue = bool != null ? bool.booleanValue() : skill.isEnabled();
                $composer.startReplaceGroup(565309717);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(snapshotStateMap) | $composer.changed(skill) | $composer.changedInstance(skillRepository) | $composer.changed(str);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionSkillsSheetKt$SessionSkillsSheet$4$2$3.invoke$lambda$13$lambda$12$lambda$4$lambda$3(snapshotStateMap, skill, skillRepository, str, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                Function1 function2 = (Function1) it$iv2;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(565318273);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                boolean invalid$iv3 = $composer.changed(skill);
                SnapshotStateMap<String, Boolean> snapshotStateMap2 = snapshotStateMap;
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionSkillsSheetKt$SessionSkillsSheet$4$2$3.invoke$lambda$13$lambda$12$lambda$6$lambda$5(skill, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                Function0 function3 = (Function0) it$iv3;
                $composer.endReplaceGroup();
                boolean z = index$iv < SessionSkillsSheetKt.SessionSkillsSheet$lambda$9(state).size() - 1;
                $composer.startReplaceGroup(565324634);
                ComposerKt.sourceInformation($composer, "*269@12877L210");
                if (sourceUrl == null) {
                    menuExpanded$delegate = menuExpanded$delegate2;
                    hapticFeedback = hapticFeedback3;
                    function1 = null;
                } else {
                    $composer.startReplaceGroup(1508938949);
                    ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                    hapticFeedback = hapticFeedback3;
                    boolean invalid$iv4 = $composer.changedInstance(hapticFeedback) | $composer.changed(menuExpanded$delegate);
                    Object value$iv4 = $composer.rememberedValue();
                    if (invalid$iv4) {
                        menuExpanded$delegate = menuExpanded$delegate2;
                    } else {
                        if (value$iv4 != Composer.INSTANCE.getEmpty()) {
                            menuExpanded$delegate = menuExpanded$delegate2;
                        }
                        $composer.endReplaceGroup();
                        function1 = (Function0) value$iv4;
                    }
                    menuExpanded$delegate = menuExpanded$delegate2;
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionSkillsSheetKt$SessionSkillsSheet$4$2$3.invoke$lambda$13$lambda$12$lambda$9$lambda$8$lambda$7(hapticFeedback, menuExpanded$delegate);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    $composer.endReplaceGroup();
                    function1 = (Function0) value$iv4;
                }
                $composer.endReplaceGroup();
                SkillRowItemKt.SkillRowItem(name, description, importSource, zBooleanValue, function2, function3, z, function1, $composer, 0, 0);
                $composer.startReplaceGroup(565336847);
                ComposerKt.sourceInformation($composer, "278@13389L24,279@13453L629,276@13254L828");
                if (sourceUrl != null) {
                    boolean zInvoke$lambda$13$lambda$1 = invoke$lambda$13$lambda$1(menuExpanded$delegate);
                    $composer.startReplaceGroup(565342220);
                    ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
                    boolean invalid$iv5 = $composer.changed(menuExpanded$delegate);
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SessionSkillsSheetKt$SessionSkillsSheet$4$2$3.invoke$lambda$13$lambda$12$lambda$11$lambda$10(menuExpanded$delegate);
                            }
                        };
                        $composer.updateRememberedValue(value$iv5);
                        it$iv4 = value$iv5;
                    }
                    $composer.endReplaceGroup();
                    MinisMenuKt.m11118MinisMenuPrWQFw(zInvoke$lambda$13$lambda$1, (Function0) it$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(1060934299, true, new SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$1$1$5(menuExpanded$delegate, context2, sourceUrl), $composer, 54), $composer, 0, 3072, 8188);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                composer = $composer;
                hapticFeedback2 = hapticFeedback;
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                it = it2;
                context = context2;
                snapshotStateMap = snapshotStateMap2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    private static final boolean invoke$lambda$13$lambda$1(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$13$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$12$lambda$4$lambda$3(SnapshotStateMap $overrides, SkillRepository.Skill $skill, SkillRepository $skillRepository, String $sessionId, boolean enabled) {
        $overrides.put($skill.getId(), Boolean.valueOf(enabled));
        $skillRepository.setSessionOverride($sessionId, $skill.getId(), enabled);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$12$lambda$6$lambda$5(SkillRepository.Skill $skill, MutableState $page$delegate) {
        SessionSkillsSheetKt.SessionSkillsSheet$lambda$12($page$delegate, new SessionSkillsPage.Detail($skill.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$12$lambda$9$lambda$8$lambda$7(HapticFeedback $haptic, MutableState $menuExpanded$delegate) {
        $haptic.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
        invoke$lambda$13$lambda$2($menuExpanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$10(MutableState $menuExpanded$delegate) {
        invoke$lambda$13$lambda$2($menuExpanded$delegate, false);
        return Unit.INSTANCE;
    }
}
