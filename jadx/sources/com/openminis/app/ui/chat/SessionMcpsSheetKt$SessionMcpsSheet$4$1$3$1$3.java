package com.openminis.app.ui.chat;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SessionMcpsSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SessionMcpsSheetKt$SessionMcpsSheet$4$1$3$1$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MCPRepository $mcpRepository;
    final /* synthetic */ SnapshotStateMap<String, Boolean> $overrides;
    final /* synthetic */ MCPRepository.MCPServerConfig $server;
    final /* synthetic */ String $sessionId;

    SessionMcpsSheetKt$SessionMcpsSheet$4$1$3$1$3(SnapshotStateMap<String, Boolean> snapshotStateMap, MCPRepository.MCPServerConfig mCPServerConfig, MCPRepository mCPRepository, String str) {
        this.$overrides = snapshotStateMap;
        this.$server = mCPServerConfig;
        this.$mcpRepository = mCPRepository;
        this.$sessionId = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C225@10256L237,223@10092L440:SessionMcpsSheet.kt#6dln9g");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-750608761, $changed, -1, "com.openminis.app.ui.chat.SessionMcpsSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionMcpsSheet.kt:223)");
            }
            Boolean bool = this.$overrides.get(this.$server.getId());
            boolean zBooleanValue = bool != null ? bool.booleanValue() : this.$server.getEnabled();
            $composer.startReplaceGroup(-793020662);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$overrides) | $composer.changedInstance(this.$server) | $composer.changedInstance(this.$mcpRepository) | $composer.changed(this.$sessionId);
            final SnapshotStateMap<String, Boolean> snapshotStateMap = this.$overrides;
            final MCPRepository.MCPServerConfig mCPServerConfig = this.$server;
            final MCPRepository mCPRepository = this.$mcpRepository;
            final String str = this.$sessionId;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpsSheet$4$1$3$1$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SessionMcpsSheetKt$SessionMcpsSheet$4$1$3$1$3.invoke$lambda$1$lambda$0(snapshotStateMap, mCPServerConfig, mCPRepository, str, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsSwitch(zBooleanValue, (Function1) it$iv, null, false, null, $composer, 0, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(SnapshotStateMap $overrides, MCPRepository.MCPServerConfig $server, MCPRepository $mcpRepository, String $sessionId, boolean enabled) {
        $overrides.put($server.getId(), Boolean.valueOf(enabled));
        $mcpRepository.setSessionOverride($sessionId, $server.getId(), enabled);
        return Unit.INSTANCE;
    }
}
