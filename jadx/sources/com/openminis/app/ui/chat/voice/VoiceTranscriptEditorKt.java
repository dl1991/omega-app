package com.openminis.app.ui.chat.voice;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.openminis.app.browser.BrowserTabPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VoiceTranscriptEditor.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"VoiceTranscriptEditor", "", "value", "", "onValueChange", "Lkotlin/Function1;", "maxHeight", "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", "VoiceTranscriptEditor-942rkJo", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class VoiceTranscriptEditorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceTranscriptEditor_942rkJo$lambda$9(String str, Function1 function1, float f, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m107VoiceTranscriptEditor942rkJo(str, function1, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: VoiceTranscriptEditor-942rkJo, reason: not valid java name */
    public static final void m107VoiceTranscriptEditor942rkJo(final String value, final Function1<? super String, Unit> function1, final float maxHeight, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Composer $composer2 = $composer.startRestartGroup(-1613801417);
        ComposerKt.sourceInformation($composer2, "C(VoiceTranscriptEditor)P(3,2,0:c#ui.unit.Dp)46@1905L11,47@1970L11,*48@2058L7,49@2118L35,53@2219L1506,97@4299L177,84@3744L533,51@2159L2324:VoiceTranscriptEditor.kt#ntidds");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(value) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(maxHeight) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1613801417, $dirty2, -1, "com.openminis.app.ui.chat.voice.VoiceTranscriptEditor (VoiceTranscriptEditor.kt:45)");
            }
            final int textColor = ColorKt.toArgb-8_81llA(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU());
            final int highlight = ColorKt.toArgb-8_81llA(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density $this$VoiceTranscriptEditor_942rkJo_u24lambda_u240 = (Density) objConsume;
            final int maxHeightPx = $this$VoiceTranscriptEditor_942rkJo_u24lambda_u240.roundToPx-0680j_4(maxHeight);
            final State latestOnChange = SnapshotStateKt.rememberUpdatedState(function1, $composer2, ($dirty2 >> 3) & 14);
            $composer2.startReplaceGroup(1970374345);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceTranscriptEditor.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer2.changed(latestOnChange);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.VoiceTranscriptEditorKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return VoiceTranscriptEditorKt.VoiceTranscriptEditor_942rkJo$lambda$4$lambda$3(value, latestOnChange, (Context) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function1 function2 = (Function1) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1970439576);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceTranscriptEditor.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.voice.VoiceTranscriptEditorKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return VoiceTranscriptEditorKt.VoiceTranscriptEditor_942rkJo$lambda$6$lambda$5((EditText) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            Function1 function3 = (Function1) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1970422172);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceTranscriptEditor.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(textColor) | $composer2.changed(highlight) | $composer2.changed(maxHeightPx) | (($dirty2 & 14) == 4);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.voice.VoiceTranscriptEditorKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return VoiceTranscriptEditorKt.VoiceTranscriptEditor_942rkJo$lambda$8$lambda$7(textColor, highlight, maxHeightPx, value, (EditText) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function2, modifier4, (Function1) null, function3, (Function1) it$iv3, $composer2, (($dirty2 >> 6) & 112) | 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.VoiceTranscriptEditorKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceTranscriptEditorKt.VoiceTranscriptEditor_942rkJo$lambda$9(value, function1, maxHeight, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EditText VoiceTranscriptEditor_942rkJo$lambda$4$lambda$3(String $value, final State $latestOnChange, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final EditText $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242 = new EditText(context);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setBackground(null);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setPadding(0, 0, 0, 0);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setGravity(49);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setTextSize(2, 16.0f);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setInputType(147457);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setImeOptions(268435456);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setVerticalScrollBarEnabled(true);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setText($value);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setSelection($this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.getText().length());
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.addTextChangedListener(new TextWatcher() { // from class: com.openminis.app.ui.chat.voice.VoiceTranscriptEditorKt$VoiceTranscriptEditor$1$1$1$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String now = s != null ? s.toString() : null;
                if (now == null) {
                    now = "";
                }
                if (!Intrinsics.areEqual($this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.getTag(), now)) {
                    $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setTag(now);
                    ((Function1) $latestOnChange.getValue()).invoke(now);
                }
            }
        });
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.setTag($value);
        $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242.post(new Runnable() { // from class: com.openminis.app.ui.chat.voice.VoiceTranscriptEditorKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VoiceTranscriptEditorKt.VoiceTranscriptEditor_942rkJo$lambda$4$lambda$3$lambda$2$lambda$1($this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242, context);
            }
        });
        return $this$VoiceTranscriptEditor_942rkJo_u24lambda_u244_u24lambda_u243_u24lambda_u242;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceTranscriptEditor_942rkJo$lambda$4$lambda$3$lambda$2$lambda$1(EditText $this_apply, Context $context) {
        $this_apply.requestFocus();
        Object systemService = $context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput($this_apply, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceTranscriptEditor_942rkJo$lambda$8$lambda$7(int $textColor, int $highlight, int $maxHeightPx, String $value, EditText edit) {
        Intrinsics.checkNotNullParameter(edit, "edit");
        edit.setTextColor($textColor);
        edit.setHighlightColor($highlight);
        edit.setMaxHeight($maxHeightPx);
        if (!Intrinsics.areEqual(edit.getTag(), $value)) {
            int caret = RangesKt.coerceIn(edit.getSelectionEnd(), 0, $value.length());
            edit.setTag($value);
            edit.setText($value);
            edit.setSelection(caret);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceTranscriptEditor_942rkJo$lambda$6$lambda$5(EditText edit) {
        Intrinsics.checkNotNullParameter(edit, "edit");
        Object systemService = edit.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(edit.getWindowToken(), 0);
        return Unit.INSTANCE;
    }
}
