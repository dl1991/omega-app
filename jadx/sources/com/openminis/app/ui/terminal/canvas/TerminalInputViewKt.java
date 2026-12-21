package com.openminis.app.ui.terminal.canvas;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalInputView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a=\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0012"}, d2 = {"TerminalInputView", "", "onInput", "Lkotlin/Function1;", "", "applicationCursorKeys", "", "modifier", "Landroidx/compose/ui/Modifier;", "controller", "Lcom/openminis/app/ui/terminal/canvas/TerminalInputController;", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/Modifier;Lcom/openminis/app/ui/terminal/canvas/TerminalInputController;Landroidx/compose/runtime/Composer;II)V", "rememberTerminalInputController", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/terminal/canvas/TerminalInputController;", "createHiddenEditText", "Lcom/openminis/app/ui/terminal/canvas/TerminalInputEditText;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TerminalInputViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalInputView$lambda$11(Function1 function1, boolean z, Modifier modifier, TerminalInputController terminalInputController, int i, int i2, Composer composer, int i3) {
        TerminalInputView(function1, z, modifier, terminalInputController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void TerminalInputView(final Function1<? super byte[], Unit> onInput, final boolean applicationCursorKeys, Modifier modifier, TerminalInputController controller, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        TerminalInputController terminalInputController;
        int $dirty;
        Modifier modifier3;
        final TerminalInputController controller2;
        Intrinsics.checkNotNullParameter(onInput, "onInput");
        Composer $composer2 = $composer.startRestartGroup(-1983282530);
        ComposerKt.sourceInformation($composer2, "C(TerminalInputView)P(3!1,2)45@1852L7,46@1879L42,48@1954L95,48@1927L122,54@2086L64,55@2169L46,53@2055L196:TerminalInputView.kt#g7ctne");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(onInput) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(applicationCursorKeys) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                terminalInputController = controller;
                int i3 = $composer2.changedInstance(terminalInputController) ? 2048 : 1024;
                $dirty2 |= i3;
            } else {
                terminalInputController = controller;
            }
            $dirty2 |= i3;
        } else {
            terminalInputController = controller;
        }
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            controller2 = terminalInputController;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "43@1782L33");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i & 8) != 0) {
                    $dirty = $dirty2 & (-7169);
                    modifier3 = modifier4;
                    controller2 = rememberTerminalInputController($composer2, 0);
                } else {
                    $dirty = $dirty2;
                    modifier3 = modifier4;
                    controller2 = terminalInputController;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty2 &= -7169;
                }
                $dirty = $dirty2;
                modifier3 = modifier2;
                controller2 = terminalInputController;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1983282530, $dirty, -1, "com.openminis.app.ui.terminal.canvas.TerminalInputView (TerminalInputView.kt:44)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-1457694059);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalInputView.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = createHiddenEditText(context);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final TerminalInputEditText editText = (TerminalInputEditText) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1457691606);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalInputView.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(controller2) | $composer2.changedInstance(editText);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalInputViewKt.TerminalInputView$lambda$3$lambda$2(controller2, editText, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(editText, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer2, 0);
            $composer2.startReplaceGroup(-1457687413);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalInputView.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(editText) | (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalInputViewKt.TerminalInputView$lambda$7$lambda$6(editText, onInput, applicationCursorKeys, (Context) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function1 function1 = (Function1) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1457684775);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalInputView.kt#9igjgp");
            boolean invalid$iv3 = (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalInputViewKt.TerminalInputView$lambda$10$lambda$9(onInput, applicationCursorKeys, (TerminalInputEditText) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function1, modifier3, (Function1) it$iv4, $composer2, ($dirty >> 3) & 112, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final TerminalInputController terminalInputController2 = controller2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalInputViewKt.TerminalInputView$lambda$11(onInput, applicationCursorKeys, modifier5, terminalInputController2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TerminalInputView$lambda$3$lambda$2(final TerminalInputController $controller, TerminalInputEditText $editText, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        $controller.setEditText$app_githubDebug($editText);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputViewKt$TerminalInputView$lambda$3$lambda$2$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $controller.setEditText$app_githubDebug(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TerminalInputEditText TerminalInputView$lambda$7$lambda$6(TerminalInputEditText $editText, Function1 $onInput, final boolean $applicationCursorKeys, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $editText.bind($onInput, new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputViewKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TerminalInputViewKt.TerminalInputView$lambda$7$lambda$6$lambda$5$lambda$4($applicationCursorKeys));
            }
        });
        return $editText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TerminalInputView$lambda$7$lambda$6$lambda$5$lambda$4(boolean $applicationCursorKeys) {
        return $applicationCursorKeys;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalInputView$lambda$10$lambda$9(Function1 $onInput, final boolean $applicationCursorKeys, TerminalInputEditText it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.bind($onInput, new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputViewKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TerminalInputViewKt.TerminalInputView$lambda$10$lambda$9$lambda$8($applicationCursorKeys));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TerminalInputView$lambda$10$lambda$9$lambda$8(boolean $applicationCursorKeys) {
        return $applicationCursorKeys;
    }

    public static final TerminalInputController rememberTerminalInputController(Composer $composer, int $changed) {
        $composer.startReplaceGroup(557750722);
        ComposerKt.sourceInformation($composer, "C(rememberTerminalInputController)85@3181L38:TerminalInputView.kt#g7ctne");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(557750722, $changed, -1, "com.openminis.app.ui.terminal.canvas.rememberTerminalInputController (TerminalInputView.kt:85)");
        }
        $composer.startReplaceGroup(429406747);
        ComposerKt.sourceInformation($composer, "CC(remember):TerminalInputView.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new TerminalInputController();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        TerminalInputController terminalInputController = (TerminalInputController) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return terminalInputController;
    }

    private static final TerminalInputEditText createHiddenEditText(Context context) {
        TerminalInputEditText $this$createHiddenEditText_u24lambda_u2413 = new TerminalInputEditText(context, null, 2, null);
        $this$createHiddenEditText_u24lambda_u2413.setAlpha(0.0f);
        $this$createHiddenEditText_u24lambda_u2413.setCursorVisible(false);
        $this$createHiddenEditText_u24lambda_u2413.setTextIsSelectable(false);
        $this$createHiddenEditText_u24lambda_u2413.setSingleLine();
        $this$createHiddenEditText_u24lambda_u2413.setFocusable(true);
        $this$createHiddenEditText_u24lambda_u2413.setFocusableInTouchMode(true);
        $this$createHiddenEditText_u24lambda_u2413.setInputType(524433);
        $this$createHiddenEditText_u24lambda_u2413.setImeOptions(301989889);
        $this$createHiddenEditText_u24lambda_u2413.setBackgroundColor(0);
        return $this$createHiddenEditText_u24lambda_u2413;
    }
}
