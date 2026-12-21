package com.openminis.app.ui.sandbox;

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
import com.mibot.cap.phone.a11y.WheelDriver;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FileBrowserScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
final class FileBrowserScreenKt$FileBrowserScreen$3$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<FileItem> $deleteTarget$delegate;
    final /* synthetic */ FileItem $item;
    final /* synthetic */ FileBrowserViewModel $viewModel;

    FileBrowserScreenKt$FileBrowserScreen$3$2(FileBrowserViewModel fileBrowserViewModel, FileItem fileItem, MutableState<FileItem> mutableState) {
        this.$viewModel = fileBrowserViewModel;
        this.$item = fileItem;
        this.$deleteTarget$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C224@10428L106,224@10402L252:FileBrowserScreen.kt#ov3rmr");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(129620654, $changed, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous>.<anonymous> (FileBrowserScreen.kt:224)");
        }
        $composer.startReplaceGroup(1835606293);
        ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$item);
        final FileBrowserViewModel fileBrowserViewModel = this.$viewModel;
        final FileItem fileItem = this.$item;
        final MutableState<FileItem> mutableState = this.$deleteTarget$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$3$2$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return FileBrowserScreenKt$FileBrowserScreen$3$2.invoke$lambda$1$lambda$0(fileBrowserViewModel, fileItem, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$FileBrowserScreenKt.INSTANCE.m70getLambda3$app_githubDebug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(FileBrowserViewModel $viewModel, FileItem $item, MutableState $deleteTarget$delegate) {
        $viewModel.deleteItem($item);
        $deleteTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
