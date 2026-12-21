package com.openminis.app.ui.settings;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.IosShareKt;
import androidx.compose.material.icons.filled.RefreshKt;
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

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ProviderDetailScreenKt {
    public static final ComposableSingletons$ProviderDetailScreenKt INSTANCE = new ComposableSingletons$ProviderDetailScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f805lambda1 = ComposableLambdaKt.composableLambdaInstance(-464553382, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C223@12523L47,223@12473L98:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-464553382, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-1.<anonymous> (ProviderDetailScreen.kt:223)");
            }
            IconKt.m2682Iconww6aTOc(IosShareKt.getIosShare(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.provider_detail_export, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f816lambda2 = ComposableLambdaKt.composableLambdaInstance(1431948609, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallButton, "$this$MinisSmallButton");
            ComposerKt.sourceInformation($composer, "C244@13594L36,244@13589L42:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1431948609, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-2.<anonymous> (ProviderDetailScreen.kt:244)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f827lambda3 = ComposableLambdaKt.composableLambdaInstance(448416019, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallTextButton, "$this$MinisSmallTextButton");
            ComposerKt.sourceInformation($composer, "C426@23131L58,426@23126L64:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(448416019, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-3.<anonymous> (ProviderDetailScreen.kt:426)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_save_url_settings, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f830lambda4 = ComposableLambdaKt.composableLambdaInstance(-1833046141, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C458@24766L57,458@24761L63:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1833046141, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-4.<anonymous> (ProviderDetailScreen.kt:458)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_chat_completions, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f831lambda5 = ComposableLambdaKt.composableLambdaInstance(-82132500, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C467@25338L54,467@25333L60:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-82132500, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-5.<anonymous> (ProviderDetailScreen.kt:467)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_responses_api, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f832lambda6 = ComposableLambdaKt.composableLambdaInstance(2050210400, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C545@29724L12:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2050210400, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-6.<anonymous> (ProviderDetailScreen.kt:545)");
            }
            TextKt.m3225Text4IGK_g("Auto", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f833lambda7 = ComposableLambdaKt.composableLambdaInstance(-493843255, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C560@30742L18:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-493843255, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-7.<anonymous> (ProviderDetailScreen.kt:560)");
            }
            TextKt.m3225Text4IGK_g("Images API", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f834lambda8 = ComposableLambdaKt.composableLambdaInstance(-592529944, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C574@31660L12:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-592529944, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-8.<anonymous> (ProviderDetailScreen.kt:574)");
            }
            TextKt.m3225Text4IGK_g("Chat", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f835lambda9 = ComposableLambdaKt.composableLambdaInstance(1959559471, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C615@33626L51,616@33733L10,617@33810L11,614@33581L288:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1959559471, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-9.<anonymous> (ProviderDetailScreen.kt:614)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_service_hidden_badge, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f806lambda10 = ComposableLambdaKt.composableLambdaInstance(1887344968, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C679@37137L55,680@37239L11,677@37039L242:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1887344968, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-10.<anonymous> (ProviderDetailScreen.kt:677)");
                }
                IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.provider_detail_refresh_models, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 0, 4);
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
    private static Function2<Composer, Integer, Unit> f807lambda11 = ComposableLambdaKt.composableLambdaInstance(1490315161, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C740@41030L11,740@40954L96:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1490315161, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-11.<anonymous> (ProviderDetailScreen.kt:740)");
            }
            IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f808lambda12 = ComposableLambdaKt.composableLambdaInstance(-534702032, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C909@51356L38,910@51454L11,908@51314L192:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-534702032, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-12.<anonymous> (ProviderDetailScreen.kt:908)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_delete, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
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
    private static Function2<Composer, Integer, Unit> f809lambda13 = ComposableLambdaKt.composableLambdaInstance(2131694963, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C917@51797L11,914@51614L235:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2131694963, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-13.<anonymous> (ProviderDetailScreen.kt:914)");
                }
                IconKt.m2682Iconww6aTOc(DeleteKt.getDelete(Icons.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), $composer, 48, 4);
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
    private static Function3<RowScope, Composer, Integer, Unit> f810lambda14 = ComposableLambdaKt.composableLambdaInstance(-1036993939, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisOutlinedButton, "$this$MinisOutlinedButton");
            ComposerKt.sourceInformation($composer, "C969@54061L57,969@54056L63:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1036993939, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-14.<anonymous> (ProviderDetailScreen.kt:969)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_add_custom_model, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-15, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f811lambda15 = ComposableLambdaKt.composableLambdaInstance(-253858001, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C987@54857L56,987@54852L62:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-253858001, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-15.<anonymous> (ProviderDetailScreen.kt:987)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_delete_provider, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-16, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f812lambda16 = ComposableLambdaKt.composableLambdaInstance(-1497828780, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallButton, "$this$MinisSmallButton");
            ComposerKt.sourceInformation($composer, "C1242@67568L49,1242@67563L55:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1497828780, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-16.<anonymous> (ProviderDetailScreen.kt:1242)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_sign_out, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-17, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f813lambda17 = ComposableLambdaKt.composableLambdaInstance(-1385865495, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallButton, "$this$MinisSmallButton");
            ComposerKt.sourceInformation($composer, "C1264@68568L53,1264@68563L59:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1385865495, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-17.<anonymous> (ProviderDetailScreen.kt:1264)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_oauth_sign_in_again, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-18, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f814lambda18 = ComposableLambdaKt.composableLambdaInstance(792752397, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallButton, "$this$MinisSmallButton");
            ComposerKt.sourceInformation($composer, "C1277@69077L48,1277@69072L54:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(792752397, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-18.<anonymous> (ProviderDetailScreen.kt:1277)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_sign_in, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-19, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f815lambda19 = ComposableLambdaKt.composableLambdaInstance(-699987501, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallOutlinedButton, "$this$MinisSmallOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1370@72555L38,1370@72550L44:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-699987501, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-19.<anonymous> (ProviderDetailScreen.kt:1370)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-20, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f817lambda20 = ComposableLambdaKt.composableLambdaInstance(999114833, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallButton, "$this$MinisSmallButton");
            ComposerKt.sourceInformation($composer, "C1374@72765L49,1374@72760L55:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(999114833, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-20.<anonymous> (ProviderDetailScreen.kt:1374)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_save_key, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-21, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f818lambda21 = ComposableLambdaKt.composableLambdaInstance(-903799193, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-21$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallTextButton, "$this$MinisSmallTextButton");
            ComposerKt.sourceInformation($composer, "C1391@73532L36,1391@73527L42:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-903799193, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-21.<anonymous> (ProviderDetailScreen.kt:1391)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_edit, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-22, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f819lambda22 = ComposableLambdaKt.composableLambdaInstance(1524027727, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-22$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallOutlinedButton, "$this$MinisSmallOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1483@77196L38,1483@77191L44:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1524027727, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-22.<anonymous> (ProviderDetailScreen.kt:1483)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-23, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f820lambda23 = ComposableLambdaKt.composableLambdaInstance(-562548019, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-23$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallButton, "$this$MinisSmallButton");
            ComposerKt.sourceInformation($composer, "C1499@77885L51,1499@77880L57:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-562548019, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-23.<anonymous> (ProviderDetailScreen.kt:1499)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_save_token, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-24, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f821lambda24 = ComposableLambdaKt.composableLambdaInstance(-691790595, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-24$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallOutlinedButton, "$this$MinisSmallOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1525@78735L38,1525@78730L44:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-691790595, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-24.<anonymous> (ProviderDetailScreen.kt:1525)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_change, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-25, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f822lambda25 = ComposableLambdaKt.composableLambdaInstance(1930637812, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-25$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallOutlinedButton, "$this$MinisSmallOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1538@79290L38,1538@79285L44:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1930637812, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-25.<anonymous> (ProviderDetailScreen.kt:1538)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_remove, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-26, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f823lambda26 = ComposableLambdaKt.composableLambdaInstance(-1797981141, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-26$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisSmallOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisSmallOutlinedButton, "$this$MinisSmallOutlinedButton");
            ComposerKt.sourceInformation($composer, "C1546@79494L64,1546@79489L70:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1797981141, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-26.<anonymous> (ProviderDetailScreen.kt:1546)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_set_manual_bearer_token, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-27, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f824lambda27 = ComposableLambdaKt.composableLambdaInstance(1351373246, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-27$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1629@84237L53,1629@84232L59:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1351373246, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-27.<anonymous> (ProviderDetailScreen.kt:1629)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.response_idle_timeout_custom, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-28, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f825lambda28 = ComposableLambdaKt.composableLambdaInstance(1198789195, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-28$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1658@85681L29,1658@85676L35:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1198789195, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-28.<anonymous> (ProviderDetailScreen.kt:1658)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-29, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f826lambda29 = ComposableLambdaKt.composableLambdaInstance(-418651255, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-29$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1662@85874L31,1662@85869L37:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-418651255, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-29.<anonymous> (ProviderDetailScreen.kt:1662)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-30, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f828lambda30 = ComposableLambdaKt.composableLambdaInstance(-483929564, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-30$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1641@84770L62,1641@84765L68:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-483929564, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-30.<anonymous> (ProviderDetailScreen.kt:1641)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_response_idle_timeout, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-31, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f829lambda31 = ComposableLambdaKt.composableLambdaInstance(-1132945559, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt$lambda-31$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1648@85153L60,1648@85148L66:ProviderDetailScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1132945559, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ProviderDetailScreenKt.lambda-31.<anonymous> (ProviderDetailScreen.kt:1648)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.response_idle_timeout_seconds_field, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12059getLambda1$app_githubDebug() {
        return f805lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12060getLambda10$app_githubDebug() {
        return f806lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12061getLambda11$app_githubDebug() {
        return f807lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12062getLambda12$app_githubDebug() {
        return f808lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12063getLambda13$app_githubDebug() {
        return f809lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12064getLambda14$app_githubDebug() {
        return f810lambda14;
    }

    /* JADX INFO: renamed from: getLambda-15$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12065getLambda15$app_githubDebug() {
        return f811lambda15;
    }

    /* JADX INFO: renamed from: getLambda-16$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12066getLambda16$app_githubDebug() {
        return f812lambda16;
    }

    /* JADX INFO: renamed from: getLambda-17$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12067getLambda17$app_githubDebug() {
        return f813lambda17;
    }

    /* JADX INFO: renamed from: getLambda-18$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12068getLambda18$app_githubDebug() {
        return f814lambda18;
    }

    /* JADX INFO: renamed from: getLambda-19$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12069getLambda19$app_githubDebug() {
        return f815lambda19;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12070getLambda2$app_githubDebug() {
        return f816lambda2;
    }

    /* JADX INFO: renamed from: getLambda-20$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12071getLambda20$app_githubDebug() {
        return f817lambda20;
    }

    /* JADX INFO: renamed from: getLambda-21$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12072getLambda21$app_githubDebug() {
        return f818lambda21;
    }

    /* JADX INFO: renamed from: getLambda-22$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12073getLambda22$app_githubDebug() {
        return f819lambda22;
    }

    /* JADX INFO: renamed from: getLambda-23$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12074getLambda23$app_githubDebug() {
        return f820lambda23;
    }

    /* JADX INFO: renamed from: getLambda-24$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12075getLambda24$app_githubDebug() {
        return f821lambda24;
    }

    /* JADX INFO: renamed from: getLambda-25$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12076getLambda25$app_githubDebug() {
        return f822lambda25;
    }

    /* JADX INFO: renamed from: getLambda-26$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12077getLambda26$app_githubDebug() {
        return f823lambda26;
    }

    /* JADX INFO: renamed from: getLambda-27$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12078getLambda27$app_githubDebug() {
        return f824lambda27;
    }

    /* JADX INFO: renamed from: getLambda-28$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12079getLambda28$app_githubDebug() {
        return f825lambda28;
    }

    /* JADX INFO: renamed from: getLambda-29$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12080getLambda29$app_githubDebug() {
        return f826lambda29;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12081getLambda3$app_githubDebug() {
        return f827lambda3;
    }

    /* JADX INFO: renamed from: getLambda-30$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12082getLambda30$app_githubDebug() {
        return f828lambda30;
    }

    /* JADX INFO: renamed from: getLambda-31$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12083getLambda31$app_githubDebug() {
        return f829lambda31;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12084getLambda4$app_githubDebug() {
        return f830lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12085getLambda5$app_githubDebug() {
        return f831lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12086getLambda6$app_githubDebug() {
        return f832lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12087getLambda7$app_githubDebug() {
        return f833lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12088getLambda8$app_githubDebug() {
        return f834lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12089getLambda9$app_githubDebug() {
        return f835lambda9;
    }
}
