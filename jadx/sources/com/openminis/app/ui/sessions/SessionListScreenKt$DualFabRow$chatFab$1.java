package com.openminis.app.ui.sessions;

import android.content.SharedPreferences;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.FloatingActionButtonDefaults;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.window.PopupProperties;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.ui.theme.ThemeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$DualFabRow$chatFab$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableFloatState $chatDragX$delegate;
    final /* synthetic */ MutableState<Boolean> $isSwapped$delegate;
    final /* synthetic */ Function0<Unit> $onNewChat;
    final /* synthetic */ Function1<String, Unit> $onNewChatWithGroup;
    final /* synthetic */ SharedPreferences $prefs;
    final /* synthetic */ MutableState<Boolean> $showGroupMenu$delegate;
    final /* synthetic */ float $swapThreshold;
    final /* synthetic */ List<ModelGroup> $topGroups;

    /* JADX WARN: Multi-variable type inference failed */
    SessionListScreenKt$DualFabRow$chatFab$1(float f, SharedPreferences sharedPreferences, MutableFloatState mutableFloatState, MutableState<Boolean> mutableState, List<ModelGroup> list, Function0<Unit> function0, MutableState<Boolean> mutableState2, Function1<? super String, Unit> function1) {
        this.$swapThreshold = f;
        this.$prefs = sharedPreferences;
        this.$chatDragX$delegate = mutableFloatState;
        this.$isSwapped$delegate = mutableState;
        this.$topGroups = list;
        this.$onNewChat = function0;
        this.$showGroupMenu$delegate = mutableState2;
        this.$onNewChatWithGroup = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0346  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public final void invoke(Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        boolean invalid$iv;
        Object it$iv;
        Object it$iv2;
        final MutableState<Boolean> mutableState;
        ComposerKt.sourceInformation($composer, "C1882@102021L40,1883@102098L603,1880@101960L3379:SessionListScreen.kt#k9x8lb");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1278651913, $changed, -1, "com.openminis.app.ui.sessions.DualFabRow.<anonymous> (SessionListScreen.kt:1880)");
        }
        Modifier modifier = Modifier.Companion;
        $composer.startReplaceGroup(-169608797);
        ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
        final MutableFloatState mutableFloatState = this.$chatDragX$delegate;
        Object it$iv3 = $composer.rememberedValue();
        if (it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$chatFab$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return SessionListScreenKt$DualFabRow$chatFab$1.invoke$lambda$1$lambda$0(mutableFloatState, (Density) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv3 = value$iv;
        }
        $composer.endReplaceGroup();
        Modifier modifierOffset = OffsetKt.offset(modifier, (Function1) it$iv3);
        Unit unit = Unit.INSTANCE;
        $composer.startReplaceGroup(-169605770);
        ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(this.$swapThreshold) | $composer.changedInstance(this.$prefs);
        float f = this.$swapThreshold;
        SharedPreferences sharedPreferences = this.$prefs;
        MutableFloatState mutableFloatState2 = this.$chatDragX$delegate;
        MutableState<Boolean> mutableState2 = this.$isSwapped$delegate;
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (PointerInputEventHandler) new SessionListScreenKt$DualFabRow$chatFab$1$2$1(f, sharedPreferences, mutableFloatState2, mutableState2);
            $composer.updateRememberedValue(value$iv2);
            it$iv4 = value$iv2;
        }
        $composer.endReplaceGroup();
        Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierOffset, unit, (PointerInputEventHandler) it$iv4);
        final List<ModelGroup> list = this.$topGroups;
        Function0<Unit> function0 = this.$onNewChat;
        final MutableState<Boolean> mutableState3 = this.$showGroupMenu$delegate;
        Function1<String, Unit> function1 = this.$onNewChatWithGroup;
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
        int $changed$iv$iv = (0 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv2);
        } else {
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            factory$iv$iv$iv = factory$iv$iv$iv2;
            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1726120161, "C1900@102856L15,1921@104346L104,1925@104532L34,1897@102727L1999,1931@104830L25,1932@104871L458,1929@104739L590:SessionListScreen.kt#k9x8lb");
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            long jMinisFabColor = ThemeKt.minisFabColor($composer, 0);
            Modifier modifierClip = ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(56)), Dp.constructor-impl(6), RoundedCornerShapeKt.getCircleShape(), false, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 20, (Object) null), RoundedCornerShapeKt.getCircleShape());
            $composer.startReplaceGroup(-471273982);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            invalid$iv = $composer.changedInstance(list);
            it$iv = $composer.rememberedValue();
            if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$chatFab$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SessionListScreenKt$DualFabRow$chatFab$1.invoke$lambda$7$lambda$4$lambda$3(list, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            $composer.endReplaceGroup();
            Modifier modifier2 = ClickableKt.combinedClickable-hoGz1lA$default(modifierClip, false, (String) null, (Role) null, (String) null, (Function0) it$iv, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null);
            FloatingActionButtonDefaults floatingActionButtonDefaults = FloatingActionButtonDefaults.INSTANCE;
            float f2 = Dp.constructor-impl(4);
            int $this$dp$iv = FloatingActionButtonDefaults.$stable;
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA(function0, modifier2, circleShape, jMinisFabColor, 0L, floatingActionButtonDefaults.elevation-xZ9-QkE(f2, 0.0f, 0.0f, 0.0f, $composer, ($this$dp$iv << 12) | 6, 14), (MutableInteractionSource) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m135getLambda22$app_githubDebug(), $composer, 12582912, 80);
            boolean zDualFabRow$lambda$212 = SessionListScreenKt.DualFabRow$lambda$212(mutableState3);
            $composer.startReplaceGroup(-471258573);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                mutableState = mutableState3;
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$chatFab$1$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return SessionListScreenKt$DualFabRow$chatFab$1.invoke$lambda$7$lambda$6$lambda$5(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            } else {
                mutableState = mutableState3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenu-IlH_yew(zDualFabRow$lambda$212, (Function0) it$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1120130348, true, new SessionListScreenKt$DualFabRow$chatFab$1$3$3(list, function1, mutableState), $composer, 54), $composer, 48, 48, 2044);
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
        factory$iv$iv$iv = factory$iv$iv$iv2;
        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
        int i3 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
        int i4 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1726120161, "C1900@102856L15,1921@104346L104,1925@104532L34,1897@102727L1999,1931@104830L25,1932@104871L458,1929@104739L590:SessionListScreen.kt#k9x8lb");
        Shape circleShape2 = RoundedCornerShapeKt.getCircleShape();
        long jMinisFabColor2 = ThemeKt.minisFabColor($composer, 0);
        Modifier modifierClip2 = ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(56)), Dp.constructor-impl(6), RoundedCornerShapeKt.getCircleShape(), false, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 20, (Object) null), RoundedCornerShapeKt.getCircleShape());
        $composer.startReplaceGroup(-471273982);
        ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
        invalid$iv = $composer.changedInstance(list);
        it$iv = $composer.rememberedValue();
        if (!invalid$iv) {
        }
        Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$chatFab$1$$ExternalSyntheticLambda1
            public final Object invoke() {
                return SessionListScreenKt$DualFabRow$chatFab$1.invoke$lambda$7$lambda$4$lambda$3(list, mutableState3);
            }
        };
        $composer.updateRememberedValue(value$iv5);
        it$iv = value$iv5;
        $composer.endReplaceGroup();
        Modifier modifier3 = ClickableKt.combinedClickable-hoGz1lA$default(modifierClip2, false, (String) null, (Role) null, (String) null, (Function0) it$iv, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null);
        FloatingActionButtonDefaults floatingActionButtonDefaults2 = FloatingActionButtonDefaults.INSTANCE;
        float f3 = Dp.constructor-impl(4);
        int $this$dp$iv2 = FloatingActionButtonDefaults.$stable;
        FloatingActionButtonKt.FloatingActionButton-X-z6DiA(function0, modifier3, circleShape2, jMinisFabColor2, 0L, floatingActionButtonDefaults2.elevation-xZ9-QkE(f3, 0.0f, 0.0f, 0.0f, $composer, ($this$dp$iv2 << 12) | 6, 14), (MutableInteractionSource) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m135getLambda22$app_githubDebug(), $composer, 12582912, 80);
        boolean zDualFabRow$lambda$213 = SessionListScreenKt.DualFabRow$lambda$212(mutableState3);
        $composer.startReplaceGroup(-471258573);
        ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
        it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            mutableState = mutableState3;
            Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$chatFab$1$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return SessionListScreenKt$DualFabRow$chatFab$1.invoke$lambda$7$lambda$6$lambda$5(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv6);
            it$iv2 = value$iv6;
        } else {
            mutableState = mutableState3;
        }
        $composer.endReplaceGroup();
        AndroidMenu_androidKt.DropdownMenu-IlH_yew(zDualFabRow$lambda$213, (Function0) it$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1120130348, true, new SessionListScreenKt$DualFabRow$chatFab$1$3$3(list, function1, mutableState), $composer, 54), $composer, 48, 48, 2044);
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
    public static final IntOffset invoke$lambda$1$lambda$0(MutableFloatState $chatDragX$delegate, Density $this$offset) {
        Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
        int x$iv = MathKt.roundToInt(SessionListScreenKt.DualFabRow$lambda$205($chatDragX$delegate));
        return IntOffset.box-impl(IntOffset.constructor-impl((((long) x$iv) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$4$lambda$3(List $topGroups, MutableState $showGroupMenu$delegate) {
        if (!$topGroups.isEmpty()) {
            SessionListScreenKt.DualFabRow$lambda$213($showGroupMenu$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(MutableState $showGroupMenu$delegate) {
        SessionListScreenKt.DualFabRow$lambda$213($showGroupMenu$delegate, false);
        return Unit.INSTANCE;
    }
}
