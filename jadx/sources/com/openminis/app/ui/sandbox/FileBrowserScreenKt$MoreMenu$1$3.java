package com.openminis.app.ui.sandbox;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowDownwardKt;
import androidx.compose.material.icons.filled.ArrowUpwardKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.mibot.cap.phone.a11y.WheelDriver;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileBrowserScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
final class FileBrowserScreenKt$MoreMenu$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $ascending;
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ boolean $foldersFirst;
    final /* synthetic */ Function1<FileSortKey, Unit> $onSelectKey;
    final /* synthetic */ Function0<Unit> $onToggleDirection;
    final /* synthetic */ Function0<Unit> $onToggleFoldersFirst;
    final /* synthetic */ Function0<Unit> $onToggleShowHidden;
    final /* synthetic */ boolean $showHidden;
    final /* synthetic */ FileSortKey $sortKey;

    /* JADX WARN: Multi-variable type inference failed */
    FileBrowserScreenKt$MoreMenu$1$3(Function1<? super FileSortKey, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function0<Unit> function3, MutableState<Boolean> mutableState, FileSortKey fileSortKey, boolean z, boolean z2, boolean z3) {
        this.$onSelectKey = function1;
        this.$onToggleDirection = function0;
        this.$onToggleFoldersFirst = function2;
        this.$onToggleShowHidden = function3;
        this.$expanded$delegate = mutableState;
        this.$sortKey = fileSortKey;
        this.$ascending = z;
        this.$foldersFirst = z2;
        this.$showHidden = z3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C784@32612L19,786@32685L118,793@33078L96,787@32835L215,785@32644L545,807@33618L99,800@33340L250,798@33202L530,813@33786L218,825@34279L97,819@34036L215,812@33745L646:FileBrowserScreen.kt#ov3rmr");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(470152511, $changed, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous> (FileBrowserScreen.kt:763)");
            }
            $composer.startReplaceGroup(-965857425);
            ComposerKt.sourceInformation($composer, "*765@31749L368,778@32461L105,771@32153L276,764@31704L881");
            for (final FileSortKey key : FileSortKey.getEntries()) {
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1834853965, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3.1

                    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3$1$WhenMappings */
                    /* JADX INFO: compiled from: FileBrowserScreen.kt */
                    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[FileSortKey.values().length];
                            try {
                                iArr[FileSortKey.NAME.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[FileSortKey.MODIFIED.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[FileSortKey.SIZE.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            try {
                                iArr[FileSortKey.KIND.ordinal()] = 4;
                            } catch (NoSuchFieldError e4) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer $composer2, int $changed2) throws NoWhenBranchMatchedException {
                        int i;
                        ComposerKt.sourceInformation($composer2, "C765@31756L358,765@31751L364:FileBrowserScreen.kt#ov3rmr");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1834853965, $changed2, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:765)");
                            }
                            switch (WhenMappings.$EnumSwitchMapping$0[key.ordinal()]) {
                                case 1:
                                    i = R.string.filebrowser_sort_name;
                                    break;
                                case 2:
                                    i = R.string.filebrowser_sort_modified;
                                    break;
                                case WheelDriver.MIN_DRAG_ROWS /* 3 */:
                                    i = R.string.filebrowser_sort_size;
                                    break;
                                case 4:
                                    i = R.string.filebrowser_sort_kind;
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(-965832410);
                ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onSelectKey) | $composer.changed(key);
                final Function1<FileSortKey, Unit> function1 = this.$onSelectKey;
                final MutableState<Boolean> mutableState = this.$expanded$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return FileBrowserScreenKt$MoreMenu$1$3.invoke$lambda$1$lambda$0(function1, key, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                final FileSortKey fileSortKey = this.$sortKey;
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2059352598, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3.3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C:FileBrowserScreen.kt#ov3rmr");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2059352598, $changed2, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:772)");
                            }
                            if (key == fileSortKey) {
                                $composer2.startReplaceGroup(2093542907);
                                ComposerKt.sourceInformation($composer2, "773@32229L51");
                                IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(2093654631);
                                ComposerKt.sourceInformation($composer2, "775@32342L39");
                                SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer2, 6);
                                $composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            }
            $composer.endReplaceGroup();
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
            final boolean z = this.$ascending;
            Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1973135505, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C786@32692L108,786@32687L114:FileBrowserScreen.kt#ov3rmr");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1973135505, $changed2, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:786)");
                    }
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(z ? R.string.filebrowser_sort_ascending : R.string.filebrowser_sort_descending, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54);
            $composer.startReplaceGroup(-965812675);
            ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$onToggleDirection);
            final Function0<Unit> function0 = this.$onToggleDirection;
            final MutableState<Boolean> mutableState2 = this.$expanded$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return FileBrowserScreenKt$MoreMenu$1$3.invoke$lambda$3$lambda$2(function0, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            final boolean z2 = this.$ascending;
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda2, (Function0) it$iv2, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-826284212, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3.6
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C788@32857L175:FileBrowserScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-826284212, $changed2, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:788)");
                        }
                        IconKt.Icon-ww6aTOc(z2 ? ArrowUpwardKt.getArrowUpward(Icons.Filled.INSTANCE) : ArrowDownwardKt.getArrowDownward(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M68getLambda14$app_githubDebug = ComposableSingletons$FileBrowserScreenKt.INSTANCE.m68getLambda14$app_githubDebug();
            $composer.startReplaceGroup(-965795392);
            ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(this.$onToggleFoldersFirst);
            final Function0<Unit> function2 = this.$onToggleFoldersFirst;
            final MutableState<Boolean> mutableState3 = this.$expanded$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return FileBrowserScreenKt$MoreMenu$1$3.invoke$lambda$5$lambda$4(function2, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            final boolean z3 = this.$foldersFirst;
            AndroidMenu_androidKt.DropdownMenuItem(function2M68getLambda14$app_githubDebug, (Function0) it$iv3, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(409693621, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3.8
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C:FileBrowserScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(409693621, $changed2, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:801)");
                        }
                        if (z3) {
                            $composer2.startReplaceGroup(2094714211);
                            ComposerKt.sourceInformation($composer2, "802@33406L51");
                            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(2094817999);
                            ComposerKt.sourceInformation($composer2, "804@33511L39");
                            SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer2, 6);
                            $composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            final boolean z4 = this.$showHidden;
            Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1525284087, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3.9
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C814@33813L172,814@33808L178:FileBrowserScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1525284087, $changed2, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:814)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(z4 ? R.string.filebrowser_hide_hidden : R.string.filebrowser_show_hidden, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54);
            $composer.startReplaceGroup(-965774242);
            ComposerKt.sourceInformation($composer, "CC(remember):FileBrowserScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(this.$onToggleShowHidden);
            final Function0<Unit> function3 = this.$onToggleShowHidden;
            final MutableState<Boolean> mutableState4 = this.$expanded$delegate;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return FileBrowserScreenKt$MoreMenu$1$3.invoke$lambda$7$lambda$6(function3, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            final boolean z5 = this.$showHidden;
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda3, (Function0) it$iv4, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-157218412, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.FileBrowserScreenKt$MoreMenu$1$3.11
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C820@34058L175:FileBrowserScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-157218412, $changed2, -1, "com.openminis.app.ui.sandbox.MoreMenu.<anonymous>.<anonymous>.<anonymous> (FileBrowserScreen.kt:820)");
                        }
                        IconKt.Icon-ww6aTOc(z5 ? VisibilityOffKt.getVisibilityOff(Icons.Filled.INSTANCE) : VisibilityKt.getVisibility(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onSelectKey, FileSortKey $key, MutableState $expanded$delegate) {
        $onSelectKey.invoke($key);
        FileBrowserScreenKt.MoreMenu$lambda$75($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function0 $onToggleDirection, MutableState $expanded$delegate) {
        $onToggleDirection.invoke();
        FileBrowserScreenKt.MoreMenu$lambda$75($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Function0 $onToggleFoldersFirst, MutableState $expanded$delegate) {
        $onToggleFoldersFirst.invoke();
        FileBrowserScreenKt.MoreMenu$lambda$75($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(Function0 $onToggleShowHidden, MutableState $expanded$delegate) {
        $onToggleShowHidden.invoke();
        FileBrowserScreenKt.MoreMenu$lambda$75($expanded$delegate, false);
        return Unit.INSTANCE;
    }
}
