package com.openminis.app.ui.chat;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StreamingFade.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\nH\u0000\u001a\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0012H\u0000\u001a\r\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u001b\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0004\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"LocalAppendOnlyFade", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalAppendOnlyFade", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "fadeBirthPlan", "Lcom/openminis/app/ui/chat/FadeBirth;", "fadeFromBirth", "shown", "", "", "text", "LocalLiveIncremental", "getLocalLiveIncremental", "FADE_DURATION_MS", "", "STAGGER_WINDOW_MS", "MAX_FADE_WORDS", "", "perWordStaggerMs", "wordCount", "rememberFadeController", "Lcom/openminis/app/ui/chat/FadeController;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/chat/FadeController;", "FadeFrameDriver", "", "controller", "(Lcom/openminis/app/ui/chat/FadeController;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StreamingFadeKt {
    public static final long FADE_DURATION_MS = 450;
    private static final ProvidableCompositionLocal<Boolean> LocalAppendOnlyFade = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingFadeKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(StreamingFadeKt.LocalAppendOnlyFade$lambda$0());
        }
    }, 1, null);
    private static final ProvidableCompositionLocal<Boolean> LocalLiveIncremental = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.openminis.app.ui.chat.StreamingFadeKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(StreamingFadeKt.LocalLiveIncremental$lambda$3());
        }
    }, 1, null);
    private static final int MAX_FADE_WORDS = 160;
    public static final long STAGGER_WINDOW_MS = 100;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FadeFrameDriver$lambda$6(FadeController fadeController, int i, Composer composer, int i2) {
        FadeFrameDriver(fadeController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalAppendOnlyFade$lambda$0() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalAppendOnlyFade() {
        return LocalAppendOnlyFade;
    }

    public static final FadeBirth fadeBirthPlan(boolean fadeFromBirth, List<String> shown, String text) {
        Object maxElem$iv;
        Intrinsics.checkNotNullParameter(shown, "shown");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!fadeFromBirth) {
            return FadeBirth.SeedAll.INSTANCE;
        }
        List<String> $this$filter$iv = shown;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            maxElem$iv = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            if ((it2.length() > 0) && StringsKt.startsWith$default(text, it2, false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                String it3 = (String) maxElem$iv;
                int maxValue$iv = it3.length();
                do {
                    Object e$iv = iterator$iv.next();
                    String it4 = (String) e$iv;
                    int v$iv = it4.length();
                    if (maxValue$iv < v$iv) {
                        maxValue$iv = v$iv;
                        maxElem$iv = e$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        }
        String prior = (String) maxElem$iv;
        if (prior == null) {
            return FadeBirth.FadeAll.INSTANCE;
        }
        return prior.length() == text.length() ? FadeBirth.SeedAll.INSTANCE : new FadeBirth.SeedPrefix(prior);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalLiveIncremental$lambda$3() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalLiveIncremental() {
        return LocalLiveIncremental;
    }

    public static final long perWordStaggerMs(int wordCount) {
        if (wordCount <= 0) {
            return 0L;
        }
        return 100 / ((long) wordCount);
    }

    public static final FadeController rememberFadeController(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-265213165);
        ComposerKt.sourceInformation($composer, "C(rememberFadeController)365@16638L29:StreamingFade.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-265213165, $changed, -1, "com.openminis.app.ui.chat.rememberFadeController (StreamingFade.kt:365)");
        }
        $composer.startReplaceGroup(621806964);
        ComposerKt.sourceInformation($composer, "CC(remember):StreamingFade.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new FadeController();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        FadeController fadeController = (FadeController) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return fadeController;
    }

    public static final void FadeFrameDriver(final FadeController controller, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Composer $composer2 = $composer.startRestartGroup(437169407);
        ComposerKt.sourceInformation($composer2, "C(FadeFrameDriver)379@17242L74,379@17215L101:StreamingFade.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(controller) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(437169407, $dirty, -1, "com.openminis.app.ui.chat.FadeFrameDriver (StreamingFade.kt:378)");
            }
            $composer2.startReplaceGroup(1150556561);
            ComposerKt.sourceInformation($composer2, "CC(remember):StreamingFade.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(controller);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new StreamingFadeKt$FadeFrameDriver$1$1(controller, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(controller, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, $dirty & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StreamingFadeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StreamingFadeKt.FadeFrameDriver$lambda$6(controller, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
