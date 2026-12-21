package com.openminis.app.ui.sandbox;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.ArchiveKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.RestoreKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootfsManagementScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$RootfsManagementScreenKt {
    public static final ComposableSingletons$RootfsManagementScreenKt INSTANCE = new ComposableSingletons$RootfsManagementScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f470lambda1 = ComposableLambdaKt.composableLambdaInstance(-926991262, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C83@3618L48,83@3613L54:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-926991262, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-1.<anonymous> (RootfsManagementScreen.kt:83)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_management_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f481lambda2 = ComposableLambdaKt.composableLambdaInstance(271289315, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C86@3844L36,86@3781L100:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(271289315, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-2.<anonymous> (RootfsManagementScreen.kt:86)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.common_back, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f492lambda3 = ComposableLambdaKt.composableLambdaInstance(786477544, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C106@4560L47,106@4555L53:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(786477544, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-3.<anonymous> (RootfsManagementScreen.kt:106)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_installed_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f494lambda4 = ComposableLambdaKt.composableLambdaInstance(-1755547901, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C122@5347L42,122@5342L48:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1755547901, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-4.<anonymous> (RootfsManagementScreen.kt:122)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_size_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f495lambda5 = ComposableLambdaKt.composableLambdaInstance(-1256049094, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C137@6152L42,137@6147L48:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1256049094, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-5.<anonymous> (RootfsManagementScreen.kt:137)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_path_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f496lambda6 = ComposableLambdaKt.composableLambdaInstance(-719263187, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C155@6957L50,155@6952L56:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-719263187, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-6.<anonymous> (RootfsManagementScreen.kt:155)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_browse_files_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f497lambda7 = ComposableLambdaKt.composableLambdaInstance(280460849, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C160@7254L11,157@7083L221:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(280460849, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-7.<anonymous> (RootfsManagementScreen.kt:157)");
                }
                IconKt.m2682Iconww6aTOc(FolderKt.getFolder(Icons.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f498lambda8 = ComposableLambdaKt.composableLambdaInstance(-543349966, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C164@7404L77:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-543349966, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-8.<anonymous> (RootfsManagementScreen.kt:164)");
            }
            IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f499lambda9 = ComposableLambdaKt.composableLambdaInstance(701072371, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C183@8329L25:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(701072371, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-9.<anonymous> (RootfsManagementScreen.kt:183)");
            }
            ContainerNetworkSectionKt.ContainerNetworkSection($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f471lambda10 = ComposableLambdaKt.composableLambdaInstance(181260171, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C190@8617L45,190@8612L51:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(181260171, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-10.<anonymous> (RootfsManagementScreen.kt:190)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_install_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f472lambda11 = ComposableLambdaKt.composableLambdaInstance(-1156615537, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C192@8738L54:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156615537, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-11.<anonymous> (RootfsManagementScreen.kt:192)");
            }
            IconKt.m2682Iconww6aTOc(DownloadKt.getDownload(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f473lambda12 = ComposableLambdaKt.composableLambdaInstance(774104532, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C204@9312L43,204@9307L49:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(774104532, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-12.<anonymous> (RootfsManagementScreen.kt:204)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f474lambda13 = ComposableLambdaKt.composableLambdaInstance(-1697327913, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C205@9411L49,205@9406L55:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1697327913, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-13.<anonymous> (RootfsManagementScreen.kt:205)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_description, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f475lambda14 = ComposableLambdaKt.composableLambdaInstance(1773828568, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C207@9536L53:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1773828568, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-14.<anonymous> (RootfsManagementScreen.kt:207)");
            }
            IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-15, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f476lambda15 = ComposableLambdaKt.composableLambdaInstance(1273603339, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C219@10121L50,219@10116L56:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1273603339, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-15.<anonymous> (RootfsManagementScreen.kt:219)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_backup_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-16, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f477lambda16 = ComposableLambdaKt.composableLambdaInstance(1343938382, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C220@10227L56,220@10222L62:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1343938382, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-16.<anonymous> (RootfsManagementScreen.kt:220)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_backup_description, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-17, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f478lambda17 = ComposableLambdaKt.composableLambdaInstance(-64272369, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C222@10359L53:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-64272369, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-17.<anonymous> (RootfsManagementScreen.kt:222)");
            }
            IconKt.m2682Iconww6aTOc(ArchiveKt.getArchive(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-18, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f479lambda18 = ComposableLambdaKt.composableLambdaInstance(1830062850, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C237@11008L45,237@11003L51:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1830062850, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-18.<anonymous> (RootfsManagementScreen.kt:237)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_restore_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-19, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f480lambda19 = ComposableLambdaKt.composableLambdaInstance(702562437, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C238@11109L51,238@11104L57:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(702562437, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-19.<anonymous> (RootfsManagementScreen.kt:238)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_restore_description, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-20, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f482lambda20 = ComposableLambdaKt.composableLambdaInstance(326728966, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C240@11236L53:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(326728966, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-20.<anonymous> (RootfsManagementScreen.kt:240)");
            }
            IconKt.m2682Iconww6aTOc(RestoreKt.getRestore(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-21, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f483lambda21 = ComposableLambdaKt.composableLambdaInstance(1229795034, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-21$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C267@12492L78:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1229795034, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-21.<anonymous> (RootfsManagementScreen.kt:267)");
                }
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer, 390, 26);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-22, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f484lambda22 = ComposableLambdaKt.composableLambdaInstance(-902386511, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-22$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C290@13449L1175:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-902386511, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-22.<anonymous> (RootfsManagementScreen.kt:290)");
                }
                Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1800732062, "C292@13551L43,293@13642L10,291@13514L172,295@13707L40,300@14050L10,301@14118L11,296@13768L401,303@14190L40,308@14487L10,309@14555L11,304@14251L355:RootfsManagementScreen.kt#ov3rmr");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_about_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65534);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                TextKt.m3225Text4IGK_g("The rootfs contains the Alpine Linux filesystem used by the sandbox. Resetting will delete all data and restore to factory state.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                TextKt.m3225Text4IGK_g("Reset: Delete everything\nBackup: Save /root directory\nRestore: Recover saved data", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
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

    /* JADX INFO: renamed from: lambda-23, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f485lambda23 = ComposableLambdaKt.composableLambdaInstance(1842579114, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-23$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C329@15277L11,329@15241L54:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1842579114, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-23.<anonymous> (RootfsManagementScreen.kt:329)");
            }
            TextKt.m3225Text4IGK_g("Reset", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-24, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f486lambda24 = ComposableLambdaKt.composableLambdaInstance(-1980048536, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-24$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C334@15457L38,334@15452L44:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1980048536, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-24.<anonymous> (RootfsManagementScreen.kt:334)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-25, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f487lambda25 = ComposableLambdaKt.composableLambdaInstance(-1633969499, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-25$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C322@14869L51,322@14864L57:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1633969499, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-25.<anonymous> (RootfsManagementScreen.kt:322)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_confirm_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-26, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f488lambda26 = ComposableLambdaKt.composableLambdaInstance(-1397799676, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-26$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C323@14951L53,323@14946L59:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1397799676, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-26.<anonymous> (RootfsManagementScreen.kt:323)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_confirm_message, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-27, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f489lambda27 = ComposableLambdaKt.composableLambdaInstance(611056673, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-27$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C352@16118L59,352@16201L11,352@16113L106:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(611056673, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-27.<anonymous> (RootfsManagementScreen.kt:352)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_backup_confirm_button, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-28, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f490lambda28 = ComposableLambdaKt.composableLambdaInstance(-737076897, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-28$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C357@16387L38,357@16382L44:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-737076897, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-28.<anonymous> (RootfsManagementScreen.kt:357)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-29, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f491lambda29 = ComposableLambdaKt.composableLambdaInstance(1132395868, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-29$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C343@15694L58,343@15689L64:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1132395868, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-29.<anonymous> (RootfsManagementScreen.kt:343)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_backup_confirm_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-30, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f493lambda30 = ComposableLambdaKt.composableLambdaInstance(458329083, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt$lambda-30$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C345@15799L60,345@15794L66:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(458329083, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$RootfsManagementScreenKt.lambda-30.<anonymous> (RootfsManagementScreen.kt:345)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.rootfs_reset_backup_confirm_message, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11537getLambda1$app_githubDebug() {
        return f470lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11538getLambda10$app_githubDebug() {
        return f471lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11539getLambda11$app_githubDebug() {
        return f472lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11540getLambda12$app_githubDebug() {
        return f473lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11541getLambda13$app_githubDebug() {
        return f474lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11542getLambda14$app_githubDebug() {
        return f475lambda14;
    }

    /* JADX INFO: renamed from: getLambda-15$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11543getLambda15$app_githubDebug() {
        return f476lambda15;
    }

    /* JADX INFO: renamed from: getLambda-16$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11544getLambda16$app_githubDebug() {
        return f477lambda16;
    }

    /* JADX INFO: renamed from: getLambda-17$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11545getLambda17$app_githubDebug() {
        return f478lambda17;
    }

    /* JADX INFO: renamed from: getLambda-18$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11546getLambda18$app_githubDebug() {
        return f479lambda18;
    }

    /* JADX INFO: renamed from: getLambda-19$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11547getLambda19$app_githubDebug() {
        return f480lambda19;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11548getLambda2$app_githubDebug() {
        return f481lambda2;
    }

    /* JADX INFO: renamed from: getLambda-20$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11549getLambda20$app_githubDebug() {
        return f482lambda20;
    }

    /* JADX INFO: renamed from: getLambda-21$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11550getLambda21$app_githubDebug() {
        return f483lambda21;
    }

    /* JADX INFO: renamed from: getLambda-22$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m11551getLambda22$app_githubDebug() {
        return f484lambda22;
    }

    /* JADX INFO: renamed from: getLambda-23$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11552getLambda23$app_githubDebug() {
        return f485lambda23;
    }

    /* JADX INFO: renamed from: getLambda-24$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11553getLambda24$app_githubDebug() {
        return f486lambda24;
    }

    /* JADX INFO: renamed from: getLambda-25$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11554getLambda25$app_githubDebug() {
        return f487lambda25;
    }

    /* JADX INFO: renamed from: getLambda-26$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11555getLambda26$app_githubDebug() {
        return f488lambda26;
    }

    /* JADX INFO: renamed from: getLambda-27$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11556getLambda27$app_githubDebug() {
        return f489lambda27;
    }

    /* JADX INFO: renamed from: getLambda-28$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11557getLambda28$app_githubDebug() {
        return f490lambda28;
    }

    /* JADX INFO: renamed from: getLambda-29$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11558getLambda29$app_githubDebug() {
        return f491lambda29;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11559getLambda3$app_githubDebug() {
        return f492lambda3;
    }

    /* JADX INFO: renamed from: getLambda-30$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11560getLambda30$app_githubDebug() {
        return f493lambda30;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11561getLambda4$app_githubDebug() {
        return f494lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11562getLambda5$app_githubDebug() {
        return f495lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11563getLambda6$app_githubDebug() {
        return f496lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11564getLambda7$app_githubDebug() {
        return f497lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11565getLambda8$app_githubDebug() {
        return f498lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m11566getLambda9$app_githubDebug() {
        return f499lambda9;
    }
}
