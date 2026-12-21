package com.openminis.app.ui.settings.backup;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ExposedDropdownMenuBoxScope;
import androidx.compose.material3.ExposedDropdownMenuDefaults;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.R;
import com.openminis.app.backup.remote.RcloneBackendCatalog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RcloneDestinationsScreenKt$AddServerForm$2$2 implements Function3<ExposedDropdownMenuBoxScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<RcloneBackendCatalog.Backend> $backend$delegate;
    final /* synthetic */ MutableState<Boolean> $backendExpanded$delegate;
    final /* synthetic */ SnapshotStateMap<String, String> $fieldValues;

    RcloneDestinationsScreenKt$AddServerForm$2$2(MutableState<RcloneBackendCatalog.Backend> mutableState, MutableState<Boolean> mutableState2, SnapshotStateMap<String, String> snapshotStateMap) {
        this.$backend$delegate = mutableState;
        this.$backendExpanded$delegate = mutableState2;
        this.$fieldValues = snapshotStateMap;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ExposedDropdownMenuBoxScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ExposedDropdownMenuBoxScope $this$ExposedDropdownMenuBox, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$ExposedDropdownMenuBox, "$this$ExposedDropdownMenuBox");
        ComposerKt.sourceInformation($composer, "C279@12917L2,282@13069L61,277@12827L383,287@13323L27,288@13366L439,285@13223L582:RcloneDestinationsScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer.changed($this$ExposedDropdownMenuBox) : $composer.changedInstance($this$ExposedDropdownMenuBox) ? 4 : 2;
        }
        if (($dirty & 19) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1907221990, $dirty, -1, "com.openminis.app.ui.settings.backup.AddServerForm.<anonymous>.<anonymous> (RcloneDestinationsScreen.kt:277)");
            }
            String title = RcloneDestinationsScreenKt.AddServerForm$lambda$28(this.$backend$delegate).getTitle();
            Modifier modifierMenuAnchor = $this$ExposedDropdownMenuBox.menuAnchor(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null));
            $composer.startReplaceGroup(-1344514045);
            ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$AddServerForm$2$2$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return RcloneDestinationsScreenKt$AddServerForm$2$2.invoke$lambda$1$lambda$0((String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M121getLambda3$app_githubDebug = ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m121getLambda3$app_githubDebug();
            final MutableState<Boolean> mutableState = this.$backendExpanded$delegate;
            OutlinedTextFieldKt.OutlinedTextField(title, (Function1) it$iv, modifierMenuAnchor, false, true, (TextStyle) null, function2M121getLambda3$app_githubDebug, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1738024335, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$AddServerForm$2$2.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C282@13099L29:RcloneDestinationsScreen.kt#dyv0on");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1738024335, $changed2, -1, "com.openminis.app.ui.settings.backup.AddServerForm.<anonymous>.<anonymous>.<anonymous> (RcloneDestinationsScreen.kt:282)");
                    }
                    ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(RcloneDestinationsScreenKt.AddServerForm$lambda$25(mutableState), (Modifier) null, $composer2, ExposedDropdownMenuDefaults.$stable << 6, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 806903856, 0, 0, 8388008);
            boolean zAddServerForm$lambda$25 = RcloneDestinationsScreenKt.AddServerForm$lambda$25(this.$backendExpanded$delegate);
            $composer.startReplaceGroup(-1344501028);
            ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState2 = this.$backendExpanded$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$AddServerForm$2$2$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt$AddServerForm$2$2.invoke$lambda$3$lambda$2(mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            $this$ExposedDropdownMenuBox.ExposedDropdownMenu-vNxi1II(zAddServerForm$lambda$25, (Function0) it$iv2, (Modifier) null, (ScrollState) null, false, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1719749992, true, new AnonymousClass4(this.$fieldValues, this.$backend$delegate, this.$backendExpanded$delegate), $composer, 54), $composer, 48, (ExposedDropdownMenuBoxScope.$stable << 3) | 6 | (($dirty << 3) & 112), 1020);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$AddServerForm$2$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<RcloneBackendCatalog.Backend> $backend$delegate;
        final /* synthetic */ MutableState<Boolean> $backendExpanded$delegate;
        final /* synthetic */ SnapshotStateMap<String, String> $fieldValues;

        AnonymousClass4(SnapshotStateMap<String, String> snapshotStateMap, MutableState<RcloneBackendCatalog.Backend> mutableState, MutableState<Boolean> mutableState2) {
            this.$fieldValues = snapshotStateMap;
            this.$backend$delegate = mutableState;
            this.$backendExpanded$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$ExposedDropdownMenu, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$ExposedDropdownMenu, "$this$ExposedDropdownMenu");
            ComposerKt.sourceInformation($composer, "C*291@13493L81,292@13610L140,290@13444L329:RcloneDestinationsScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1719749992, $changed, -1, "com.openminis.app.ui.settings.backup.AddServerForm.<anonymous>.<anonymous>.<anonymous> (RcloneDestinationsScreen.kt:289)");
                }
                Iterable $this$forEach$iv = RcloneBackendCatalog.INSTANCE.getAll();
                final SnapshotStateMap<String, String> snapshotStateMap = this.$fieldValues;
                final MutableState<RcloneBackendCatalog.Backend> mutableState = this.$backend$delegate;
                final MutableState<Boolean> mutableState2 = this.$backendExpanded$delegate;
                for (Object element$iv : $this$forEach$iv) {
                    final RcloneBackendCatalog.Backend b = (RcloneBackendCatalog.Backend) element$iv;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(232514619, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$AddServerForm$2$2$4$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C291@13500L71,291@13495L77:RcloneDestinationsScreen.kt#dyv0on");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(232514619, $changed2, -1, "com.openminis.app.ui.settings.backup.AddServerForm.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RcloneDestinationsScreen.kt:291)");
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_backend_label, new Object[]{b.getTitle(), b.getSubtitle()}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54);
                    $composer.startReplaceGroup(-430220885);
                    ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(b);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$AddServerForm$2$2$4$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return RcloneDestinationsScreenKt$AddServerForm$2$2.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(b, snapshotStateMap, mutableState, mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
                    mutableState2 = mutableState2;
                    snapshotStateMap = snapshotStateMap;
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(RcloneBackendCatalog.Backend $b, SnapshotStateMap $fieldValues, MutableState $backend$delegate, MutableState $backendExpanded$delegate) {
            $backend$delegate.setValue($b);
            RcloneDestinationsScreenKt.AddServerForm$lambda$26($backendExpanded$delegate, false);
            $fieldValues.clear();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState $backendExpanded$delegate) {
        RcloneDestinationsScreenKt.AddServerForm$lambda$26($backendExpanded$delegate, false);
        return Unit.INSTANCE;
    }
}
