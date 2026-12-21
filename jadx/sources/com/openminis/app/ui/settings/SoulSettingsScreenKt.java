package com.openminis.app.ui.settings;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.R;
import com.openminis.app.agent.SoulBodyLimitCheck;
import com.openminis.app.agent.SoulFile;
import com.openminis.app.agent.SoulIcon;
import com.openminis.app.agent.SoulMDParser;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.MinisButtonKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SoulSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a3\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0018\u001a7\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u001cH\u0003¢\u0006\u0002\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010 \u001a\u0015\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010'\u001a)\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00072\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u001cH\u0003¢\u0006\u0002\u0010+\"\u0016\u0010!\u001a\u00020\tX\u0080\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#¨\u0006,²\u0006\n\u0010-\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\f\u00105\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\f\u00106\u001a\u0004\u0018\u000107X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002²\u0006\n\u0010:\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"SoulSettingsScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SoulIconGlyph", "icon", "", "sizeDp", "Landroidx/compose/ui/unit/Dp;", "emojiSp", "Landroidx/compose/ui/unit/TextUnit;", "sparkleTint", "Landroidx/compose/ui/graphics/Brush;", "SoulIconGlyph-53ZIcWk", "(Ljava/lang/String;FJLandroidx/compose/ui/graphics/Brush;Landroidx/compose/runtime/Composer;II)V", "SoulIconMenu", UiStates.EXPANDED, "", "hasIcon", "onDismiss", "onChooseEmoji", "onChooseImage", "onUseDefault", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SoulEmojiPickerSheet", "current", "onPick", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "soulBodyCountTextAndroid", ChatSearchUnits.BODY, "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "LANG_BUTTON_SIDE_PADDING", "getLANG_BUTTON_SIDE_PADDING", "()F", "F", "LangButtonLabel", "label", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "LangPicker", "lang", "onLangChange", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", HintConstants.AUTOFILL_HINT_NAME, "style", "loaded", "showRestoreDialog", "saveError", "preservedEmoji", "showIconMenu", "showEmojiSheet", "iconError", "baseline", "Lcom/openminis/app/agent/SoulFile;", "bodyLimitCheck", "Lcom/openminis/app/agent/SoulBodyLimitCheck;", "showDiscardDialog", "draft"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SoulSettingsScreenKt {
    private static final float LANG_BUTTON_SIDE_PADDING = Dp.m7946constructorimpl(8);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LangButtonLabel$lambda$84(String str, int i, Composer composer, int i2) {
        LangButtonLabel(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LangPicker$lambda$96(String str, Function1 function1, int i, Composer composer, int i2) {
        LangPicker(str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulEmojiPickerSheet$lambda$82(String str, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        SoulEmojiPickerSheet(str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulIconGlyph_53ZIcWk$lambda$77(String str, float f, long j, Brush brush, int i, int i2, Composer composer, int i3) {
        m12425SoulIconGlyph53ZIcWk(str, f, j, brush, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulIconMenu$lambda$78(boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        SoulIconMenu(z, z2, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$71(Function0 function0, int i, Composer composer, int i2) {
        SoulSettingsScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r22v1 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:523)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void SoulSettingsScreen(final kotlin.jvm.functions.Function0<kotlin.Unit> r56, androidx.compose.runtime.Composer r57, final int r58) {
        /*
            Method dump skipped, instruction units count: 2639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.SoulSettingsScreenKt.SoulSettingsScreen(kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SoulSettingsScreen$lambda$1(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$2(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SoulSettingsScreen$lambda$4(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SoulSettingsScreen$lambda$7(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$8(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SoulSettingsScreen$lambda$10(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$11(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SoulSettingsScreen$lambda$13(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SoulSettingsScreen$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String SoulSettingsScreen$lambda$19(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String SoulSettingsScreen$lambda$22(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$23(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SoulSettingsScreen$lambda$25(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$26(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SoulSettingsScreen$lambda$28(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SoulSettingsScreen$lambda$31(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String SoulSettingsScreen$lambda$34(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final SoulFile SoulSettingsScreen$lambda$37(MutableState<SoulFile> mutableState) {
        MutableState<SoulFile> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$40$lambda$39(CoroutineScope $scope, String $iconTooLargeMsg, String $iconUnreadableMsg, Context $context, MutableState $icon$delegate, MutableState $iconError$delegate, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1($iconTooLargeMsg, $iconUnreadableMsg, $context, uri, $icon$delegate, $iconError$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SoulBodyLimitCheck SoulSettingsScreen$lambda$43$lambda$42(MutableState $body$delegate) {
        return SoulStore.INSTANCE.isOverLimit(SoulSettingsScreen$lambda$10($body$delegate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SoulBodyLimitCheck SoulSettingsScreen$lambda$44(State<? extends SoulBodyLimitCheck> state) {
        Object thisObj$iv = state.getValue();
        return (SoulBodyLimitCheck) thisObj$iv;
    }

    private static final boolean SoulSettingsScreen$lambda$49(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulSettingsScreen$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$52$lambda$51(CoroutineScope $scope, Function0 $onBack, Context $context, SoulFile $currentFile, MutableState $saveError$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new SoulSettingsScreenKt$SoulSettingsScreen$save$1$1$1($onBack, $context, $currentFile, $saveError$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$54$lambda$53(boolean $isDirty, Function0 $onBack, MutableState $showDiscardDialog$delegate) {
        if ($isDirty) {
            SoulSettingsScreen$lambda$50($showDiscardDialog$delegate, true);
        } else {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$56$lambda$55(MutableState $showDiscardDialog$delegate) {
        SoulSettingsScreen$lambda$50($showDiscardDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$58$lambda$57(MutableState $showDiscardDialog$delegate) {
        SoulSettingsScreen$lambda$50($showDiscardDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: SoulSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ MutableState<Boolean> $showDiscardDialog$delegate;

        AnonymousClass6(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onBack = function0;
            this.$showDiscardDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C435@20599L94,435@20573L177:SoulSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1070954716, $changed, -1, "com.openminis.app.ui.settings.SoulSettingsScreen.<anonymous> (SoulSettingsScreen.kt:435)");
            }
            $composer.startReplaceGroup(-1295692442);
            ComposerKt.sourceInformation($composer, "CC(remember):SoulSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onBack);
            final Function0<Unit> function0 = this.$onBack;
            final MutableState<Boolean> mutableState = this.$showDiscardDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SoulSettingsScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12145getLambda5$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $onBack, MutableState $showDiscardDialog$delegate) {
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$50($showDiscardDialog$delegate, false);
            $onBack.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: SoulSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showDiscardDialog$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$showDiscardDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showDiscardDialog$delegate) {
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$50($showDiscardDialog$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C441@20838L29,441@20812L147:SoulSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(636449118, $changed, -1, "com.openminis.app.ui.settings.SoulSettingsScreen.<anonymous> (SoulSettingsScreen.kt:441)");
            }
            $composer.startReplaceGroup(-1295684859);
            ComposerKt.sourceInformation($composer, "CC(remember):SoulSettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDiscardDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SoulSettingsScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12146getLambda6$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$60$lambda$59(MutableState $showRestoreDialog$delegate) {
        SoulSettingsScreen$lambda$17($showRestoreDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: SoulSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $body$delegate;
        final /* synthetic */ MutableState<String> $icon$delegate;
        final /* synthetic */ MutableState<String> $lang$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ MutableState<String> $preservedEmoji$delegate;
        final /* synthetic */ MutableState<Boolean> $showRestoreDialog$delegate;
        final /* synthetic */ MutableState<String> $style$delegate;

        AnonymousClass9(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7) {
            this.$name$delegate = mutableState;
            this.$preservedEmoji$delegate = mutableState2;
            this.$icon$delegate = mutableState3;
            this.$style$delegate = mutableState4;
            this.$lang$delegate = mutableState5;
            this.$body$delegate = mutableState6;
            this.$showRestoreDialog$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C454@21336L436,454@21314L515:SoulSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(187827909, $changed, -1, "com.openminis.app.ui.settings.SoulSettingsScreen.<anonymous> (SoulSettingsScreen.kt:454)");
            }
            $composer.startReplaceGroup(-1295668516);
            ComposerKt.sourceInformation($composer, "CC(remember):SoulSettingsScreen.kt#9igjgp");
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$preservedEmoji$delegate;
            final MutableState<String> mutableState3 = this.$icon$delegate;
            final MutableState<String> mutableState4 = this.$style$delegate;
            final MutableState<String> mutableState5 = this.$lang$delegate;
            final MutableState<String> mutableState6 = this.$body$delegate;
            final MutableState<Boolean> mutableState7 = this.$showRestoreDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SoulSettingsScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12149getLambda9$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $name$delegate, MutableState $preservedEmoji$delegate, MutableState $icon$delegate, MutableState $style$delegate, MutableState $lang$delegate, MutableState $body$delegate, MutableState $showRestoreDialog$delegate) {
            SoulFile parsed = SoulMDParser.INSTANCE.parse(SoulStore.INSTANCE.getDEFAULT_CONTENT());
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$2($name$delegate, parsed.getMetadata().getName());
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$23($preservedEmoji$delegate, parsed.getMetadata().getEmoji());
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$26($icon$delegate, parsed.getMetadata().getIcon());
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$5($style$delegate, parsed.getMetadata().getStyle());
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$8($lang$delegate, parsed.getMetadata().getLang());
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$11($body$delegate, parsed.getBody());
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$17($showRestoreDialog$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: SoulSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showRestoreDialog$delegate;

        AnonymousClass10(MutableState<Boolean> mutableState) {
            this.$showRestoreDialog$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showRestoreDialog$delegate) {
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$17($showRestoreDialog$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C466@21921L29,466@21891L143:SoulSettingsScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-760224057, $changed, -1, "com.openminis.app.ui.settings.SoulSettingsScreen.<anonymous> (SoulSettingsScreen.kt:466)");
            }
            $composer.startReplaceGroup(-1295650203);
            ComposerKt.sourceInformation($composer, "CC(remember):SoulSettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showRestoreDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$10$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SoulSettingsScreenKt.AnonymousClass10.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisOutlinedButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12129getLambda10$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$63$lambda$62$lambda$61(MutableState $saveError$delegate) {
        $saveError$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$66$lambda$65$lambda$64(MutableState $iconError$delegate) {
        $iconError$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$68$lambda$67(MutableState $showEmojiSheet$delegate) {
        SoulSettingsScreen$lambda$32($showEmojiSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulSettingsScreen$lambda$70$lambda$69(MutableState $icon$delegate, MutableState $showEmojiSheet$delegate, String chosen) {
        Intrinsics.checkNotNullParameter(chosen, "chosen");
        $icon$delegate.setValue(chosen);
        SoulSettingsScreen$lambda$32($showEmojiSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SoulIconGlyph-53ZIcWk, reason: not valid java name */
    public static final void m12425SoulIconGlyph53ZIcWk(final String icon, final float sizeDp, final long emojiSp, Brush sparkleTint, Composer $composer, final int $changed, final int i) {
        Brush sparkleTint2;
        final Brush sparkleTint3;
        int $dirty;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer $composer3 = $composer.startRestartGroup(-1014064311);
        ComposerKt.sourceInformation($composer3, "C(SoulIconGlyph)P(1,2:c#ui.unit.Dp,0:c#ui.unit.TextUnit)524@23958L40:SoulSettingsScreen.kt#jsbuih");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(sizeDp) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(emojiSp) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty2 |= 3072;
            sparkleTint2 = sparkleTint;
        } else if (($changed & 3072) == 0) {
            sparkleTint2 = sparkleTint;
            $dirty2 |= $composer3.changed(sparkleTint2) ? 2048 : 1024;
        } else {
            sparkleTint2 = sparkleTint;
        }
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            $dirty = $dirty2;
        } else {
            Brush sparkleTint4 = i2 != 0 ? null : sparkleTint2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1014064311, $dirty2, -1, "com.openminis.app.ui.settings.SoulIconGlyph (SoulSettingsScreen.kt:523)");
            }
            $composer3.startReplaceGroup(60622625);
            ComposerKt.sourceInformation($composer3, "CC(remember):SoulSettingsScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SoulIcon.INSTANCE.decode(icon);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Bitmap bitmap = (Bitmap) it$iv;
            $composer3.endReplaceGroup();
            if (bitmap != null) {
                $composer3.startReplaceGroup(60637232);
                ComposerKt.sourceInformation($composer3, "531@24408L247");
                ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, sizeDp);
                float other$iv = Dp.m7946constructorimpl(sizeDp * 0.22f);
                ImageKt.m326Image5hnEew(imageBitmapAsImageBitmap, null, ClipKt.clip(modifierM887size3ABfNKs, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(other$iv)), null, null, 0.0f, null, 0, $composer3, 48, 248);
                $composer3.endReplaceGroup();
                $dirty = $dirty2;
                sparkleTint3 = sparkleTint4;
                $composer2 = $composer3;
            } else {
                Brush sparkleTint5 = sparkleTint4;
                if (icon.length() > 0) {
                    $composer3.startReplaceGroup(60645886);
                    ComposerKt.sourceInformation($composer3, "538@24685L37");
                    TextKt.m3225Text4IGK_g(icon, (Modifier) null, 0L, emojiSp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | (($dirty2 << 3) & 7168), 0, 131062);
                    $composer3.endReplaceGroup();
                    sparkleTint3 = sparkleTint5;
                    $dirty = $dirty2;
                    $composer2 = $composer3;
                } else {
                    int $dirty3 = $dirty2;
                    sparkleTint3 = sparkleTint5;
                    if (sparkleTint3 != null) {
                        $composer3.startReplaceGroup(1880230819);
                        ComposerKt.sourceInformation($composer3, "547@25104L55,548@25193L132,541@24882L454");
                        ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Filled.INSTANCE);
                        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                        Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, sizeDp);
                        $composer3.startReplaceGroup(60659312);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SoulSettingsScreen.kt#9igjgp");
                        Object it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SoulSettingsScreenKt.SoulIconGlyph_53ZIcWk$lambda$74$lambda$73((GraphicsLayerScope) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierM887size3ABfNKs2, (Function1) it$iv2);
                        $composer3.startReplaceGroup(60662237);
                        ComposerKt.sourceInformation($composer3, "CC(remember):SoulSettingsScreen.kt#9igjgp");
                        $dirty = $dirty3;
                        boolean invalid$iv2 = ($dirty & 7168) == 2048;
                        Object it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SoulSettingsScreenKt.SoulIconGlyph_53ZIcWk$lambda$76$lambda$75(sparkleTint3, (ContentDrawScope) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        $composer3.endReplaceGroup();
                        IconKt.m2682Iconww6aTOc(autoAwesome, (String) null, DrawModifierKt.drawWithContent(modifierGraphicsLayer, (Function1) it$iv3), jM5240getWhite0d7_KjU, $composer3, 3120, 0);
                        $composer3.endReplaceGroup();
                        $composer2 = $composer3;
                    } else {
                        $dirty = $dirty3;
                        $composer3.startReplaceGroup(60667284);
                        ComposerKt.sourceInformation($composer3, "553@25353L59");
                        $composer2 = $composer3;
                        TextKt.m3225Text4IGK_g(SoulMetadata.DISPLAY_EMOJI, (Modifier) null, 0L, emojiSp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty << 3) & 7168) | 6, 0, 131062);
                        $composer2.endReplaceGroup();
                    }
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            sparkleTint2 = sparkleTint3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Brush brush = sparkleTint2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SoulSettingsScreenKt.SoulIconGlyph_53ZIcWk$lambda$77(icon, sizeDp, emojiSp, brush, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulIconGlyph_53ZIcWk$lambda$74$lambda$73(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo5403setCompositingStrategyaDBOjCE(CompositingStrategy.INSTANCE.m5295getOffscreenNrFUSI());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SoulIconGlyph_53ZIcWk$lambda$76$lambda$75(Brush $sparkleTint, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        DrawScope.m5775drawRectAsUm42w$default(drawWithContent, $sparkleTint, 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m5142getSrcIn0nO6VwU(), 62, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulIconMenu(final boolean expanded, final boolean hasIcon, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1018160628);
        ComposerKt.sourceInformation($composer2, "C(SoulIconMenu)P(!2,4)566@25696L1132,566@25632L1196:SoulSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(expanded) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(hasIcon) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1018160628, $dirty2, -1, "com.openminis.app.ui.settings.SoulIconMenu (SoulSettingsScreen.kt:565)");
            }
            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(expanded, function0, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(48560495, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt.SoulIconMenu.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope DropdownMenu, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
                    ComposerKt.sourceInformation($composer3, "C567@25706L142,571@25857L709,589@26660L152:SoulSettingsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(48560495, $changed2, -1, "com.openminis.app.ui.settings.SoulIconMenu.<anonymous> (SoulSettingsScreen.kt:567)");
                        }
                        AndroidMenu_androidKt.DropdownMenuItem(ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12136getLambda17$app_githubDebug(), function1, null, null, null, false, null, null, null, $composer3, 6, TarConstants.XSTAR_MAGIC_OFFSET);
                        AndroidMenu_androidKt.DropdownMenuItem(ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12137getLambda18$app_githubDebug(), function2, null, null, null, false, null, null, null, $composer3, 6, TarConstants.XSTAR_MAGIC_OFFSET);
                        if (hasIcon) {
                            AndroidMenu_androidKt.DropdownMenuItem(ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12138getLambda19$app_githubDebug(), function3, null, null, null, false, null, null, null, $composer3, 6, TarConstants.XSTAR_MAGIC_OFFSET);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ($dirty2 & 14) | (($dirty2 >> 3) & 112), 48, 2044);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SoulSettingsScreenKt.SoulIconMenu$lambda$78(expanded, hasIcon, function0, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SoulEmojiPickerSheet(final String current, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-702327179);
        ComposerKt.sourceInformation($composer3, "C(SoulEmojiPickerSheet)608@27153L36,609@27241L3207,609@27194L3254:SoulSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(current) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-702327179, $dirty2, -1, "com.openminis.app.ui.settings.SoulEmojiPickerSheet (SoulSettingsScreen.kt:607)");
            }
            $composer3.startReplaceGroup(311214409);
            ComposerKt.sourceInformation($composer3, "CC(remember):SoulSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(current, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState draft$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(function0, null, null, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(2125160786, true, new AnonymousClass1(draft$delegate, function0, function1), $composer3, 54), $composer2, ($dirty2 >> 3) & 14, 384, 4094);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$82(current, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulEmojiPickerSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: SoulSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $draft$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function1<String, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(MutableState<String> mutableState, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.$draft$delegate = mutableState;
            this.$onDismiss = function0;
            this.$onPick = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C610@27251L3191:SoulSettingsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2125160786, $changed, -1, "com.openminis.app.ui.settings.SoulEmojiPickerSheet.<anonymous> (SoulSettingsScreen.kt:610)");
                }
                Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null);
                final MutableState<String> mutableState = this.$draft$delegate;
                Function0<Unit> function4 = this.$onDismiss;
                final Function1<String, Unit> function5 = this.$onPick;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                String str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                Composer $composer$iv = $composer;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u2413 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 630186154, "C617@27463L46,620@27633L11,616@27434L235,622@27682L30,630@28017L11,625@27801L478,638@28292L30,662@29300L30,668@29656L44,663@29343L541,674@29898L30,675@29941L491:SoulSettingsScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.soul_icon_emoji_title, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(17), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer$iv, 6);
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs($this$invoke_u24lambda_u2413.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), Dp.m7946constructorimpl(56)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getSurfaceVariant(), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                String str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function1 = constructor2;
                    $composer$iv.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                String str3 = "C72@3469L9:Box.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1933988581, "C633@28131L134:SoulSettingsScreen.kt#jsbuih");
                String strSoulEmojiPickerSheet$lambda$80 = SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$80(mutableState);
                if (strSoulEmojiPickerSheet$lambda$80.length() == 0) {
                    strSoulEmojiPickerSheet$lambda$80 = SoulMetadata.DISPLAY_EMOJI;
                }
                TextKt.m3225Text4IGK_g(strSoulEmojiPickerSheet$lambda$80, (Modifier) null, 0L, TextUnitKt.getSp(30), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 3072, 0, 131062);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer$iv, 6);
                $composer$iv.startReplaceGroup(-533832811);
                ComposerKt.sourceInformation($composer$iv, "*641@28405L821,659@29243L29");
                Iterable $this$forEach$iv = CollectionsKt.chunked(SoulIcon.INSTANCE.getSUGGESTED_EMOJI(), 8);
                int $i$f$forEach = 0;
                Iterator it = $this$forEach$iv.iterator();
                while (it.hasNext()) {
                    Object element$iv = it.next();
                    Iterable row = (List) element$iv;
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    int $i$f$forEach2 = $i$f$forEach;
                    Iterator it2 = it;
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv3 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    Modifier materialized$iv$iv4 = materialized$iv$iv;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function2 = constructor3;
                        $composer$iv.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer$iv.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer$iv);
                    Composer $composer$iv2 = $composer$iv;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    int i6 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int $changed2 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1970254569, "C:SoulSettingsScreen.kt#jsbuih");
                    $composer$iv.startReplaceGroup(-906274602);
                    ComposerKt.sourceInformation($composer$iv, "*654@29044L13,646@28618L568");
                    Iterable $this$forEach$iv3 = row;
                    int $i$f$forEach3 = 0;
                    for (Object element$iv2 : $this$forEach$iv3) {
                        Iterable $this$forEach$iv4 = $this$forEach$iv3;
                        final String e = (String) element$iv2;
                        int $i$f$forEach4 = $i$f$forEach3;
                        int $changed$iv$iv$iv4 = $changed$iv$iv$iv3;
                        int i7 = i6;
                        Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape());
                        $composer$iv.startReplaceGroup(-906266506);
                        ComposerKt.sourceInformation($composer$iv, "651@28878L11");
                        long primaryContainer = Intrinsics.areEqual(e, SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$80(mutableState)) ? MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getPrimaryContainer() : Color.INSTANCE.m5238getTransparent0d7_KjU();
                        $composer$iv.endReplaceGroup();
                        Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, primaryContainer, null, 2, null);
                        $composer$iv.startReplaceGroup(-882583283);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):SoulSettingsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer$iv.changed(e);
                        Object it$iv = $composer$iv.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulEmojiPickerSheet$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SoulSettingsScreenKt.AnonymousClass1.invoke$lambda$13$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(e, mutableState);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer$iv.endReplaceGroup();
                        Modifier modifier$iv4 = ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv);
                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                        Modifier materialized$iv$iv5 = materialized$iv$iv3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, str2);
                        String str4 = str2;
                        MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv4 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer$iv.getCurrentCompositionLocalMap();
                        int $changed3 = $changed2;
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                        Function0<Unit> function6 = function4;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            function3 = constructor4;
                            $composer$iv.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer$iv.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer$iv);
                        String str5 = str;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, str3);
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i9 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1613409092, "C656@29152L32:SoulSettingsScreen.kt#jsbuih");
                        TextKt.m3225Text4IGK_g(e, (Modifier) null, 0L, TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 3072, 0, 131062);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $this$forEach$iv3 = $this$forEach$iv4;
                        $i$f$forEach3 = $i$f$forEach4;
                        $changed$iv$iv$iv3 = $changed$iv$iv$iv4;
                        i6 = i7;
                        materialized$iv$iv3 = materialized$iv$iv5;
                        str2 = str4;
                        $changed2 = $changed3;
                        function4 = function6;
                        str = str5;
                        str3 = str3;
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer$iv, 6);
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    it = it2;
                    materialized$iv$iv = materialized$iv$iv4;
                    $composer$iv = $composer$iv2;
                    str3 = str3;
                }
                Composer $composer$iv3 = $composer$iv;
                Function0<Unit> function7 = function4;
                String str6 = str;
                $composer$iv.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer$iv, 6);
                String strSoulEmojiPickerSheet$lambda$81 = SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$80(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer$iv.startReplaceGroup(-533792593);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):SoulSettingsScreen.kt#9igjgp");
                Object it$iv2 = $composer$iv.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulEmojiPickerSheet$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SoulSettingsScreenKt.AnonymousClass1.invoke$lambda$13$lambda$9$lambda$8(mutableState, (String) obj);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer$iv.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strSoulEmojiPickerSheet$lambda$81, (Function1<? super String, Unit>) it$iv2, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12140getLambda20$app_githubDebug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer$iv, 1573296, 12582912, 0, 8257464);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer$iv, 6);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv5 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer$iv, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv5);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str6);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    $composer$iv.createNode(constructor5);
                } else {
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer$iv);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11 = ((48 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2413_u24lambda_u2412 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1932110353, "C676@30016L155,680@30231L17,679@30188L230:SoulSettingsScreen.kt#jsbuih");
                Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2412, Modifier.INSTANCE, 1.0f, false, 2, null);
                MinisButtonKt.MinisOutlinedButton(function7, modifier$iv$iv, false, null, null, null, null, null, null, ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12141getLambda21$app_githubDebug(), $composer$iv, LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
                boolean z = SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$80(mutableState).length() > 0;
                Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2412, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer$iv.startReplaceGroup(491869683);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):SoulSettingsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer$iv.changed(function5);
                Object it$iv3 = $composer$iv.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulEmojiPickerSheet$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SoulSettingsScreenKt.AnonymousClass1.invoke$lambda$13$lambda$12$lambda$11$lambda$10(function5, mutableState);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer$iv.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv3, modifierWeight$default, z, null, null, null, null, null, null, ComposableSingletons$SoulSettingsScreenKt.INSTANCE.m12142getLambda22$app_githubDebug(), $composer$iv, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(String $e, MutableState $draft$delegate) {
            SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$81($draft$delegate, $e);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$9$lambda$8(MutableState $draft$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$81($draft$delegate, SoulIcon.INSTANCE.normalizeEmojiInput(it));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$10(Function1 $onPick, MutableState $draft$delegate) {
            $onPick.invoke(SoulSettingsScreenKt.SoulEmojiPickerSheet$lambda$80($draft$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SoulEmojiPickerSheet$lambda$80(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoulEmojiPickerSheet$lambda$81(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    public static final String soulBodyCountTextAndroid(String body, Composer $composer, int $changed) {
        int count$iv;
        String strStringResource;
        boolean isCJK;
        $composer.startReplaceGroup(669260965);
        ComposerKt.sourceInformation($composer, "C(soulBodyCountTextAndroid):SoulSettingsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(669260965, $changed, -1, "com.openminis.app.ui.settings.soulBodyCountTextAndroid (SoulSettingsScreen.kt:693)");
        }
        String trimmed = StringsKt.trim((CharSequence) body).toString();
        $composer.startReplaceGroup(-1890718283);
        ComposerKt.sourceInformation($composer, "695@30827L40");
        if (trimmed.length() == 0) {
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.soul_count_zero, $composer, 0);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return strStringResource2;
        }
        $composer.endReplaceGroup();
        int cjk = 0;
        int total = 0;
        int i = 0;
        while (i < trimmed.length()) {
            int cp = trimmed.codePointAt(i);
            total++;
            if (19968 <= cp && cp < 40960) {
                isCJK = true;
            } else if (13312 <= cp && cp < 19904) {
                isCJK = true;
            } else if (12352 <= cp && cp < 12448) {
                isCJK = true;
            } else if (12448 <= cp && cp < 12544) {
                isCJK = true;
            } else if (44032 <= cp && cp < 55216) {
                isCJK = true;
            } else {
                isCJK = false;
            }
            if (isCJK) {
                cjk++;
            }
            i += Character.charCount(cp);
        }
        double ratio = total > 0 ? ((double) cjk) / ((double) total) : 0.0d;
        if (ratio > 0.3d) {
            $composer.startReplaceGroup(1517885143);
            ComposerKt.sourceInformation($composer, "714@31481L78");
            int chars = trimmed.codePointCount(0, trimmed.length());
            strStringResource = StringResources_androidKt.stringResource(R.string.soul_count_chars, new Object[]{Integer.valueOf(chars), Integer.valueOf(SoulStore.CHINESE_CHAR_LIMIT)}, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(1518046250);
            ComposerKt.sourceInformation($composer, "717@31656L78");
            Iterable $this$count$iv = new Regex("\\s+").split(trimmed, 0);
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    String it = (String) element$iv;
                    if ((it.length() > 0) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int words = count$iv;
            strStringResource = StringResources_androidKt.stringResource(R.string.soul_count_words, new Object[]{Integer.valueOf(words), 1000}, $composer, 0);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    public static final float getLANG_BUTTON_SIDE_PADDING() {
        return LANG_BUTTON_SIDE_PADDING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LangButtonLabel(final String label, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(520807874);
        ComposerKt.sourceInformation($composer3, "C(LangButtonLabel)726@31922L77:SoulSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(520807874, $dirty2, -1, "com.openminis.app.ui.settings.LangButtonLabel (SoulSettingsScreen.kt:725)");
            }
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, $dirty2 & 14, 3504, 116734);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SoulSettingsScreenKt.LangButtonLabel$lambda$84(label, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void LangPicker(final String lang, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Object element$iv;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function2;
        Pair it;
        Composer $composer2 = $composer.startRestartGroup(-279377109);
        ComposerKt.sourceInformation($composer2, "C(LangPicker)733@32170L39,734@32227L37,735@32282L37,738@32425L34,743@32736L1387:SoulSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(lang) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-279377109, $dirty, -1, "com.openminis.app.ui.settings.LangPicker (SoulSettingsScreen.kt:731)");
            }
            List options = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, StringResources_androidKt.stringResource(R.string.soul_lang_auto, $composer2, 0)), TuplesKt.to("zh", StringResources_androidKt.stringResource(R.string.soul_lang_zh, $composer2, 0)), TuplesKt.to("en", StringResources_androidKt.stringResource(R.string.soul_lang_en, $composer2, 0))});
            List $this$firstOrNull$iv = options;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (Pair) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getFirst(), lang));
            Pair pair = (Pair) element$iv;
            if (pair == null) {
                pair = (Pair) CollectionsKt.first(options);
            }
            Pair current = pair;
            $composer2.startReplaceGroup(-92042171);
            ComposerKt.sourceInformation($composer2, "CC(remember):SoulSettingsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState expanded$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1649866225, "C745@32814L40,747@32920L11,744@32789L240,755@33405L712:SoulSettingsScreen.kt#jsbuih");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.soul_field_lang, $composer2, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 0.0f, Dp.m7946constructorimpl(4), 6, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3120, 0, 131056);
            PaddingValues padding = PaddingKt.m829PaddingValuesYgX7TsA(LANG_BUTTON_SIDE_PADDING, Dp.m7946constructorimpl(8));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            int $changed$iv = 48;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor2;
                $composer2.createNode(function2);
            } else {
                function2 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((48 >> 6) & 112) | 6;
            RowScope $this$LangPicker_u24lambda_u2495_u24lambda_u2494 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -554543926, "C:SoulSettingsScreen.kt#jsbuih");
            $composer2.startReplaceGroup(-1264814255);
            ComposerKt.sourceInformation($composer2, "");
            List $this$forEach$iv = options;
            int $i$f$forEach = 0;
            for (Object element$iv2 : $this$forEach$iv) {
                Pair pair2 = (Pair) element$iv2;
                List options2 = options;
                final String key = (String) pair2.component1();
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final String label = (String) pair2.component2();
                int $i$f$forEach2 = $i$f$forEach;
                Pair current2 = current;
                if (Intrinsics.areEqual(key, current.getFirst())) {
                    $composer2.startReplaceGroup(-1657448934);
                    ComposerKt.sourceInformation($composer2, "759@33620L21,762@33771L26,758@33573L224");
                    $composer2.startReplaceGroup(-1438937451);
                    ComposerKt.sourceInformation($composer2, "CC(remember):SoulSettingsScreen.kt#9igjgp");
                    boolean invalid$iv = (($dirty & 112) == 32) | $composer2.changed(key);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SoulSettingsScreenKt.LangPicker$lambda$95$lambda$94$lambda$93$lambda$90$lambda$89(function1, key);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer2.endReplaceGroup();
                    MinisButtonKt.MinisButton((Function0) it$iv2, RowScope.weight$default($this$LangPicker_u24lambda_u2495_u24lambda_u2494, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, padding, null, ComposableLambdaKt.rememberComposableLambda(-723515823, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$LangPicker$1$1$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope MinisButton, Composer $composer3, int $changed2) {
                            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
                            ComposerKt.sourceInformation($composer3, "C762@33773L22:SoulSettingsScreen.kt#jsbuih");
                            if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-723515823, $changed2, -1, "com.openminis.app.ui.settings.LangPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SoulSettingsScreen.kt:762)");
                            }
                            SoulSettingsScreenKt.LangButtonLabel(label, $composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, 817889280, 380);
                    $composer2.endReplaceGroup();
                    $dirty = $dirty;
                } else {
                    $composer2.startReplaceGroup(-1657180846);
                    ComposerKt.sourceInformation($composer2, "765@33898L21,768@34049L26,764@33843L232");
                    $composer2.startReplaceGroup(-1438928555);
                    ComposerKt.sourceInformation($composer2, "CC(remember):SoulSettingsScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer2.changed(key) | (($dirty & 112) == 32);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SoulSettingsScreenKt.LangPicker$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91(function1, key);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    MinisButtonKt.MinisOutlinedButton((Function0) it$iv3, RowScope.weight$default($this$LangPicker_u24lambda_u2495_u24lambda_u2494, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, padding, null, ComposableLambdaKt.rememberComposableLambda(-413774298, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$LangPicker$1$1$1$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope MinisOutlinedButton, Composer $composer3, int $changed2) {
                            Intrinsics.checkNotNullParameter(MinisOutlinedButton, "$this$MinisOutlinedButton");
                            ComposerKt.sourceInformation($composer3, "C768@34051L22:SoulSettingsScreen.kt#jsbuih");
                            if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-413774298, $changed2, -1, "com.openminis.app.ui.settings.LangPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SoulSettingsScreen.kt:768)");
                            }
                            SoulSettingsScreenKt.LangButtonLabel(label, $composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, 817889280, 380);
                    $composer2.endReplaceGroup();
                }
                $changed$iv$iv$iv2 = $changed$iv$iv$iv2;
                materialized$iv$iv2 = materialized$iv$iv2;
                $dirty = $dirty;
                options = options2;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                current = current2;
                $changed$iv = $changed$iv;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LangPicker$lambda$87(expanded$delegate);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SoulSettingsScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SoulSettingsScreenKt.LangPicker$lambda$96(lang, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean LangPicker$lambda$87(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LangPicker$lambda$95$lambda$94$lambda$93$lambda$90$lambda$89(Function1 $onLangChange, String $key) {
        $onLangChange.invoke($key);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LangPicker$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91(Function1 $onLangChange, String $key) {
        $onLangChange.invoke($key);
        return Unit.INSTANCE;
    }
}
