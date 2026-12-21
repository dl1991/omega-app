package com.openminis.app.ui.browser;

import androidx.compose.foundation.layout.RowScope;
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
import com.google.common.net.HttpHeaders;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserSettingsSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserSettingsSheetKt {
    public static final ComposableSingletons$BrowserSettingsSheetKt INSTANCE = new ComposableSingletons$BrowserSettingsSheetKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f203lambda1 = ComposableLambdaKt.composableLambdaInstance(-1674331269, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C167@8122L46,167@8117L52:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1674331269, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-1.<anonymous> (BrowserSettingsSheet.kt:167)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_done, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f209lambda2 = ComposableLambdaKt.composableLambdaInstance(-116405651, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C225@10825L57,225@10820L63:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-116405651, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-2.<anonymous> (BrowserSettingsSheet.kt:225)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_custom_ua_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f210lambda3 = ComposableLambdaKt.composableLambdaInstance(-622194382, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C233@11261L47,233@11256L53:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-622194382, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-3.<anonymous> (BrowserSettingsSheet.kt:233)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_apply, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f211lambda4 = ComposableLambdaKt.composableLambdaInstance(1182244909, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C325@15841L55,325@15836L61:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1182244909, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-4.<anonymous> (BrowserSettingsSheet.kt:325)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_minutes_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f212lambda5 = ComposableLambdaKt.composableLambdaInstance(-433345742, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C343@16882L47,343@16877L53:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-433345742, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-5.<anonymous> (BrowserSettingsSheet.kt:343)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_apply, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f213lambda6 = ComposableLambdaKt.composableLambdaInstance(2084554148, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C370@18040L58,370@18035L64:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2084554148, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-6.<anonymous> (BrowserSettingsSheet.kt:370)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_filter_by_domain, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f214lambda7 = ComposableLambdaKt.composableLambdaInstance(-691703721, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C441@21625L59,441@21708L11,441@21620L106:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-691703721, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-7.<anonymous> (BrowserSettingsSheet.kt:441)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_clear_all_cookies, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f215lambda8 = ComposableLambdaKt.composableLambdaInstance(1000312811, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C469@23110L47,469@23181L11,469@23105L94:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1000312811, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-8.<anonymous> (BrowserSettingsSheet.kt:469)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_clear, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f216lambda9 = ComposableLambdaKt.composableLambdaInstance(-1397675027, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C474@23362L31,474@23357L37:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1397675027, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-9.<anonymous> (BrowserSettingsSheet.kt:474)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f204lambda10 = ComposableLambdaKt.composableLambdaInstance(-1075689008, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C449@21895L64,449@21890L70:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1075689008, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-10.<anonymous> (BrowserSettingsSheet.kt:449)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_clear_all_dialog_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f205lambda11 = ComposableLambdaKt.composableLambdaInstance(-127199279, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C450@21990L66,450@21985L72:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-127199279, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-11.<anonymous> (BrowserSettingsSheet.kt:450)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_clear_all_dialog_message, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f206lambda12 = ComposableLambdaKt.composableLambdaInstance(-1438541867, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C595@27557L13:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1438541867, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-12.<anonymous> (BrowserSettingsSheet.kt:595)");
            }
            TextKt.m3225Text4IGK_g(HttpHeaders.WIDTH, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f207lambda13 = ComposableLambdaKt.composableLambdaInstance(-1819535988, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C610@28375L14:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1819535988, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-13.<anonymous> (BrowserSettingsSheet.kt:610)");
            }
            TextKt.m3225Text4IGK_g("Height", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f208lambda14 = ComposableLambdaKt.composableLambdaInstance(722903066, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C619@28937L47,619@28932L53:BrowserSettingsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(722903066, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSettingsSheetKt.lambda-14.<anonymous> (BrowserSettingsSheet.kt:619)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_settings_apply, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10286getLambda1$app_githubDebug() {
        return f203lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10287getLambda10$app_githubDebug() {
        return f204lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10288getLambda11$app_githubDebug() {
        return f205lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10289getLambda12$app_githubDebug() {
        return f206lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10290getLambda13$app_githubDebug() {
        return f207lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10291getLambda14$app_githubDebug() {
        return f208lambda14;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10292getLambda2$app_githubDebug() {
        return f209lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10293getLambda3$app_githubDebug() {
        return f210lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10294getLambda4$app_githubDebug() {
        return f211lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10295getLambda5$app_githubDebug() {
        return f212lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10296getLambda6$app_githubDebug() {
        return f213lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10297getLambda7$app_githubDebug() {
        return f214lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10298getLambda8$app_githubDebug() {
        return f215lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10299getLambda9$app_githubDebug() {
        return f216lambda9;
    }
}
