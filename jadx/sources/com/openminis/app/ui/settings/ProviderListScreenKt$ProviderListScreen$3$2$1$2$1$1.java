package com.openminis.app.ui.settings;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.SwipeRowAction;
import com.openminis.app.ui.components.SwipeRowActionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProviderListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ MutableState<ProviderInstance> $instanceToDelete$delegate;
    final /* synthetic */ boolean $isConfigured;
    final /* synthetic */ int $modelCount;
    final /* synthetic */ boolean $needsReauth;
    final /* synthetic */ Function1<String, Unit> $onProviderClick;

    /* JADX WARN: Multi-variable type inference failed */
    ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1(Function1<? super String, Unit> function1, ProviderInstance providerInstance, MutableState<ProviderInstance> mutableState, int i, String str, boolean z, boolean z2) {
        this.$onProviderClick = function1;
        this.$instance = providerInstance;
        this.$instanceToDelete$delegate = mutableState;
        this.$modelCount = i;
        this.$apiKey = str;
        this.$isConfigured = z;
        this.$needsReauth = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C267@14995L36,269@15186L11,270@15295L11,271@15387L32,274@15584L38,276@15779L11,277@15884L11,278@15972L31,281@16133L569,264@14804L1898:ProviderListScreen.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1580250037, $changed, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderListScreen.kt:264)");
            }
            SwipeRowAction[] swipeRowActionArr = new SwipeRowAction[2];
            String strStringResource = StringResources_androidKt.stringResource(R.string.common_edit, $composer, 0);
            ImageVector edit = EditKt.getEdit(Icons.Filled.INSTANCE);
            long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSecondaryContainer-0d7_KjU();
            long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSecondaryContainer-0d7_KjU();
            $composer.startReplaceGroup(1280267163);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onProviderClick) | $composer.changedInstance(this.$instance);
            final Function1<String, Unit> function1 = this.$onProviderClick;
            final ProviderInstance providerInstance = this.$instance;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1.invoke$lambda$1$lambda$0(function1, providerInstance);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            swipeRowActionArr[0] = new SwipeRowAction(strStringResource, edit, j, j2, (Function0) it$iv, (DefaultConstructorMarker) null);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.common_delete, $composer, 0);
            ImageVector delete = DeleteKt.getDelete(Icons.Filled.INSTANCE);
            long j3 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getErrorContainer-0d7_KjU();
            long j4 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnErrorContainer-0d7_KjU();
            $composer.startReplaceGroup(1280285882);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$instance);
            final ProviderInstance providerInstance2 = this.$instance;
            final MutableState<ProviderInstance> mutableState = this.$instanceToDelete$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1.invoke$lambda$3$lambda$2(providerInstance2, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            swipeRowActionArr[1] = new SwipeRowAction(strStringResource2, delete, j3, j4, (Function0) it$iv2, (DefaultConstructorMarker) null);
            SwipeRowActionsKt.SwipeRowActions-_UE9MAk(CollectionsKt.listOf(swipeRowActionArr), (Modifier) null, 0.0f, 0L, ComposableLambdaKt.rememberComposableLambda(1557104647, true, new AnonymousClass3(this.$instance, this.$modelCount, this.$apiKey, this.$isConfigured, this.$needsReauth, this.$onProviderClick), $composer, 54), $composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onProviderClick, ProviderInstance $instance) {
        $onProviderClick.invoke($instance.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(ProviderInstance $instance, MutableState $instanceToDelete$delegate) {
        $instanceToDelete$delegate.setValue($instance);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderListScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ boolean $isConfigured;
        final /* synthetic */ int $modelCount;
        final /* synthetic */ boolean $needsReauth;
        final /* synthetic */ Function1<String, Unit> $onProviderClick;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(ProviderInstance providerInstance, int i, String str, boolean z, boolean z2, Function1<? super String, Unit> function1) {
            this.$instance = providerInstance;
            this.$modelCount = i;
            this.$apiKey = str;
            this.$isConfigured = z;
            this.$needsReauth = z2;
            this.$onProviderClick = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C288@16589L32,282@16175L489:ProviderListScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1557104647, $changed, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderListScreen.kt:282)");
                }
                ProviderInstance providerInstance = this.$instance;
                int i = this.$modelCount;
                String str = this.$apiKey;
                boolean z = this.$isConfigured;
                boolean z2 = this.$needsReauth;
                $composer.startReplaceGroup(483580762);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onProviderClick) | $composer.changedInstance(this.$instance);
                final Function1<String, Unit> function1 = this.$onProviderClick;
                final ProviderInstance providerInstance2 = this.$instance;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1.AnonymousClass3.invoke$lambda$1$lambda$0(function1, providerInstance2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                ProviderListScreenKt.ProviderInstanceRow(providerInstance, i, str, z, z2, (Function0) it$iv, $composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 $onProviderClick, ProviderInstance $instance) {
            $onProviderClick.invoke($instance.getId());
            return Unit.INSTANCE;
        }
    }
}
