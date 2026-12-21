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

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$SessionListScreen$21$4$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $name$delegate;

    SessionListScreenKt$SessionListScreen$21$4$1$1(MutableState<String> mutableState) {
        this.$name$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1728@95743L13,1729@95800L40,1726@95639L228:SessionListScreen.kt#k9x8lb");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-259683474, $changed, -1, "com.openminis.app.ui.sessions.SessionListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:1726)");
            }
            String strSessionListScreen$lambda$174$lambda$167 = SessionListScreenKt.SessionListScreen$lambda$174$lambda$167(this.$name$delegate);
            $composer.startReplaceGroup(-864116612);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$name$delegate);
            final MutableState<String> mutableState = this.$name$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$21$4$1$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return SessionListScreenKt$SessionListScreen$21$4$1$1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SectionTextFieldKt.SectionTextField-izyzRew(strSessionListScreen$lambda$174$lambda$167, (Function1) it$iv, (Modifier) null, StringResources_androidKt.stringResource(R.string.group_name_hint, $composer, 0), false, false, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, (Modifier) null, (Color) null, 0.0f, $composer, 0, 0, 131060);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $name$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $name$delegate.setValue(it);
        return Unit.INSTANCE;
    }
}
