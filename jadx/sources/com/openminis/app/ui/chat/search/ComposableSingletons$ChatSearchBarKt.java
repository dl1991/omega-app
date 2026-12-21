package com.openminis.app.ui.chat.search;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CancelKt;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material3.IconKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.R;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchBar.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ChatSearchBarKt {
    public static final ComposableSingletons$ChatSearchBarKt INSTANCE = new ComposableSingletons$ChatSearchBarKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f361lambda1 = ComposableLambdaKt.composableLambdaInstance(796569689, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C139@6685L42,140@6760L10,137@6588L276:ChatSearchBar.kt#togkyu");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(796569689, $changed, -1, "com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt.lambda-1.<anonymous> (ChatSearchBar.kt:137)");
                }
                IconKt.m2682Iconww6aTOc(CancelKt.getCancel(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.chat_search_clear, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), $composer, 384, 0);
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
    private static Function2<Composer, Integer, Unit> f362lambda2 = ComposableLambdaKt.composableLambdaInstance(-2067349826, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C169@8246L45,169@8189L103:ChatSearchBar.kt#togkyu");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2067349826, $changed, -1, "com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt.lambda-2.<anonymous> (ChatSearchBar.kt:169)");
            }
            IconKt.m2682Iconww6aTOc(KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.chat_search_previous, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f363lambda3 = ComposableLambdaKt.composableLambdaInstance(-1065065675, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C172@8492L41,172@8433L101:ChatSearchBar.kt#togkyu");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1065065675, $changed, -1, "com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt.lambda-3.<anonymous> (ChatSearchBar.kt:172)");
            }
            IconKt.m2682Iconww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.chat_search_next, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f364lambda4 = ComposableLambdaKt.composableLambdaInstance(-1941226466, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C175@8634L41,175@8629L81:ChatSearchBar.kt#togkyu");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1941226466, $changed, -1, "com.openminis.app.ui.chat.search.ComposableSingletons$ChatSearchBarKt.lambda-4.<anonymous> (ChatSearchBar.kt:175)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_search_done, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10970getLambda1$app_githubDebug() {
        return f361lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10971getLambda2$app_githubDebug() {
        return f362lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10972getLambda3$app_githubDebug() {
        return f363lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10973getLambda4$app_githubDebug() {
        return f364lambda4;
    }
}
