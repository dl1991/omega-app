package com.openminis.app.ui.chat;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.SecureFlagPolicy;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopChoiceDialog.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0002\u0010\u000f\u001a9\u0010\u0010\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0003¢\u0006\u0002\u0010\u0015\u001a5\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"StopChoiceDialog", "", "summary", "Lcom/openminis/app/ui/chat/StopSummary;", "canStopToolOnly", "", "onDismiss", "Lkotlin/Function0;", "onToolOnly", "onStopAll", "title", "", "toolOnlyText", "stopAllText", "body", "(Lcom/openminis/app/ui/chat/StopSummary;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "StopActionSheet", "message", "actions", "", "Lcom/openminis/app/ui/chat/SheetAction;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "SheetButton", "label", "color", "Landroidx/compose/ui/graphics/Color;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "onClick", "SheetButton-3IgeMak", "(Ljava/lang/String;JLandroidx/compose/ui/text/font/FontWeight;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class StopChoiceDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetButton_3IgeMak$lambda$9(String str, long j, FontWeight fontWeight, Function0 function0, int i, Composer composer, int i2) {
        m700SheetButton3IgeMak(str, j, fontWeight, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StopActionSheet$lambda$7(String str, String str2, Function0 function0, List list, int i, Composer composer, int i2) {
        StopActionSheet(str, str2, function0, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StopChoiceDialog$lambda$5(StopSummary stopSummary, boolean z, Function0 function0, Function0 function1, Function0 function2, String str, String str2, String str3, String str4, int i, int i2, Composer composer, int i3) {
        StopChoiceDialog(stopSummary, z, function0, function1, function2, str, str2, str3, str4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void StopChoiceDialog(final StopSummary summary, final boolean canStopToolOnly, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, String title, String toolOnlyText, String stopAllText, String body, Composer $composer, final int $changed, final int i) {
        String str;
        String str2;
        String stopAllText2;
        String str3;
        String title2;
        String toolOnlyText2;
        int $dirty;
        String toolOnlyText3;
        String body2;
        String title3;
        int i2;
        String toolOnlyText4;
        String stopAllText3;
        String stopAllText4;
        String strStringResource;
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onToolOnly");
        Intrinsics.checkNotNullParameter(function2, "onStopAll");
        Composer $composer2 = $composer.startRestartGroup(1604815046);
        ComposerKt.sourceInformation($composer2, "C(StopChoiceDialog)P(6,1,2,4,3,7,8,5)100@4499L314:StopChoiceDialog.kt#6dln9g");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(summary) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(canStopToolOnly) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            if ((i & 32) == 0) {
                str = title;
                int i3 = $composer2.changed(str) ? 131072 : 65536;
                $dirty2 |= i3;
            } else {
                str = title;
            }
            $dirty2 |= i3;
        } else {
            str = title;
        }
        if ((1572864 & $changed) == 0) {
            if ((i & 64) == 0) {
                str2 = toolOnlyText;
                int i4 = $composer2.changed(str2) ? 1048576 : 524288;
                $dirty2 |= i4;
            } else {
                str2 = toolOnlyText;
            }
            $dirty2 |= i4;
        } else {
            str2 = toolOnlyText;
        }
        if ((12582912 & $changed) == 0) {
            if ((i & 128) == 0) {
                stopAllText2 = stopAllText;
                int i5 = $composer2.changed(stopAllText2) ? 8388608 : 4194304;
                $dirty2 |= i5;
            } else {
                stopAllText2 = stopAllText;
            }
            $dirty2 |= i5;
        } else {
            stopAllText2 = stopAllText;
        }
        int i6 = i & 256;
        if (i6 != 0) {
            $dirty2 |= 100663296;
            str3 = body;
        } else if ((100663296 & $changed) == 0) {
            str3 = body;
            $dirty2 |= $composer2.changed(str3) ? 67108864 : 33554432;
        } else {
            str3 = body;
        }
        if ((38347923 & $dirty2) == 38347922 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            stopAllText4 = str;
            toolOnlyText4 = str2;
            stopAllText3 = stopAllText2;
            body2 = str3;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "65@2902L47,66@2978L51,67@3057L45");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if ((i & 32) != 0) {
                    title2 = StringResources_androidKt.stringResource(R.string.chat_stop_choice_title, $composer2, 0);
                    $dirty2 &= -458753;
                } else {
                    title2 = str;
                }
                if ((i & 64) != 0) {
                    toolOnlyText2 = StringResources_androidKt.stringResource(R.string.chat_stop_choice_tool_only, $composer2, 0);
                    $dirty2 &= -3670017;
                } else {
                    toolOnlyText2 = str2;
                }
                if ((i & 128) != 0) {
                    $dirty2 &= -29360129;
                    stopAllText2 = StringResources_androidKt.stringResource(R.string.chat_stop_choice_all, $composer2, 0);
                }
                if (i6 != 0) {
                    title3 = title2;
                    toolOnlyText3 = toolOnlyText2;
                    body2 = null;
                    $dirty = $dirty2;
                } else {
                    $dirty = $dirty2;
                    toolOnlyText3 = toolOnlyText2;
                    body2 = str3;
                    title3 = title2;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 32) != 0) {
                    $dirty2 &= -458753;
                }
                if ((i & 64) != 0) {
                    $dirty2 &= -3670017;
                }
                if ((i & 128) != 0) {
                    toolOnlyText3 = str2;
                    body2 = str3;
                    $dirty = (-29360129) & $dirty2;
                    title3 = str;
                } else {
                    toolOnlyText3 = str2;
                    body2 = str3;
                    $dirty = $dirty2;
                    title3 = str;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1604815046, $dirty, -1, "com.openminis.app.ui.chat.StopChoiceDialog (StopChoiceDialog.kt:69)");
            }
            $composer2.startReplaceGroup(1516548964);
            ComposerKt.sourceInformation($composer2, "");
            List $this$StopChoiceDialog_u24lambda_u240 = CollectionsKt.createListBuilder();
            $composer2.startReplaceGroup(1516549034);
            ComposerKt.sourceInformation($composer2, "");
            if (canStopToolOnly) {
                if (summary.getRunningTools().isEmpty()) {
                    $composer2.startReplaceGroup(2084677319);
                    ComposerKt.sourceInformation($composer2, "74@3284L55");
                    strStringResource = StringResources_androidKt.stringResource(R.string.chat_stop_choice_current_reply, $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(2084779123);
                    ComposerKt.sourceInformation($composer2, "76@3385L107");
                    strStringResource = StringResources_androidKt.stringResource(R.string.chat_stop_choice_current_tools, new Object[]{CollectionsKt.joinToString$default(CollectionsKt.distinct(summary.getRunningTools()), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)}, $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $this$StopChoiceDialog_u24lambda_u240.add(strStringResource);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1516560810);
            ComposerKt.sourceInformation($composer2, "81@3596L110");
            if (summary.getSubAgentsRunning() > 0) {
                $this$StopChoiceDialog_u24lambda_u240.add(StringResources_androidKt.pluralStringResource(R.plurals.chat_stop_choice_subagents, summary.getSubAgentsRunning(), new Object[]{Integer.valueOf(summary.getSubAgentsRunning())}, $composer2, 0));
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1516566638);
            ComposerKt.sourceInformation($composer2, "84@3777L115");
            if (summary.getSubAgentsQueued() > 0) {
                $this$StopChoiceDialog_u24lambda_u240.add(StringResources_androidKt.pluralStringResource(R.plurals.chat_stop_choice_subagents_queued, summary.getSubAgentsQueued(), new Object[]{Integer.valueOf(summary.getSubAgentsQueued())}, $composer2, 0));
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1516572580);
            ComposerKt.sourceInformation($composer2, "87@3962L106");
            if (summary.getScheduledTasks() > 0) {
                $this$StopChoiceDialog_u24lambda_u240.add(StringResources_androidKt.pluralStringResource(R.plurals.chat_stop_choice_scheduled, summary.getScheduledTasks(), new Object[]{Integer.valueOf(summary.getScheduledTasks())}, $composer2, 0));
            }
            $composer2.endReplaceGroup();
            List lines = CollectionsKt.build($this$StopChoiceDialog_u24lambda_u240);
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1516578701);
            ComposerKt.sourceInformation($composer2, "*92@4220L52");
            List $this$StopChoiceDialog_u24lambda_u241 = CollectionsKt.createListBuilder();
            $composer2.startReplaceGroup(1516579249);
            ComposerKt.sourceInformation($composer2, "91@4148L58");
            if (canStopToolOnly) {
                i2 = 0;
                $this$StopChoiceDialog_u24lambda_u241.add(StringResources_androidKt.stringResource(R.string.chat_stop_choice_tool_only_footer, $composer2, 0));
            } else {
                i2 = 0;
            }
            $composer2.endReplaceGroup();
            $this$StopChoiceDialog_u24lambda_u241.add(StringResources_androidKt.stringResource(R.string.chat_stop_choice_all_footer, $composer2, i2));
            List listBuild = CollectionsKt.build($this$StopChoiceDialog_u24lambda_u241);
            $composer2.endReplaceGroup();
            String footer = CollectionsKt.joinToString$default(listBuild, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            StringBuilder $this$StopChoiceDialog_u24lambda_u243 = new StringBuilder();
            if (body2 != null) {
                String it = body2;
                $this$StopChoiceDialog_u24lambda_u243.append(it).append("\n\n");
            }
            $this$StopChoiceDialog_u24lambda_u243.append(CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            if (!lines.isEmpty()) {
                $this$StopChoiceDialog_u24lambda_u243.append("\n\n");
            }
            $this$StopChoiceDialog_u24lambda_u243.append(footer);
            String message = $this$StopChoiceDialog_u24lambda_u243.toString();
            List $this$StopChoiceDialog_u24lambda_u244 = CollectionsKt.createListBuilder();
            if (canStopToolOnly) {
                $this$StopChoiceDialog_u24lambda_u244.add(new SheetAction(toolOnlyText3, false, function1));
            }
            $this$StopChoiceDialog_u24lambda_u244.add(new SheetAction(stopAllText2, true, function2));
            Unit unit = Unit.INSTANCE;
            String stopAllText5 = stopAllText2;
            toolOnlyText4 = toolOnlyText3;
            StopActionSheet(title3, message, function0, CollectionsKt.build($this$StopChoiceDialog_u24lambda_u244), $composer2, (($dirty >> 15) & 14) | ($dirty & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            stopAllText3 = stopAllText5;
            stopAllText4 = title3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str4 = stopAllText4;
            final String str5 = toolOnlyText4;
            final String str6 = stopAllText3;
            final String str7 = body2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StopChoiceDialogKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return StopChoiceDialogKt.StopChoiceDialog$lambda$5(summary, canStopToolOnly, function0, function1, function2, str4, str5, str6, str7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void StopActionSheet(final String title, final String message, final Function0<Unit> function0, final List<SheetAction> list, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(200361170);
        ComposerKt.sourceInformation($composer2, "C(StopActionSheet)P(3,1,2)120@5073L10,126@5497L10,128@5607L39,133@5808L3466,130@5652L3622:StopChoiceDialog.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(message) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(200361170, $dirty, -1, "com.openminis.app.ui.chat.StopActionSheet (StopChoiceDialog.kt:119)");
            }
            boolean dark = ChatColorsKt.getChatColors($composer2, 0).isDark();
            long card = ColorKt.Color(dark ? 4281084974L : 4294572537L);
            long accent = OmegaTokens.INSTANCE.getAccent-0d7_KjU();
            long red = OmegaTokens.INSTANCE.getBad-0d7_KjU();
            long hairline = ChatColorsKt.getChatColors($composer2, 0).getSeparator-0d7_KjU();
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM());
            $composer2.startReplaceGroup(921384732);
            ComposerKt.sourceInformation($composer2, "CC(remember):StopChoiceDialog.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableInteractionSource noRipple = (MutableInteractionSource) it$iv;
            $composer2.endReplaceGroup();
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, (SecureFlagPolicy) null, false, false, (String) null, 39, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1566912859, true, new AnonymousClass1(noRipple, function0, shape, card, list, hairline, red, accent, title, message), $composer2, 54), $composer2, (($dirty >> 6) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StopChoiceDialogKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return StopChoiceDialogKt.StopActionSheet$lambda$7(title, message, function0, list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StopChoiceDialogKt$StopActionSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: StopChoiceDialog.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ long $accent;
        final /* synthetic */ List<SheetAction> $actions;
        final /* synthetic */ long $card;
        final /* synthetic */ long $hairline;
        final /* synthetic */ String $message;
        final /* synthetic */ MutableInteractionSource $noRipple;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ long $red;
        final /* synthetic */ RoundedCornerShape $shape;
        final /* synthetic */ String $title;

        AnonymousClass1(MutableInteractionSource mutableInteractionSource, Function0<Unit> function0, RoundedCornerShape roundedCornerShape, long j, List<SheetAction> list, long j2, long j3, long j4, String str, String str2) {
            this.$noRipple = mutableInteractionSource;
            this.$onDismiss = function0;
            this.$shape = roundedCornerShape;
            this.$card = j;
            this.$actions = list;
            this.$hairline = j2;
            this.$red = j3;
            this.$accent = j4;
            this.$title = str;
            this.$message = str2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            ComposerKt.sourceInformation($composer, "C136@5946L3322:StopChoiceDialog.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1566912859, $changed, -1, "com.openminis.app.ui.chat.StopActionSheet.<anonymous> (StopChoiceDialog.kt:136)");
                }
                Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), this.$noRipple, (Indication) null, false, (String) null, (Role) null, this.$onDismiss, 28, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
                MutableInteractionSource mutableInteractionSource = this.$noRipple;
                Shape shape = this.$shape;
                long j = this.$card;
                List<SheetAction> list = this.$actions;
                long j2 = this.$hairline;
                long j3 = this.$red;
                long j4 = this.$accent;
                String str = this.$title;
                String str2 = this.$message;
                Function0<Unit> function0 = this.$onDismiss;
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv4);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1996157781, "C150@6622L2,142@6191L3067:StopChoiceDialog.kt#6dln9g");
                Modifier modifier = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(480), 1, (Object) null), 0.0f, 1, (Object) null))), Dp.constructor-impl(8), Dp.constructor-impl(8));
                $composer.startReplaceGroup(-351239083);
                ComposerKt.sourceInformation($composer, "CC(remember):StopChoiceDialog.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.StopChoiceDialogKt$StopActionSheet$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv$iv = ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource, (Indication) null, false, (String) null, (Role) null, (Function0) it$iv, 28, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i4 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u248_u24lambda_u247 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1664198165, "C158@7126L1862,198@9005L29,199@9051L193:StopChoiceDialog.kt#6dln9g");
                Shape shape2 = shape;
                Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default($this$invoke_u24lambda_u248_u24lambda_u247.weight(Modifier.Companion, 1.0f, false), 0.0f, 1, (Object) null), shape2), j, (Shape) null, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv6;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv6;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i6 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u245 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1119737312, "C169@7606L21,165@7384L1246:StopChoiceDialog.kt#6dln9g");
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default($this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u245.weight(Modifier.Companion, 1.0f, false), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(14));
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv7;
                    $composer.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv7;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i8 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -807050200, "C177@8021L10,173@7829L301:StopChoiceDialog.kt#6dln9g");
                TextKt.Text--4IGK_g(str, (Modifier) null, ChatColorsKt.getChatColors($composer, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 130514);
                $composer.startReplaceGroup(528165557);
                ComposerKt.sourceInformation($composer, "181@8211L29,186@8465L10,182@8269L313");
                if (str2.length() > 0) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                    TextKt.Text--4IGK_g(str2, (Modifier) null, ChatColorsKt.getChatColors($composer, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), TextUnitKt.getSp(17), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 129522);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(1626486704);
                ComposerKt.sourceInformation($composer, "*192@8701L64,193@8876L72,193@8790L158");
                for (final SheetAction action : list) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl((float) 0.5d)), j2, (Shape) null, 2, (Object) null), $composer, 0);
                    String label = action.getLabel();
                    long j5 = action.getDestructive() ? j3 : j4;
                    FontWeight normal = FontWeight.Companion.getNormal();
                    $composer.startReplaceGroup(1626493657);
                    ComposerKt.sourceInformation($composer, "CC(remember):StopChoiceDialog.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(action);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.StopChoiceDialogKt$StopActionSheet$1$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return StopChoiceDialogKt.AnonymousClass1.invoke$lambda$8$lambda$7$lambda$5$lambda$4$lambda$3(action);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    StopChoiceDialogKt.m700SheetButton3IgeMak(label, j5, normal, (Function0) it$iv2, $composer, 384);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), shape2), j, (Shape) null, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv8);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1118039938, "C200@9154L31,200@9142L84:StopChoiceDialog.kt#6dln9g");
                StopChoiceDialogKt.m700SheetButton3IgeMak(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), j4, FontWeight.Companion.getSemiBold(), function0, $composer, 384);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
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
        public static final Unit invoke$lambda$8$lambda$7$lambda$5$lambda$4$lambda$3(SheetAction $action) {
            $action.getOnClick().invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: SheetButton-3IgeMak, reason: not valid java name */
    public static final void m700SheetButton3IgeMak(final String label, final long color, final FontWeight weight, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(585008643);
        ComposerKt.sourceInformation($composer2, "C(SheetButton)P(1,0:c#ui.graphics.Color,3)209@9390L438:StopChoiceDialog.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(weight) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(585008643, $dirty, -1, "com.openminis.app.ui.chat.SheetButton (StopChoiceDialog.kt:208)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -564825480, "C217@9649L173:StopChoiceDialog.kt#6dln9g");
            TextKt.Text--4IGK_g(label, (Modifier) null, color, TextUnitKt.getSp(19), (FontStyle) null, weight, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, ($dirty & 14) | 3072 | (($dirty << 3) & 896) | (($dirty << 9) & 458752), 0, 130514);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean propagateMinConstraints$iv = ComposerKt.isTraceInProgress();
            if (propagateMinConstraints$iv) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.StopChoiceDialogKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return StopChoiceDialogKt.SheetButton_3IgeMak$lambda$9(label, color, weight, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
