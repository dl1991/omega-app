package com.openminis.app.ui.settings.backup;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.CheckKt;
import androidx.compose.material.icons.outlined.DownloadKt;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BackupAndRestoreScreenKt {
    public static final ComposableSingletons$BackupAndRestoreScreenKt INSTANCE = new ComposableSingletons$BackupAndRestoreScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f935lambda1 = ComposableLambdaKt.composableLambdaInstance(-290062097, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C253@12188L42,253@12183L48:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-290062097, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-1.<anonymous> (BackupAndRestoreScreen.kt:253)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_tab_backup, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f944lambda2 = ComposableLambdaKt.composableLambdaInstance(992121958, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C258@12441L43,258@12436L49:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(992121958, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-2.<anonymous> (BackupAndRestoreScreen.kt:258)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_tab_restore, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f945lambda3 = ComposableLambdaKt.composableLambdaInstance(-837454500, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C439@20639L42,439@20634L48:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-837454500, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-3.<anonymous> (BackupAndRestoreScreen.kt:439)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_passphrase, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f946lambda4 = ComposableLambdaKt.composableLambdaInstance(880692243, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C479@22845L50,479@22840L56:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(880692243, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-4.<anonymous> (BackupAndRestoreScreen.kt:479)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_confirm_passphrase, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f947lambda5 = ComposableLambdaKt.composableLambdaInstance(-2011188699, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C979@45499L86:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2011188699, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-5.<anonymous> (BackupAndRestoreScreen.kt:979)");
            }
            IconKt.m2682Iconww6aTOc(CheckKt.getCheck(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f948lambda6 = ComposableLambdaKt.composableLambdaInstance(2085603387, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1190@55483L42,1190@55478L48:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2085603387, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-6.<anonymous> (BackupAndRestoreScreen.kt:1190)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_passphrase, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f949lambda7 = ComposableLambdaKt.composableLambdaInstance(-1186404296, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisOutlinedButton, "$this$MinisOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1248@58335L48,1248@58330L54:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1186404296, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-7.<anonymous> (BackupAndRestoreScreen.kt:1248)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_choose_different, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f950lambda8 = ComposableLambdaKt.composableLambdaInstance(-221627705, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-221627705, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-8.<anonymous> (BackupAndRestoreScreen.kt:1346)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f951lambda9 = ComposableLambdaKt.composableLambdaInstance(-320072808, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C1351@63190L36,1351@63185L42:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-320072808, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-9.<anonymous> (BackupAndRestoreScreen.kt:1351)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_done, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f936lambda10 = ComposableLambdaKt.composableLambdaInstance(-376474888, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisOutlinedButton, "$this$MinisOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1568@71438L89,1569@71540L28,1570@71586L46,1570@71581L52:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-376474888, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-10.<anonymous> (BackupAndRestoreScreen.kt:1568)");
                }
                IconKt.m2682Iconww6aTOc(DownloadKt.getDownload(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_save_to_device, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f937lambda11 = ComposableLambdaKt.composableLambdaInstance(-918997713, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisOutlinedButton, "$this$MinisOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1576@71772L86,1577@71871L28,1578@71917L45,1578@71912L51:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-918997713, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-11.<anonymous> (BackupAndRestoreScreen.kt:1576)");
                }
                IconKt.m2682Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_share_package, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f938lambda12 = ComposableLambdaKt.composableLambdaInstance(1103515867, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1103515867, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-12.<anonymous> (BackupAndRestoreScreen.kt:1754)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f939lambda13 = ComposableLambdaKt.composableLambdaInstance(1630125978, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1756@79690L43,1756@79685L49:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1630125978, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-13.<anonymous> (BackupAndRestoreScreen.kt:1756)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f940lambda14 = ComposableLambdaKt.composableLambdaInstance(-466465256, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C2062@92154L45,2064@92319L11,2061@92124L235:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-466465256, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-14.<anonymous> (BackupAndRestoreScreen.kt:2061)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_stop_confirm, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-15, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f941lambda15 = ComposableLambdaKt.composableLambdaInstance(691067034, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C2070@92512L44,2070@92507L50:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(691067034, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-15.<anonymous> (BackupAndRestoreScreen.kt:2070)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_stop_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-16, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f942lambda16 = ComposableLambdaKt.composableLambdaInstance(1017003871, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2054@91806L43,2054@91801L49:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1017003871, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-16.<anonymous> (BackupAndRestoreScreen.kt:2054)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_stop_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-17, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f943lambda17 = ComposableLambdaKt.composableLambdaInstance(1595770016, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2055@91880L45,2055@91875L51:BackupAndRestoreScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1595770016, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupAndRestoreScreenKt.lambda-17.<anonymous> (BackupAndRestoreScreen.kt:2055)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_stop_message, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12546getLambda1$app_githubDebug() {
        return f935lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12547getLambda10$app_githubDebug() {
        return f936lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12548getLambda11$app_githubDebug() {
        return f937lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12549getLambda12$app_githubDebug() {
        return f938lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12550getLambda13$app_githubDebug() {
        return f939lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12551getLambda14$app_githubDebug() {
        return f940lambda14;
    }

    /* JADX INFO: renamed from: getLambda-15$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12552getLambda15$app_githubDebug() {
        return f941lambda15;
    }

    /* JADX INFO: renamed from: getLambda-16$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12553getLambda16$app_githubDebug() {
        return f942lambda16;
    }

    /* JADX INFO: renamed from: getLambda-17$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12554getLambda17$app_githubDebug() {
        return f943lambda17;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12555getLambda2$app_githubDebug() {
        return f944lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12556getLambda3$app_githubDebug() {
        return f945lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12557getLambda4$app_githubDebug() {
        return f946lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12558getLambda5$app_githubDebug() {
        return f947lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12559getLambda6$app_githubDebug() {
        return f948lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12560getLambda7$app_githubDebug() {
        return f949lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m12561getLambda8$app_githubDebug() {
        return f950lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12562getLambda9$app_githubDebug() {
        return f951lambda9;
    }
}
