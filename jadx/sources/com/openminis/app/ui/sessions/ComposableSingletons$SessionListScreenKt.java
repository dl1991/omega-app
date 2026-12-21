package com.openminis.app.ui.sessions;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.ContentCopyKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material.icons.outlined.ChecklistRtlKt;
import androidx.compose.material.icons.outlined.ForumKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.ScheduleKt;
import androidx.compose.material.icons.outlined.SearchKt;
import androidx.compose.material.icons.outlined.SettingsKt;
import androidx.compose.material.icons.outlined.TerminalKt;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SessionListScreenKt {
    public static final ComposableSingletons$SessionListScreenKt INSTANCE = new ComposableSingletons$SessionListScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f543lambda1 = ComposableLambdaKt.composableLambdaInstance(1120766961, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1015@53751L31,1015@53746L37:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1120766961, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-1.<anonymous> (SessionListScreen.kt:1015)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f554lambda2 = ComposableLambdaKt.composableLambdaInstance(968091088, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1026@54594L7:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(968091088, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-2.<anonymous> (SessionListScreen.kt:1026)");
            }
            BadgeKt.m2321BadgeeopBjH0(null, 0L, 0L, null, $composer, 0, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f565lambda3 = ComposableLambdaKt.composableLambdaInstance(725889663, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1069@57091L52,1067@56975L199:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(725889663, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-3.<anonymous> (SessionListScreen.kt:1067)");
                }
                IconKt.m2682Iconww6aTOc(ScheduleKt.getSchedule(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.sessionlist_scheduled_tasks, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f576lambda4 = ComposableLambdaKt.composableLambdaInstance(1979567225, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1075@57496L42,1075@57445L94:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1979567225, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-4.<anonymous> (SessionListScreen.kt:1075)");
            }
            IconKt.m2682Iconww6aTOc(TerminalKt.getTerminal(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.sessionlist_shell, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f587lambda5 = ComposableLambdaKt.composableLambdaInstance(6660069, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1084@58015L50,1084@58010L56:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(6660069, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-5.<anonymous> (SessionListScreen.kt:1084)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_select_action, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f595lambda6 = ComposableLambdaKt.composableLambdaInstance(398422274, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1090@58413L60:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(398422274, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-6.<anonymous> (SessionListScreen.kt:1090)");
            }
            IconKt.m2682Iconww6aTOc(ChecklistRtlKt.getChecklistRtl(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f596lambda7 = ComposableLambdaKt.composableLambdaInstance(538171488, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1096@58744L51,1096@58739L57:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538171488, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-7.<anonymous> (SessionListScreen.kt:1096)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_shell_terminal, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f597lambda8 = ComposableLambdaKt.composableLambdaInstance(97384893, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1102@59102L56:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(97384893, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-8.<anonymous> (SessionListScreen.kt:1102)");
            }
            IconKt.m2682Iconww6aTOc(TerminalKt.getTerminal(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f598lambda9 = ComposableLambdaKt.composableLambdaInstance(-678720119, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1106@59332L54,1106@59327L60:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-678720119, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-9.<anonymous> (SessionListScreen.kt:1106)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_rootfs_management, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f544lambda10 = ComposableLambdaKt.composableLambdaInstance(927124390, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1112@59691L56:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(927124390, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-10.<anonymous> (SessionListScreen.kt:1112)");
            }
            IconKt.m2682Iconww6aTOc(SettingsKt.getSettings(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f545lambda11 = ComposableLambdaKt.composableLambdaInstance(692763112, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1117@59972L49,1117@59967L55:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(692763112, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-11.<anonymous> (SessionListScreen.kt:1117)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_open_browser, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f546lambda12 = ComposableLambdaKt.composableLambdaInstance(-1996359675, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1124@60406L56:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1996359675, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-12.<anonymous> (SessionListScreen.kt:1124)");
            }
            IconKt.m2682Iconww6aTOc(LanguageKt.getLanguage(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f547lambda13 = ComposableLambdaKt.composableLambdaInstance(2064246343, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1128@60636L53,1128@60631L59:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2064246343, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-13.<anonymous> (SessionListScreen.kt:1128)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_browser_settings, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f548lambda14 = ComposableLambdaKt.composableLambdaInstance(-624876444, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1134@61005L56:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-624876444, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-14.<anonymous> (SessionListScreen.kt:1134)");
            }
            IconKt.m2682Iconww6aTOc(SettingsKt.getSettings(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-15, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f549lambda15 = ComposableLambdaKt.composableLambdaInstance(-1132370791, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C1336@73722L51,1336@73700L74:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1132370791, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-15.<anonymous> (SessionListScreen.kt:1336)");
                }
                SessionListScreenKt.SectionHeader(StringResources_androidKt.stringResource(R.string.sessionlist_section_pinned, $composer, 0), $composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-16, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f550lambda16 = ComposableLambdaKt.composableLambdaInstance(-15629891, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C1343@74063L45,1343@74041L68:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-15629891, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-16.<anonymous> (SessionListScreen.kt:1343)");
                }
                SessionListScreenKt.SectionHeader(StringResources_androidKt.stringResource(R.string.group_section_header, $composer, 0), $composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-17, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f551lambda17 = ComposableLambdaKt.composableLambdaInstance(84040398, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(84040398, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-17.<anonymous> (SessionListScreen.kt:1647)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-18, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f552lambda18 = ComposableLambdaKt.composableLambdaInstance(-1842399414, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1633@91131L43,1633@91126L49:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1842399414, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-18.<anonymous> (SessionListScreen.kt:1633)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_export, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-19, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f553lambda19 = ComposableLambdaKt.composableLambdaInstance(87230847, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1746@96534L36,1746@96529L42:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(87230847, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-19.<anonymous> (SessionListScreen.kt:1746)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-20, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f555lambda20 = ComposableLambdaKt.composableLambdaInstance(1551581757, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1750@96715L31,1750@96710L37:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1551581757, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-20.<anonymous> (SessionListScreen.kt:1750)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-21, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f556lambda21 = ComposableLambdaKt.composableLambdaInstance(-1150871686, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-21$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1714@94845L37,1714@94840L43:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1150871686, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-21.<anonymous> (SessionListScreen.kt:1714)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.group_rename, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-22, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f557lambda22 = ComposableLambdaKt.composableLambdaInstance(1648671471, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-22$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1927@104600L112:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1648671471, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-22.<anonymous> (SessionListScreen.kt:1927)");
                }
                IconKt.m2682Iconww6aTOc(ForumKt.getForum(Icons.Outlined.INSTANCE), "New Chat", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer, 3504, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-23, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f558lambda23 = ComposableLambdaKt.composableLambdaInstance(1355917006, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-23$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1936@105049L53:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1355917006, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-23.<anonymous> (SessionListScreen.kt:1936)");
            }
            IconKt.m2682Iconww6aTOc(ForumKt.getForum(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-24, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f559lambda24 = ComposableLambdaKt.composableLambdaInstance(-1556786190, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-24$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1983@107686L50,1983@107745L10,1983@107637L164:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1556786190, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-24.<anonymous> (SessionListScreen.kt:1983)");
                }
                IconKt.m2682Iconww6aTOc(SearchKt.getSearch(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.sessionlist_search_action, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU(), $composer, 384, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-25, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f560lambda25 = ComposableLambdaKt.composableLambdaInstance(-2121881447, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-25$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2013@108929L49,2013@108924L55:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2121881447, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-25.<anonymous> (SessionListScreen.kt:2013)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.search_chats_placeholder, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-26, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f561lambda26 = ComposableLambdaKt.composableLambdaInstance(1714450330, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-26$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2015@109035L87:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1714450330, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-26.<anonymous> (SessionListScreen.kt:2015)");
                }
                IconKt.m2682Iconww6aTOc(SearchKt.getSearch(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, $composer, 432, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-27, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f562lambda27 = ComposableLambdaKt.composableLambdaInstance(1936439388, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-27$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2032@110045L44,2032@109998L125:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1936439388, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-27.<anonymous> (SessionListScreen.kt:2032)");
                }
                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.sessionlist_dismiss, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, $composer, 384, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-28, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f563lambda28 = ComposableLambdaKt.composableLambdaInstance(-1572291628, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-28$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C2104@113871L456:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1572291628, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-28.<anonymous> (SessionListScreen.kt:2104)");
                }
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1883544699, "C2107@114048L43,2105@113952L219,2110@114192L29,2111@114247L43,2111@114242L67:SessionListScreen.kt#k9x8lb");
                IconKt.m2682Iconww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.sessionlist_export, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, $composer, 384, 8);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_export, $composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131062);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-29, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f564lambda29 = ComposableLambdaKt.composableLambdaInstance(-1485978978, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-29$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2116@114511L48,2116@114506L54:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1485978978, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-29.<anonymous> (SessionListScreen.kt:2116)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_export_json, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-30, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f566lambda30 = ComposableLambdaKt.composableLambdaInstance(-880690923, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-30$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2123@114838L49,2123@114833L55:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-880690923, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-30.<anonymous> (SessionListScreen.kt:2123)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_export_plain, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-31, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f567lambda31 = ComposableLambdaKt.composableLambdaInstance(-1935801638, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-31$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C2137@115281L423:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1935801638, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-31.<anonymous> (SessionListScreen.kt:2137)");
                }
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 66228892, "C2140@115447L42,2138@115358L203,2143@115578L29,2144@115629L42,2144@115624L66:SessionListScreen.kt#k9x8lb");
                IconKt.m2682Iconww6aTOc(FolderKt.getFolder(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.group_move_action, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, $composer, 384, 8);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.group_move_action, $composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131062);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-32, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f568lambda32 = ComposableLambdaKt.composableLambdaInstance(123544221, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-32$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2362@124818L371:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(123544221, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-32.<anonymous> (SessionListScreen.kt:2362)");
                }
                Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -178972053, "C2363@124980L43,2363@124975L49,2364@125053L110:SessionListScreen.kt#k9x8lb");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_export, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
                IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0L, $composer, 432, 8);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-33, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f569lambda33 = ComposableLambdaKt.composableLambdaInstance(-28772128, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-33$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2369@125339L52:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-28772128, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-33.<anonymous> (SessionListScreen.kt:2369)");
            }
            IconKt.m2682Iconww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-34, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f570lambda34 = ComposableLambdaKt.composableLambdaInstance(-113580863, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-34$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2374@125546L48,2374@125541L98:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-113580863, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-34.<anonymous> (SessionListScreen.kt:2374)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_export_json, $composer, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(24), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-35, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f571lambda35 = ComposableLambdaKt.composableLambdaInstance(1691060664, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-35$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2381@125917L49,2381@125912L99:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1691060664, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-35.<anonymous> (SessionListScreen.kt:2381)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_export_plain, $composer, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(24), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-36, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f572lambda36 = ComposableLambdaKt.composableLambdaInstance(155103838, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-36$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2390@126340L56,2390@126335L62:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(155103838, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-36.<anonymous> (SessionListScreen.kt:2390)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_edit_title_category, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-37, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f573lambda37 = ComposableLambdaKt.composableLambdaInstance(2787489, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-37$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2396@126611L51:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2787489, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-37.<anonymous> (SessionListScreen.kt:2396)");
            }
            IconKt.m2682Iconww6aTOc(EditKt.getEdit(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-38, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f574lambda38 = ComposableLambdaKt.composableLambdaInstance(186663455, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-38$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2401@126808L53,2401@126803L59:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(186663455, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-38.<anonymous> (SessionListScreen.kt:2401)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_regenerate_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-39, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f575lambda39 = ComposableLambdaKt.composableLambdaInstance(34347106, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-39$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2407@127083L54:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(34347106, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-39.<anonymous> (SessionListScreen.kt:2407)");
            }
            IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-40, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f577lambda40 = ComposableLambdaKt.composableLambdaInstance(218223072, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-40$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2412@127276L46,2412@127271L52:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(218223072, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-40.<anonymous> (SessionListScreen.kt:2412)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_duplicate, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-41, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f578lambda41 = ComposableLambdaKt.composableLambdaInstance(65906723, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-41$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2418@127538L58:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(65906723, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-41.<anonymous> (SessionListScreen.kt:2418)");
            }
            IconKt.m2682Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-42, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f579lambda42 = ComposableLambdaKt.composableLambdaInstance(281342306, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-42$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2457@129417L50,2457@129412L56:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(281342306, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-42.<anonymous> (SessionListScreen.kt:2457)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.sessionlist_select_action, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-43, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f580lambda43 = ComposableLambdaKt.composableLambdaInstance(129025957, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-43$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2463@129685L60:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(129025957, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-43.<anonymous> (SessionListScreen.kt:2463)");
            }
            IconKt.m2682Iconww6aTOc(ChecklistRtlKt.getChecklistRtl(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-44, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f581lambda44 = ComposableLambdaKt.composableLambdaInstance(312901923, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-44$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2469@129916L31,2469@129971L11,2469@129911L78:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(312901923, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-44.<anonymous> (SessionListScreen.kt:2469)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.delete, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-45, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f582lambda45 = ComposableLambdaKt.composableLambdaInstance(160585574, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-45$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2478@130368L11,2475@130208L204:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(160585574, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-45.<anonymous> (SessionListScreen.kt:2475)");
                }
                IconKt.m2682Iconww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), $composer, 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-46, reason: not valid java name */
    private static Function3<ImageVector, Composer, Integer, Unit> f583lambda46 = ComposableLambdaKt.composableLambdaInstance(-1085257002, false, new Function3<ImageVector, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-46$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ImageVector imageVector, Composer composer, Integer num) {
            invoke(imageVector, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ImageVector image, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(image, "image");
            ComposerKt.sourceInformation($composer, "C3018@154763L182:SessionListScreen.kt#k9x8lb");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(image) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1085257002, $dirty, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-46.<anonymous> (SessionListScreen.kt:3018)");
                }
                IconKt.m2682Iconww6aTOc(image, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, $composer, ($dirty & 14) | 432, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-47, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f584lambda47 = ComposableLambdaKt.composableLambdaInstance(1917849571, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-47$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3037@155559L37,3037@155554L43:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1917849571, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-47.<anonymous> (SessionListScreen.kt:3037)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.group_rename, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-48, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f585lambda48 = ComposableLambdaKt.composableLambdaInstance(1833040100, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-48$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3044@155953L42,3044@155948L48:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1833040100, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-48.<anonymous> (SessionListScreen.kt:3044)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.group_new_chat_in, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-49, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f586lambda49 = ComposableLambdaKt.composableLambdaInstance(1748230629, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-49$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3054@156535L39,3054@156530L45:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1748230629, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-49.<anonymous> (SessionListScreen.kt:3054)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.group_dissolve, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-50, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f588lambda50 = ComposableLambdaKt.composableLambdaInstance(969633001, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-50$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3076@157659L11,3073@157498L266:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(969633001, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-50.<anonymous> (SessionListScreen.kt:3073)");
                }
                IconKt.m2682Iconww6aTOc(androidx.compose.material.icons.outlined.DeleteKt.getDelete(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), $composer, 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-51, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f589lambda51 = ComposableLambdaKt.composableLambdaInstance(-1974896130, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-51$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C3763@187938L14:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1974896130, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-51.<anonymous> (SessionListScreen.kt:3763)");
            }
            TextKt.m3225Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-52, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f590lambda52 = ComposableLambdaKt.composableLambdaInstance(857011495, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-52$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C3773@188382L12:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(857011495, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-52.<anonymous> (SessionListScreen.kt:3773)");
            }
            TextKt.m3225Text4IGK_g("Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-53, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f591lambda53 = ComposableLambdaKt.composableLambdaInstance(-2115932729, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-53$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3782@188619L13:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2115932729, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-53.<anonymous> (SessionListScreen.kt:3782)");
            }
            TextKt.m3225Text4IGK_g("Title", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-54, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f592lambda54 = ComposableLambdaKt.composableLambdaInstance(-1464681263, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-54$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3947@196095L37,3947@196090L43:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1464681263, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-54.<anonymous> (SessionListScreen.kt:3947)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_share, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-55, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f593lambda55 = ComposableLambdaKt.composableLambdaInstance(-1620661805, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-55$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3948@196204L38,3948@196199L44:SessionListScreen.kt#k9x8lb");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1620661805, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-55.<anonymous> (SessionListScreen.kt:3948)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-56, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f594lambda56 = ComposableLambdaKt.composableLambdaInstance(469313240, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt$lambda-56$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3935@195467L45,3935@195462L51:SessionListScreen.kt#k9x8lb");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(469313240, $changed, -1, "com.openminis.app.ui.sessions.ComposableSingletons$SessionListScreenKt.lambda-56.<anonymous> (SessionListScreen.kt:3935)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_progress_done, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11677getLambda1$app_githubDebug() {
        return f543lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11678getLambda10$app_githubDebug() {
        return f544lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11679getLambda11$app_githubDebug() {
        return f545lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11680getLambda12$app_githubDebug() {
        return f546lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11681getLambda13$app_githubDebug() {
        return f547lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11682getLambda14$app_githubDebug() {
        return f548lambda14;
    }

    /* JADX INFO: renamed from: getLambda-15$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m11683getLambda15$app_githubDebug() {
        return f549lambda15;
    }

    /* JADX INFO: renamed from: getLambda-16$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m11684getLambda16$app_githubDebug() {
        return f550lambda16;
    }

    /* JADX INFO: renamed from: getLambda-17$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11685getLambda17$app_githubDebug() {
        return f551lambda17;
    }

    /* JADX INFO: renamed from: getLambda-18$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11686getLambda18$app_githubDebug() {
        return f552lambda18;
    }

    /* JADX INFO: renamed from: getLambda-19$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11687getLambda19$app_githubDebug() {
        return f553lambda19;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11688getLambda2$app_githubDebug() {
        return f554lambda2;
    }

    /* JADX INFO: renamed from: getLambda-20$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11689getLambda20$app_githubDebug() {
        return f555lambda20;
    }

    /* JADX INFO: renamed from: getLambda-21$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11690getLambda21$app_githubDebug() {
        return f556lambda21;
    }

    /* JADX INFO: renamed from: getLambda-22$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11691getLambda22$app_githubDebug() {
        return f557lambda22;
    }

    /* JADX INFO: renamed from: getLambda-23$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11692getLambda23$app_githubDebug() {
        return f558lambda23;
    }

    /* JADX INFO: renamed from: getLambda-24$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11693getLambda24$app_githubDebug() {
        return f559lambda24;
    }

    /* JADX INFO: renamed from: getLambda-25$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11694getLambda25$app_githubDebug() {
        return f560lambda25;
    }

    /* JADX INFO: renamed from: getLambda-26$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11695getLambda26$app_githubDebug() {
        return f561lambda26;
    }

    /* JADX INFO: renamed from: getLambda-27$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11696getLambda27$app_githubDebug() {
        return f562lambda27;
    }

    /* JADX INFO: renamed from: getLambda-28$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11697getLambda28$app_githubDebug() {
        return f563lambda28;
    }

    /* JADX INFO: renamed from: getLambda-29$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11698getLambda29$app_githubDebug() {
        return f564lambda29;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11699getLambda3$app_githubDebug() {
        return f565lambda3;
    }

    /* JADX INFO: renamed from: getLambda-30$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11700getLambda30$app_githubDebug() {
        return f566lambda30;
    }

    /* JADX INFO: renamed from: getLambda-31$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11701getLambda31$app_githubDebug() {
        return f567lambda31;
    }

    /* JADX INFO: renamed from: getLambda-32$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11702getLambda32$app_githubDebug() {
        return f568lambda32;
    }

    /* JADX INFO: renamed from: getLambda-33$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11703getLambda33$app_githubDebug() {
        return f569lambda33;
    }

    /* JADX INFO: renamed from: getLambda-34$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11704getLambda34$app_githubDebug() {
        return f570lambda34;
    }

    /* JADX INFO: renamed from: getLambda-35$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11705getLambda35$app_githubDebug() {
        return f571lambda35;
    }

    /* JADX INFO: renamed from: getLambda-36$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11706getLambda36$app_githubDebug() {
        return f572lambda36;
    }

    /* JADX INFO: renamed from: getLambda-37$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11707getLambda37$app_githubDebug() {
        return f573lambda37;
    }

    /* JADX INFO: renamed from: getLambda-38$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11708getLambda38$app_githubDebug() {
        return f574lambda38;
    }

    /* JADX INFO: renamed from: getLambda-39$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11709getLambda39$app_githubDebug() {
        return f575lambda39;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11710getLambda4$app_githubDebug() {
        return f576lambda4;
    }

    /* JADX INFO: renamed from: getLambda-40$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11711getLambda40$app_githubDebug() {
        return f577lambda40;
    }

    /* JADX INFO: renamed from: getLambda-41$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11712getLambda41$app_githubDebug() {
        return f578lambda41;
    }

    /* JADX INFO: renamed from: getLambda-42$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11713getLambda42$app_githubDebug() {
        return f579lambda42;
    }

    /* JADX INFO: renamed from: getLambda-43$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11714getLambda43$app_githubDebug() {
        return f580lambda43;
    }

    /* JADX INFO: renamed from: getLambda-44$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11715getLambda44$app_githubDebug() {
        return f581lambda44;
    }

    /* JADX INFO: renamed from: getLambda-45$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11716getLambda45$app_githubDebug() {
        return f582lambda45;
    }

    /* JADX INFO: renamed from: getLambda-46$app_githubDebug, reason: not valid java name */
    public final Function3<ImageVector, Composer, Integer, Unit> m11717getLambda46$app_githubDebug() {
        return f583lambda46;
    }

    /* JADX INFO: renamed from: getLambda-47$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11718getLambda47$app_githubDebug() {
        return f584lambda47;
    }

    /* JADX INFO: renamed from: getLambda-48$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11719getLambda48$app_githubDebug() {
        return f585lambda48;
    }

    /* JADX INFO: renamed from: getLambda-49$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11720getLambda49$app_githubDebug() {
        return f586lambda49;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11721getLambda5$app_githubDebug() {
        return f587lambda5;
    }

    /* JADX INFO: renamed from: getLambda-50$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11722getLambda50$app_githubDebug() {
        return f588lambda50;
    }

    /* JADX INFO: renamed from: getLambda-51$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11723getLambda51$app_githubDebug() {
        return f589lambda51;
    }

    /* JADX INFO: renamed from: getLambda-52$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11724getLambda52$app_githubDebug() {
        return f590lambda52;
    }

    /* JADX INFO: renamed from: getLambda-53$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11725getLambda53$app_githubDebug() {
        return f591lambda53;
    }

    /* JADX INFO: renamed from: getLambda-54$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11726getLambda54$app_githubDebug() {
        return f592lambda54;
    }

    /* JADX INFO: renamed from: getLambda-55$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11727getLambda55$app_githubDebug() {
        return f593lambda55;
    }

    /* JADX INFO: renamed from: getLambda-56$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11728getLambda56$app_githubDebug() {
        return f594lambda56;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11729getLambda6$app_githubDebug() {
        return f595lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11730getLambda7$app_githubDebug() {
        return f596lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11731getLambda8$app_githubDebug() {
        return f597lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11732getLambda9$app_githubDebug() {
        return f598lambda9;
    }
}
