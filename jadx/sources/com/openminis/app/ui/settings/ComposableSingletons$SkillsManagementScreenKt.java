package com.openminis.app.ui.settings;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.SortKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.ContentCopyKt;
import androidx.compose.material.icons.filled.IosShareKt;
import androidx.compose.material.icons.outlined.DescriptionKt;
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
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillsManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SkillsManagementScreenKt {
    public static final ComposableSingletons$SkillsManagementScreenKt INSTANCE = new ComposableSingletons$SkillsManagementScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f846lambda1 = ComposableLambdaKt.composableLambdaInstance(1762781484, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C172@7956L44,170@7849L174:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1762781484, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-1.<anonymous> (SkillsManagementScreen.kt:170)");
                }
                IconKt.m2682Iconww6aTOc(SortKt.getSort(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.filebrowser_sort_by, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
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
    private static Function2<Composer, Integer, Unit> f857lambda2 = ComposableLambdaKt.composableLambdaInstance(74610067, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C180@8315L46,180@8310L52:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(74610067, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-2.<anonymous> (SkillsManagementScreen.kt:180)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.filebrowser_sort_name, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f867lambda3 = ComposableLambdaKt.composableLambdaInstance(-570301892, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C192@8963L50,192@8958L56:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-570301892, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-3.<anonymous> (SkillsManagementScreen.kt:192)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.filebrowser_sort_modified, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f868lambda4 = ComposableLambdaKt.composableLambdaInstance(-1307591118, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C226@10660L34,226@10615L80:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1307591118, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-4.<anonymous> (SkillsManagementScreen.kt:226)");
            }
            IconKt.m2682Iconww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.skill_add, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f869lambda5 = ComposableLambdaKt.composableLambdaInstance(-166278696, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C331@15983L46,331@15978L52:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-166278696, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-5.<anonymous> (SkillsManagementScreen.kt:331)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_copy_source_url, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f870lambda6 = ComposableLambdaKt.composableLambdaInstance(-1465739211, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C332@16082L57:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1465739211, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-6.<anonymous> (SkillsManagementScreen.kt:332)");
            }
            IconKt.m2682Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f871lambda7 = ComposableLambdaKt.composableLambdaInstance(1524683435, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C403@19015L11,403@18978L55:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1524683435, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-7.<anonymous> (SkillsManagementScreen.kt:403)");
            }
            TextKt.m3225Text4IGK_g("Delete", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f872lambda8 = ComposableLambdaKt.composableLambdaInstance(2052077485, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C406@19156L38,406@19151L44:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2052077485, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-8.<anonymous> (SkillsManagementScreen.kt:406)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f873lambda9 = ComposableLambdaKt.composableLambdaInstance(-2005719663, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C398@18717L50,398@18712L56:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2005719663, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-9.<anonymous> (SkillsManagementScreen.kt:398)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_delete_confirm_text, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f847lambda10 = ComposableLambdaKt.composableLambdaInstance(2134049370, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope Tab, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            ComposerKt.sourceInformation($composer, "C486@23010L45,486@23005L87:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2134049370, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-10.<anonymous> (SkillsManagementScreen.kt:486)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_tab_url, $composer, 0), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 48, 0, 131068);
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
    private static Function3<ColumnScope, Composer, Integer, Unit> f848lambda11 = ComposableLambdaKt.composableLambdaInstance(-1960824047, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope Tab, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            ComposerKt.sourceInformation($composer, "C489@23236L47,489@23231L89:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1960824047, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-11.<anonymous> (SkillsManagementScreen.kt:489)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_tab_paste, $composer, 0), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 48, 0, 131068);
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
    private static Function3<ColumnScope, Composer, Integer, Unit> f849lambda12 = ComposableLambdaKt.composableLambdaInstance(-863506158, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope Tab, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            ComposerKt.sourceInformation($composer, "C492@23464L46,492@23459L88:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-863506158, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-12.<anonymous> (SkillsManagementScreen.kt:492)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_tab_file, $composer, 0), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 48, 0, 131068);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f850lambda13 = ComposableLambdaKt.composableLambdaInstance(-2040708818, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C537@25686L49,537@25681L55:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2040708818, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-13.<anonymous> (SkillsManagementScreen.kt:537)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_import_file_button, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f851lambda14 = ComposableLambdaKt.composableLambdaInstance(-1485872732, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C547@26141L38,547@26136L44:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1485872732, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-14.<anonymous> (SkillsManagementScreen.kt:547)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-15, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f852lambda15 = ComposableLambdaKt.composableLambdaInstance(1488215637, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C685@33783L36,685@33720L100:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1488215637, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-15.<anonymous> (SkillsManagementScreen.kt:685)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.common_back, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-16, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f853lambda16 = ComposableLambdaKt.composableLambdaInstance(1472454308, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C716@35323L43,714@35216L177:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1472454308, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-16.<anonymous> (SkillsManagementScreen.kt:714)");
                }
                IconKt.m2682Iconww6aTOc(IosShareKt.getIosShare(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.skill_export_share, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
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
    private static Function2<Composer, Integer, Unit> f854lambda17 = ComposableLambdaKt.composableLambdaInstance(1576003949, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C816@40947L64,817@41032L29,818@41087L49,818@41160L11,818@41082L98:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1576003949, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-17.<anonymous> (SkillsManagementScreen.kt:816)");
                }
                SkillsManagementScreenKt.m12398SettingsActionIconRPmYEkk(DescriptionKt.getDescription(Icons.Outlined.INSTANCE), SkillsManagementScreenKt.SettingsIconBlue, $composer, 48);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_detail_update_file, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-18, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f855lambda18 = ComposableLambdaKt.composableLambdaInstance(-2001601556, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C849@42908L130,850@43067L29,851@43130L45,851@43199L10,851@43125L135:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2001601556, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-18.<anonymous> (SkillsManagementScreen.kt:849)");
                }
                IconKt.m2682Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), OmegaTokens.INSTANCE.m9415getOk0d7_KjU(), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_detail_updated, $composer, 0), (Modifier) null, OmegaTokens.INSTANCE.m9415getOk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-19, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f856lambda19 = ComposableLambdaKt.composableLambdaInstance(-1273598117, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C923@46702L44,923@46697L50:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1273598117, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-19.<anonymous> (SkillsManagementScreen.kt:923)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_detail_delete, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-20, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f858lambda20 = ComposableLambdaKt.composableLambdaInstance(-336695498, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C941@47363L11,941@47326L55:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-336695498, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-20.<anonymous> (SkillsManagementScreen.kt:941)");
            }
            TextKt.m3225Text4IGK_g("Delete", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-21, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f859lambda21 = ComposableLambdaKt.composableLambdaInstance(2035021368, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-21$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C944@47508L38,944@47503L44:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2035021368, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-21.<anonymous> (SkillsManagementScreen.kt:944)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-22, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f860lambda22 = ComposableLambdaKt.composableLambdaInstance(1344079900, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-22$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C934@47014L50,934@47009L56:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1344079900, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-22.<anonymous> (SkillsManagementScreen.kt:934)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_delete_confirm_text, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-23, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f861lambda23 = ComposableLambdaKt.composableLambdaInstance(2019732501, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-23$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C973@48737L40,973@48732L46:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2019732501, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-23.<anonymous> (SkillsManagementScreen.kt:973)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_file_save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-24, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f862lambda24 = ComposableLambdaKt.composableLambdaInstance(96482071, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-24$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C976@48907L38,976@48902L44:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(96482071, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-24.<anonymous> (SkillsManagementScreen.kt:976)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-25, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f863lambda25 = ComposableLambdaKt.composableLambdaInstance(367165818, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-25$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C956@48019L53,956@48014L59:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(367165818, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-25.<anonymous> (SkillsManagementScreen.kt:956)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_detail_edit_name_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-26, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f864lambda26 = ComposableLambdaKt.composableLambdaInstance(-516905431, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-26$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1216@58247L36,1216@58184L100:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-516905431, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-26.<anonymous> (SkillsManagementScreen.kt:1216)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.common_back, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-27, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f865lambda27 = ComposableLambdaKt.composableLambdaInstance(-1729959017, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-27$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1231@59040L40,1231@59035L46:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1729959017, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-27.<anonymous> (SkillsManagementScreen.kt:1231)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_file_save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-28, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f866lambda28 = ComposableLambdaKt.composableLambdaInstance(-1339482272, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt$lambda-28$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1236@59301L40,1236@59296L46:SkillsManagementScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1339482272, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$SkillsManagementScreenKt.lambda-28.<anonymous> (SkillsManagementScreen.kt:1236)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skill_file_edit, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12100getLambda1$app_githubDebug() {
        return f846lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m12101getLambda10$app_githubDebug() {
        return f847lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m12102getLambda11$app_githubDebug() {
        return f848lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m12103getLambda12$app_githubDebug() {
        return f849lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12104getLambda13$app_githubDebug() {
        return f850lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12105getLambda14$app_githubDebug() {
        return f851lambda14;
    }

    /* JADX INFO: renamed from: getLambda-15$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12106getLambda15$app_githubDebug() {
        return f852lambda15;
    }

    /* JADX INFO: renamed from: getLambda-16$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12107getLambda16$app_githubDebug() {
        return f853lambda16;
    }

    /* JADX INFO: renamed from: getLambda-17$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12108getLambda17$app_githubDebug() {
        return f854lambda17;
    }

    /* JADX INFO: renamed from: getLambda-18$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12109getLambda18$app_githubDebug() {
        return f855lambda18;
    }

    /* JADX INFO: renamed from: getLambda-19$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12110getLambda19$app_githubDebug() {
        return f856lambda19;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12111getLambda2$app_githubDebug() {
        return f857lambda2;
    }

    /* JADX INFO: renamed from: getLambda-20$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12112getLambda20$app_githubDebug() {
        return f858lambda20;
    }

    /* JADX INFO: renamed from: getLambda-21$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12113getLambda21$app_githubDebug() {
        return f859lambda21;
    }

    /* JADX INFO: renamed from: getLambda-22$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12114getLambda22$app_githubDebug() {
        return f860lambda22;
    }

    /* JADX INFO: renamed from: getLambda-23$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12115getLambda23$app_githubDebug() {
        return f861lambda23;
    }

    /* JADX INFO: renamed from: getLambda-24$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12116getLambda24$app_githubDebug() {
        return f862lambda24;
    }

    /* JADX INFO: renamed from: getLambda-25$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12117getLambda25$app_githubDebug() {
        return f863lambda25;
    }

    /* JADX INFO: renamed from: getLambda-26$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12118getLambda26$app_githubDebug() {
        return f864lambda26;
    }

    /* JADX INFO: renamed from: getLambda-27$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12119getLambda27$app_githubDebug() {
        return f865lambda27;
    }

    /* JADX INFO: renamed from: getLambda-28$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12120getLambda28$app_githubDebug() {
        return f866lambda28;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12121getLambda3$app_githubDebug() {
        return f867lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12122getLambda4$app_githubDebug() {
        return f868lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12123getLambda5$app_githubDebug() {
        return f869lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12124getLambda6$app_githubDebug() {
        return f870lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12125getLambda7$app_githubDebug() {
        return f871lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12126getLambda8$app_githubDebug() {
        return f872lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12127getLambda9$app_githubDebug() {
        return f873lambda9;
    }
}
