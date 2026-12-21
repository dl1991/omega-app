package com.openminis.app.ui.chat;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.outlined.KeyboardReturnKt;
import androidx.compose.material.icons.automirrored.outlined.SendKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.StopKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SendReturnModeMenu.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0002\u0010\u0010\u001a?\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0003¢\u0006\u0002\u0010\u0017\u001a>\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0002\b\u001cH\u0003¢\u0006\u0002\u0010\u001d\u001a3\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0003¢\u0006\u0002\u0010$\u001a\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u0016\u0010&\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0002\u001a-\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u001a2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010+¨\u0006,²\u0006\n\u0010\u0013\u001a\u00020\u0002X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0002X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002"}, d2 = {"rememberReturnKeySendsMessage", "Landroidx/compose/runtime/State;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "setReturnKeySendsMessage", "", "sends", "ComposerSendButton", "canActivate", "onSend", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "busy", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "SendReturnModeMenu", UiStates.EXPANDED, "sendsOnReturn", "onSelect", "Lkotlin/Function1;", "onDismissRequest", "(ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ComposerChoiceMenu", "header", "", "rows", "Landroidx/compose/runtime/Composable;", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ReturnModeRow", "label", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", UiStates.SELECTED, "onClick", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "rememberConfirmBeforeStopping", "setConfirmBeforeStopping", PageDialog.CONFIRM, "ComposerStopButton", "contentDescription", "onStop", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "menuVisible", "lastDismissAt", "", "mounted", "confirmBeforeStopping"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SendReturnModeMenuKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerChoiceMenu$lambda$32(boolean z, String str, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        ComposerChoiceMenu(z, str, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerChoiceMenu$lambda$36(boolean z, String str, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        ComposerChoiceMenu(z, str, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerSendButton$lambda$25(boolean z, Function0 function0, Modifier modifier, boolean z2, int i, int i2, Composer composer, int i3) {
        ComposerSendButton(z, function0, modifier, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerStopButton$lambda$64(String str, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ComposerStopButton(str, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReturnModeRow$lambda$38(String str, ImageVector imageVector, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ReturnModeRow(str, imageVector, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendReturnModeMenu$lambda$26(boolean z, boolean z2, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        SendReturnModeMenu(z, z2, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final State<Boolean> rememberReturnKeySendsMessage(Context context, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(context, "context");
        $composer.startReplaceGroup(-297596432);
        ComposerKt.sourceInformation($composer, "C(rememberReturnKeySendsMessage)162@7605L49,163@7671L144,166@7844L786,166@7820L810:SendReturnModeMenu.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-297596432, $changed, -1, "com.openminis.app.ui.chat.rememberReturnKeySendsMessage (SendReturnModeMenu.kt:161)");
        }
        $composer.startReplaceGroup(-1968756963);
        ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
        boolean invalid$iv = $composer.changed(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = AppearanceScreenKt.getAppearancePrefs(context);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final SharedPreferences prefs = (SharedPreferences) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1968754756);
        ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(prefs);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(SendReturnMode.INSTANCE.sendsFromPref(prefs.getInt(AppearanceScreenKt.KEY_RETURN_KEY_BEHAVIOR, 0))), null, 2, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        final MutableState state = (MutableState) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1968748578);
        ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(state) | $composer.changedInstance(prefs);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SendReturnModeMenuKt.rememberReturnKeySendsMessage$lambda$5$lambda$4(prefs, state, (DisposableEffectScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        EffectsKt.DisposableEffect(prefs, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv3, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberReturnKeySendsMessage$lambda$5$lambda$4(final SharedPreferences $prefs, final MutableState $state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final SharedPreferences.OnSharedPreferenceChangeListener listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda1
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                SendReturnModeMenuKt.rememberReturnKeySendsMessage$lambda$5$lambda$4$lambda$2($state, sharedPreferences, str);
            }
        };
        $prefs.registerOnSharedPreferenceChangeListener(listener);
        $state.setValue(Boolean.valueOf(SendReturnMode.INSTANCE.sendsFromPref($prefs.getInt(AppearanceScreenKt.KEY_RETURN_KEY_BEHAVIOR, 0))));
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$rememberReturnKeySendsMessage$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $prefs.unregisterOnSharedPreferenceChangeListener(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void rememberReturnKeySendsMessage$lambda$5$lambda$4$lambda$2(MutableState $state, SharedPreferences p, String key) {
        if (key != null) {
            switch (key.hashCode()) {
                case -756796799:
                    if (key.equals(AppearanceScreenKt.KEY_RETURN_KEY_BEHAVIOR)) {
                        $state.setValue(Boolean.valueOf(SendReturnMode.INSTANCE.sendsFromPref(p.getInt(AppearanceScreenKt.KEY_RETURN_KEY_BEHAVIOR, 0))));
                    }
                    break;
            }
        }
    }

    public static final void setReturnKeySendsMessage(Context context, boolean sends) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppearanceScreenKt.getAppearancePrefs(context).edit().putInt(AppearanceScreenKt.KEY_RETURN_KEY_BEHAVIOR, SendReturnMode.INSTANCE.prefFromSends(sends)).apply();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r17v3 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void ComposerSendButton(final boolean r52, final kotlin.jvm.functions.Function0<kotlin.Unit> r53, androidx.compose.ui.Modifier r54, boolean r55, androidx.compose.runtime.Composer r56, final int r57, final int r58) {
        /*
            Method dump skipped, instruction units count: 1390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.SendReturnModeMenuKt.ComposerSendButton(boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean ComposerSendButton$lambda$6(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final boolean ComposerSendButton$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void ComposerSendButton$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final long ComposerSendButton$lambda$11(MutableLongState $lastDismissAt$delegate) {
        MutableLongState $this$getValue$iv = $lastDismissAt$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerSendButton$lambda$14$lambda$13(MutableState $menuVisible$delegate, MutableLongState $lastDismissAt$delegate) {
        if (ComposerSendButton$lambda$8($menuVisible$delegate)) {
            ComposerSendButton$lambda$9($menuVisible$delegate, false);
            $lastDismissAt$delegate.setLongValue(SystemClock.uptimeMillis());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerSendButton$lambda$18$lambda$17(boolean $busy, boolean $canActivate, Function0 $onSend, MutableLongState $lastDismissAt$delegate, MutableState $menuVisible$delegate) {
        if ($busy) {
            return Unit.INSTANCE;
        }
        long since = ComposerSendButton$lambda$11($lastDismissAt$delegate) < 0 ? -1L : SystemClock.uptimeMillis() - ComposerSendButton$lambda$11($lastDismissAt$delegate);
        if (SendReturnMode.INSTANCE.tapShouldSend($canActivate, ComposerSendButton$lambda$8($menuVisible$delegate), since)) {
            $onSend.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerSendButton$lambda$16$lambda$15(MutableState $menuVisible$delegate) {
        ComposerSendButton$lambda$9($menuVisible$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerSendButton$lambda$21$lambda$20(String $a11yLabel, final MutableState $menuVisible$delegate, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.listOf(new CustomAccessibilityAction($a11yLabel, new Function0() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SendReturnModeMenuKt.ComposerSendButton$lambda$21$lambda$20$lambda$19($menuVisible$delegate));
            }
        })));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComposerSendButton$lambda$21$lambda$20$lambda$19(MutableState $menuVisible$delegate) {
        ComposerSendButton$lambda$9($menuVisible$delegate, true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerSendButton$lambda$24$lambda$23$lambda$22(HapticFeedback $haptics, Context $context, Function0 $closeMenu, State $sendsOnReturn$delegate, boolean sends) {
        $haptics.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5993getSegmentTick5zf0vsI());
        if (sends != ComposerSendButton$lambda$6($sendsOnReturn$delegate)) {
            setReturnKeySendsMessage($context, sends);
        }
        $closeMenu.invoke();
        return Unit.INSTANCE;
    }

    private static final void SendReturnModeMenu(final boolean expanded, final boolean sendsOnReturn, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(937554047);
        ComposerKt.sourceInformation($composer2, "C(SendReturnModeMenu)P(!1,3,2)306@13579L54,308@13686L491,304@13513L664:SendReturnModeMenu.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(expanded) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(sendsOnReturn) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(937554047, $dirty2, -1, "com.openminis.app.ui.chat.SendReturnModeMenu (SendReturnModeMenu.kt:303)");
            }
            ComposerChoiceMenu(expanded, StringResources_androidKt.stringResource(R.string.appearance_section_return_key, $composer2, 0), function0, ComposableLambdaKt.rememberComposableLambda(660699919, true, new AnonymousClass1(sendsOnReturn, function1), $composer2, 54), $composer2, ($dirty2 & 14) | 3072 | (($dirty2 >> 3) & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SendReturnModeMenuKt.SendReturnModeMenu$lambda$26(expanded, sendsOnReturn, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SendReturnModeMenuKt$SendReturnModeMenu$1, reason: invalid class name */
    /* JADX INFO: compiled from: SendReturnModeMenu.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $onSelect;
        final /* synthetic */ boolean $sendsOnReturn;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(boolean z, Function1<? super Boolean, Unit> function1) {
            this.$sendsOnReturn = z;
            this.$onSelect = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C310@13731L47,313@13893L18,309@13696L226,316@13966L49,319@14141L19,315@13931L240:SendReturnModeMenu.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(660699919, $changed, -1, "com.openminis.app.ui.chat.SendReturnModeMenu.<anonymous> (SendReturnModeMenu.kt:309)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.send_return_mode_sends, $composer, 0);
                ImageVector send = SendKt.getSend(Icons.AutoMirrored.Outlined.INSTANCE);
                boolean z = this.$sendsOnReturn;
                $composer.startReplaceGroup(463656861);
                ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onSelect);
                final Function1<Boolean, Unit> function1 = this.$onSelect;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$SendReturnModeMenu$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SendReturnModeMenuKt.AnonymousClass1.invoke$lambda$1$lambda$0(function1);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SendReturnModeMenuKt.ReturnModeRow(strStringResource, send, z, (Function0) it$iv, $composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.send_return_mode_newline, $composer, 0);
                ImageVector keyboardReturn = KeyboardReturnKt.getKeyboardReturn(Icons.AutoMirrored.Outlined.INSTANCE);
                boolean z2 = !this.$sendsOnReturn;
                $composer.startReplaceGroup(463664798);
                ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(this.$onSelect);
                final Function1<Boolean, Unit> function2 = this.$onSelect;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$SendReturnModeMenu$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SendReturnModeMenuKt.AnonymousClass1.invoke$lambda$3$lambda$2(function2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                SendReturnModeMenuKt.ReturnModeRow(strStringResource2, keyboardReturn, z2, (Function0) it$iv2, $composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 $onSelect) {
            $onSelect.invoke(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function1 $onSelect) {
            $onSelect.invoke(false);
            return Unit.INSTANCE;
        }
    }

    private static final void ComposerChoiceMenu(final boolean expanded, final String header, final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-519521572);
        ComposerKt.sourceInformation($composer3, "C(ComposerChoiceMenu)336@14582L27,337@14629L34,338@14693L433,338@14668L458,*351@15187L7,352@15234L52,353@15314L1007,381@16522L2038,377@16327L2233:SendReturnModeMenu.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(expanded) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(header) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-519521572, $dirty2, -1, "com.openminis.app.ui.chat.ComposerChoiceMenu (SendReturnModeMenu.kt:335)");
            }
            $composer3.startReplaceGroup(1819123597);
            ComposerKt.sourceInformation($composer3, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Animatable progress = (Animatable) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1819125108);
            ComposerKt.sourceInformation($composer3, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState mounted$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(expanded);
            $composer3.startReplaceGroup(1819127555);
            ComposerKt.sourceInformation($composer3, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer3.changedInstance(progress);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new SendReturnModeMenuKt$ComposerChoiceMenu$1$1(expanded, progress, mounted$delegate, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, $dirty2 & 14);
            if (!ComposerChoiceMenu$lambda$29(mounted$delegate)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SendReturnModeMenuKt.ComposerChoiceMenu$lambda$32(expanded, header, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density $this$ComposerChoiceMenu_u24lambda_u2433 = (Density) objConsume;
            final int gapPx = $this$ComposerChoiceMenu_u24lambda_u2433.mo416roundToPx0680j_4(Dp.m7946constructorimpl(8));
            $composer3.startReplaceGroup(1819144486);
            ComposerKt.sourceInformation($composer3, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TransformOrigin.m5598boximpl(TransformOriginKt.TransformOrigin(1.0f, 1.0f)), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState origin = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1819148001);
            ComposerKt.sourceInformation($composer3, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(gapPx);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new PopupPositionProvider() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$ComposerChoiceMenu$positionProvider$1$1
                    @Override // androidx.compose.ui.window.PopupPositionProvider
                    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
                    public long mo386calculatePositionllwVHH4(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
                        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
                        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
                        Pair<Integer, Integer> pairPlacement = SendReturnMode.INSTANCE.placement(anchorBounds.getLeft(), anchorBounds.getTop(), anchorBounds.getRight(), anchorBounds.getBottom(), (int) (windowSize >> 32), (int) (windowSize & 4294967295L), (int) (popupContentSize >> 32), (int) (popupContentSize & 4294967295L), gapPx);
                        int x = pairPlacement.component1().intValue();
                        int y = pairPlacement.component2().intValue();
                        long o = TransformOriginKt.TransformOrigin(SendReturnMode.INSTANCE.pivotFraction(IntOffset.m8074getXimpl(anchorBounds.m8098getCenternOccac()), x, (int) (popupContentSize >> 32)), SendReturnMode.INSTANCE.pivotFraction(IntOffset.m8075getYimpl(anchorBounds.m8098getCenternOccac()), y, (int) (popupContentSize & 4294967295L)));
                        if (!TransformOrigin.m5605equalsimpl0(o, origin.getValue().getPackedValue())) {
                            origin.setValue(TransformOrigin.m5598boximpl(o));
                        }
                        return IntOffset.m8068constructorimpl((((long) x) << 32) | (((long) y) & 4294967295L));
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            SendReturnModeMenuKt$ComposerChoiceMenu$positionProvider$1$1 positionProvider = (SendReturnModeMenuKt$ComposerChoiceMenu$positionProvider$1$1) it$iv5;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AndroidPopup_androidKt.Popup(positionProvider, function0, new PopupProperties(false, false, true, false, 10, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1493118470, true, new AnonymousClass3(progress, origin, header, function2), $composer3, 54), $composer3, (($dirty2 >> 3) & 112) | 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SendReturnModeMenuKt.ComposerChoiceMenu$lambda$36(expanded, header, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComposerChoiceMenu$lambda$29(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComposerChoiceMenu$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SendReturnModeMenuKt$ComposerChoiceMenu$3, reason: invalid class name */
    /* JADX INFO: compiled from: SendReturnModeMenu.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $header;
        final /* synthetic */ MutableState<TransformOrigin> $origin;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $progress;
        final /* synthetic */ Function2<Composer, Integer, Unit> $rows;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Animatable<Float, AnimationVector1D> animatable, MutableState<TransformOrigin> mutableState, String str, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.$progress = animatable;
            this.$origin = mutableState;
            this.$header = str;
            this.$rows = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            BorderStroke border;
            ComposerKt.sourceInformation($composer, "C394@17229L268,415@18030L524,392@17157L1397:SendReturnModeMenu.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1493118470, $changed, -1, "com.openminis.app.ui.chat.ComposerChoiceMenu.<anonymous> (SendReturnModeMenu.kt:382)");
                }
                RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM());
                $composer.startReplaceGroup(-1011711481);
                ComposerKt.sourceInformation($composer, "386@16852L10,386@16885L11");
                long container = ChatColorsKt.getChatColors($composer, 0).isDark() ? MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainerHigh() : Color.INSTANCE.m5240getWhite0d7_KjU();
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1011707919);
                ComposerKt.sourceInformation($composer, "387@16960L10,388@17028L11");
                if (ChatColorsKt.getChatColors($composer, 0).isDark()) {
                    border = BorderStrokeKt.m290BorderStrokecXLIe8U(Dp.m7946constructorimpl((float) 0.5d), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant());
                } else {
                    float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.5d);
                    long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                    border = BorderStrokeKt.m290BorderStrokecXLIe8U(fM7946constructorimpl, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.05f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f));
                }
                $composer.endReplaceGroup();
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer.startReplaceGroup(-1011699107);
                ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$progress);
                final Animatable<Float, AnimationVector1D> animatable = this.$progress;
                final MutableState<TransformOrigin> mutableState = this.$origin;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$ComposerChoiceMenu$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SendReturnModeMenuKt.AnonymousClass3.invoke$lambda$1$lambda$0(animatable, mutableState, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
                long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f);
                long jM5229getBlack0d7_KjU3 = Color.INSTANCE.m5229getBlack0d7_KjU();
                SurfaceKt.m3075SurfaceT9BRK9s(ShadowKt.m4805shadows4CzXII(SizeKt.m893widthInVpY3zN4(IntrinsicKt.width(GraphicsLayerModifierKt.graphicsLayer(companion, (Function1) it$iv), IntrinsicSize.Max), Dp.m7946constructorimpl(200), Dp.m7946constructorimpl(SessionEnteringDots.EXIT_MS)), Dp.m7946constructorimpl(24), shape, false, jM5201copywmQWz5c, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU3) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU3) : 0.0f)), shape, Color.m5201copywmQWz5c(container, (14 & 1) != 0 ? Color.m5205getAlphaimpl(container) : 0.97f, (14 & 2) != 0 ? Color.m5209getRedimpl(container) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(container) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(container) : 0.0f), 0L, Dp.m7946constructorimpl(3), 0.0f, border, ComposableLambdaKt.rememberComposableLambda(917612415, true, new AnonymousClass2(this.$header, this.$rows), $composer, 54), $composer, 12607488, 40);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Animatable $progress, MutableState $origin, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            float p = ((Number) $progress.getValue()).floatValue();
            float s = (0.65f * p) + 0.35f;
            graphicsLayer.setScaleX(s);
            graphicsLayer.setScaleY(s);
            graphicsLayer.setAlpha(RangesKt.coerceIn(p, 0.0f, 1.0f));
            graphicsLayer.mo5405setTransformOrigin__ExYCQ(((TransformOrigin) $origin.getValue()).getPackedValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.SendReturnModeMenuKt$ComposerChoiceMenu$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: SendReturnModeMenu.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ String $header;
            final /* synthetic */ Function2<Composer, Integer, Unit> $rows;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(String str, Function2<? super Composer, ? super Integer, Unit> function2) {
                this.$header = str;
                this.$rows = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                ComposerKt.sourceInformation($composer, "C416@18044L500:SendReturnModeMenu.kt#6dln9g");
                if (($changed & 3) == 2 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(917612415, $changed, -1, "com.openminis.app.ui.chat.ComposerChoiceMenu.<anonymous>.<anonymous> (SendReturnModeMenu.kt:416)");
                }
                Modifier modifier$iv = SelectableGroupKt.selectableGroup(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 1, null));
                String str = this.$header;
                Function2<Composer, Integer, Unit> function2 = this.$rows;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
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
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1040968999, "C419@18216L10,420@18282L11,423@18475L13,417@18133L374,425@18524L6:SendReturnModeMenu.kt#6dln9g");
                TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
                Modifier modifierM838paddingqDBjuR0 = PaddingKt.m838paddingqDBjuR0(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4));
                $composer.startReplaceGroup(-1074788452);
                ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$ComposerChoiceMenu$3$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SendReturnModeMenuKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0((SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(str, SemanticsModifierKt.semantics$default(modifierM838paddingqDBjuR0, false, (Function1) it$iv, 1, null), onSurfaceVariant, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium, $composer, 0, 0, 65528);
                function2.invoke($composer, 0);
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
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(SemanticsPropertyReceiver semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                SemanticsPropertiesKt.heading(semantics);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReturnModeRow(final String label, final ImageVector icon, final boolean selected, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1878811708);
        ComposerKt.sourceInformation($composer2, "C(ReturnModeRow)P(1!1,3)438@18737L1066:SendReturnModeMenu.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(icon) ? 32 : 16;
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
                ComposerKt.traceEventStart(1878811708, $dirty2, -1, "com.openminis.app.ui.chat.ReturnModeRow (SendReturnModeMenu.kt:437)");
            }
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(SelectableKt.m1166selectableoSLSa3U(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(44), 0.0f, 2, null), selected, (10 & 2) != 0, (10 & 4) != 0 ? null : Role.m7121boximpl(Role.INSTANCE.m7133getRadioButtono7Vup1c()), (10 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((432 >> 6) & 112) | 6;
            RowScope $this$ReturnModeRow_u24lambda_u2437 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1735423379, "C450@19193L11,447@19097L171,455@19343L10,456@19399L11,453@19277L198:SendReturnModeMenu.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary(), $composer2, (($dirty2 >> 3) & 14) | 432, 0);
            TextKt.m3225Text4IGK_g(label, RowScope.weight$default($this$ReturnModeRow_u24lambda_u2437, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty2 & 14, 0, 65528);
            if (selected) {
                $composer2.startReplaceGroup(1735806600);
                ComposerKt.sourceInformation($composer2, "463@19635L11,460@19512L206");
                IconKt.m2682Iconww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary(), $composer2, 432, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1736035535);
                ComposerKt.sourceInformation($composer2, "467@19748L39");
                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer2, 6);
                $composer2.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SendReturnModeMenuKt.ReturnModeRow$lambda$38(label, icon, selected, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final State<Boolean> rememberConfirmBeforeStopping(Context context, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(context, "context");
        $composer.startReplaceGroup(-69343928);
        ComposerKt.sourceInformation($composer, "C(rememberConfirmBeforeStopping)479@20127L49,480@20192L107,481@20316L47,482@20392L443,482@20368L467:SendReturnModeMenu.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-69343928, $changed, -1, "com.openminis.app.ui.chat.rememberConfirmBeforeStopping (SendReturnModeMenu.kt:478)");
        }
        $composer.startReplaceGroup(-2019692027);
        ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
        boolean invalid$iv = $composer.changed(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = AppearanceScreenKt.getAppearancePrefs(context);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final SharedPreferences prefs = (SharedPreferences) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-2019689889);
        ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SendReturnModeMenuKt.rememberConfirmBeforeStopping$lambda$41$lambda$40((SharedPreferences) obj));
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        final Function1 read = (Function1) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-2019685981);
        ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(prefs);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(read.invoke(prefs), null, 2, null);
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        final MutableState state = (MutableState) it$iv3;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-2019683153);
        ComposerKt.sourceInformation($composer, "CC(remember):SendReturnModeMenu.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(state) | $composer.changedInstance(prefs);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
            Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SendReturnModeMenuKt.rememberConfirmBeforeStopping$lambda$46$lambda$45(prefs, state, read, (DisposableEffectScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        $composer.endReplaceGroup();
        EffectsKt.DisposableEffect(prefs, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv4, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberConfirmBeforeStopping$lambda$41$lambda$40(SharedPreferences p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return p.getBoolean(StopConfirmPolicy.SETTINGS_KEY, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberConfirmBeforeStopping$lambda$46$lambda$45(final SharedPreferences $prefs, final MutableState $state, final Function1 $read, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final SharedPreferences.OnSharedPreferenceChangeListener listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda19
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                SendReturnModeMenuKt.rememberConfirmBeforeStopping$lambda$46$lambda$45$lambda$43($state, $read, sharedPreferences, str);
            }
        };
        $prefs.registerOnSharedPreferenceChangeListener(listener);
        $state.setValue($read.invoke($prefs));
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$rememberConfirmBeforeStopping$lambda$46$lambda$45$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $prefs.unregisterOnSharedPreferenceChangeListener(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void rememberConfirmBeforeStopping$lambda$46$lambda$45$lambda$43(MutableState $state, Function1 $read, SharedPreferences p, String key) {
        if (key != null) {
            switch (key.hashCode()) {
                case 588962269:
                    if (key.equals(StopConfirmPolicy.SETTINGS_KEY)) {
                        Intrinsics.checkNotNull(p);
                        $state.setValue($read.invoke(p));
                    }
                    break;
            }
        }
    }

    public static final void setConfirmBeforeStopping(Context context, boolean confirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppearanceScreenKt.getAppearancePrefs(context).edit().putBoolean(StopConfirmPolicy.SETTINGS_KEY, confirm).apply();
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0416  */
    public static final void ComposerStopButton(final String contentDescription, final Function0<Unit> onStop, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(onStop, "onStop");
        Composer $composer2 = $composer.startRestartGroup(787548738);
        ComposerKt.sourceInformation($composer2, "C(ComposerStopButton)P(!1,2)516@21802L7,517@21848L7,518@21889L38,519@21951L34,520@22011L36,521@22068L131,527@22220L46,538@22784L22,534@22488L264,540@22845L227,528@22271L2292:SendReturnModeMenu.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onStop) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(787548738, $dirty2, -1, "com.openminis.app.ui.chat.ComposerStopButton (SendReturnModeMenu.kt:515)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            HapticFeedback haptics = (HapticFeedback) objConsume2;
            State<Boolean> stateRememberConfirmBeforeStopping = rememberConfirmBeforeStopping(context, $composer2, 0);
            $composer2.startReplaceGroup(501260008);
            ComposerKt.sourceInformation($composer2, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState menuVisible$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(501261930);
            ComposerKt.sourceInformation($composer2, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotLongStateKt.mutableLongStateOf(-1L);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableLongState lastDismissAt$delegate = (MutableLongState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(501263849);
            ComposerKt.sourceInformation($composer2, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SendReturnModeMenuKt.ComposerStopButton$lambda$55$lambda$54(menuVisible$delegate, lastDismissAt$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 closeMenu = (Function0) it$iv3;
            $composer2.endReplaceGroup();
            final String a11yLabel = StringResources_androidKt.stringResource(R.string.stop_mode_a11y_action, $composer2, 0);
            Modifier modifierClip = ClipKt.clip(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(modifier3, Dp.m7946constructorimpl(38)), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(501286652);
            ComposerKt.sourceInformation($composer2, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SendReturnModeMenuKt.ComposerStopButton$lambda$57$lambda$56(menuVisible$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            Function0 function1 = (Function0) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(501277422);
            ComposerKt.sourceInformation($composer2, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SendReturnModeMenuKt.ComposerStopButton$lambda$59$lambda$58(onStop, lastDismissAt$delegate, menuVisible$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            Modifier modifierM310combinedClickablehoGz1lA = ClickableKt.m310combinedClickablehoGz1lA(modifierClip, (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function1, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, (Function0) it$iv5);
            $composer2.startReplaceGroup(501288809);
            ComposerKt.sourceInformation($composer2, "CC(remember):SendReturnModeMenu.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(a11yLabel);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SendReturnModeMenuKt.ComposerStopButton$lambda$62$lambda$61(a11yLabel, menuVisible$delegate, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifierM310combinedClickablehoGz1lA, false, (Function1) it$iv6, 1, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1297144080, "C550@23135L177,558@23398L45,560@23497L1060,556@23321L1236:SendReturnModeMenu.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(StopKt.getStop(Icons.INSTANCE.getDefault()), contentDescription, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, (($dirty2 << 3) & 112) | 3456, 0);
                ComposerChoiceMenu(ComposerStopButton$lambda$49(menuVisible$delegate), StringResources_androidKt.stringResource(R.string.stop_mode_menu_title, $composer2, 0), closeMenu, ComposableLambdaKt.rememberComposableLambda(2029948812, true, new SendReturnModeMenuKt$ComposerStopButton$4$1(haptics, stateRememberConfirmBeforeStopping, context, closeMenu), $composer2, 54), $composer2, 3456);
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
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1297144080, "C550@23135L177,558@23398L45,560@23497L1060,556@23321L1236:SendReturnModeMenu.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(StopKt.getStop(Icons.INSTANCE.getDefault()), contentDescription, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, (($dirty2 << 3) & 112) | 3456, 0);
            ComposerChoiceMenu(ComposerStopButton$lambda$49(menuVisible$delegate), StringResources_androidKt.stringResource(R.string.stop_mode_menu_title, $composer2, 0), closeMenu, ComposableLambdaKt.rememberComposableLambda(2029948812, true, new SendReturnModeMenuKt$ComposerStopButton$4$1(haptics, stateRememberConfirmBeforeStopping, context, closeMenu), $composer2, 54), $composer2, 3456);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SendReturnModeMenuKt.ComposerStopButton$lambda$64(contentDescription, onStop, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComposerStopButton$lambda$47(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final boolean ComposerStopButton$lambda$49(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void ComposerStopButton$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final long ComposerStopButton$lambda$52(MutableLongState $lastDismissAt$delegate) {
        MutableLongState $this$getValue$iv = $lastDismissAt$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerStopButton$lambda$55$lambda$54(MutableState $menuVisible$delegate, MutableLongState $lastDismissAt$delegate) {
        if (ComposerStopButton$lambda$49($menuVisible$delegate)) {
            ComposerStopButton$lambda$50($menuVisible$delegate, false);
            $lastDismissAt$delegate.setLongValue(SystemClock.uptimeMillis());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerStopButton$lambda$59$lambda$58(Function0 $onStop, MutableLongState $lastDismissAt$delegate, MutableState $menuVisible$delegate) {
        long since = ComposerStopButton$lambda$52($lastDismissAt$delegate) < 0 ? -1L : SystemClock.uptimeMillis() - ComposerStopButton$lambda$52($lastDismissAt$delegate);
        if (SendReturnMode.INSTANCE.tapShouldSend(true, ComposerStopButton$lambda$49($menuVisible$delegate), since)) {
            $onStop.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerStopButton$lambda$57$lambda$56(MutableState $menuVisible$delegate) {
        ComposerStopButton$lambda$50($menuVisible$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposerStopButton$lambda$62$lambda$61(String $a11yLabel, final MutableState $menuVisible$delegate, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.listOf(new CustomAccessibilityAction($a11yLabel, new Function0() { // from class: com.openminis.app.ui.chat.SendReturnModeMenuKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SendReturnModeMenuKt.ComposerStopButton$lambda$62$lambda$61$lambda$60($menuVisible$delegate));
            }
        })));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComposerStopButton$lambda$62$lambda$61$lambda$60(MutableState $menuVisible$delegate) {
        ComposerStopButton$lambda$50($menuVisible$delegate, true);
        return true;
    }
}
