package com.openminis.app.ui.sandbox;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: FileBrowserScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FileBrowserScreenKt$FileBrowserScreen$6$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ FileBrowserViewModel $viewModel;

    FileBrowserScreenKt$FileBrowserScreen$6$2(FileBrowserViewModel fileBrowserViewModel) {
        this.$viewModel = fileBrowserViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(FileBrowserViewModel $viewModel) {
        $viewModel.dismissError();
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C258@11712L28,258@11686L131:FileBrowserScreen.kt#ov3rmr");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1321587668, $changed, -1, "com.openminis.app.ui.sandbox.FileBrowserScreen.<anonymous>.<anonymous> (FileBrowserScreen.kt:258)");
        }
        $composer.startReplaceGroup(1835647303);
        ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel);
        final FileBrowserViewModel fileBrowserViewModel = this.$viewModel;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$FileBrowserScreen$6$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileBrowserScreenKt$FileBrowserScreen$6$2.invoke$lambda$1$lambda$0(fileBrowserViewModel);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$FileBrowserScreenKt.INSTANCE.m11520getLambda6$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
