package com.openminis.app.ui.chat;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.FileProvider;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.diagnostics.ContentDiag;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.components.MinisButtonKt;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LargeContentGuard.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0000\u001a+\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0001¢\u0006\u0002\u0010\u000e\u001a8\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0002\b\u0011H\u0001¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0001H\u0002\u001a \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"LARGE_MESSAGE_THRESHOLD_CHARS", "", "LARGE_MESSAGE_PREVIEW_CHARS", "STREAM_DEGRADE_CHARS", "shouldCollapse", "", "content", "", "isStreaming", "LargeContentBadge", "", "stableKey", "onExpand", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LargeContentGuard", "renderer", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DEGRADED_TAIL_CHARS", "DegradedStreamingTail", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "formatByteSize", "chars", "exportLargeContentToFile", "context", "Landroid/content/Context;", "app_githubDebug", "expanded"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class LargeContentGuardKt {
    private static final int DEGRADED_TAIL_CHARS = 4000;
    public static final int LARGE_MESSAGE_PREVIEW_CHARS = 8000;
    public static final int LARGE_MESSAGE_THRESHOLD_CHARS = 32000;
    public static final int STREAM_DEGRADE_CHARS = 8000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DegradedStreamingTail$lambda$28(String str, int i, Composer composer, int i2) {
        DegradedStreamingTail(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeContentBadge$lambda$8(String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        LargeContentBadge(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeContentGuard$lambda$11(String str, boolean z, String str2, Function2 function2, int i, Composer composer, int i2) {
        LargeContentGuard(str, z, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeContentGuard$lambda$17(String str, boolean z, String str2, Function2 function2, int i, Composer composer, int i2) {
        LargeContentGuard(str, z, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeContentGuard$lambda$25(String str, boolean z, String str2, Function2 function2, int i, Composer composer, int i2) {
        LargeContentGuard(str, z, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean shouldCollapse(String content, boolean isStreaming) {
        Intrinsics.checkNotNullParameter(content, "content");
        return !isStreaming && content.length() > 32000;
    }

    public static final void LargeContentBadge(final String content, final String stableKey, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(stableKey, "stableKey");
        Intrinsics.checkNotNullParameter(function0, "onExpand");
        Composer $composer2 = $composer.startRestartGroup(482150596);
        ComposerKt.sourceInformation($composer2, "C(LargeContentBadge)P(!1,2)87@3816L7,88@3844L59,95@4066L11,100@4273L11,90@3909L3504:LargeContentGuard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(stableKey) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(482150596, $dirty, -1, "com.openminis.app.ui.chat.LargeContentBadge (LargeContentGuard.kt:86)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            int length = content.length();
            $composer2.startReplaceGroup(1640564206);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(length);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = formatByteSize(content.length());
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            String sizeLabel = (String) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 1, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), Dp.constructor-impl(14), Dp.constructor-impl(10));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1584558738, "C107@4638L147,112@4862L10,113@4919L11,110@4794L177,116@4981L2426:LargeContentGuard.kt#6dln9g");
            $composer2.startReplaceGroup(-918718715);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            boolean invalid$iv2 = ($dirty & 14) == 4;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = StringsKt.take(content, 8000) + (content.length() > 8000 ? ToolTextTail.ELLIPSIS : "");
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            String preview = (String) it$iv2;
            $composer2.endReplaceGroup();
            TextKt.Text--4IGK_g(preview, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 63617259, "C122@5211L70,123@5321L10,124@5383L11,121@5182L301,129@5540L236,128@5497L807,151@6361L510,150@6318L1079:LargeContentGuard.kt#6dln9g");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_message_large_collapsed_title, new Object[]{sizeLabel}, $composer2, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelMedium(), $composer2, 48, 0, 65528);
            $composer2.startReplaceGroup(-1660506339);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            boolean invalid$iv3 = (($dirty & 112) == 32) | (($dirty & 14) == 4) | (($dirty & 896) == 256);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return LargeContentGuardKt.LargeContentBadge$lambda$7$lambda$6$lambda$3$lambda$2(stableKey, content, function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv3, PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(0)), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LargeContentGuardKt.INSTANCE.m431getLambda1$app_githubDebug(), $composer2, 805306416, 508);
            $composer2.startReplaceGroup(-1660479793);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(context) | (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object value$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || value$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return LargeContentGuardKt.LargeContentBadge$lambda$7$lambda$6$lambda$5$lambda$4(context, content, stableKey);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            }
            $composer2.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) value$iv4, PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(0)), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$LargeContentGuardKt.INSTANCE.m432getLambda2$app_githubDebug(), $composer2, 805306416, 508);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return LargeContentGuardKt.LargeContentBadge$lambda$8(content, stableKey, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeContentBadge$lambda$7$lambda$6$lambda$3$lambda$2(String $stableKey, String $content, Function0 $onExpand) {
        AppLogger.INSTANCE.info("LargeContentGuard", "expand requested key=" + $stableKey + " chars=" + $content.length());
        $onExpand.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeContentBadge$lambda$7$lambda$6$lambda$5$lambda$4(Context $context, String $content, String $stableKey) {
        String string;
        boolean ok = exportLargeContentToFile($context, $content, $stableKey);
        if (ok) {
            string = $context.getString(R.string.chat_message_large_export_ok);
        } else {
            string = $context.getString(R.string.chat_message_large_export_fail);
        }
        Toast.makeText($context, string, 0).show();
        return Unit.INSTANCE;
    }

    public static final void LargeContentGuard(final String content, final boolean isStreaming, final String stableKey, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(stableKey, "stableKey");
        Intrinsics.checkNotNullParameter(function2, "renderer");
        Composer $composer2 = $composer.startRestartGroup(-1050103285);
        ComposerKt.sourceInformation($composer2, "C(LargeContentGuard)P(!2,3)222@9862L45,280@12835L25,280@12807L53,283@12932L211:LargeContentGuard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isStreaming) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(stableKey) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1050103285, $dirty2, -1, "com.openminis.app.ui.chat.LargeContentGuard (LargeContentGuard.kt:196)");
            }
            $composer2.startReplaceGroup(-1941520222);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 896) == 256;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState wasDegraded = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1941517845);
            ComposerKt.sourceInformation($composer2, "229@10272L384,238@10669L30");
            if (isStreaming && content.length() > 8000) {
                wasDegraded.setValue(true);
                int length = content.length() / ContextTrimPlanner.SHRINK_CHARS;
                $composer2.startReplaceGroup(-1941506763);
                ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changed(length);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    ContentDiag.Summary s = ContentDiag.INSTANCE.summarize(content);
                    AppLogger.INSTANCE.info("Perf", "[Perf][ContentDiag] stream-degrade key=" + stableKey + " threshold=8000 " + s.asLogFields());
                    $composer2.updateRememberedValue(Unit.INSTANCE);
                }
                $composer2.endReplaceGroup();
                DegradedStreamingTail(content, $composer2, $dirty2 & 14);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return LargeContentGuardKt.LargeContentGuard$lambda$11(content, isStreaming, stableKey, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1941490157);
            ComposerKt.sourceInformation($composer2, "276@12754L10");
            if (!shouldCollapse(content, isStreaming)) {
                $composer2.startReplaceGroup(-1941475102);
                ComposerKt.sourceInformation($composer2, "251@11351L328");
                if (!isStreaming && ((Boolean) wasDegraded.getValue()).booleanValue()) {
                    wasDegraded.setValue(false);
                    int length2 = content.length();
                    $composer2.startReplaceGroup(-1941472291);
                    ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
                    boolean invalid$iv3 = (($dirty2 & 896) == 256) | $composer2.changed(length2);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        ContentDiag.Summary s2 = ContentDiag.INSTANCE.summarize(content);
                        AppLogger.INSTANCE.info("Perf", "[Perf][ContentDiag] stream-end-swap key=" + stableKey + " " + s2.asLogFields());
                        $composer2.updateRememberedValue(Unit.INSTANCE);
                    }
                    $composer2.endReplaceGroup();
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1941447913);
                ComposerKt.sourceInformation($composer2, "266@12205L74,267@12361L374,267@12317L418");
                if (content.length() >= 5000) {
                    $composer2.startReplaceGroup(-1941445217);
                    ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
                    boolean invalid$iv4 = ($dirty2 & 896) == 256;
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = StringsKt.substringBefore$default(StringsKt.substringAfter$default(stableKey, ':', (String) null, 2, (Object) null), ':', (String) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv4 = value$iv2;
                    }
                    final String msgId = (String) it$iv4;
                    $composer2.endReplaceGroup();
                    Integer numValueOf = Integer.valueOf(content.length());
                    $composer2.startReplaceGroup(-1941439925);
                    ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
                    boolean invalid$iv5 = $composer2.changed(msgId) | (($dirty2 & 14) == 4);
                    Object it$iv5 = $composer2.rememberedValue();
                    if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return LargeContentGuardKt.LargeContentGuard$lambda$16$lambda$15(msgId, content, (DisposableEffectScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv5 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    EffectsKt.DisposableEffect(stableKey, numValueOf, (Function1) it$iv5, $composer2, ($dirty2 >> 6) & 14);
                }
                $composer2.endReplaceGroup();
                function2.invoke($composer2, Integer.valueOf(($dirty2 >> 9) & 14));
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return LargeContentGuardKt.LargeContentGuard$lambda$17(content, isStreaming, stableKey, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            Object[] objArr = {stableKey};
            $composer2.startReplaceGroup(-1941425106);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return LargeContentGuardKt.LargeContentGuard$lambda$19$lambda$18();
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            $composer2.endReplaceGroup();
            final MutableState expanded$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv6, $composer2, 48);
            $composer2.startReplaceGroup(-1941421816);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            boolean invalid$iv6 = ($dirty2 & 896) == 256;
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                AppLogger.INSTANCE.info("LargeContentGuard", "collapse key=" + stableKey + " chars=" + content.length() + " threshold=32000");
                $composer2.updateRememberedValue(Unit.INSTANCE);
            }
            $composer2.endReplaceGroup();
            if (LargeContentGuard$lambda$20(expanded$delegate)) {
                $composer2.startReplaceGroup(-54310733);
                ComposerKt.sourceInformation($composer2, "292@13173L10");
                function2.invoke($composer2, Integer.valueOf(($dirty2 >> 9) & 14));
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-54275021);
                ComposerKt.sourceInformation($composer2, "297@13313L19,294@13205L138");
                $composer2.startReplaceGroup(-1941409816);
                ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
                boolean invalid$iv7 = $composer2.changed(expanded$delegate);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return LargeContentGuardKt.LargeContentGuard$lambda$24$lambda$23(expanded$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv8 = value$iv5;
                }
                $composer2.endReplaceGroup();
                LargeContentBadge(content, stableKey, (Function0) it$iv8, $composer2, ($dirty2 & 14) | (($dirty2 >> 3) & 112));
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return LargeContentGuardKt.LargeContentGuard$lambda$25(content, isStreaming, stableKey, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult LargeContentGuard$lambda$16$lambda$15(final String $msgId, String $content, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        ContentDiag.INSTANCE.setCurrentRender("", $msgId, ContentDiag.INSTANCE.summarize($content));
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$LargeContentGuard$lambda$16$lambda$15$$inlined$onDispose$1
            public void dispose() {
                ContentDiag.INSTANCE.clearCurrentRender($msgId);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState LargeContentGuard$lambda$19$lambda$18() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final boolean LargeContentGuard$lambda$20(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void LargeContentGuard$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeContentGuard$lambda$24$lambda$23(MutableState $expanded$delegate) {
        LargeContentGuard$lambda$21($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    private static final void DegradedStreamingTail(final String content, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        String str;
        Composer $composer2 = $composer.startRestartGroup(889256968);
        ComposerKt.sourceInformation($composer2, "C(DegradedStreamingTail)317@14062L200,317@14041L221,323@14267L371:LargeContentGuard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(content) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(889256968, $dirty, -1, "com.openminis.app.ui.chat.DegradedStreamingTail (LargeContentGuard.kt:316)");
            }
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1310464326);
            ComposerKt.sourceInformation($composer2, "CC(remember):LargeContentGuard.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new LargeContentGuardKt$DegradedStreamingTail$1$1(content, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv, $composer2, 6);
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1626947258, "C330@14543L10,331@14600L11,324@14320L312:LargeContentGuard.kt#6dln9g");
            if (content.length() > 4000) {
                str = ToolTextTail.ELLIPSIS + StringsKt.takeLast(content, 4000);
            } else {
                str = content;
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.LargeContentGuardKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return LargeContentGuardKt.DegradedStreamingTail$lambda$28(content, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String formatByteSize(int chars) {
        long bytes = chars;
        if (bytes >= 1000000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1000000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (bytes >= 1000) {
            return (bytes / 1000) + " KB";
        }
        return bytes + " B";
    }

    private static final boolean exportLargeContentToFile(Context context, String content, String stableKey) {
        try {
            File $this$exportLargeContentToFile_u24lambda_u2429 = new File(context.getCacheDir(), "large-messages");
            $this$exportLargeContentToFile_u24lambda_u2429.mkdirs();
            String safeKey = StringsKt.take(new Regex("[^A-Za-z0-9_.-]").replace(stableKey, "_"), 64);
            File file = new File($this$exportLargeContentToFile_u24lambda_u2429, "msg-" + safeKey + "-" + System.currentTimeMillis() + ".txt");
            FilesKt.writeText$default(file, content, (Charset) null, 2, (Object) null);
            String authority = context.getPackageName() + ".fileprovider";
            Uri uri = FileProvider.getUriForFile(context, authority, file);
            Intent send = new Intent("android.intent.action.SEND");
            send.setType(PastedMedia.MIME);
            send.putExtra("android.intent.extra.STREAM", uri);
            send.addFlags(1);
            send.addFlags(268435456);
            Intent chooser = Intent.createChooser(send, context.getString(R.string.chat_message_large_export));
            chooser.addFlags(268435456);
            context.startActivity(chooser);
            return true;
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning("LargeContentGuard", "export failed: " + t.getMessage());
            return false;
        }
    }
}
