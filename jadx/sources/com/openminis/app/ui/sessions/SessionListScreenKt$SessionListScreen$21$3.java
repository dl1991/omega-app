package com.openminis.app.ui.sessions;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$SessionListScreen$21$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<FolderEntity> $folderToRename$delegate;

    SessionListScreenKt$SessionListScreen$21$3(MutableState<FolderEntity> mutableState) {
        this.$folderToRename$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $folderToRename$delegate) {
        $folderToRename$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1749@96661L25,1749@96635L130:SessionListScreen.kt#k9x8lb");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1679744700, $changed, -1, "com.openminis.app.ui.sessions.SessionListScreen.<anonymous>.<anonymous> (SessionListScreen.kt:1749)");
        }
        $composer.startReplaceGroup(1891596490);
        ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
        final MutableState<FolderEntity> mutableState = this.$folderToRename$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$21$3$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return SessionListScreenKt$SessionListScreen$21$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m133getLambda20$app_githubDebug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
