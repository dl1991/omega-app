package com.openminis.app.ui.settings;

import android.content.Context;
import android.text.format.Formatter;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class LogManagementScreenKt$LogsBody$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<AppLogger.LogFileMeta> $dailyLogs;
    final /* synthetic */ Function1<String, Unit> $onLogFileClick;

    /* JADX WARN: Multi-variable type inference failed */
    LogManagementScreenKt$LogsBody$1$4(List<AppLogger.LogFileMeta> list, Context context, Function1<? super String, Unit> function1) {
        this.$dailyLogs = list;
        this.$context = context;
        this.$onLogFileClick = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation($composer, "C:LogManagementScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(261590000, $changed, -1, "com.openminis.app.ui.settings.LogsBody.<anonymous>.<anonymous> (LogManagementScreen.kt:282)");
            }
            if (this.$dailyLogs.isEmpty()) {
                $composer.startReplaceGroup(-209191440);
                ComposerKt.sourceInformation($composer, "284@12435L37,286@12553L11,283@12389L252");
                SettingsComponentsKt.m12363SettingsValueRowbogVsAg(StringResources_androidKt.stringResource(R.string.log_no_files, $composer, 0), "", null, null, 0L, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), null, false, $composer, 12582960, 92);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-208899916);
                ComposerKt.sourceInformation($composer, "*294@12919L29,291@12741L296");
                Iterable $this$forEachIndexed$iv = this.$dailyLogs;
                Context context = this.$context;
                final Function1<String, Unit> function1 = this.$onLogFileClick;
                List<AppLogger.LogFileMeta> list = this.$dailyLogs;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final AppLogger.LogFileMeta meta = (AppLogger.LogFileMeta) item$iv;
                    int index = index$iv;
                    String name = meta.getName();
                    String fileSize = Formatter.formatFileSize(context, meta.getSizeBytes());
                    Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                    $composer.startReplaceGroup(802848978);
                    ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(function1) | $composer.changed(meta);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogsBody$1$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LogManagementScreenKt$LogsBody$1$4.invoke$lambda$2$lambda$1$lambda$0(function1, meta);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function0 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12363SettingsValueRowbogVsAg(name, fileSize, null, null, 0L, 0L, function0, index < list.size() - 1, $composer, 0, 60);
                    list = list;
                    index$iv = index$iv2;
                    context = context;
                    function1 = function1;
                }
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onLogFileClick, AppLogger.LogFileMeta $meta) {
        $onLogFileClick.invoke($meta.getName());
        return Unit.INSTANCE;
    }
}
