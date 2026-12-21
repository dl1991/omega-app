package com.openminis.app.ui.sessions;

import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import com.openminis.app.R;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.ui.components.SectionTextFieldKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$SessionListScreen$21$4$1$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $desc$delegate;

    SessionListScreenKt$SessionListScreen$21$4$1$2(MutableState<String> mutableState) {
        this.$desc$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1736@96112L47,1737@96203L40,1734@96008L262:SessionListScreen.kt#k9x8lb");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1954200535, $changed, -1, "com.openminis.app.ui.sessions.SessionListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:1734)");
            }
            String strSessionListScreen$lambda$174$lambda$170 = SessionListScreenKt.SessionListScreen$lambda$174$lambda$170(this.$desc$delegate);
            $composer.startReplaceGroup(-864104770);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$desc$delegate);
            final MutableState<String> mutableState = this.$desc$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$21$4$1$2$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return SessionListScreenKt$SessionListScreen$21$4$1$2.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SectionTextFieldKt.SectionTextField-izyzRew(strSessionListScreen$lambda$174$lambda$170, (Function1) it$iv, (Modifier) null, StringResources_androidKt.stringResource(R.string.group_desc_hint, $composer, 0), false, false, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, (Modifier) null, (Color) null, 0.0f, $composer, 0, 0, 131060);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $desc$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $desc$delegate.setValue(StringsKt.take(it, 100));
        return Unit.INSTANCE;
    }
}
