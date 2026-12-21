package com.openminis.app.ui.sessions;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.DriveFileMoveKt;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material.icons.filled.PushPinKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.R;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.ui.components.MinisMenuKt;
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
final class SessionListScreenKt$SessionItemContent$4$4$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $isFiled;
    final /* synthetic */ boolean $isPinned;
    final /* synthetic */ Function1<String, Unit> $onDeleteRequest;
    final /* synthetic */ Function1<String, Unit> $onDuplicate;
    final /* synthetic */ Function1<ChatSessionEntity, Unit> $onEditRequest;
    final /* synthetic */ Function1<String, Unit> $onEnterSelect;
    final /* synthetic */ Function2<ChatSessionEntity, String, Unit> $onExportRequest;
    final /* synthetic */ Function1<String, Unit> $onMoveToGroup;
    final /* synthetic */ Function1<String, Unit> $onPinToggle;
    final /* synthetic */ Function1<String, Unit> $onRegenerateTitle;
    final /* synthetic */ ChatSessionEntity $session;
    final /* synthetic */ MutableState<Boolean> $showContextMenu$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    SessionListScreenKt$SessionItemContent$4$4$2(Function1<? super String, Unit> function1, ChatSessionEntity chatSessionEntity, Function2<? super ChatSessionEntity, ? super String, Unit> function2, Function1<? super ChatSessionEntity, Unit> function3, Function1<? super String, Unit> function4, Function1<? super String, Unit> function5, Function1<? super String, Unit> function6, Function1<? super String, Unit> function7, Function1<? super String, Unit> function8, boolean z, MutableState<Boolean> mutableState, boolean z2) {
        this.$onPinToggle = function1;
        this.$session = chatSessionEntity;
        this.$onExportRequest = function2;
        this.$onEditRequest = function3;
        this.$onRegenerateTitle = function4;
        this.$onDuplicate = function5;
        this.$onMoveToGroup = function6;
        this.$onEnterSelect = function7;
        this.$onDeleteRequest = function8;
        this.$isPinned = z;
        this.$showContextMenu$delegate = mutableState;
        this.$isFiled = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C2346@124078L96,2347@124206L119,2351@124361L224,2345@124033L571,2359@124696L34,2367@125243L34,2360@124747L685,2391@126431L118,2389@126288L415,2402@126896L125,2400@126756L422,2413@127357L119,2411@127224L413,2431@128286L282,2439@128600L121,2443@128757L258,2430@128241L793,2458@129502L121,2456@129365L421,2466@129803L18,2470@130023L123,2468@129864L589:SessionListScreen.kt#k9x8lb");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1271141654, $changed, -1, "com.openminis.app.ui.sessions.SessionItemContent.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:2345)");
            }
            final boolean z = this.$isPinned;
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(491259110, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C2346@124085L86,2346@124080L92:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(491259110, $changed2, -1, "com.openminis.app.ui.sessions.SessionItemContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:2346)");
                    }
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(z ? R.string.sessionlist_unpin : R.string.sessionlist_pin, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54);
            $composer.startReplaceGroup(226392657);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onPinToggle) | $composer.changed(this.$session);
            final Function1<String, Unit> function1 = this.$onPinToggle;
            final ChatSessionEntity chatSessionEntity = this.$session;
            final MutableState<Boolean> mutableState = this.$showContextMenu$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$1$lambda$0(function1, chatSessionEntity, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            final boolean z2 = this.$isPinned;
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-492138519, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C2352@124387L176:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-492138519, $changed2, -1, "com.openminis.app.ui.sessions.SessionItemContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:2352)");
                        }
                        IconKt.Icon-ww6aTOc(z2 ? CloseKt.getClose(Icons.INSTANCE.getDefault()) : PushPinKt.getPushPin(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            $composer.startReplaceGroup(226408252);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState showExportSub$delegate = (MutableState) it$iv2;
            $composer.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M146getLambda32$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m146getLambda32$app_githubDebug();
            $composer.startReplaceGroup(226425756);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$6$lambda$5(showExportSub$delegate);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M146getLambda32$app_githubDebug, (Function0) it$iv3, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m147getLambda33$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3126, 500);
            $composer.startReplaceGroup(226433095);
            ComposerKt.sourceInformation($composer, "2375@125677L140,2373@125490L350,2382@126049L140,2380@125861L351");
            if (invoke$lambda$3(showExportSub$delegate)) {
                Function2<Composer, Integer, Unit> function2M148getLambda34$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m148getLambda34$app_githubDebug();
                $composer.startReplaceGroup(226439750);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(this.$onExportRequest) | $composer.changed(this.$session);
                final Function2<ChatSessionEntity, String, Unit> function2 = this.$onExportRequest;
                final ChatSessionEntity chatSessionEntity2 = this.$session;
                final MutableState<Boolean> mutableState2 = this.$showContextMenu$delegate;
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$8$lambda$7(function2, chatSessionEntity2, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M148getLambda34$app_githubDebug, (Function0) it$iv4, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
                Function2<Composer, Integer, Unit> function2M149getLambda35$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m149getLambda35$app_githubDebug();
                $composer.startReplaceGroup(226451654);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
                boolean invalid$iv3 = $composer.changed(this.$onExportRequest) | $composer.changed(this.$session);
                final Function2<ChatSessionEntity, String, Unit> function3 = this.$onExportRequest;
                final ChatSessionEntity chatSessionEntity3 = this.$session;
                final MutableState<Boolean> mutableState3 = this.$showContextMenu$delegate;
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$10$lambda$9(function3, chatSessionEntity3, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M149getLambda35$app_githubDebug, (Function0) it$iv5, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
            }
            $composer.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M150getLambda36$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m150getLambda36$app_githubDebug();
            $composer.startReplaceGroup(226463856);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(this.$onEditRequest) | $composer.changed(this.$session);
            final Function1<ChatSessionEntity, Unit> function4 = this.$onEditRequest;
            final ChatSessionEntity chatSessionEntity4 = this.$session;
            final MutableState<Boolean> mutableState4 = this.$showContextMenu$delegate;
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$12$lambda$11(function4, chatSessionEntity4, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M150getLambda36$app_githubDebug, (Function0) it$iv6, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m151getLambda37$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M152getLambda38$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m152getLambda38$app_githubDebug();
            $composer.startReplaceGroup(226478743);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer.changed(this.$onRegenerateTitle) | $composer.changed(this.$session);
            final Function1<String, Unit> function5 = this.$onRegenerateTitle;
            final ChatSessionEntity chatSessionEntity5 = this.$session;
            final MutableState<Boolean> mutableState5 = this.$showContextMenu$delegate;
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$14$lambda$13(function5, chatSessionEntity5, mutableState5);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M152getLambda38$app_githubDebug, (Function0) it$iv7, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m153getLambda39$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M155getLambda40$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m155getLambda40$app_githubDebug();
            $composer.startReplaceGroup(226493489);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer.changed(this.$onDuplicate) | $composer.changed(this.$session);
            final Function1<String, Unit> function6 = this.$onDuplicate;
            final ChatSessionEntity chatSessionEntity6 = this.$session;
            final MutableState<Boolean> mutableState6 = this.$showContextMenu$delegate;
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$16$lambda$15(function6, chatSessionEntity6, mutableState6);
                    }
                };
                $composer.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M155getLambda40$app_githubDebug, (Function0) it$iv8, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m156getLambda41$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            final boolean z3 = this.$isFiled;
            Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(249782689, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2.10
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C2433@128346L173,2432@128312L234:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(249782689, $changed2, -1, "com.openminis.app.ui.sessions.SessionItemContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:2432)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(z3 ? R.string.group_change : R.string.group_move_to, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54);
            $composer.startReplaceGroup(226533267);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv7 = $composer.changed(this.$onMoveToGroup) | $composer.changed(this.$session);
            final Function1<String, Unit> function7 = this.$onMoveToGroup;
            final ChatSessionEntity chatSessionEntity7 = this.$session;
            final MutableState<Boolean> mutableState7 = this.$showContextMenu$delegate;
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$18$lambda$17(function7, chatSessionEntity7, mutableState7);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            $composer.endReplaceGroup();
            final boolean z4 = this.$isFiled;
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda2, (Function0) it$iv9, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(97466340, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2.12
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C2444@128783L210:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(97466340, $changed2, -1, "com.openminis.app.ui.sessions.SessionItemContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:2444)");
                        }
                        IconKt.Icon-ww6aTOc(z4 ? DriveFileMoveKt.getDriveFileMove(Icons.INSTANCE.getDefault()) : FolderKt.getFolder(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M157getLambda42$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m157getLambda42$app_githubDebug();
            $composer.startReplaceGroup(226562131);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv8 = $composer.changed(this.$onEnterSelect) | $composer.changed(this.$session);
            final Function1<String, Unit> function8 = this.$onEnterSelect;
            final ChatSessionEntity chatSessionEntity8 = this.$session;
            final MutableState<Boolean> mutableState8 = this.$showContextMenu$delegate;
            Object it$iv10 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$20$lambda$19(function8, chatSessionEntity8, mutableState8);
                    }
                };
                $composer.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M157getLambda42$app_githubDebug, (Function0) it$iv10, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m158getLambda43$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M159getLambda44$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m159getLambda44$app_githubDebug();
            $composer.startReplaceGroup(226578805);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv9 = $composer.changed(this.$onDeleteRequest) | $composer.changed(this.$session);
            final Function1<String, Unit> function9 = this.$onDeleteRequest;
            final ChatSessionEntity chatSessionEntity9 = this.$session;
            final MutableState<Boolean> mutableState9 = this.$showContextMenu$delegate;
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionItemContent$4$4$2$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return SessionListScreenKt$SessionItemContent$4$4$2.invoke$lambda$22$lambda$21(function9, chatSessionEntity9, mutableState9);
                    }
                };
                $composer.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M159getLambda44$app_githubDebug, (Function0) it$iv11, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m160getLambda45$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onPinToggle, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onPinToggle.invoke($session.getId());
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$3(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void invoke$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(MutableState $showExportSub$delegate) {
        invoke$lambda$4($showExportSub$delegate, !invoke$lambda$3($showExportSub$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(Function2 $onExportRequest, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onExportRequest.invoke($session, "json");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(Function2 $onExportRequest, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onExportRequest.invoke($session, "text");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11(Function1 $onEditRequest, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onEditRequest.invoke($session);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$14$lambda$13(Function1 $onRegenerateTitle, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onRegenerateTitle.invoke($session.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$16$lambda$15(Function1 $onDuplicate, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onDuplicate.invoke($session.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$18$lambda$17(Function1 $onMoveToGroup, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onMoveToGroup.invoke($session.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19(Function1 $onEnterSelect, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onEnterSelect.invoke($session.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$22$lambda$21(Function1 $onDeleteRequest, ChatSessionEntity $session, MutableState $showContextMenu$delegate) {
        SessionListScreenKt.SessionItemContent_FnBFVh8$lambda$233($showContextMenu$delegate, false);
        $onDeleteRequest.invoke($session.getId());
        return Unit.INSTANCE;
    }
}
