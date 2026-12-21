package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.cap.phone.LaunchApp;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: OmegaInteractions.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aP\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r\u001a+\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001ay\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00172\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001d2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bH\u0007¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"OmegaSwipeRow", "", RootControl.KEY_START, "", "Lcom/omegabot/ui/OmegaSwipeAction;", "end", "modifier", "Landroidx/compose/ui/Modifier;", "hint", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SwipeActionCell", "a", "widthPx", "", "onClick", "(Lcom/omegabot/ui/OmegaSwipeAction;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaSkeletonRow", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "compositeOver", "Landroidx/compose/ui/graphics/Color;", "other", "compositeOver--OWjLjI", "(JJ)J", "OmegaIllustratedEmpty", ChatSearchUnits.TITLE, "", ChatSearchUnits.BODY, "cta", "onCta", "badge", "Lcom/omegabot/ui/OmegaGlyphDef;", "faceShape", "Lcom/omegabot/ui/OmegaBlobShape;", "faceColor", "secondary", "onSecondary", "OmegaIllustratedEmpty-ueL0Wzs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/omegabot/ui/OmegaGlyphDef;Lcom/omegabot/ui/OmegaBlobShape;JLandroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaInteractionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaIllustratedEmpty_ueL0Wzs$lambda$29(String str, String str2, String str3, Function0 function0, OmegaGlyphDef omegaGlyphDef, OmegaBlobShape omegaBlobShape, long j, Modifier modifier, String str4, Function0 function1, int i, int i2, Composer composer, int i3) {
        m9211OmegaIllustratedEmptyueL0Wzs(str, str2, str3, function0, omegaGlyphDef, omegaBlobShape, j, modifier, str4, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSkeletonRow$lambda$23(Modifier modifier, int i, int i2, Composer composer, int i3) {
        OmegaSkeletonRow(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSwipeRow$lambda$17(List list, List list2, Modifier modifier, boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        OmegaSwipeRow(list, list2, modifier, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeActionCell$lambda$20(OmegaSwipeAction omegaSwipeAction, float f, Function0 function0, int i, Composer composer, int i2) {
        SwipeActionCell(omegaSwipeAction, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OmegaSwipeRow(final List<OmegaSwipeAction> start, final List<OmegaSwipeAction> end, Modifier modifier, boolean hint, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        Object value$iv;
        String str;
        boolean hint2;
        Function0<ComposeUiNode> function0;
        String str2;
        String str3;
        CoroutineScope scope;
        String str4;
        Function0<ComposeUiNode> function1;
        Modifier modifier3;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Object value$iv2;
        Function0<ComposeUiNode> function4;
        int i2;
        Object value$iv3;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1289351460);
        ComposerKt.sourceInformation($composer2, "C(OmegaSwipeRow)P(4,1,3,2)63@2799L7,67@2938L27,68@2982L24,69@3044L7,70@3087L7,75@3553L7,76@3619L508,76@3590L537,86@4133L2128:OmegaInteractions.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(start) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(end) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            z = hint;
        } else if (($changed & 3072) == 0) {
            z = hint;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = hint;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            hint2 = z;
            $composer2 = $composer2;
        } else {
            Modifier.Companion modifier4 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            boolean hint3 = i4 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1289351460, $dirty2, -1, "com.omegabot.ui.OmegaSwipeRow (OmegaInteractions.kt:62)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            float actW = density.mo422toPx0680j_4(Dp.m7946constructorimpl(78));
            float maxRight = start.size() * actW;
            float maxLeft = end.size() * actW;
            $composer2.startReplaceGroup(-245129315);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaInteractions.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final Animatable off = (Animatable) value$iv;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer2.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
            }
            CoroutineScope scope2 = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            HapticFeedback haptic = (HapticFeedback) objConsume2;
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final boolean reduce = ((Boolean) objConsume3).booleanValue();
            final SpringSpec springSpec = AnimationSpecKt.spring$default(0.75f, 400.0f, null, 4, null);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context hintCtx = (Context) objConsume4;
            Boolean boolValueOf = Boolean.valueOf(hint3);
            Boolean boolValueOf2 = Boolean.valueOf(reduce);
            $composer2.startReplaceGroup(-245107042);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaInteractions.kt#9igjgp");
            CoroutineScope scope3 = scope2;
            boolean invalid$iv = (($dirty2 & 7168) == 2048) | $composer2.changed(reduce) | $composer2.changed(maxLeft) | $composer2.changedInstance(hintCtx) | $composer2.changedInstance(off) | $composer2.changed(actW);
            Object value$iv4 = $composer2.rememberedValue();
            if (invalid$iv || value$iv4 == Composer.INSTANCE.getEmpty()) {
                str = "CC(remember):OmegaInteractions.kt#9igjgp";
                value$iv4 = new OmegaInteractionsKt$OmegaSwipeRow$1$1(hint3, reduce, maxLeft, hintCtx, off, actW, springSpec, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                str = "CC(remember):OmegaInteractions.kt#9igjgp";
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) value$iv4, $composer2, ($dirty2 >> 9) & 14);
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            Modifier modifier5 = modifier4;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            hint2 = hint3;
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i6 = ((0 >> 6) & 112) | 6;
            BoxScope $this$OmegaSwipeRow_u24lambda_u2416 = BoxScopeInstance.INSTANCE;
            Composer $composer3 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer3, 106620518, "C99@4778L7,102@4847L40,104@5014L1216,100@4797L1458:OmegaInteractions.kt#ekthvz");
            float v = ((Number) off.getValue()).floatValue();
            $composer3.startReplaceGroup(1666006653);
            ComposerKt.sourceInformation($composer3, "90@4346L399");
            if (v == 0.0f) {
                v = v;
                str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                $composer3 = $composer3;
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                scope = scope3;
                str4 = str;
            } else {
                Modifier modifier$iv2 = $this$OmegaSwipeRow_u24lambda_u2416.matchParentSize(Modifier.INSTANCE);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor2;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((0 >> 6) & 112) | 6;
                RowScope $this$OmegaSwipeRow_u24lambda_u2416_u24lambda_u2411 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 449909964, "C94@4551L27:OmegaInteractions.kt#ekthvz");
                $composer3.startReplaceGroup(-1648054958);
                ComposerKt.sourceInformation($composer3, "91@4404L134");
                if (v > 0.0f) {
                    Modifier modifier$iv$iv = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv3 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor3;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                    int i10 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11 = ((6 >> 6) & 112) | 6;
                    RowScope $this$OmegaSwipeRow_u24lambda_u2416_u24lambda_u2411_u24lambda_u246 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 11172444, "C:OmegaInteractions.kt#ekthvz");
                    $composer3.startReplaceGroup(1801475905);
                    ComposerKt.sourceInformation($composer3, "*92@4498L24,92@4473L49");
                    List<OmegaSwipeAction> $this$forEach$iv = start;
                    int $i$f$forEach = 0;
                    for (Object element$iv : $this$forEach$iv) {
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        final OmegaSwipeAction a = (OmegaSwipeAction) element$iv;
                        int $i$f$forEach2 = $i$f$forEach;
                        $composer3.startReplaceGroup(-1542064234);
                        String str5 = str;
                        ComposerKt.sourceInformation($composer3, str5);
                        final CoroutineScope scope4 = scope3;
                        boolean invalid$iv2 = $composer3.changedInstance(scope4) | $composer3.changed(reduce) | $composer3.changedInstance(off) | $composer3.changed(a);
                        int compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv3;
                        Object it$iv2 = $composer3.rememberedValue();
                        if (invalid$iv2) {
                            i2 = i10;
                        } else {
                            i2 = i10;
                            if (it$iv2 != Composer.INSTANCE.getEmpty()) {
                                value$iv3 = it$iv2;
                            }
                            $composer3.endReplaceGroup();
                            SwipeActionCell(a, actW, (Function0) value$iv3, $composer3, 0);
                            str = str5;
                            scope3 = scope4;
                            $this$OmegaSwipeRow_u24lambda_u2416_u24lambda_u2411_u24lambda_u246 = $this$OmegaSwipeRow_u24lambda_u2416_u24lambda_u2411_u24lambda_u246;
                            $this$forEach$iv = $this$forEach$iv2;
                            $i$f$forEach = $i$f$forEach2;
                            compositeKeyHash$iv$iv3 = compositeKeyHash$iv$iv4;
                            i10 = i2;
                        }
                        value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaInteractionsKt.OmegaSwipeRow$lambda$16$lambda$11$lambda$6$lambda$5$lambda$4$lambda$3(a, scope4, reduce, off, springSpec);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                        $composer3.endReplaceGroup();
                        SwipeActionCell(a, actW, (Function0) value$iv3, $composer3, 0);
                        str = str5;
                        scope3 = scope4;
                        $this$OmegaSwipeRow_u24lambda_u2416_u24lambda_u2411_u24lambda_u246 = $this$OmegaSwipeRow_u24lambda_u2416_u24lambda_u2411_u24lambda_u246;
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach2;
                        compositeKeyHash$iv$iv3 = compositeKeyHash$iv$iv4;
                        i10 = i2;
                    }
                    scope = scope3;
                    str4 = str;
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    scope = scope3;
                    str4 = str;
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(RowScope.weight$default($this$OmegaSwipeRow_u24lambda_u2416_u24lambda_u2411, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                $composer3.startReplaceGroup(-1648048592);
                ComposerKt.sourceInformation($composer3, "95@4603L132");
                if (v < 0.0f) {
                    Modifier modifier$iv3 = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv4 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash4);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i13 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 11369790, "C:OmegaInteractions.kt#ekthvz");
                    $composer3.startReplaceGroup(1801482209);
                    ComposerKt.sourceInformation($composer3, "*96@4695L24,96@4670L49");
                    List<OmegaSwipeAction> $this$forEach$iv3 = end;
                    int $i$f$forEach3 = 0;
                    for (Object element$iv2 : $this$forEach$iv3) {
                        Iterable $this$forEach$iv4 = $this$forEach$iv3;
                        final OmegaSwipeAction a2 = (OmegaSwipeAction) element$iv2;
                        int $i$f$forEach4 = $i$f$forEach3;
                        $composer3.startReplaceGroup(-1542057930);
                        ComposerKt.sourceInformation($composer3, str4);
                        boolean invalid$iv3 = $composer3.changedInstance(scope) | $composer3.changed(reduce) | $composer3.changedInstance(off) | $composer3.changed(a2);
                        int compositeKeyHash$iv$iv6 = compositeKeyHash$iv$iv5;
                        Object it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final CoroutineScope coroutineScope = scope;
                            value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaInteractionsKt.OmegaSwipeRow$lambda$16$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(a2, coroutineScope, reduce, off, springSpec);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv3;
                        }
                        $composer3.endReplaceGroup();
                        SwipeActionCell(a2, actW, (Function0) value$iv2, $composer3, 0);
                        $this$forEach$iv3 = $this$forEach$iv4;
                        $i$f$forEach3 = $i$f$forEach4;
                        compositeKeyHash$iv$iv5 = compositeKeyHash$iv$iv6;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            Composer $composer4 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = $composer4.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            long bg = ((OmegaSkin) objConsume5).m9380getBg0d7_KjU();
            Modifier.Companion companion = Modifier.INSTANCE;
            $composer4.startReplaceGroup(1666022729);
            ComposerKt.sourceInformation($composer4, str4);
            boolean invalid$iv4 = $composer4.changedInstance(off);
            Object it$iv4 = $composer4.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaInteractionsKt.OmegaSwipeRow$lambda$16$lambda$13$lambda$12(off, (Density) obj);
                    }
                };
                $composer4.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            $composer4.endReplaceGroup();
            Modifier modifierOffset = OffsetKt.offset(companion, (Function1) it$iv4);
            boolean z2 = v == 0.0f;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierThen = modifierOffset.then(!z2 ? BackgroundKt.m260backgroundbw27NRU$default(companion2, bg, null, 2, null) : companion2);
            Integer numValueOf = Integer.valueOf(start.size());
            Integer numValueOf2 = Integer.valueOf(end.size());
            $composer4.startReplaceGroup(1666029249);
            ComposerKt.sourceInformation($composer4, str4);
            boolean invalid$iv5 = $composer4.changedInstance(off) | $composer4.changed(maxRight) | $composer4.changed(maxLeft) | $composer4.changedInstance(scope) | $composer4.changed(reduce) | $composer4.changedInstance(haptic);
            Object it$iv5 = $composer4.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (PointerInputEventHandler) new OmegaInteractionsKt$OmegaSwipeRow$2$3$1(off, maxRight, maxLeft, scope, reduce, springSpec, haptic);
                $composer4.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            $composer4.endReplaceGroup();
            Modifier modifier$iv4 = SuspendingPointerInputFilterKt.pointerInput(modifierThen, numValueOf, numValueOf2, (PointerInputEventHandler) it$iv5);
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str2);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str3);
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function1 = constructor5;
                $composer4.createNode(function1);
            } else {
                function1 = constructor5;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash5);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 451736794, "C127@6244L9:OmegaInteractions.kt#ekthvz");
            content.invoke($composer4, Integer.valueOf(($dirty2 >> 12) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            final boolean z3 = hint2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaInteractionsKt.OmegaSwipeRow$lambda$17(start, end, modifier6, z3, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job OmegaSwipeRow$close(CoroutineScope scope, boolean reduce, Animatable<Float, AnimationVector1D> animatable, SpringSpec<Float> springSpec) {
        return BuildersKt__Builders_commonKt.launch$default(scope, null, null, new OmegaInteractionsKt$OmegaSwipeRow$close$1(reduce, animatable, springSpec, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSwipeRow$lambda$16$lambda$11$lambda$6$lambda$5$lambda$4$lambda$3(OmegaSwipeAction $a, CoroutineScope $scope, boolean $reduce, Animatable $off, SpringSpec $springSpec) {
        OmegaSwipeRow$close($scope, $reduce, $off, $springSpec);
        $a.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSwipeRow$lambda$16$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(OmegaSwipeAction $a, CoroutineScope $scope, boolean $reduce, Animatable $off, SpringSpec $springSpec) {
        OmegaSwipeRow$close($scope, $reduce, $off, $springSpec);
        $a.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset OmegaSwipeRow$lambda$16$lambda$13$lambda$12(Animatable $off, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        int x$iv = MathKt.roundToInt(((Number) $off.getValue()).floatValue());
        return IntOffset.m8065boximpl(IntOffset.m8068constructorimpl((((long) x$iv) << 32) | (((long) 0) & 4294967295L)));
    }

    private static final void SwipeActionCell(final OmegaSwipeAction a, final float widthPx, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(335505332);
        ComposerKt.sourceInformation($composer2, "C(SwipeActionCell)P(!1,2)*133@6395L7,134@6427L456:OmegaInteractions.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(a) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(widthPx) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(335505332, $dirty2, -1, "com.omegabot.ui.SwipeActionCell (OmegaInteractions.kt:132)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density $this$SwipeActionCell_u24lambda_u2418 = (Density) objConsume;
            float w = $this$SwipeActionCell_u24lambda_u2418.mo418toDpu2uoSUM(widthPx);
            Modifier modifier$iv$iv = TestTagKt.testTag(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, w), 0.0f, 1, null), a.m9397getColor0d7_KjU(), null, 2, null), false, false, function0, 3, null), "omega_swipe_" + a.getLabel());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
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
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2049544877, "C139@6687L59,140@6755L29,141@6793L84:OmegaInteractions.kt#ekthvz");
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(a.getGlyph(), null, null, Dp.m7946constructorimpl(20), Color.INSTANCE.m5240getWhite0d7_KjU(), false, 0L, null, false, $composer2, 27696, 484);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
            TextKt.m3225Text4IGK_g(a.getLabel(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200064, 0, 131026);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaInteractionsKt.SwipeActionCell$lambda$20(a, widthPx, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaSkeletonRow(Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-139084770);
        ComposerKt.sourceInformation($composer2, "C(OmegaSkeletonRow)148@7086L7,149@7110L105,150@7220L572:OmegaInteractions.kt#ekthvz");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-139084770, $dirty2, -1, "com.omegabot.ui.OmegaSkeletonRow (OmegaInteractions.kt:147)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            long jM9390getSurface20d7_KjU = s.m9390getSurface20d7_KjU();
            long jM9390getSurface20d7_KjU2 = s.m9390getSurface20d7_KjU();
            long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9390getSurface20d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9390getSurface20d7_KjU2) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9390getSurface20d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9390getSurface20d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9390getSurface20d7_KjU2) : 0.0f);
            long jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
            Brush brush = OmegaMotionKt.m9243rememberShimmerBrushKlgxPg(jM9390getSurface20d7_KjU, m9212compositeOverOWjLjI(jM5201copywmQWz5c, Color.m5201copywmQWz5c(jM9384getInk0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9384getInk0d7_KjU) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9384getInk0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9384getInk0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9384getInk0d7_KjU) : 0.0f)), 0.0f, $composer2, 0, 4);
            Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(12)), "omega_skeleton");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaSkeletonRow_u24lambda_u2422 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -605090078, "C151@7379L61,152@7449L29,153@7487L299:OmegaInteractions.kt#ekthvz");
            Modifier modifier$iv$iv = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(52)), RoundedCornerShapeKt.getCircleShape());
            BoxKt.Box(BackgroundKt.background$default(modifier$iv$iv, brush, null, 0.0f, 6, null), $composer2, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer2, 6);
            Modifier modifier$iv$iv2 = RowScope.weight$default($this$OmegaSkeletonRow_u24lambda_u2422, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            Modifier modifier4 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor2;
                $composer2.createNode(function1);
            } else {
                function1 = constructor2;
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
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 548404643, "C154@7529L96,155@7638L29,156@7680L96:OmegaInteractions.kt#ekthvz");
            BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.55f), Dp.m7946constructorimpl(14)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(7))), brush, null, 0.0f, 6, null), $composer2, 0);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.85f), Dp.m7946constructorimpl(12)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), brush, null, 0.0f, 6, null), $composer2, 0);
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
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaInteractionsKt.OmegaSkeletonRow$lambda$23(modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: compositeOver--OWjLjI, reason: not valid java name */
    private static final long m9212compositeOverOWjLjI(long $this$compositeOver_u2d_u2dOWjLjI, long other) {
        float f = 1;
        float a = Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI) + (Color.m5205getAlphaimpl(other) * (f - Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI)));
        return a == 0.0f ? Color.INSTANCE.m5238getTransparent0d7_KjU() : ColorKt.Color$default(((Color.m5209getRedimpl($this$compositeOver_u2d_u2dOWjLjI) * Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI)) + ((Color.m5209getRedimpl(other) * Color.m5205getAlphaimpl(other)) * (f - Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI)))) / a, ((Color.m5208getGreenimpl($this$compositeOver_u2d_u2dOWjLjI) * Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI)) + ((Color.m5208getGreenimpl(other) * Color.m5205getAlphaimpl(other)) * (f - Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI)))) / a, ((Color.m5206getBlueimpl($this$compositeOver_u2d_u2dOWjLjI) * Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI)) + ((Color.m5206getBlueimpl(other) * Color.m5205getAlphaimpl(other)) * (f - Color.m5205getAlphaimpl($this$compositeOver_u2d_u2dOWjLjI)))) / a, a, null, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x036c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0378  */
    /* JADX WARN: Code duplicated, block: B:152:0x037e  */
    /* JADX WARN: Code duplicated, block: B:171:0x054d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0559  */
    /* JADX WARN: Code duplicated, block: B:175:0x055f  */
    /* JADX WARN: Code duplicated, block: B:190:0x08fc  */
    /* JADX INFO: renamed from: OmegaIllustratedEmpty-ueL0Wzs, reason: not valid java name */
    public static final void m9211OmegaIllustratedEmptyueL0Wzs(final String title, final String body, final String cta, final Function0<Unit> onCta, final OmegaGlyphDef badge, OmegaBlobShape faceShape, long faceColor, Modifier modifier, String secondary, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        OmegaBlobShape faceShape2;
        long faceColor2;
        String secondary2;
        Function0<Unit> function1;
        MeasurePolicy measurePolicy$iv;
        Modifier modifier$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        boolean invalid$iv;
        Object it$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int $dirty;
        Modifier modifier2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(onCta, "onCta");
        Intrinsics.checkNotNullParameter(badge, "badge");
        Composer $composer3 = $composer.startRestartGroup(-487151263);
        ComposerKt.sourceInformation($composer3, "C(OmegaIllustratedEmpty)P(9,1,2,6!1,4,3:c#ui.graphics.Color!1,8)188@8713L7,189@8725L2433:OmegaInteractions.kt#ekthvz");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(body) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(cta) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(onCta) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer3.changed(badge) ? 16384 : 8192;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & $changed) == 0) {
            $dirty2 |= $composer3.changed(faceShape) ? 131072 : 65536;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty2 |= 1572864;
        } else if ((1572864 & $changed) == 0) {
            $dirty2 |= $composer3.changed(faceColor) ? 1048576 : 524288;
        }
        int i4 = i & 128;
        if (i4 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 8388608 : 4194304;
        }
        int i5 = i & 256;
        if (i5 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer3.changed(secondary) ? 67108864 : 33554432;
        }
        int i6 = i & 512;
        if (i6 != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 536870912 : 268435456;
        }
        if (($dirty2 & 306783379) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            faceShape2 = faceShape;
            faceColor2 = faceColor;
            modifier2 = modifier;
            secondary2 = secondary;
            function1 = function0;
            $composer2 = $composer3;
        } else {
            faceShape2 = i2 != 0 ? OmegaBlobShape.PEBBLE : faceShape;
            faceColor2 = i3 != 0 ? OmegaComponentsKt.getOmegaFaceGrey() : faceColor;
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier;
            secondary2 = i5 != 0 ? null : secondary;
            function1 = i6 != 0 ? null : function0;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-487151263, $dirty2, -1, "com.omegabot.ui.OmegaIllustratedEmpty (OmegaInteractions.kt:187)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m7946constructorimpl(28), Dp.m7946constructorimpl(20)), "omega_empty_state");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor3);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                modifier$iv$iv = modifier$iv;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1640196902, "C190@8894L1179,206@10082L29,207@10120L137,208@10266L29,209@10304L123,210@10436L30,211@10475L333:OmegaInteractions.kt#ekthvz");
                Modifier modifier$iv2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(LaunchApp.MAX_WAIT_S));
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                Modifier modifier4 = modifier3;
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i10 = ((54 >> 6) & 112) | 6;
                BoxScope $this$OmegaIllustratedEmpty_ueL0Wzs_u24lambda_u2428_u24lambda_u2427 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1765522986, "C192@9039L689,192@9004L724,200@9741L42,201@9796L267:OmegaInteractions.kt#ekthvz");
                final long ring = s.m9377getAccent0d7_KjU();
                Modifier modifierMatchParentSize = $this$OmegaIllustratedEmpty_ueL0Wzs_u24lambda_u2428_u24lambda_u2427.matchParentSize(Modifier.INSTANCE);
                $composer3.startReplaceGroup(-1328519225);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaInteractions.kt#9igjgp");
                invalid$iv = $composer3.changed(ring);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaInteractionsKt.OmegaIllustratedEmpty_ueL0Wzs$lambda$28$lambda$27$lambda$25$lambda$24(ring, (DrawScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                CanvasKt.Canvas(modifierMatchParentSize, (Function1) it$iv, $composer3, 0);
                int $this$dp$iv = $dirty2 >> 15;
                OmegaOpenBotKt.m9265OmegaBlobFace_YvCF4I(faceShape2, faceColor2, Dp.m7946constructorimpl(84), null, 0, false, false, $composer3, ($this$dp$iv & 14) | 384 | (($dirty2 >> 15) & 112), 120);
                Modifier modifier$iv$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(PaddingKt.m839paddingqDBjuR0$default($this$OmegaIllustratedEmpty_ueL0Wzs_u24lambda_u2428_u24lambda_u2427.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, Dp.m7946constructorimpl(30), Dp.m7946constructorimpl(30), 0.0f, 9, null), Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape()), s.m9390getSurface20d7_KjU(), null, 2, null);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor2;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i12 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1570575848, "C204@10007L54:OmegaInteractions.kt#ekthvz");
                int $this$dp$iv2 = $dirty2 >> 12;
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(badge, null, null, Dp.m7946constructorimpl(20), s.m9377getAccent0d7_KjU(), false, 0L, null, false, $composer3, ($this$dp$iv2 & 14) | 3120, 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                TextStyle body2 = OmegaType.INSTANCE.getBody();
                TextStyle textStyleM7406copyp1EtxEg = body2.m7406copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : TextUnitKt.getSp(18), (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null);
                $dirty = $dirty2;
                modifier2 = modifier4;
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer3, $dirty & 14, 0, 65018);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                TextStyle body3 = OmegaType.INSTANCE.getBody();
                TextKt.m3225Text4IGK_g(body, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body3.m7406copyp1EtxEg((16777183 & 1) != 0 ? body3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body3.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? body3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body3.paragraphStyle.getLineHeight() : TextUnitKt.getSp(20), (16777183 & 262144) != 0 ? body3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body3.platformStyle : null, (16777183 & 1048576) != 0 ? body3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body3.paragraphStyle.getTextMotion() : null), $composer3, ($dirty >> 3) & 14, 0, 65018);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), $composer3, 6);
                long jM9388getOnAccent0d7_KjU = s.m9388getOnAccent0d7_KjU();
                TextStyle body4 = OmegaType.INSTANCE.getBody();
                TextKt.m3225Text4IGK_g(cta, TestTagKt.testTag(PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), s.m9377getAccent0d7_KjU(), null, 2, null), false, false, onCta, 3, null), Dp.m7946constructorimpl(26), Dp.m7946constructorimpl(12)), "omega_empty_cta"), jM9388getOnAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body4.m7406copyp1EtxEg((16777183 & 1) != 0 ? body4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body4.spanStyle.getFontSize() : TextUnitKt.getSp(15), (16777183 & 4) != 0 ? body4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body4.platformStyle : null, (16777183 & 1048576) != 0 ? body4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body4.paragraphStyle.getTextMotion() : null), $composer3, ($dirty >> 6) & 14, 0, 65528);
                $composer3.startReplaceGroup(-1576870618);
                ComposerKt.sourceInformation($composer3, "217@10877L30,218@10920L222");
                if (secondary2 != null && function1 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                    long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
                    TextStyle body5 = OmegaType.INSTANCE.getBody();
                    TextKt.m3225Text4IGK_g(secondary2, PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), false, false, function1, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), jM9385getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body5.m7406copyp1EtxEg((16777183 & 1) != 0 ? body5.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body5.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? body5.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body5.platformStyle : null, (16777183 & 1048576) != 0 ? body5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body5.paragraphStyle.getTextMotion() : null), $composer3, ($dirty >> 24) & 14, 0, 65528);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i14 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1640196902, "C190@8894L1179,206@10082L29,207@10120L137,208@10266L29,209@10304L123,210@10436L30,211@10475L333:OmegaInteractions.kt#ekthvz");
            Modifier modifier$iv3 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(LaunchApp.MAX_WAIT_S));
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
            Modifier modifier5 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv4 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i16 = ((54 >> 6) & 112) | 6;
            BoxScope $this$OmegaIllustratedEmpty_ueL0Wzs_u24lambda_u2428_u24lambda_u2428 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1765522986, "C192@9039L689,192@9004L724,200@9741L42,201@9796L267:OmegaInteractions.kt#ekthvz");
            final long ring2 = s.m9377getAccent0d7_KjU();
            Modifier modifierMatchParentSize2 = $this$OmegaIllustratedEmpty_ueL0Wzs_u24lambda_u2428_u24lambda_u2428.matchParentSize(Modifier.INSTANCE);
            $composer3.startReplaceGroup(-1328519225);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaInteractions.kt#9igjgp");
            invalid$iv = $composer3.changed(ring2);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaInteractionsKt.OmegaIllustratedEmpty_ueL0Wzs$lambda$28$lambda$27$lambda$25$lambda$24(ring2, (DrawScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv2);
            it$iv = value$iv2;
            $composer3.endReplaceGroup();
            CanvasKt.Canvas(modifierMatchParentSize2, (Function1) it$iv, $composer3, 0);
            int $this$dp$iv3 = $dirty2 >> 15;
            OmegaOpenBotKt.m9265OmegaBlobFace_YvCF4I(faceShape2, faceColor2, Dp.m7946constructorimpl(84), null, 0, false, false, $composer3, ($this$dp$iv3 & 14) | 384 | (($dirty2 >> 15) & 112), 120);
            Modifier modifier$iv$iv3 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(PaddingKt.m839paddingqDBjuR0$default($this$OmegaIllustratedEmpty_ueL0Wzs_u24lambda_u2428_u24lambda_u2428.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, Dp.m7946constructorimpl(30), Dp.m7946constructorimpl(30), 0.0f, 9, null), Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape()), s.m9390getSurface20d7_KjU(), null, 2, null);
            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor2;
                $composer3.createNode(function3);
            } else {
                function3 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i18 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1570575848, "C204@10007L54:OmegaInteractions.kt#ekthvz");
            int $this$dp$iv4 = $dirty2 >> 12;
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(badge, null, null, Dp.m7946constructorimpl(20), s.m9377getAccent0d7_KjU(), false, 0L, null, false, $composer3, ($this$dp$iv4 & 14) | 3120, 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
            TextStyle body6 = OmegaType.INSTANCE.getBody();
            TextStyle textStyleM7406copyp1EtxEg2 = body6.m7406copyp1EtxEg((16777183 & 1) != 0 ? body6.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body6.spanStyle.getFontSize() : TextUnitKt.getSp(18), (16777183 & 4) != 0 ? body6.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body6.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body6.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body6.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body6.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body6.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body6.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body6.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body6.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body6.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body6.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body6.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body6.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body6.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body6.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body6.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body6.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body6.platformStyle : null, (16777183 & 1048576) != 0 ? body6.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body6.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body6.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body6.paragraphStyle.getTextMotion() : null);
            $dirty = $dirty2;
            modifier2 = modifier5;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg2, $composer3, $dirty & 14, 0, 65018);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
            TextStyle body7 = OmegaType.INSTANCE.getBody();
            TextKt.m3225Text4IGK_g(body, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body7.m7406copyp1EtxEg((16777183 & 1) != 0 ? body7.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body7.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? body7.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body7.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body7.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body7.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body7.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body7.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body7.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body7.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body7.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body7.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body7.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body7.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body7.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body7.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body7.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body7.paragraphStyle.getLineHeight() : TextUnitKt.getSp(20), (16777183 & 262144) != 0 ? body7.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body7.platformStyle : null, (16777183 & 1048576) != 0 ? body7.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body7.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body7.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body7.paragraphStyle.getTextMotion() : null), $composer3, ($dirty >> 3) & 14, 0, 65018);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), $composer3, 6);
            long jM9388getOnAccent0d7_KjU2 = s.m9388getOnAccent0d7_KjU();
            TextStyle body8 = OmegaType.INSTANCE.getBody();
            TextKt.m3225Text4IGK_g(cta, TestTagKt.testTag(PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), s.m9377getAccent0d7_KjU(), null, 2, null), false, false, onCta, 3, null), Dp.m7946constructorimpl(26), Dp.m7946constructorimpl(12)), "omega_empty_cta"), jM9388getOnAccent0d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body8.m7406copyp1EtxEg((16777183 & 1) != 0 ? body8.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body8.spanStyle.getFontSize() : TextUnitKt.getSp(15), (16777183 & 4) != 0 ? body8.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body8.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body8.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body8.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body8.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body8.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body8.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body8.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body8.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body8.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body8.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body8.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body8.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body8.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body8.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body8.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body8.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body8.platformStyle : null, (16777183 & 1048576) != 0 ? body8.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body8.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body8.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body8.paragraphStyle.getTextMotion() : null), $composer3, ($dirty >> 6) & 14, 0, 65528);
            $composer3.startReplaceGroup(-1576870618);
            ComposerKt.sourceInformation($composer3, "217@10877L30,218@10920L222");
            if (secondary2 != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                long jM9385getInk20d7_KjU2 = s.m9385getInk20d7_KjU();
                TextStyle body9 = OmegaType.INSTANCE.getBody();
                TextKt.m3225Text4IGK_g(secondary2, PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), false, false, function1, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), jM9385getInk20d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body9.m7406copyp1EtxEg((16777183 & 1) != 0 ? body9.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body9.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? body9.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body9.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body9.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body9.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body9.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body9.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body9.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body9.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body9.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body9.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body9.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body9.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body9.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body9.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body9.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body9.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body9.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body9.platformStyle : null, (16777183 & 1048576) != 0 ? body9.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body9.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body9.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body9.paragraphStyle.getTextMotion() : null), $composer3, ($dirty >> 24) & 14, 0, 65528);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final OmegaBlobShape omegaBlobShape = faceShape2;
            final long j = faceColor2;
            final Modifier modifier6 = modifier2;
            final String str = secondary2;
            final Function0<Unit> function4 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaInteractionsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaInteractionsKt.OmegaIllustratedEmpty_ueL0Wzs$lambda$29(title, body, cta, onCta, badge, omegaBlobShape, j, modifier6, str, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaIllustratedEmpty_ueL0Wzs$lambda$28$lambda$27$lambda$25$lambda$24(long $ring, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float f = 2;
        float x$iv = Float.intBitsToFloat(bits$iv$iv$iv) / f;
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float y$iv = Float.intBitsToFloat(bits$iv$iv$iv2) / f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long c = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        DrawScope.m5762drawCircleV9BoPsw$default(Canvas, Brush.INSTANCE.m5166radialGradientP_VxKs((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.m5201copywmQWz5c($ring, (14 & 1) != 0 ? Color.m5205getAlphaimpl($ring) : 0.22f, (14 & 2) != 0 ? Color.m5209getRedimpl($ring) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($ring) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($ring) : 0.0f)), Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU())}), (8 & 2) != 0 ? Offset.INSTANCE.m4974getUnspecifiedF1C5BW0() : c, (8 & 4) != 0 ? Float.POSITIVE_INFINITY : Size.m5027getMinDimensionimpl(Canvas.mo5782getSizeNHjbRc()) / f, (8 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0), Size.m5027getMinDimensionimpl(Canvas.mo5782getSizeNHjbRc()) / f, c, 0.0f, null, null, 0, 120, null);
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, Color.m5201copywmQWz5c($ring, (14 & 1) != 0 ? Color.m5205getAlphaimpl($ring) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl($ring) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($ring) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($ring) : 0.0f), 0.36f * Size.m5027getMinDimensionimpl(Canvas.mo5782getSizeNHjbRc()), c, 0.0f, new Stroke(Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 1.2d)), 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, Color.m5201copywmQWz5c($ring, (14 & 1) != 0 ? Color.m5205getAlphaimpl($ring) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl($ring) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($ring) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($ring) : 0.0f), 0.47f * Size.m5027getMinDimensionimpl(Canvas.mo5782getSizeNHjbRc()), c, 0.0f, new Stroke(Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl(1)), 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        long jM5201copywmQWz5c = Color.m5201copywmQWz5c($ring, (14 & 1) != 0 ? Color.m5205getAlphaimpl($ring) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl($ring) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($ring) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($ring) : 0.0f);
        float f2 = Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl(3));
        long arg0$iv3 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv3 = (int) (arg0$iv3 >> 32);
        float x$iv2 = Float.intBitsToFloat(bits$iv$iv$iv3) * 0.18f;
        long arg0$iv4 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv4 = (int) (arg0$iv4 & 4294967295L);
        float y$iv2 = Float.intBitsToFloat(bits$iv$iv$iv4) * 0.32f;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, jM5201copywmQWz5c, f2, Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, null, null, 0, 120, null);
        long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c($ring, (14 & 1) != 0 ? Color.m5205getAlphaimpl($ring) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl($ring) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($ring) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($ring) : 0.0f);
        float f3 = Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl(2));
        long arg0$iv5 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv5 = (int) (arg0$iv5 >> 32);
        float x$iv3 = Float.intBitsToFloat(bits$iv$iv$iv5) * 0.84f;
        long arg0$iv6 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv6 = (int) (arg0$iv6 & 4294967295L);
        float y$iv3 = Float.intBitsToFloat(bits$iv$iv$iv6) * 0.7f;
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
        long v2$iv$iv3 = Float.floatToRawIntBits(y$iv3);
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, jM5201copywmQWz5c2, f3, Offset.m4951constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }
}
