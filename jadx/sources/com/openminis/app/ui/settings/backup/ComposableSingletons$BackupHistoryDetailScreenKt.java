package com.openminis.app.ui.settings.backup;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.DeleteKt;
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
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BackupHistoryDetailScreenKt {
    public static final ComposableSingletons$BackupHistoryDetailScreenKt INSTANCE = new ComposableSingletons$BackupHistoryDetailScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f965lambda1 = ComposableLambdaKt.composableLambdaInstance(-675501192, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C108@5122L46,109@5211L11,106@5032L215:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-675501192, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-1.<anonymous> (BackupHistoryDetailScreen.kt:106)");
                }
                IconKt.m2682Iconww6aTOc(DeleteKt.getDelete(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.backup_history_remove, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), $composer, 0, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f968lambda2 = ComposableLambdaKt.composableLambdaInstance(-2112673610, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C269@12610L57,270@12723L11,268@12572L199:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2112673610, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-2.<anonymous> (BackupHistoryDetailScreen.kt:268)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_history_remove_with_files, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f969lambda3 = ComposableLambdaKt.composableLambdaInstance(-160613019, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C278@12979L43,278@12974L49:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-160613019, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-3.<anonymous> (BackupHistoryDetailScreen.kt:278)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f970lambda4 = ComposableLambdaKt.composableLambdaInstance(2092550306, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C241@11248L52,241@11243L58:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2092550306, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-4.<anonymous> (BackupHistoryDetailScreen.kt:241)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_history_remove_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f971lambda5 = ComposableLambdaKt.composableLambdaInstance(1967471134, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C335@15644L59,336@15751L11,334@15614L177:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1967471134, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-5.<anonymous> (BackupHistoryDetailScreen.kt:334)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_delete_files_confirm_action, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f972lambda6 = ComposableLambdaKt.composableLambdaInstance(997580636, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C342@15956L43,342@15951L49:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(997580636, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-6.<anonymous> (BackupHistoryDetailScreen.kt:342)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f973lambda7 = ComposableLambdaKt.composableLambdaInstance(1624018777, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C290@13412L58,290@13407L64:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1624018777, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-7.<anonymous> (BackupHistoryDetailScreen.kt:290)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_delete_files_confirm_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f974lambda8 = ComposableLambdaKt.composableLambdaInstance(1412316638, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1412316638, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-8.<anonymous> (BackupHistoryDetailScreen.kt:361)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f975lambda9 = ComposableLambdaKt.composableLambdaInstance(-527464358, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C353@16281L53,353@16276L59:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-527464358, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-9.<anonymous> (BackupHistoryDetailScreen.kt:353)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_delete_files_progress, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f966lambda10 = ComposableLambdaKt.composableLambdaInstance(79998409, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C380@17363L27,380@17358L33:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(79998409, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-10.<anonymous> (BackupHistoryDetailScreen.kt:380)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.ok, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f967lambda11 = ComposableLambdaKt.composableLambdaInstance(-1002554322, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C369@16922L57,369@16917L63:BackupHistoryDetailScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1002554322, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$BackupHistoryDetailScreenKt.lambda-11.<anonymous> (BackupHistoryDetailScreen.kt:369)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_delete_files_failed_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12576getLambda1$app_githubDebug() {
        return f965lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12577getLambda10$app_githubDebug() {
        return f966lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12578getLambda11$app_githubDebug() {
        return f967lambda11;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12579getLambda2$app_githubDebug() {
        return f968lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12580getLambda3$app_githubDebug() {
        return f969lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12581getLambda4$app_githubDebug() {
        return f970lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12582getLambda5$app_githubDebug() {
        return f971lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12583getLambda6$app_githubDebug() {
        return f972lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12584getLambda7$app_githubDebug() {
        return f973lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12585getLambda8$app_githubDebug() {
        return f974lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12586getLambda9$app_githubDebug() {
        return f975lambda9;
    }
}
