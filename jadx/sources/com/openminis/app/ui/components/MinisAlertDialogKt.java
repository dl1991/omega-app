package com.openminis.app.ui.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MinisAlertDialog.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0095\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"MinisAlertDialog", "", "onDismissRequest", "Lkotlin/Function0;", ChatSearchUnits.TITLE, "", "confirmText", "onConfirm", "text", "dismissText", "isDestructive", "", "onDismiss", "neutralText", "onNeutral", "neutralColor", "Landroidx/compose/ui/graphics/Color;", "MinisAlertDialog-dbPd8LY", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;III)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MinisAlertDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisAlertDialog_dbPd8LY$lambda$0(Function0 function0, String str, String str2, Function0 function1, String str3, String str4, boolean z, Function0 function2, String str5, Function0 function3, Color color, int i, int i2, int i3, Composer composer, int i4) {
        m11113MinisAlertDialogdbPd8LY(function0, str, str2, function1, str3, str4, z, function2, str5, function3, color, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MinisAlertDialog-dbPd8LY, reason: not valid java name */
    public static final void m11113MinisAlertDialogdbPd8LY(final Function0<Unit> onDismissRequest, final String title, final String confirmText, final Function0<Unit> onConfirm, String text, String dismissText, boolean isDestructive, Function0<Unit> function0, String neutralText, Function0<Unit> function1, Color neutralColor, Composer $composer, final int $changed, final int $changed1, final int i) {
        String dismissText2;
        Function0<Unit> function2;
        Color neutralColor2;
        Function0<Unit> function3;
        String text2;
        String neutralText2;
        String dismissText3;
        boolean isDestructive2;
        Function0<Unit> function4;
        int $dirty;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Composer $composer3 = $composer.startRestartGroup(-471174852);
        ComposerKt.sourceInformation($composer3, "C(MinisAlertDialog)P(7,10!1,5,9!2,6,4,8,3:c#ui.graphics.Color)62@2675L3012,59@2520L3167:MinisAlertDialog.kt#dpus3e");
        int $dirty2 = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(onDismissRequest) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(title) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(confirmText) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(onConfirm) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer3.changed(text) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= ((i & 32) == 0 && $composer3.changed(dismissText)) ? 131072 : 65536;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer3.changed(isDestructive) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty2 |= ((i & 128) == 0 && $composer3.changedInstance(function0)) ? 8388608 : 4194304;
        }
        int i4 = i & 256;
        if (i4 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(neutralText) ? 67108864 : 33554432;
        }
        int i5 = i & 512;
        if (i5 != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 536870912 : 268435456;
        }
        int i6 = i & 1024;
        if (i6 != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(neutralColor) ? 4 : 2;
        }
        if (($dirty2 & 306783379) == 306783378 && ($dirty1 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            text2 = text;
            dismissText3 = dismissText;
            isDestructive2 = isDestructive;
            function4 = function0;
            neutralText2 = neutralText;
            function3 = function1;
            neutralColor2 = neutralColor;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "39@1580L31");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                String text3 = i2 != 0 ? null : text;
                if ((i & 32) != 0) {
                    dismissText2 = StringResources_androidKt.stringResource(R.string.cancel, $composer3, 0);
                    $dirty2 &= -458753;
                } else {
                    dismissText2 = dismissText;
                }
                boolean isDestructive3 = i3 != 0 ? false : isDestructive;
                if ((i & 128) != 0) {
                    function2 = onDismissRequest;
                    $dirty2 &= -29360129;
                } else {
                    function2 = function0;
                }
                String neutralText3 = i4 != 0 ? null : neutralText;
                Function0<Unit> function5 = i5 != 0 ? null : function1;
                if (i6 != 0) {
                    function3 = function5;
                    text2 = text3;
                    neutralColor2 = null;
                    neutralText2 = neutralText3;
                    dismissText3 = dismissText2;
                    isDestructive2 = isDestructive3;
                    function4 = function2;
                    $dirty = $dirty2;
                } else {
                    neutralColor2 = neutralColor;
                    function3 = function5;
                    text2 = text3;
                    neutralText2 = neutralText3;
                    dismissText3 = dismissText2;
                    isDestructive2 = isDestructive3;
                    function4 = function2;
                    $dirty = $dirty2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 32) != 0) {
                    $dirty2 &= -458753;
                }
                if ((i & 128) != 0) {
                    text2 = text;
                    dismissText3 = dismissText;
                    isDestructive2 = isDestructive;
                    function4 = function0;
                    neutralText2 = neutralText;
                    function3 = function1;
                    neutralColor2 = neutralColor;
                    $dirty = $dirty2 & (-29360129);
                } else {
                    text2 = text;
                    dismissText3 = dismissText;
                    isDestructive2 = isDestructive;
                    function4 = function0;
                    neutralText2 = neutralText;
                    function3 = function1;
                    neutralColor2 = neutralColor;
                    $dirty = $dirty2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-471174852, $dirty, $dirty1, "com.openminis.app.ui.components.MinisAlertDialog (MinisAlertDialog.kt:58)");
            }
            final String str = text2;
            final boolean z = isDestructive2;
            final String str2 = neutralText2;
            final Function0<Unit> function6 = function3;
            final Function0<Unit> function7 = function4;
            int $dirty3 = $dirty;
            final String str3 = dismissText3;
            $composer2 = $composer3;
            final Color color = neutralColor2;
            AndroidDialog_androidKt.Dialog(onDismissRequest, new DialogProperties(true, true, false, 4, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1830491155, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$MinisAlertDialog$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C65@2803L11,67@2869L2812,63@2685L2996:MinisAlertDialog.kt#dpus3e");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1830491155, $changed2, -1, "com.openminis.app.ui.components.MinisAlertDialog.<anonymous> (MinisAlertDialog.kt:63)");
                        }
                        RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
                        long surface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getSurface();
                        float fM7946constructorimpl = Dp.m7946constructorimpl(6);
                        final String str4 = title;
                        final String str5 = str;
                        final boolean z2 = z;
                        final String str6 = str2;
                        final Function0<Unit> function8 = function6;
                        final Function0<Unit> function9 = function7;
                        final Function0<Unit> function10 = onConfirm;
                        final String str7 = str3;
                        final String str8 = confirmText;
                        final Color color2 = color;
                        SurfaceKt.m3075SurfaceT9BRK9s(null, roundedCornerShapeM1200RoundedCornerShape0680j_4, surface, 0L, fM7946constructorimpl, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-429934610, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$MinisAlertDialog$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                Function0<ComposeUiNode> function11;
                                Composer $composer6;
                                int i7;
                                final long confirmColor;
                                Function0<ComposeUiNode> function12;
                                Function0<ComposeUiNode> function13;
                                ComposerKt.sourceInformation($composer5, "C68@2883L2788:MinisAlertDialog.kt#dpus3e");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-429934610, $changed3, -1, "com.openminis.app.ui.components.MinisAlertDialog.<anonymous>.<anonymous> (MinisAlertDialog.kt:68)");
                                }
                                Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                String str9 = str4;
                                String str10 = str5;
                                boolean z3 = z2;
                                final String str11 = str6;
                                Function0<Unit> function14 = function8;
                                Function0<Unit> function15 = function9;
                                Function0<Unit> function16 = function10;
                                final String str12 = str7;
                                final String str13 = str8;
                                final Color color3 = color2;
                                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                int $changed$iv$iv = (6 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                                CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer5.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer5.startReusableNode();
                                if ($composer5.getInserting()) {
                                    function11 = constructor;
                                    $composer5.createNode(function11);
                                } else {
                                    function11 = constructor;
                                    $composer5.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i8 = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i9 = ((6 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer5, 32615473, "C71@3026L10,72@3091L11,69@2944L277,84@3656L41:MinisAlertDialog.kt#dpus3e");
                                TextStyle titleLarge = MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getTitleLarge();
                                TextKt.m3225Text4IGK_g(str9, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(24), 0.0f, 8, null), MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, titleLarge, $composer5, 0, 0, 65528);
                                $composer5.startReplaceGroup(-2077150774);
                                ComposerKt.sourceInformation($composer5, "76@3278L40,79@3428L10,80@3497L11,77@3339L282");
                                if (str10 != null) {
                                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodyMedium();
                                    i7 = 6;
                                    $composer6 = $composer5;
                                    TextKt.m3225Text4IGK_g(str10, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(24), 0.0f, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, $composer6, 48, 0, 65528);
                                } else {
                                    $composer6 = $composer5;
                                    i7 = 6;
                                }
                                $composer6.endReplaceGroup();
                                Composer $composer7 = $composer6;
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer7, i7);
                                if (z3) {
                                    $composer7.startReplaceGroup(33335106);
                                    ComposerKt.sourceInformation($composer7, "86@3788L11");
                                    confirmColor = MaterialTheme.INSTANCE.getColorScheme($composer7, MaterialTheme.$stable).getError();
                                    $composer7.endReplaceGroup();
                                } else {
                                    $composer7.startReplaceGroup(33411552);
                                    ComposerKt.sourceInformation($composer7, "88@3865L11");
                                    confirmColor = MaterialTheme.INSTANCE.getColorScheme($composer7, MaterialTheme.$stable).getPrimary();
                                    $composer7.endReplaceGroup();
                                }
                                if (str11 == null || function14 == null) {
                                    $composer7.startReplaceGroup(34569185);
                                    ComposerKt.sourceInformation($composer7, "111@4999L640");
                                    Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(8));
                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
                                    ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer7, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                    int $changed$iv$iv2 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer7.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer7, modifier$iv$iv);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer7.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer7.startReusableNode();
                                    if ($composer7.getInserting()) {
                                        function12 = constructor2;
                                        $composer7.createNode(function12);
                                    } else {
                                        function12 = constructor2;
                                        $composer7.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer7);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    int i11 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer7, 1655152665, "C117@5316L73,117@5279L110,120@5414L39,121@5515L102,121@5478L139:MinisAlertDialog.kt#dpus3e");
                                    MinisButtonKt.MinisTextButton(function15, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1322124890, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$MinisAlertDialog$1$1$1$2$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                            invoke(rowScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope MinisTextButton, Composer $composer8, int $changed4) {
                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                            ComposerKt.sourceInformation($composer8, "C118@5346L17:MinisAlertDialog.kt#dpus3e");
                                            if (($changed4 & 17) == 16 && $composer8.getSkipping()) {
                                                $composer8.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1322124890, $changed4, -1, "com.openminis.app.ui.components.MinisAlertDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisAlertDialog.kt:118)");
                                            }
                                            TextKt.m3225Text4IGK_g(str12, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 0, 0, 131070);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer7, 54), $composer7, LZMA2Options.DICT_SIZE_MAX, 510);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer7, 6);
                                    MinisButtonKt.MinisTextButton(function16, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(877406211, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$MinisAlertDialog$1$1$1$2$2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                            invoke(rowScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope MinisTextButton, Composer $composer8, int $changed4) {
                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                            ComposerKt.sourceInformation($composer8, "C122@5545L46:MinisAlertDialog.kt#dpus3e");
                                            if (($changed4 & 17) == 16 && $composer8.getSkipping()) {
                                                $composer8.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(877406211, $changed4, -1, "com.openminis.app.ui.components.MinisAlertDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisAlertDialog.kt:122)");
                                            }
                                            TextKt.m3225Text4IGK_g(str13, (Modifier) null, confirmColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 0, 0, 131066);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer7, 54), $composer7, LZMA2Options.DICT_SIZE_MAX, 510);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endReplaceGroup();
                                } else {
                                    $composer7.startReplaceGroup(33575387);
                                    ComposerKt.sourceInformation($composer7, "94@4198L755");
                                    Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(8));
                                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getEnd();
                                    ComposerKt.sourceInformationMarkerStart($composer7, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer7, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv3 = (390 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
                                    CompositionLocalMap localMap$iv$iv3 = $composer7.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer7, modifier$iv2);
                                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer7.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer7.startReusableNode();
                                    if ($composer7.getInserting()) {
                                        function13 = constructor3;
                                        $composer7.createNode(function13);
                                    } else {
                                        function13 = constructor3;
                                        $composer7.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer7);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer7, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                    int i13 = ((390 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer7, 1654360677, "C100@4514L73,100@4477L110,103@4649L102,103@4612L139,106@4813L118,106@4776L155:MinisAlertDialog.kt#dpus3e");
                                    MinisButtonKt.MinisTextButton(function15, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(711856177, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$MinisAlertDialog$1$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                            invoke(rowScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope MinisTextButton, Composer $composer8, int $changed4) {
                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                            ComposerKt.sourceInformation($composer8, "C101@4544L17:MinisAlertDialog.kt#dpus3e");
                                            if (($changed4 & 17) == 16 && $composer8.getSkipping()) {
                                                $composer8.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(711856177, $changed4, -1, "com.openminis.app.ui.components.MinisAlertDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisAlertDialog.kt:101)");
                                            }
                                            TextKt.m3225Text4IGK_g(str12, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 0, 0, 131070);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer7, 54), $composer7, LZMA2Options.DICT_SIZE_MAX, 510);
                                    MinisButtonKt.MinisTextButton(function16, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1701345498, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$MinisAlertDialog$1$1$1$1$2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                            invoke(rowScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope MinisTextButton, Composer $composer8, int $changed4) {
                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                            ComposerKt.sourceInformation($composer8, "C104@4679L46:MinisAlertDialog.kt#dpus3e");
                                            if (($changed4 & 17) == 16 && $composer8.getSkipping()) {
                                                $composer8.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1701345498, $changed4, -1, "com.openminis.app.ui.components.MinisAlertDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisAlertDialog.kt:104)");
                                            }
                                            TextKt.m3225Text4IGK_g(str13, (Modifier) null, confirmColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 0, 0, 131066);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer7, 54), $composer7, LZMA2Options.DICT_SIZE_MAX, 510);
                                    MinisButtonKt.MinisTextButton(function14, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(669884281, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$MinisAlertDialog$1$1$1$1$3
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                            invoke(rowScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope MinisTextButton, Composer $composer8, int $changed4) {
                                            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
                                            ComposerKt.sourceInformation($composer8, "C107@4843L62:MinisAlertDialog.kt#dpus3e");
                                            if (($changed4 & 17) == 16 && $composer8.getSkipping()) {
                                                $composer8.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(669884281, $changed4, -1, "com.openminis.app.ui.components.MinisAlertDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisAlertDialog.kt:107)");
                                            }
                                            String str14 = str11;
                                            Color color4 = color3;
                                            TextKt.m3225Text4IGK_g(str14, (Modifier) null, color4 != null ? color4.m5213unboximpl() : confirmColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer8, 0, 0, 131066);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer7, 54), $composer7, LZMA2Options.DICT_SIZE_MAX, 510);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    ComposerKt.sourceInformationMarkerEnd($composer7);
                                    $composer7.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer7);
                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                $composer5.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54), $composer4, 12607488, 105);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ($dirty3 & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str4 = text2;
            final String str5 = dismissText3;
            final boolean z2 = isDestructive2;
            final Function0<Unit> function8 = function4;
            final String str6 = neutralText2;
            final Function0<Unit> function9 = function3;
            final Color color2 = neutralColor2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.MinisAlertDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisAlertDialogKt.MinisAlertDialog_dbPd8LY$lambda$0(onDismissRequest, title, confirmText, onConfirm, str4, str5, z2, function8, str6, function9, color2, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
