package com.openminis.app.ui.sessions;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.share.SessionExporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$SelectionToolbar$1$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<SessionExporter.Format, Unit> $onExport;
    final /* synthetic */ MutableState<Boolean> $showExportMenu$delegate;

    SessionListScreenKt$SelectionToolbar$1$1$3(Function1<? super SessionExporter.Format, Unit> function1, MutableState<Boolean> mutableState) {
        this.$onExport = function1;
        this.$showExportMenu$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C2117@114594L156,2115@114459L310,2124@114922L162,2122@114786L317:SessionListScreen.kt#k9x8lb");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1165643470, $changed, -1, "com.openminis.app.ui.sessions.SelectionToolbar.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:2115)");
            }
            Function2<Composer, Integer, Unit> function2M142getLambda29$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m142getLambda29$app_githubDebug();
            $composer.startReplaceGroup(-310453291);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onExport);
            final Function1<SessionExporter.Format, Unit> function1 = this.$onExport;
            final MutableState<Boolean> mutableState = this.$showExportMenu$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SelectionToolbar$1$1$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SessionListScreenKt$SelectionToolbar$1$1$3.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M142getLambda29$app_githubDebug, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
            Function2<Composer, Integer, Unit> function2M144getLambda30$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m144getLambda30$app_githubDebug();
            $composer.startReplaceGroup(-310442789);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$onExport);
            final Function1<SessionExporter.Format, Unit> function2 = this.$onExport;
            final MutableState<Boolean> mutableState2 = this.$showExportMenu$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SelectionToolbar$1$1$3$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SessionListScreenKt$SelectionToolbar$1$1$3.invoke$lambda$3$lambda$2(function2, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M144getLambda30$app_githubDebug, (Function0) it$iv2, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onExport, MutableState $showExportMenu$delegate) {
        SessionListScreenKt.SelectionToolbar$lambda$225$lambda$219($showExportMenu$delegate, false);
        $onExport.invoke(SessionExporter.Format.JSON);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 $onExport, MutableState $showExportMenu$delegate) {
        SessionListScreenKt.SelectionToolbar$lambda$225$lambda$219($showExportMenu$delegate, false);
        $onExport.invoke(SessionExporter.Format.PLAIN_TEXT);
        return Unit.INSTANCE;
    }
}
