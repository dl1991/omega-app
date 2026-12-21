package com.openminis.app.ui.sessions;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AddCommentKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material.icons.outlined.FolderOffKt;
import androidx.compose.material.icons.outlined.PushPinKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.R;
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
final class SessionListScreenKt$FolderCard$1$4$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ FolderGroupBlock $block;
    final /* synthetic */ MutableState<Boolean> $menuOpen$delegate;
    final /* synthetic */ Function0<Unit> $onDeleteWithSessions;
    final /* synthetic */ Function0<Unit> $onDissolve;
    final /* synthetic */ Function0<Unit> $onNewChatInGroup;
    final /* synthetic */ Function0<Unit> $onRename;
    final /* synthetic */ Function0<Unit> $onTogglePin;

    SessionListScreenKt$FolderCard$1$4$2(Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, FolderGroupBlock folderGroupBlock, MutableState<Boolean> mutableState) {
        this.$onTogglePin = function0;
        this.$onRename = function1;
        this.$onNewChatInGroup = function2;
        this.$onDissolve = function3;
        this.$onDeleteWithSessions = function4;
        this.$block = folderGroupBlock;
        this.$menuOpen$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C3025@155029L303,3033@155364L35,3034@155435L36,3024@154984L506,3038@155631L32,3039@155699L33,3036@155507L244,3045@156030L40,3046@156106L39,3043@155901L263,3048@156181L18,3055@156609L34,3056@156679L38,3053@156483L253,3058@156753L18,3063@157050L310,3071@157392L44,3062@157005L800:SessionListScreen.kt#k9x8lb");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1919188580, $changed, -1, "com.openminis.app.ui.sessions.FolderCard.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:3016)");
            }
            final Function3<ImageVector, Composer, Integer, Unit> function3M161getLambda46$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m161getLambda46$app_githubDebug();
            final FolderGroupBlock folderGroupBlock = this.$block;
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1941195412, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C3027@155089L194,3026@155055L255:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1941195412, $changed2, -1, "com.openminis.app.ui.sessions.FolderCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:3026)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(folderGroupBlock.getFolder().isPinned() ? R.string.sessionlist_unpin : R.string.sessionlist_pin, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54);
            $composer.startReplaceGroup(1292594795);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onTogglePin);
            final Function0<Unit> function0 = this.$onTogglePin;
            final MutableState<Boolean> mutableState = this.$menuOpen$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SessionListScreenKt$FolderCard$1$4$2.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(417856559, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C3034@155437L32:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(417856559, $changed2, -1, "com.openminis.app.ui.sessions.FolderCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:3034)");
                    }
                    function3M161getLambda46$app_githubDebug.invoke(PushPinKt.getPushPin(Icons.Outlined.INSTANCE), $composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M162getLambda47$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m162getLambda47$app_githubDebug();
            $composer.startReplaceGroup(1292603336);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$onRename);
            final Function0<Unit> function1 = this.$onRename;
            final MutableState<Boolean> mutableState2 = this.$menuOpen$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SessionListScreenKt$FolderCard$1$4$2.invoke$lambda$3$lambda$2(function1, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M162getLambda47$app_githubDebug, (Function0) it$iv2, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1224061414, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2.5
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C3039@155701L29:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1224061414, $changed2, -1, "com.openminis.app.ui.sessions.FolderCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:3039)");
                    }
                    function3M161getLambda46$app_githubDebug.invoke(EditKt.getEdit(Icons.Outlined.INSTANCE), $composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M163getLambda48$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m163getLambda48$app_githubDebug();
            $composer.startReplaceGroup(1292616112);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(this.$onNewChatInGroup);
            final Function0<Unit> function2 = this.$onNewChatInGroup;
            final MutableState<Boolean> mutableState3 = this.$menuOpen$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return SessionListScreenKt$FolderCard$1$4$2.invoke$lambda$5$lambda$4(function2, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M163getLambda48$app_githubDebug, (Function0) it$iv3, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1139251943, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2.7
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C3046@156108L35:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1139251943, $changed2, -1, "com.openminis.app.ui.sessions.FolderCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:3046)");
                    }
                    function3M161getLambda46$app_githubDebug.invoke(AddCommentKt.getAddComment(Icons.Outlined.INSTANCE), $composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M164getLambda49$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m164getLambda49$app_githubDebug();
            $composer.startReplaceGroup(1292634634);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(this.$onDissolve);
            final Function0<Unit> function3 = this.$onDissolve;
            final MutableState<Boolean> mutableState4 = this.$menuOpen$delegate;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return SessionListScreenKt$FolderCard$1$4$2.invoke$lambda$7$lambda$6(function3, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M164getLambda49$app_githubDebug, (Function0) it$iv4, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1054442472, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2.9
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C3056@156681L34:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1054442472, $changed2, -1, "com.openminis.app.ui.sessions.FolderCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:3056)");
                    }
                    function3M161getLambda46$app_githubDebug.invoke(FolderOffKt.getFolderOff(Icons.Outlined.INSTANCE), $composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            final FolderGroupBlock folderGroupBlock2 = this.$block;
            Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1663421158, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2.10
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C3065@157110L132,3068@157294L11,3064@157076L262:SessionListScreen.kt#k9x8lb");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1663421158, $changed2, -1, "com.openminis.app.ui.sessions.FolderCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:3064)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.group_delete_with_sessions, new Object[]{Integer.valueOf(folderGroupBlock2.getTotalCount())}, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54);
            $composer.startReplaceGroup(1292659700);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer.changed(this.$onDeleteWithSessions);
            final Function0<Unit> function4 = this.$onDeleteWithSessions;
            final MutableState<Boolean> mutableState5 = this.$menuOpen$delegate;
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$FolderCard$1$4$2$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return SessionListScreenKt$FolderCard$1$4$2.invoke$lambda$9$lambda$8(function4, mutableState5);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda2, (Function0) it$iv5, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m166getLambda50$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 $onTogglePin, MutableState $menuOpen$delegate) {
        SessionListScreenKt.FolderCard$lambda$271($menuOpen$delegate, false);
        $onTogglePin.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function0 $onRename, MutableState $menuOpen$delegate) {
        SessionListScreenKt.FolderCard$lambda$271($menuOpen$delegate, false);
        $onRename.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Function0 $onNewChatInGroup, MutableState $menuOpen$delegate) {
        SessionListScreenKt.FolderCard$lambda$271($menuOpen$delegate, false);
        $onNewChatInGroup.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(Function0 $onDissolve, MutableState $menuOpen$delegate) {
        SessionListScreenKt.FolderCard$lambda$271($menuOpen$delegate, false);
        $onDissolve.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(Function0 $onDeleteWithSessions, MutableState $menuOpen$delegate) {
        SessionListScreenKt.FolderCard$lambda$271($menuOpen$delegate, false);
        $onDeleteWithSessions.invoke();
        return Unit.INSTANCE;
    }
}
