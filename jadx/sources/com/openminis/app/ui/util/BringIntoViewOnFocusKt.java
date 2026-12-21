package com.openminis.app.ui.util;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierKt;
import androidx.compose.ui.focus.FocusState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BringIntoViewOnFocus.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"bringIntoViewOnFocus", "Landroidx/compose/ui/Modifier;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BringIntoViewOnFocusKt {

    /* JADX INFO: renamed from: com.openminis.app.ui.util.BringIntoViewOnFocusKt$bringIntoViewOnFocus$1, reason: invalid class name */
    /* JADX INFO: compiled from: BringIntoViewOnFocus.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<Modifier, Composer, Integer, Modifier> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            $composer.startReplaceGroup(-1484534814);
            ComposerKt.sourceInformation($composer, "C38@1809L37,39@1863L24,42@1962L128:BringIntoViewOnFocus.kt#6d9wey");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1484534814, $changed, -1, "com.openminis.app.ui.util.bringIntoViewOnFocus.<anonymous> (BringIntoViewOnFocus.kt:38)");
            }
            $composer.startReplaceGroup(-1668884882);
            ComposerKt.sourceInformation($composer, "CC(remember):BringIntoViewOnFocus.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = BringIntoViewRequesterKt.BringIntoViewRequester();
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final BringIntoViewRequester requester = (BringIntoViewRequester) it$iv;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
                $composer.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(composed, requester);
            $composer.startReplaceGroup(-1668879895);
            ComposerKt.sourceInformation($composer, "CC(remember):BringIntoViewOnFocus.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(scope) | $composer.changedInstance(requester);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.util.BringIntoViewOnFocusKt$bringIntoViewOnFocus$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BringIntoViewOnFocusKt.AnonymousClass1.invoke$lambda$2$lambda$1(scope, requester, (FocusState) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifierOnFocusEvent = FocusEventModifierKt.onFocusEvent(modifierBringIntoViewRequester, (Function1) it$iv2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return modifierOnFocusEvent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(CoroutineScope $scope, BringIntoViewRequester $requester, FocusState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state.isFocused()) {
                BuildersKt__Builders_commonKt.launch$default($scope, null, null, new BringIntoViewOnFocusKt$bringIntoViewOnFocus$1$1$1$1($requester, null), 3, null);
            }
            return Unit.INSTANCE;
        }
    }

    public static final Modifier bringIntoViewOnFocus(Modifier $this$bringIntoViewOnFocus) {
        Intrinsics.checkNotNullParameter($this$bringIntoViewOnFocus, "<this>");
        return ComposedModifierKt.composed$default($this$bringIntoViewOnFocus, null, AnonymousClass1.INSTANCE, 1, null);
    }
}
