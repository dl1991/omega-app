package com.openminis.app.ui.scheduled;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.MoreVertKt;
import androidx.compose.material.icons.outlined.HistoryKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledTasksScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ScheduledTasksScreenKt {
    public static final ComposableSingletons$ScheduledTasksScreenKt INSTANCE = new ComposableSingletons$ScheduledTasksScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f528lambda1 = ComposableLambdaKt.composableLambdaInstance(1798252758, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C94@4114L46,93@4084L195:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1798252758, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-1.<anonymous> (ScheduledTasksScreen.kt:93)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_tasks_title, $composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131030);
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
    private static Function2<Composer, Integer, Unit> f534lambda2 = ComposableLambdaKt.composableLambdaInstance(-1174075753, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C103@4529L29,101@4409L176:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1174075753, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-2.<anonymous> (ScheduledTasksScreen.kt:101)");
                }
                IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.back, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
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
    private static Function2<Composer, Integer, Unit> f535lambda3 = ComposableLambdaKt.composableLambdaInstance(-225850962, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C116@5172L56,114@5058L201:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-225850962, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-3.<anonymous> (ScheduledTasksScreen.kt:114)");
                }
                IconKt.m2682Iconww6aTOc(MoreVertKt.getMoreVert(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.model_group_detail_more_options, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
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
    private static Function2<Composer, Integer, Unit> f536lambda4 = ComposableLambdaKt.composableLambdaInstance(1225638311, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C124@5591L56,124@5586L62:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1225638311, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-4.<anonymous> (ScheduledTasksScreen.kt:124)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_tasks_show_home_badge, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f537lambda5 = ComposableLambdaKt.composableLambdaInstance(-1088708973, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C140@6364L43,140@6320L88:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1088708973, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-5.<anonymous> (ScheduledTasksScreen.kt:140)");
            }
            IconKt.m2682Iconww6aTOc(AddKt.getAdd(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.scheduled_task_new, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f538lambda6 = ComposableLambdaKt.composableLambdaInstance(-693063296, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C178@7774L54,178@7769L60:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-693063296, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-6.<anonymous> (ScheduledTasksScreen.kt:178)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_delete_confirm, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f539lambda7 = ComposableLambdaKt.composableLambdaInstance(-122791490, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C183@8010L31,183@8005L37:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-122791490, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-7.<anonymous> (ScheduledTasksScreen.kt:183)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f540lambda8 = ComposableLambdaKt.composableLambdaInstance(1478009305, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C171@7393L52,171@7388L58:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1478009305, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-8.<anonymous> (ScheduledTasksScreen.kt:171)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_delete_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f541lambda9 = ComposableLambdaKt.composableLambdaInstance(1803305531, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C287@11780L49,287@11775L55:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1803305531, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-9.<anonymous> (ScheduledTasksScreen.kt:287)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_menu_edit, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f529lambda10 = ComposableLambdaKt.composableLambdaInstance(-1299010050, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C288@11866L50:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1299010050, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-10.<anonymous> (ScheduledTasksScreen.kt:288)");
            }
            IconKt.m2682Iconww6aTOc(EditKt.getEdit(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f530lambda11 = ComposableLambdaKt.composableLambdaInstance(-1020432974, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C292@12083L49,292@12078L55:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1020432974, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-11.<anonymous> (ScheduledTasksScreen.kt:292)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_menu_runs, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f531lambda12 = ComposableLambdaKt.composableLambdaInstance(-1638402891, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C293@12169L55:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1638402891, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-12.<anonymous> (ScheduledTasksScreen.kt:293)");
            }
            IconKt.m2682Iconww6aTOc(HistoryKt.getHistory(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f532lambda13 = ComposableLambdaKt.composableLambdaInstance(-1414836813, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C299@12440L51,300@12539L11,298@12410L169:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1414836813, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-13.<anonymous> (ScheduledTasksScreen.kt:298)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_menu_delete, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f533lambda14 = ComposableLambdaKt.composableLambdaInstance(-2032806730, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C304@12725L11,304@12651L92:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2032806730, $changed, -1, "com.openminis.app.ui.scheduled.ComposableSingletons$ScheduledTasksScreenKt.lambda-14.<anonymous> (ScheduledTasksScreen.kt:304)");
            }
            IconKt.m2682Iconww6aTOc(DeleteKt.getDelete(Icons.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11631getLambda1$app_githubDebug() {
        return f528lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11632getLambda10$app_githubDebug() {
        return f529lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11633getLambda11$app_githubDebug() {
        return f530lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11634getLambda12$app_githubDebug() {
        return f531lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11635getLambda13$app_githubDebug() {
        return f532lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11636getLambda14$app_githubDebug() {
        return f533lambda14;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11637getLambda2$app_githubDebug() {
        return f534lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11638getLambda3$app_githubDebug() {
        return f535lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11639getLambda4$app_githubDebug() {
        return f536lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11640getLambda5$app_githubDebug() {
        return f537lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11641getLambda6$app_githubDebug() {
        return f538lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11642getLambda7$app_githubDebug() {
        return f539lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11643getLambda8$app_githubDebug() {
        return f540lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11644getLambda9$app_githubDebug() {
        return f541lambda9;
    }
}
