package com.omegabot.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.openminis.app.data.db.ChatSessionEntity;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$3 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ List<ChatSessionEntity> $chats;
    final /* synthetic */ MutableState<Boolean> $chatsOpen$delegate;
    final /* synthetic */ Function0<Unit> $onOpenDrawer;
    final /* synthetic */ State<Set<String>> $unread$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$3(List<ChatSessionEntity> list, MutableState<Boolean> mutableState, Function0<Unit> function0, State<? extends Set<String>> state) {
        this.$chats = list;
        this.$chatsOpen$delegate = mutableState;
        this.$onOpenDrawer = function0;
        this.$unread$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(MutableState $chatsOpen$delegate) {
        OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$47($chatsOpen$delegate, !OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$46($chatsOpen$delegate));
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        int i;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C501@28509L26,501@28445L114:OmegaOpenBot.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-395707034, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:501)");
        }
        Iterable $this$count$iv = this.$chats;
        State<Set<String>> state = this.$unread$delegate;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            i = 0;
        } else {
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                ChatSessionEntity it = (ChatSessionEntity) element$iv;
                if (OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$38(state).contains(it.getId()) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = count$iv;
        }
        boolean zOmegaAgentHome_DzVHIIc$lambda$46 = OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$46(this.$chatsOpen$delegate);
        $composer.startReplaceGroup(-831314313);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$chatsOpen$delegate);
        final MutableState<Boolean> mutableState = this.$chatsOpen$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$3$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$3.invoke$lambda$2$lambda$1(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        OmegaOpenBotKt.SectionHeader("对话", i, zOmegaAgentHome_DzVHIIc$lambda$46, (Function0) it$iv, this.$onOpenDrawer, $composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
