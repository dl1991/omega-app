package com.openminis.app.ui.chat;

import android.content.Context;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ComposerPlaceholderUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"rememberScreenReaderEnabled", "", "(Landroidx/compose/runtime/Composer;I)Z", "animationsDisabled", "context", "Landroid/content/Context;", "composerPlaceholderText", "", "index", "", "soulName", "(ILjava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_githubDebug", "enabled"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ComposerPlaceholderUiKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    public static final boolean rememberScreenReaderEnabled(Composer $composer, int $changed) {
        boolean z;
        $composer.startReplaceGroup(-1334940818);
        ComposerKt.sourceInformation($composer, "C(rememberScreenReaderEnabled)24@936L7,25@957L114,28@1091L66,29@1183L459,29@1162L480:ComposerPlaceholderUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1334940818, $changed, -1, "com.openminis.app.ui.chat.rememberScreenReaderEnabled (ComposerPlaceholderUi.kt:23)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(852260485);
        ComposerKt.sourceInformation($composer, "CC(remember):ComposerPlaceholderUi.kt#9igjgp");
        boolean invalid$iv = $composer.changed(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object systemService = context.getSystemService("accessibility");
            Object value$iv = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final AccessibilityManager am = (AccessibilityManager) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(852264725);
        ComposerKt.sourceInformation($composer, "CC(remember):ComposerPlaceholderUi.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            if (am != null) {
                z = am.isTouchExplorationEnabled();
            }
            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        final MutableState enabled$delegate = (MutableState) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(852268062);
        ComposerKt.sourceInformation($composer, "CC(remember):ComposerPlaceholderUi.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(am);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.ComposerPlaceholderUiKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComposerPlaceholderUiKt.rememberScreenReaderEnabled$lambda$8$lambda$7(am, enabled$delegate, (DisposableEffectScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        EffectsKt.DisposableEffect(am, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv3, $composer, 0);
        boolean zRememberScreenReaderEnabled$lambda$2 = rememberScreenReaderEnabled$lambda$2(enabled$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return zRememberScreenReaderEnabled$lambda$2;
    }

    private static final boolean rememberScreenReaderEnabled$lambda$2(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberScreenReaderEnabled$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberScreenReaderEnabled$lambda$8$lambda$7(final AccessibilityManager $am, final MutableState $enabled$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        if ($am != null) {
            final AccessibilityManager.TouchExplorationStateChangeListener listener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.openminis.app.ui.chat.ComposerPlaceholderUiKt$$ExternalSyntheticLambda1
                @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                public final void onTouchExplorationStateChanged(boolean z) {
                    ComposerPlaceholderUiKt.rememberScreenReaderEnabled$lambda$3($enabled$delegate, z);
                }
            };
            $am.addTouchExplorationStateChangeListener(listener);
            rememberScreenReaderEnabled$lambda$3($enabled$delegate, $am.isTouchExplorationEnabled());
            return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ComposerPlaceholderUiKt$rememberScreenReaderEnabled$lambda$8$lambda$7$$inlined$onDispose$2
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    $am.removeTouchExplorationStateChangeListener(listener);
                }
            };
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ComposerPlaceholderUiKt$rememberScreenReaderEnabled$lambda$8$lambda$7$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    public static final boolean animationsDisabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
    }

    public static final String composerPlaceholderText(int index, String soulName, Composer $composer, int $changed) {
        String strStringResource;
        Intrinsics.checkNotNullParameter(soulName, "soulName");
        $composer.startReplaceGroup(624029876);
        ComposerKt.sourceInformation($composer, "C(composerPlaceholderText):ComposerPlaceholderUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(624029876, $changed, -1, "com.openminis.app.ui.chat.composerPlaceholderText (ComposerPlaceholderUi.kt:74)");
        }
        List hints = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.chat_input_placeholder_hint_1), Integer.valueOf(R.string.chat_input_placeholder_hint_2), Integer.valueOf(R.string.chat_input_placeholder_hint_3), Integer.valueOf(R.string.chat_input_placeholder_hint_4), Integer.valueOf(R.string.chat_input_placeholder_hint_5)});
        int safe = RangesKt.coerceIn(index, 0, hints.size());
        if (safe == 0) {
            $composer.startReplaceGroup(518273323);
            ComposerKt.sourceInformation($composer, "88@3841L57");
            strStringResource = StringResources_androidKt.stringResource(R.string.chat_input_placeholder, new Object[]{soulName}, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(518351195);
            ComposerKt.sourceInformation($composer, "90@3920L41");
            strStringResource = StringResources_androidKt.stringResource(((Number) hints.get(safe - 1)).intValue(), new Object[]{soulName}, $composer, 0);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }
}
