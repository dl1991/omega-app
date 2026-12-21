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
final class SessionListScreenKt$SessionListScreen$21$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $desc$delegate;
    final /* synthetic */ FolderEntity $folder;
    final /* synthetic */ MutableState<FolderEntity> $folderToRename$delegate;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ SessionListViewModel $viewModel;

    SessionListScreenKt$SessionListScreen$21$2(SessionListViewModel sessionListViewModel, FolderEntity folderEntity, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<FolderEntity> mutableState3) {
        this.$viewModel = sessionListViewModel;
        this.$folder = folderEntity;
        this.$name$delegate = mutableState;
        this.$desc$delegate = mutableState2;
        this.$folderToRename$delegate = mutableState3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1743@96398L127,1743@96372L201:SessionListScreen.kt#k9x8lb");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(215393790, $changed, -1, "com.openminis.app.ui.sessions.SessionListScreen.<anonymous>.<anonymous> (SessionListScreen.kt:1743)");
        }
        $composer.startReplaceGroup(1891588176);
        ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$folder) | $composer.changed(this.$name$delegate) | $composer.changed(this.$desc$delegate);
        final SessionListViewModel sessionListViewModel = this.$viewModel;
        final FolderEntity folderEntity = this.$folder;
        final MutableState<String> mutableState = this.$name$delegate;
        final MutableState<String> mutableState2 = this.$desc$delegate;
        final MutableState<FolderEntity> mutableState3 = this.$folderToRename$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$21$2$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return SessionListScreenKt$SessionListScreen$21$2.invoke$lambda$1$lambda$0(sessionListViewModel, folderEntity, mutableState, mutableState2, mutableState3);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m131getLambda19$app_githubDebug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(SessionListViewModel $viewModel, FolderEntity $folder, MutableState $name$delegate, MutableState $desc$delegate, MutableState $folderToRename$delegate) {
        $viewModel.renameFolder($folder.getId(), SessionListScreenKt.SessionListScreen$lambda$174$lambda$167($name$delegate), SessionListScreenKt.SessionListScreen$lambda$174$lambda$170($desc$delegate));
        $folderToRename$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
