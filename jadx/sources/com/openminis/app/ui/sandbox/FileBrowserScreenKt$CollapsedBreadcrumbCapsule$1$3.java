package com.openminis.app.ui.sandbox;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import com.mibot.cap.phone.a11y.WheelDriver;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileBrowserScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
final class FileBrowserScreenKt$CollapsedBreadcrumbCapsule$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ List<Pair<Integer, String>> $hidden;
    final /* synthetic */ Function1<Integer, Unit> $onNavigate;

    /* JADX WARN: Multi-variable type inference failed */
    FileBrowserScreenKt$CollapsedBreadcrumbCapsule$1$3(List<Pair<Integer, String>> list, Function1<? super Integer, Unit> function1, MutableState<Boolean> mutableState) {
        this.$hidden = list;
        this.$onNavigate = function1;
        this.$expanded$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C*367@15742L62,369@15928L106,366@15697L356:FileBrowserScreen.kt#ov3rmr");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-729355644, $changed, -1, "com.openminis.app.ui.sandbox.CollapsedBreadcrumbCapsule.<anonymous>.<anonymous> (FileBrowserScreen.kt:365)");
            }
            Iterable $this$forEach$iv = this.$hidden;
            final Function1<Integer, Unit> function1 = this.$onNavigate;
            final MutableState<Boolean> mutableState = this.$expanded$delegate;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                final int index = ((Number) pair.component1()).intValue();
                final String name = (String) pair.component2();
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(94780251, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$CollapsedBreadcrumbCapsule$1$3$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C367@15744L58:FileBrowserScreen.kt#ov3rmr");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(94780251, $changed2, -1, "com.openminis.app.ui.sandbox.CollapsedBreadcrumbCapsule.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:367)");
                        }
                        TextKt.Text--4IGK_g(name, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 0, 3120, 120830);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(-1055429179);
                ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1) | $composer.changed(index);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$CollapsedBreadcrumbCapsule$1$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return FileBrowserScreenKt$CollapsedBreadcrumbCapsule$1$3.invoke$lambda$2$lambda$1$lambda$0(function1, index, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, ComposableSingletons$FileBrowserScreenKt.INSTANCE.m75getLambda8$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
                function1 = function1;
                mutableState = mutableState;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onNavigate, int $index, MutableState $expanded$delegate) {
        FileBrowserScreenKt.CollapsedBreadcrumbCapsule$lambda$30($expanded$delegate, false);
        $onNavigate.invoke(Integer.valueOf($index));
        return Unit.INSTANCE;
    }
}
