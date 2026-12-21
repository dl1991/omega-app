package com.openminis.app.ui.chat;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.AppShortcutKt;
import androidx.compose.material.icons.filled.CameraAltKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.MenuKt;
import androidx.compose.material.icons.filled.MoreVertKt;
import androidx.compose.material.icons.filled.PhotoLibraryKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.VerticalAlignTopKt;
import androidx.compose.material.icons.outlined.BugReportKt;
import androidx.compose.material.icons.outlined.CloseFullscreenKt;
import androidx.compose.material.icons.outlined.DeleteKt;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.HandymanKt;
import androidx.compose.material.icons.outlined.HistoryKt;
import androidx.compose.material.icons.outlined.IosShareKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.TagKt;
import androidx.compose.material.icons.outlined.TerminalKt;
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
import com.openminis.app.ui.components.MenuItemIconKt;
import com.openminis.app.ui.components.MinisIcons;
import com.openminis.app.ui.components.SpeedTierIcons;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ChatScreenKt {
    public static final ComposableSingletons$ChatScreenKt INSTANCE = new ComposableSingletons$ChatScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f240lambda1 = ComposableLambdaKt.composableLambdaInstance(1969546819, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3346@197841L93:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1969546819, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-1.<anonymous> (ChatScreen.kt:3346)");
            }
            IconKt.m2682Iconww6aTOc(MenuKt.getMenu(Icons.Filled.INSTANCE), "Conversations", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f251lambda2 = ComposableLambdaKt.composableLambdaInstance(831696314, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3350@198089L68:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(831696314, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-2.<anonymous> (ChatScreen.kt:3350)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "返回", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f262lambda3 = ComposableLambdaKt.composableLambdaInstance(-1401469227, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3428@203068L55:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1401469227, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-3.<anonymous> (ChatScreen.kt:3428)");
            }
            IconKt.m2682Iconww6aTOc(MoreVertKt.getMoreVert(Icons.INSTANCE.getDefault()), "更多", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f273lambda4 = ComposableLambdaKt.composableLambdaInstance(1329646926, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3450@204617L43,3450@204612L49:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1329646926, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-4.<anonymous> (ChatScreen.kt:3450)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_new_chat, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f283lambda5 = ComposableLambdaKt.composableLambdaInstance(-1247339503, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3460@205144L40:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1247339503, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-5.<anonymous> (ChatScreen.kt:3460)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(MinisIcons.INSTANCE.getSquareAndPencil(), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f284lambda6 = ComposableLambdaKt.composableLambdaInstance(-1279717435, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3466@205520L46,3466@205515L52:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1279717435, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-6.<anonymous> (ChatScreen.kt:3466)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_chat, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f285lambda7 = ComposableLambdaKt.composableLambdaInstance(432454088, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3473@205914L37:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(432454088, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-7.<anonymous> (ChatScreen.kt:3473)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(IosShareKt.getIosShare(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f286lambda8 = ComposableLambdaKt.composableLambdaInstance(-1291824954, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3479@206248L44,3479@206243L50:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1291824954, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-8.<anonymous> (ChatScreen.kt:3479)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_search_in_chat, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f287lambda9 = ComposableLambdaKt.composableLambdaInstance(420346569, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3486@206640L34:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(420346569, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-9.<anonymous> (ChatScreen.kt:3486)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(SearchKt.getSearch(Icons.INSTANCE.getDefault()), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f241lambda10 = ComposableLambdaKt.composableLambdaInstance(-1303932473, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3492@206939L45,3492@207008L11,3492@206934L92:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1303932473, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-10.<anonymous> (ChatScreen.kt:3492)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_clear_chat, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2425getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f242lambda11 = ComposableLambdaKt.composableLambdaInstance(408239050, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3498@207370L11,3498@207313L75:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(408239050, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-11.<anonymous> (ChatScreen.kt:3498)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(DeleteKt.getDelete(Icons.Outlined.INSTANCE), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2425getError0d7_KjU(), $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f243lambda12 = ComposableLambdaKt.composableLambdaInstance(-1316039992, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3504@207689L48,3504@207684L54:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1316039992, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-12.<anonymous> (ChatScreen.kt:3504)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_open_terminal, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f244lambda13 = ComposableLambdaKt.composableLambdaInstance(396131531, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3510@208015L37:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(396131531, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-13.<anonymous> (ChatScreen.kt:3510)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(TerminalKt.getTerminal(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f245lambda14 = ComposableLambdaKt.composableLambdaInstance(-1328147511, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3515@208267L47,3515@208262L53:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1328147511, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-14.<anonymous> (ChatScreen.kt:3515)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_open_browser, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-15, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f246lambda15 = ComposableLambdaKt.composableLambdaInstance(384024012, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3521@208606L37:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(384024012, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-15.<anonymous> (ChatScreen.kt:3521)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(LanguageKt.getLanguage(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-16, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f247lambda16 = ComposableLambdaKt.composableLambdaInstance(-1340255030, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3526@208898L52,3526@208893L58:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1340255030, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-16.<anonymous> (ChatScreen.kt:3526)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_browse_chat_files, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-17, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f248lambda17 = ComposableLambdaKt.composableLambdaInstance(371916493, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3532@209231L35:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(371916493, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-17.<anonymous> (ChatScreen.kt:3532)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(FolderKt.getFolder(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-18, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f249lambda18 = ComposableLambdaKt.composableLambdaInstance(1557233385, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3539@209597L45,3539@209592L51:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1557233385, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-18.<anonymous> (ChatScreen.kt:3539)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.session_skills_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-19, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f250lambda19 = ComposableLambdaKt.composableLambdaInstance(-1805486612, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3545@209950L38:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1805486612, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-19.<anonymous> (ChatScreen.kt:3545)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(ExtensionKt.getExtension(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-20, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f252lambda20 = ComposableLambdaKt.composableLambdaInstance(-1612462432, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3552@210341L43,3552@210336L49:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1612462432, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-20.<anonymous> (ChatScreen.kt:3552)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.session_mcps_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-21, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f253lambda21 = ComposableLambdaKt.composableLambdaInstance(923994339, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-21$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3558@210690L37:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(923994339, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-21.<anonymous> (ChatScreen.kt:3558)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(HandymanKt.getHandyman(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-22, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f254lambda22 = ComposableLambdaKt.composableLambdaInstance(-1624569951, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-22$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3565@211071L45,3565@211066L51:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1624569951, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-22.<anonymous> (ChatScreen.kt:3565)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.session_memory_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-23, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f255lambda23 = ComposableLambdaKt.composableLambdaInstance(911886820, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-23$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3571@211431L39:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(911886820, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-23.<anonymous> (ChatScreen.kt:3571)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(PsychologyKt.getPsychology(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-24, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f256lambda24 = ComposableLambdaKt.composableLambdaInstance(-1352362549, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-24$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3578@211769L45,3578@211764L51:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1352362549, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-24.<anonymous> (ChatScreen.kt:3578)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.settings_token_usage, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-25, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f257lambda25 = ComposableLambdaKt.composableLambdaInstance(359808974, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-25$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3584@212102L32:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(359808974, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-25.<anonymous> (ChatScreen.kt:3584)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(TagKt.getTag(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-26, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f258lambda26 = ComposableLambdaKt.composableLambdaInstance(-1636677470, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-26$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3597@213012L49,3597@213007L55:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1636677470, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-26.<anonymous> (ChatScreen.kt:3597)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_enhanced_cache, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-27, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f259lambda27 = ComposableLambdaKt.composableLambdaInstance(899779301, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-27$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3609@213799L36:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(899779301, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-27.<anonymous> (ChatScreen.kt:3609)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(HistoryKt.getHistory(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-28, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f260lambda28 = ComposableLambdaKt.composableLambdaInstance(-1648784989, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-28$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3653@216921L49,3653@216916L55:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1648784989, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-28.<anonymous> (ChatScreen.kt:3653)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_fast_mode_tier, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-29, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f261lambda29 = ComposableLambdaKt.composableLambdaInstance(887671782, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-29$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3662@217505L72:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(887671782, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-29.<anonymous> (ChatScreen.kt:3662)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(SpeedTierIcons.INSTANCE.getSpeedometer(), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-30, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f263lambda30 = ComposableLambdaKt.composableLambdaInstance(-58183092, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-30$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3682@218830L44,3682@218825L50:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-58183092, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-30.<anonymous> (ChatScreen.kt:3682)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_fast_mode, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-31, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f264lambda31 = ComposableLambdaKt.composableLambdaInstance(-2064650289, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-31$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3687@219219L72:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2064650289, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-31.<anonymous> (ChatScreen.kt:3687)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(SpeedTierIcons.INSTANCE.getBoltOutline(), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-32, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f265lambda32 = ComposableLambdaKt.composableLambdaInstance(-1364470068, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-32$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3705@220410L47,3705@220405L53:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1364470068, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-32.<anonymous> (ChatScreen.kt:3705)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_menu_auto_compact, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-33, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f266lambda33 = ComposableLambdaKt.composableLambdaInstance(347701455, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-33$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3708@220641L44:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(347701455, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-33.<anonymous> (ChatScreen.kt:3708)");
            }
            MenuItemIconKt.m11111MenuItemIconiJQMabo(CloseFullscreenKt.getCloseFullscreen(Icons.Outlined.INSTANCE), 0L, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-34, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f267lambda34 = ComposableLambdaKt.composableLambdaInstance(-1660892508, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-34$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3727@221774L49,3728@221891L11,3726@221724L227:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1660892508, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-34.<anonymous> (ChatScreen.kt:3726)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.debug_trigger_crash_menu, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2425getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-35, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f268lambda35 = ComposableLambdaKt.composableLambdaInstance(875564263, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-35$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3740@222570L11,3738@222421L209:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(875564263, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-35.<anonymous> (ChatScreen.kt:3738)");
                }
                MenuItemIconKt.m11111MenuItemIconiJQMabo(BugReportKt.getBugReport(Icons.Outlined.INSTANCE), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2425getError0d7_KjU(), $composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-36, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f269lambda36 = ComposableLambdaKt.composableLambdaInstance(1201556604, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-36$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C5732@356494L588:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1201556604, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-36.<anonymous> (ChatScreen.kt:5732)");
                }
                IconKt.m2682Iconww6aTOc(VerticalAlignTopKt.getVerticalAlignTop(Icons.INSTANCE.getDefault()), "Scroll to previous message", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, $composer, 432, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-37, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f270lambda37 = ComposableLambdaKt.composableLambdaInstance(-15789178, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-37$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C6557@411627L1821:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-15789178, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-37.<anonymous> (ChatScreen.kt:6557)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier modifier$iv$iv = PaddingKt.m838paddingqDBjuR0(Modifier.INSTANCE, Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1816183956, "C6568@412328L10,6563@412051L962,6580@413050L28,6585@413351L10,6581@413115L299:ChatScreen.kt#6dln9g");
            Modifier modifier$iv = BorderKt.m272borderxT4_qwU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(15)), Dp.m7946constructorimpl(1), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -2132468132, "C6577@412908L10,6573@412619L356:ChatScreen.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), $composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
            TextKt.m3225Text4IGK_g("Move to…", (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-38, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f271lambda38 = ComposableLambdaKt.composableLambdaInstance(-1072820526, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-38$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C6762@425366L43,6762@425361L49:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1072820526, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-38.<anonymous> (ChatScreen.kt:6762)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_add_to_home, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-39, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f272lambda39 = ComposableLambdaKt.composableLambdaInstance(1022350165, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-39$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C6764@425522L213:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1022350165, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-39.<anonymous> (ChatScreen.kt:6764)");
                }
                IconKt.m2682Iconww6aTOc(AppShortcutKt.getAppShortcut(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-40, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f274lambda40 = ComposableLambdaKt.composableLambdaInstance(-1580374277, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-40$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7446@472662L11,7443@472477L317:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1580374277, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-40.<anonymous> (ChatScreen.kt:7443)");
                }
                IconKt.m2682Iconww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Attach", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2438getOnSurfaceVariant0d7_KjU(), $composer, 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-41, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f275lambda41 = ComposableLambdaKt.composableLambdaInstance(-389576266, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-41$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7465@473978L47,7465@473973L53:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-389576266, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-41.<anonymous> (ChatScreen.kt:7465)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_attach_take_photo, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-42, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f276lambda42 = ComposableLambdaKt.composableLambdaInstance(-81794183, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-42$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7466@474082L56:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-81794183, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-42.<anonymous> (ChatScreen.kt:7466)");
            }
            IconKt.m2682Iconww6aTOc(CameraAltKt.getCameraAlt(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-43, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f277lambda43 = ComposableLambdaKt.composableLambdaInstance(814502701, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-43$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7481@475044L57,7481@475039L63:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(814502701, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-43.<anonymous> (ChatScreen.kt:7481)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_attach_choose_photos_videos, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-44, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f278lambda44 = ComposableLambdaKt.composableLambdaInstance(240341040, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-44$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7482@475158L59:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(240341040, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-44.<anonymous> (ChatScreen.kt:7482)");
            }
            IconKt.m2682Iconww6aTOc(PhotoLibraryKt.getPhotoLibrary(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-45, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f279lambda45 = ComposableLambdaKt.composableLambdaInstance(1455359278, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-45$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7495@475979L45,7495@475974L51:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1455359278, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-45.<anonymous> (ChatScreen.kt:7495)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_attach_add_file, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-46, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f280lambda46 = ComposableLambdaKt.composableLambdaInstance(881197617, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-46$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7496@476081L58:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(881197617, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-46.<anonymous> (ChatScreen.kt:7496)");
            }
            IconKt.m2682Iconww6aTOc(DescriptionKt.getDescription(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-47, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f281lambda47 = ComposableLambdaKt.composableLambdaInstance(-860521730, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-47$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7532@477970L11,7527@477699L330:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-860521730, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-47.<anonymous> (ChatScreen.kt:7527)");
                }
                TextKt.m3225Text4IGK_g("/", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2438getOnSurfaceVariant0d7_KjU(), TextUnitKt.getSp(20), FontStyle.m7490boximpl(FontStyle.INSTANCE.m7499getItalic_LCdwA()), FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131010);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-48, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f282lambda48 = ComposableLambdaKt.composableLambdaInstance(-1026820089, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt$lambda-48$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C7552@479081L46,7553@479187L10,7554@479255L10,7551@479032L384:ChatScreen.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1026820089, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$ChatScreenKt.lambda-48.<anonymous> (ChatScreen.kt:7551)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_edit_exit_button, $composer, 0), PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(6)), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10522getLambda1$app_githubDebug() {
        return f240lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10523getLambda10$app_githubDebug() {
        return f241lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10524getLambda11$app_githubDebug() {
        return f242lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10525getLambda12$app_githubDebug() {
        return f243lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10526getLambda13$app_githubDebug() {
        return f244lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10527getLambda14$app_githubDebug() {
        return f245lambda14;
    }

    /* JADX INFO: renamed from: getLambda-15$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10528getLambda15$app_githubDebug() {
        return f246lambda15;
    }

    /* JADX INFO: renamed from: getLambda-16$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10529getLambda16$app_githubDebug() {
        return f247lambda16;
    }

    /* JADX INFO: renamed from: getLambda-17$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10530getLambda17$app_githubDebug() {
        return f248lambda17;
    }

    /* JADX INFO: renamed from: getLambda-18$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10531getLambda18$app_githubDebug() {
        return f249lambda18;
    }

    /* JADX INFO: renamed from: getLambda-19$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10532getLambda19$app_githubDebug() {
        return f250lambda19;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10533getLambda2$app_githubDebug() {
        return f251lambda2;
    }

    /* JADX INFO: renamed from: getLambda-20$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10534getLambda20$app_githubDebug() {
        return f252lambda20;
    }

    /* JADX INFO: renamed from: getLambda-21$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10535getLambda21$app_githubDebug() {
        return f253lambda21;
    }

    /* JADX INFO: renamed from: getLambda-22$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10536getLambda22$app_githubDebug() {
        return f254lambda22;
    }

    /* JADX INFO: renamed from: getLambda-23$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10537getLambda23$app_githubDebug() {
        return f255lambda23;
    }

    /* JADX INFO: renamed from: getLambda-24$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10538getLambda24$app_githubDebug() {
        return f256lambda24;
    }

    /* JADX INFO: renamed from: getLambda-25$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10539getLambda25$app_githubDebug() {
        return f257lambda25;
    }

    /* JADX INFO: renamed from: getLambda-26$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10540getLambda26$app_githubDebug() {
        return f258lambda26;
    }

    /* JADX INFO: renamed from: getLambda-27$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10541getLambda27$app_githubDebug() {
        return f259lambda27;
    }

    /* JADX INFO: renamed from: getLambda-28$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10542getLambda28$app_githubDebug() {
        return f260lambda28;
    }

    /* JADX INFO: renamed from: getLambda-29$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10543getLambda29$app_githubDebug() {
        return f261lambda29;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10544getLambda3$app_githubDebug() {
        return f262lambda3;
    }

    /* JADX INFO: renamed from: getLambda-30$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10545getLambda30$app_githubDebug() {
        return f263lambda30;
    }

    /* JADX INFO: renamed from: getLambda-31$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10546getLambda31$app_githubDebug() {
        return f264lambda31;
    }

    /* JADX INFO: renamed from: getLambda-32$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10547getLambda32$app_githubDebug() {
        return f265lambda32;
    }

    /* JADX INFO: renamed from: getLambda-33$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10548getLambda33$app_githubDebug() {
        return f266lambda33;
    }

    /* JADX INFO: renamed from: getLambda-34$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10549getLambda34$app_githubDebug() {
        return f267lambda34;
    }

    /* JADX INFO: renamed from: getLambda-35$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10550getLambda35$app_githubDebug() {
        return f268lambda35;
    }

    /* JADX INFO: renamed from: getLambda-36$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10551getLambda36$app_githubDebug() {
        return f269lambda36;
    }

    /* JADX INFO: renamed from: getLambda-37$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10552getLambda37$app_githubDebug() {
        return f270lambda37;
    }

    /* JADX INFO: renamed from: getLambda-38$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10553getLambda38$app_githubDebug() {
        return f271lambda38;
    }

    /* JADX INFO: renamed from: getLambda-39$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10554getLambda39$app_githubDebug() {
        return f272lambda39;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10555getLambda4$app_githubDebug() {
        return f273lambda4;
    }

    /* JADX INFO: renamed from: getLambda-40$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10556getLambda40$app_githubDebug() {
        return f274lambda40;
    }

    /* JADX INFO: renamed from: getLambda-41$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10557getLambda41$app_githubDebug() {
        return f275lambda41;
    }

    /* JADX INFO: renamed from: getLambda-42$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10558getLambda42$app_githubDebug() {
        return f276lambda42;
    }

    /* JADX INFO: renamed from: getLambda-43$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10559getLambda43$app_githubDebug() {
        return f277lambda43;
    }

    /* JADX INFO: renamed from: getLambda-44$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10560getLambda44$app_githubDebug() {
        return f278lambda44;
    }

    /* JADX INFO: renamed from: getLambda-45$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10561getLambda45$app_githubDebug() {
        return f279lambda45;
    }

    /* JADX INFO: renamed from: getLambda-46$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10562getLambda46$app_githubDebug() {
        return f280lambda46;
    }

    /* JADX INFO: renamed from: getLambda-47$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10563getLambda47$app_githubDebug() {
        return f281lambda47;
    }

    /* JADX INFO: renamed from: getLambda-48$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10564getLambda48$app_githubDebug() {
        return f282lambda48;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10565getLambda5$app_githubDebug() {
        return f283lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10566getLambda6$app_githubDebug() {
        return f284lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10567getLambda7$app_githubDebug() {
        return f285lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10568getLambda8$app_githubDebug() {
        return f286lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10569getLambda9$app_githubDebug() {
        return f287lambda9;
    }
}
