package com.omegabot.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaLibraryPages.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OmegaLibraryPagesKt {
    public static final ComposableSingletons$OmegaLibraryPagesKt INSTANCE = new ComposableSingletons$OmegaLibraryPagesKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f105lambda1 = ComposableLambdaKt.composableLambdaInstance(-60027690, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C303@15493L10:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-60027690, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-1.<anonymous> (OmegaLibraryPages.kt:303)");
            }
            TextKt.m3225Text4IGK_g("替换", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f111lambda2 = ComposableLambdaKt.composableLambdaInstance(-890681324, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C304@15590L10:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-890681324, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-2.<anonymous> (OmegaLibraryPages.kt:304)");
            }
            TextKt.m3225Text4IGK_g("取消", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f112lambda3 = ComposableLambdaKt.composableLambdaInstance(1144511822, false, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C302@15344L32:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1144511822, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-3.<anonymous> (OmegaLibraryPages.kt:302)");
            }
            TextKt.m3225Text4IGK_g("会替换当前的风格和人格提示词（保存前可以再改）。", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f113lambda4 = ComposableLambdaKt.composableLambdaInstance(1273993872, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C312@15971L10:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1273993872, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-4.<anonymous> (OmegaLibraryPages.kt:312)");
            }
            TextKt.m3225Text4IGK_g("恢复", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f114lambda5 = ComposableLambdaKt.composableLambdaInstance(-776415026, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C313@16066L10:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-776415026, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-5.<anonymous> (OmegaLibraryPages.kt:313)");
            }
            TextKt.m3225Text4IGK_g("取消", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f115lambda6 = ComposableLambdaKt.composableLambdaInstance(204052457, false, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C310@15746L18:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(204052457, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-6.<anonymous> (OmegaLibraryPages.kt:310)");
            }
            TextKt.m3225Text4IGK_g("恢复默认人格提示词？", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f116lambda7 = ComposableLambdaKt.composableLambdaInstance(1326331656, false, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C311@15789L40:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1326331656, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-7.<anonymous> (OmegaLibraryPages.kt:311)");
            }
            TextKt.m3225Text4IGK_g("提示词会换回 Omega 默认内容，名称和风格不变。保存后生效。", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f117lambda8 = ComposableLambdaKt.composableLambdaInstance(-695795129, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C321@16401L13:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-695795129, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-8.<anonymous> (OmegaLibraryPages.kt:321)");
            }
            TextKt.m3225Text4IGK_g("保存并返回", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f118lambda9 = ComposableLambdaKt.composableLambdaInstance(251242757, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C322@16507L12:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(251242757, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-9.<anonymous> (OmegaLibraryPages.kt:322)");
            }
            TextKt.m3225Text4IGK_g("稍后再说", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f106lambda10 = ComposableLambdaKt.composableLambdaInstance(1882656096, false, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C319@16218L12:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1882656096, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-10.<anonymous> (OmegaLibraryPages.kt:319)");
            }
            TextKt.m3225Text4IGK_g("还没保存", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f107lambda11 = ComposableLambdaKt.composableLambdaInstance(-1938792257, false, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C320@16255L30:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1938792257, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-11.<anonymous> (OmegaLibraryPages.kt:320)");
            }
            TextKt.m3225Text4IGK_g("草稿已自动保留，下次打开会恢复。现在保存吗？", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f108lambda12 = ComposableLambdaKt.composableLambdaInstance(117471163, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C721@38801L10:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(117471163, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-12.<anonymous> (OmegaLibraryPages.kt:721)");
            }
            TextKt.m3225Text4IGK_g("导入", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f109lambda13 = ComposableLambdaKt.composableLambdaInstance(137012285, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C723@38905L10:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(137012285, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-13.<anonymous> (OmegaLibraryPages.kt:723)");
            }
            TextKt.m3225Text4IGK_g("取消", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f110lambda14 = ComposableLambdaKt.composableLambdaInstance(-1206280190, false, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C706@37794L17:OmegaLibraryPages.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1206280190, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaLibraryPagesKt.lambda-14.<anonymous> (OmegaLibraryPages.kt:706)");
            }
            TextKt.m3225Text4IGK_g("从 JSON 导入", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9055getLambda1$app_githubDebug() {
        return f105lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9056getLambda10$app_githubDebug() {
        return f106lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9057getLambda11$app_githubDebug() {
        return f107lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9058getLambda12$app_githubDebug() {
        return f108lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9059getLambda13$app_githubDebug() {
        return f109lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9060getLambda14$app_githubDebug() {
        return f110lambda14;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9061getLambda2$app_githubDebug() {
        return f111lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9062getLambda3$app_githubDebug() {
        return f112lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9063getLambda4$app_githubDebug() {
        return f113lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9064getLambda5$app_githubDebug() {
        return f114lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9065getLambda6$app_githubDebug() {
        return f115lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9066getLambda7$app_githubDebug() {
        return f116lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9067getLambda8$app_githubDebug() {
        return f117lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9068getLambda9$app_githubDebug() {
        return f118lambda9;
    }
}
