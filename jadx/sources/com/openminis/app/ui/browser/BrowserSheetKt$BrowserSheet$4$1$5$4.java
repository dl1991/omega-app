package com.openminis.app.ui.browser;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserSheet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
final class BrowserSheetKt$BrowserSheet$4$1$5$4 implements Function3<BoxScope, Composer, Integer, Unit> {
    final /* synthetic */ long $accent;
    final /* synthetic */ MutableState<Boolean> $showDownloads$delegate;

    BrowserSheetKt$BrowserSheet$4$1$5$4(long j, MutableState<Boolean> mutableState) {
        this.$accent = j;
        this.$showDownloads$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((BoxScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BoxScope $this$BadgedBox, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$BadgedBox, "$this$BadgedBox");
        ComposerKt.sourceInformation($composer, "C426@20655L48,429@20830L24,424@20541L340:BrowserSheet.kt#3hn1to");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2069068552, $changed, -1, "com.openminis.app.ui.browser.BrowserSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserSheet.kt:424)");
            }
            ImageVector download = DownloadKt.getDownload(Icons.INSTANCE.getDefault());
            String strStringResource = StringResources_androidKt.stringResource(R.string.browser_downloads_title, $composer, 0);
            $composer.startReplaceGroup(-1903060619);
            ComposerKt.sourceInformation($composer, "CC(remember):BrowserSheet.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDownloads$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$4$1$5$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BrowserSheetKt$BrowserSheet$4$1$5$4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            BrowserSheetKt.m58ToolbarIconM8YrEPQ(download, strStringResource, true, (Function0) it$iv, Color.box-impl(this.$accent), $composer, 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $showDownloads$delegate) {
        BrowserSheetKt.BrowserSheet$lambda$14($showDownloads$delegate, true);
        return Unit.INSTANCE;
    }
}
